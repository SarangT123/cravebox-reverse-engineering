package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f13816a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13817b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13818c;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f13820e;

    /* renamed from: d, reason: collision with root package name */
    final ArrayDeque f13819d = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private boolean f13821f = false;

    private c0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f13816a = sharedPreferences;
        this.f13817b = str;
        this.f13818c = str2;
        this.f13820e = executor;
    }

    private boolean c(boolean z6) {
        if (z6 && !this.f13821f) {
            j();
        }
        return z6;
    }

    static c0 d(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        c0 c0Var = new c0(sharedPreferences, str, str2, executor);
        c0Var.e();
        return c0Var;
    }

    private void e() {
        synchronized (this.f13819d) {
            try {
                this.f13819d.clear();
                String string = this.f13816a.getString(this.f13817b, PointerEventHelper.POINTER_TYPE_UNKNOWN);
                if (!TextUtils.isEmpty(string) && string.contains(this.f13818c)) {
                    String[] strArrSplit = string.split(this.f13818c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f13819d.add(str);
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this.f13819d) {
            this.f13816a.edit().putString(this.f13817b, h()).commit();
        }
    }

    private void j() {
        this.f13820e.execute(new Runnable() { // from class: com.google.firebase.messaging.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f13815m.i();
            }
        });
    }

    public boolean b(String str) {
        boolean zC;
        if (TextUtils.isEmpty(str) || str.contains(this.f13818c)) {
            return false;
        }
        synchronized (this.f13819d) {
            zC = c(this.f13819d.add(str));
        }
        return zC;
    }

    public String f() {
        String str;
        synchronized (this.f13819d) {
            str = (String) this.f13819d.peek();
        }
        return str;
    }

    public boolean g(Object obj) {
        boolean zC;
        synchronized (this.f13819d) {
            zC = c(this.f13819d.remove(obj));
        }
        return zC;
    }

    public String h() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.f13819d.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(this.f13818c);
        }
        return sb.toString();
    }
}
