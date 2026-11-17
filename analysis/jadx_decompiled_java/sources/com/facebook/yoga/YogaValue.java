package com.facebook.yoga;

import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class YogaValue {

    /* renamed from: c, reason: collision with root package name */
    public static final a f11124c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final YogaValue f11125d;

    /* renamed from: e, reason: collision with root package name */
    public static final YogaValue f11126e;

    /* renamed from: f, reason: collision with root package name */
    public static final YogaValue f11127f;

    /* renamed from: a, reason: collision with root package name */
    public final float f11128a;

    /* renamed from: b, reason: collision with root package name */
    public final w f11129b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final YogaValue a(String str) {
            if (str == null) {
                return null;
            }
            if (kotlin.jvm.internal.m.b("undefined", str)) {
                return YogaValue.f11125d;
            }
            if (kotlin.jvm.internal.m.b("auto", str)) {
                return YogaValue.f11127f;
            }
            if (!AbstractC1715h.v(str, "%", false, 2, null)) {
                return new YogaValue(Float.parseFloat(str), w.POINT);
            }
            String strSubstring = str.substring(0, str.length() - 1);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            return new YogaValue(Float.parseFloat(strSubstring), w.PERCENT);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11130a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.PERCENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[w.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f11130a = iArr;
        }
    }

    static {
        float f6 = g.f11147b;
        f11125d = new YogaValue(f6, w.UNDEFINED);
        f11126e = new YogaValue(0.0f, w.POINT);
        f11127f = new YogaValue(f6, w.AUTO);
    }

    public YogaValue(float f6, w unit) {
        kotlin.jvm.internal.m.f(unit, "unit");
        this.f11128a = f6;
        this.f11129b = unit;
    }

    public boolean equals(Object obj) {
        if (obj instanceof YogaValue) {
            w wVar = this.f11129b;
            YogaValue yogaValue = (YogaValue) obj;
            if (wVar == yogaValue.f11129b) {
                return wVar == w.UNDEFINED || wVar == w.AUTO || Float.compare(this.f11128a, yogaValue.f11128a) == 0;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f11128a) + this.f11129b.j();
    }

    public String toString() {
        int i6 = b.f11130a[this.f11129b.ordinal()];
        if (i6 == 1) {
            return "undefined";
        }
        if (i6 == 2) {
            return String.valueOf(this.f11128a);
        }
        if (i6 != 3) {
            if (i6 == 4) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        return this.f11128a + "%";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public YogaValue(float f6, int i6) {
        w wVarI = w.i(i6);
        kotlin.jvm.internal.m.e(wVarI, "fromInt(...)");
        this(f6, wVarI);
    }
}
