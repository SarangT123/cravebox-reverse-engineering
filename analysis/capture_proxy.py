from mitmproxy import http
import json
import re

SENSITIVE = re.compile(r"authorization|token|cookie|api[-_]?key|app[-_]?check|secret", re.I)

def request(flow: http.HTTPFlow) -> None:
    headers = {
        name: "<redacted>" if SENSITIVE.search(name) else value
        for name, value in flow.request.headers.items()
    }
    body = flow.request.get_text(strict=False) or ""
    if len(body) > 500:
        body = body[:500] + "..."
    with open("/tmp/opencode/firestore-capture.jsonl", "a") as output:
        output.write(json.dumps({
            "method": flow.request.method,
            "url": flow.request.pretty_url,
            "headers": headers,
            "body_preview": re.sub(r"(token|authorization|key)\"?\s*[:=]\s*\"[^\"]+", r"\1\":\"<redacted>", body, flags=re.I),
        }) + "\n")
