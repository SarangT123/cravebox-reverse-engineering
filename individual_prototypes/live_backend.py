#!/usr/bin/env python3
"""Local bridge: asks an already-authenticated Chrome tab for live inventory."""
import json
import re
import urllib.request
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from urllib.parse import urlparse

import websocket

CDP_URL = "http://127.0.0.1:9222"
PORT = 8000


def chrome_page():
    pages = json.load(urllib.request.urlopen(f"{CDP_URL}/json/list", timeout=3))
    return next(p for p in pages if p.get("url", "").startswith("https://vendek.in"))


class CDP:
    def __init__(self, socket):
        self.socket = socket
        self.ident = 0

    def call(self, method, params=None):
        self.ident += 1
        ident = self.ident
        self.socket.send(json.dumps({"id": ident, "method": method, "params": params or {}}))
        while True:
            message = json.loads(self.socket.recv())
            if message.get("id") == ident:
                if "error" in message:
                    raise RuntimeError(message["error"])
                return message.get("result", {})


def evaluate(cdp, expression):
    result = cdp.call("Runtime.evaluate", {
        "expression": expression,
        "awaitPromise": True,
        "returnByValue": True,
    })
    value = result.get("result", {}).get("value")
    if isinstance(value, dict) and value.get("error"):
        raise RuntimeError(value["error"])
    return value


def get_live_inventory(code):
    page = chrome_page()
    socket = websocket.create_connection(page["webSocketDebuggerUrl"], origin="http://127.0.0.1:9222", timeout=40)
    cdp = CDP(socket)
    cdp.call("Runtime.enable")
    cdp.call("Input.dispatchKeyEvent", {"type": "keyDown", "key": "Escape", "code": "Escape"})
    evaluate(cdp, "document.querySelector('#qrcode')?.focus(); true")
    for digit in code:
        cdp.call("Input.insertText", {"text": digit})
    evaluate(cdp, "document.querySelector('#VpinProceed')?.click(); true")
    text = evaluate(cdp, """
      new Promise(resolve => {
        const start = Date.now();
        const check = () => {
          const text = document.body.innerText || '';
          if (/\\d+ Products/.test(text) || /in stock/.test(text) || Date.now() - start > 15000)
            resolve(text);
          else setTimeout(check, 400);
        };
        check();
      })
    """)
    socket.close()
    return parse_inventory(text or "", code)


def parse_inventory(text, code):
    lines = [line.strip() for line in text.splitlines() if line.strip()]
    items = []
    for index, line in enumerate(lines):
        match = re.fullmatch(r"(\d+) in stock", line)
        if not match or index == 0:
            continue
        name = lines[index - 1]
        price = None
        if index + 1 < len(lines):
            price_match = re.search(r"([0-9]+(?:\.[0-9]+)?)", lines[index + 1].replace(",", ""))
            if price_match:
                price = float(price_match.group(1))
        items.append({"name": name, "stock": int(match.group(1)), "price": price})
    return {"machineNumber": code, "source": "authenticated Chrome session", "items": items}


class Handler(BaseHTTPRequestHandler):
    def end_headers(self):
        self.send_header("Access-Control-Allow-Origin", "*")
        super().end_headers()

    def do_GET(self):
        match = re.fullmatch(r"/api/live/(\d{6})", urlparse(self.path).path)
        if not match:
            self.send_error(404, "Use /api/live/{6-digit-machine-number}")
            return
        try:
            body = json.dumps(get_live_inventory(match.group(1))).encode()
            self.send_response(200)
        except Exception as error:
            body = json.dumps({"error": str(error)}).encode()
            self.send_response(502)
        self.send_header("Content-Type", "application/json")
        self.end_headers()
        self.wfile.write(body)


if __name__ == "__main__":
    print(f"Live Chrome bridge: http://127.0.0.1:{PORT}/api/live/124020")
    ThreadingHTTPServer(("127.0.0.1", PORT), Handler).serve_forever()
