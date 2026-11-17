package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import c2.AbstractC0733p;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    final String f12257a;

    /* renamed from: b, reason: collision with root package name */
    final String f12258b;

    /* renamed from: c, reason: collision with root package name */
    final String f12259c;

    /* renamed from: d, reason: collision with root package name */
    final long f12260d;

    /* renamed from: e, reason: collision with root package name */
    final long f12261e;

    /* renamed from: f, reason: collision with root package name */
    final E f12262f;

    B(X2 x22, String str, String str2, String str3, long j6, long j7, Bundle bundle) {
        E e6;
        AbstractC0733p.f(str2);
        AbstractC0733p.f(str3);
        this.f12257a = str2;
        this.f12258b = str3;
        this.f12259c = true == TextUtils.isEmpty(str) ? null : str;
        this.f12260d = j6;
        this.f12261e = j7;
        if (j7 != 0 && j7 > j6) {
            x22.a().r().b("Event created with reverse previous/current timestamps. appId", C1252q2.x(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            e6 = new E(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    x22.a().o().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objS = x22.C().s(next, bundle2.get(next));
                    if (objS == null) {
                        x22.a().r().b("Param value can't be null", x22.D().b(next));
                        it.remove();
                    } else {
                        x22.C().A(bundle2, next, objS);
                    }
                }
            }
            e6 = new E(bundle2);
        }
        this.f12262f = e6;
    }

    final B a(X2 x22, long j6) {
        return new B(x22, this.f12259c, this.f12257a, this.f12258b, this.f12260d, j6, this.f12262f);
    }

    public final String toString() {
        String string = this.f12262f.toString();
        String str = this.f12257a;
        int length = String.valueOf(str).length();
        String str2 = this.f12258b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    private B(X2 x22, String str, String str2, String str3, long j6, long j7, E e6) {
        AbstractC0733p.f(str2);
        AbstractC0733p.f(str3);
        AbstractC0733p.l(e6);
        this.f12257a = str2;
        this.f12258b = str3;
        this.f12259c = true == TextUtils.isEmpty(str) ? null : str;
        this.f12260d = j6;
        this.f12261e = j7;
        if (j7 != 0 && j7 > j6) {
            x22.a().r().c("Event created with reverse previous/current timestamps. appId, name", C1252q2.x(str2), C1252q2.x(str3));
        }
        this.f12262f = e6;
    }
}
