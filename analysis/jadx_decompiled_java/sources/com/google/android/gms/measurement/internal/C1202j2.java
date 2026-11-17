package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import u2.InterfaceC1975l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.j2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1202j2 {

    /* renamed from: b, reason: collision with root package name */
    protected static final AtomicReference f13011b = new AtomicReference();

    /* renamed from: c, reason: collision with root package name */
    protected static final AtomicReference f13012c = new AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    protected static final AtomicReference f13013d = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1975l f13014a;

    public C1202j2(InterfaceC1975l interfaceC1975l) {
        this.f13014a = interfaceC1975l;
    }

    private static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        AbstractC0733p.l(strArr);
        AbstractC0733p.l(strArr2);
        AbstractC0733p.l(atomicReference);
        AbstractC0733p.a(strArr.length == strArr2.length);
        for (int i6 = 0; i6 < strArr.length; i6++) {
            if (Objects.equals(str, strArr[i6])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i6];
                        if (str2 == null) {
                            str2 = strArr2[i6] + "(" + strArr[i6] + ")";
                            strArr3[i6] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final String a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f13014a.a() ? str : g(str, u2.w.f17472c, u2.w.f17470a, f13011b);
    }

    protected final String b(String str) {
        if (str == null) {
            return null;
        }
        return !this.f13014a.a() ? str : g(str, u2.x.f17475b, u2.x.f17474a, f13012c);
    }

    protected final String c(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f13014a.a()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, u2.y.f17479b, u2.y.f17478a, f13013d);
        }
        return "experiment_id(" + str + ")";
    }

    protected final String d(G g6) {
        InterfaceC1975l interfaceC1975l = this.f13014a;
        if (!interfaceC1975l.a()) {
            return g6.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(g6.f12398o);
        sb.append(",name=");
        sb.append(a(g6.f12396m));
        sb.append(",params=");
        E e6 = g6.f12397n;
        sb.append(e6 == null ? null : !interfaceC1975l.a() ? e6.toString() : e(e6.m()));
        return sb.toString();
    }

    protected final String e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f13014a.a()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(b(str));
            sb.append("=");
            Object obj = bundle.get(str);
            sb.append(obj instanceof Bundle ? f(new Object[]{obj}) : obj instanceof Object[] ? f((Object[]) obj) : obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        sb.append("}]");
        return sb.toString();
    }

    protected final String f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String strE = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (strE != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strE);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
