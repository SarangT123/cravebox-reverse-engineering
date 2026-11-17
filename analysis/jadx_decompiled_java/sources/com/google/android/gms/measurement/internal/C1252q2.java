package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.q2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1252q2 extends B3 {

    /* renamed from: c, reason: collision with root package name */
    private char f13140c;

    /* renamed from: d, reason: collision with root package name */
    private long f13141d;

    /* renamed from: e, reason: collision with root package name */
    private String f13142e;

    /* renamed from: f, reason: collision with root package name */
    private final C1238o2 f13143f;

    /* renamed from: g, reason: collision with root package name */
    private final C1238o2 f13144g;

    /* renamed from: h, reason: collision with root package name */
    private final C1238o2 f13145h;

    /* renamed from: i, reason: collision with root package name */
    private final C1238o2 f13146i;

    /* renamed from: j, reason: collision with root package name */
    private final C1238o2 f13147j;

    /* renamed from: k, reason: collision with root package name */
    private final C1238o2 f13148k;

    /* renamed from: l, reason: collision with root package name */
    private final C1238o2 f13149l;

    /* renamed from: m, reason: collision with root package name */
    private final C1238o2 f13150m;

    /* renamed from: n, reason: collision with root package name */
    private final C1238o2 f13151n;

    C1252q2(X2 x22) {
        super(x22);
        this.f13140c = (char) 0;
        this.f13141d = -1L;
        this.f13143f = new C1238o2(this, 6, false, false);
        this.f13144g = new C1238o2(this, 6, true, false);
        this.f13145h = new C1238o2(this, 6, false, true);
        this.f13146i = new C1238o2(this, 5, false, false);
        this.f13147j = new C1238o2(this, 5, true, false);
        this.f13148k = new C1238o2(this, 5, false, true);
        this.f13149l = new C1238o2(this, 4, false, false);
        this.f13150m = new C1238o2(this, 3, false, false);
        this.f13151n = new C1238o2(this, 2, false, false);
    }

    static String A(boolean z6, String str, Object obj, Object obj2, Object obj3) {
        String strB = B(z6, obj);
        String strB2 = B(z6, obj2);
        String strB3 = B(z6, obj3);
        StringBuilder sb = new StringBuilder();
        String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        if (str == null) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb.append(str2);
            sb.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb.append(str3);
            sb.append(strB3);
        }
        return sb.toString();
    }

    static String B(boolean z6, Object obj) {
        String className;
        String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        if (obj == null) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        int i6 = 0;
        if (obj instanceof Long) {
            if (!z6) {
                return obj.toString();
            }
            Long l6 = (Long) obj;
            if (Math.abs(l6.longValue()) < 100) {
                return obj.toString();
            }
            char cCharAt = obj.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l6.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            if (cCharAt == '-') {
                str = "-";
            }
            StringBuilder sb = new StringBuilder(str.length() + length + 3 + str.length() + String.valueOf(jRound2).length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof C1245p2 ? ((C1245p2) obj).a() : z6 ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z6 ? th.getClass().getName() : th.toString());
        String strC = C(X2.class.getCanonicalName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length2 = stackTrace.length;
        while (true) {
            if (i6 >= length2) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i6];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && C(className).equals(strC)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
            i6++;
        }
        return sb2.toString();
    }

    static String C(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(46)) == -1) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str.substring(0, iLastIndexOf);
    }

    protected static Object x(String str) {
        if (str == null) {
            return null;
        }
        return new C1245p2(str);
    }

    final /* synthetic */ char D() {
        return this.f13140c;
    }

    final /* synthetic */ void E(char c6) {
        this.f13140c = c6;
    }

    final /* synthetic */ long F() {
        return this.f13141d;
    }

    final /* synthetic */ void G(long j6) {
        this.f13141d = 133005L;
    }

    @Override // com.google.android.gms.measurement.internal.B3
    protected final boolean i() {
        return false;
    }

    public final C1238o2 o() {
        return this.f13143f;
    }

    public final C1238o2 p() {
        return this.f13144g;
    }

    public final C1238o2 q() {
        return this.f13145h;
    }

    public final C1238o2 r() {
        return this.f13146i;
    }

    public final C1238o2 s() {
        return this.f13147j;
    }

    public final C1238o2 t() {
        return this.f13148k;
    }

    public final C1238o2 u() {
        return this.f13149l;
    }

    public final C1238o2 v() {
        return this.f13150m;
    }

    public final C1238o2 w() {
        return this.f13151n;
    }

    protected final void y(int i6, boolean z6, boolean z7, String str, Object obj, Object obj2, Object obj3) {
        if (!z6 && Log.isLoggable(z(), i6)) {
            Log.println(i6, z(), A(false, str, obj, obj2, obj3));
        }
        if (z7 || i6 < 5) {
            return;
        }
        AbstractC0733p.l(str);
        T2 t2A = this.f12243a.A();
        if (t2A == null) {
            Log.println(6, z(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!t2A.k()) {
                Log.println(6, z(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i6 >= 9) {
                i6 = 8;
            }
            t2A.t(new RunnableC1231n2(this, i6, str, obj, obj2, obj3));
        }
    }

    protected final String z() {
        String str;
        synchronized (this) {
            try {
                if (this.f13142e == null) {
                    this.f13142e = this.f12243a.w().u();
                }
                AbstractC0733p.l(this.f13142e);
                str = this.f13142e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
