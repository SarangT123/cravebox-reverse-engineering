package com.facebook.hermes.intl;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.text.AttributedCharacterIterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10097a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10098b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f10099c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f10100d;

        /* renamed from: e, reason: collision with root package name */
        static final /* synthetic */ int[] f10101e;

        /* renamed from: f, reason: collision with root package name */
        static final /* synthetic */ int[] f10102f;

        /* renamed from: g, reason: collision with root package name */
        static final /* synthetic */ int[] f10103g;

        /* renamed from: h, reason: collision with root package name */
        static final /* synthetic */ int[] f10104h;

        /* renamed from: i, reason: collision with root package name */
        static final /* synthetic */ int[] f10105i;

        /* renamed from: j, reason: collision with root package name */
        static final /* synthetic */ int[] f10106j;

        /* renamed from: k, reason: collision with root package name */
        static final /* synthetic */ int[] f10107k;

        /* renamed from: l, reason: collision with root package name */
        static final /* synthetic */ int[] f10108l;

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ int[] f10109m;

        static {
            int[] iArr = new int[k.values().length];
            f10109m = iArr;
            try {
                iArr[k.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10109m[k.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10109m[k.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10109m[k.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10109m[k.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[EnumC0200b.values().length];
            f10108l = iArr2;
            try {
                iArr2[EnumC0200b.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10108l[EnumC0200b.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10108l[EnumC0200b.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10108l[EnumC0200b.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10108l[EnumC0200b.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr3 = new int[l.values().length];
            f10107k = iArr3;
            try {
                iArr3[l.LONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10107k[l.LONGOFFSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10107k[l.LONGGENERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f10107k[l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10107k[l.SHORTOFFSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f10107k[l.SHORTGENERIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10107k[l.UNDEFINED.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            int[] iArr4 = new int[j.values().length];
            f10106j = iArr4;
            try {
                iArr4[j.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f10106j[j.DIGIT2.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f10106j[j.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            int[] iArr5 = new int[h.values().length];
            f10105i = iArr5;
            try {
                iArr5[h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f10105i[h.DIGIT2.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f10105i[h.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused23) {
            }
            int[] iArr6 = new int[f.values().length];
            f10104h = iArr6;
            try {
                iArr6[f.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f10104h[f.DIGIT2.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f10104h[f.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            int[] iArr7 = new int[c.values().length];
            f10103g = iArr7;
            try {
                iArr7[c.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f10103g[c.DIGIT2.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f10103g[c.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused29) {
            }
            int[] iArr8 = new int[i.values().length];
            f10102f = iArr8;
            try {
                iArr8[i.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f10102f[i.DIGIT2.ordinal()] = 2;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f10102f[i.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f10102f[i.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f10102f[i.NARROW.ordinal()] = 5;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f10102f[i.UNDEFINED.ordinal()] = 6;
            } catch (NoSuchFieldError unused35) {
            }
            int[] iArr9 = new int[n.values().length];
            f10101e = iArr9;
            try {
                iArr9[n.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f10101e[n.DIGIT2.ordinal()] = 2;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f10101e[n.UNDEFINED.ordinal()] = 3;
            } catch (NoSuchFieldError unused38) {
            }
            int[] iArr10 = new int[d.values().length];
            f10100d = iArr10;
            try {
                iArr10[d.LONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f10100d[d.SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f10100d[d.NARROW.ordinal()] = 3;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f10100d[d.UNDEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused42) {
            }
            int[] iArr11 = new int[m.values().length];
            f10099c = iArr11;
            try {
                iArr11[m.LONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f10099c[m.SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f10099c[m.NARROW.ordinal()] = 3;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f10099c[m.UNDEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused46) {
            }
            int[] iArr12 = new int[g.values().length];
            f10098b = iArr12;
            try {
                iArr12[g.H11.ordinal()] = 1;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f10098b[g.H12.ordinal()] = 2;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f10098b[g.H23.ordinal()] = 3;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f10098b[g.H24.ordinal()] = 4;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f10098b[g.UNDEFINED.ordinal()] = 5;
            } catch (NoSuchFieldError unused51) {
            }
            int[] iArr13 = new int[e.values().length];
            f10097a = iArr13;
            try {
                iArr13[e.BESTFIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f10097a[e.BASIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused53) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.hermes.intl.b$b, reason: collision with other inner class name */
    public enum EnumC0200b {
        FULL,
        LONG,
        MEDIUM,
        SHORT,
        UNDEFINED;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10108l[ordinal()];
            if (i6 == 1) {
                return "full";
            }
            if (i6 == 2) {
                return "long";
            }
            if (i6 == 3) {
                return "medium";
            }
            if (i6 == 4) {
                return "short";
            }
            if (i6 == 5) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum c {
        NUMERIC,
        DIGIT2,
        UNDEFINED;

        public String i() {
            int i6 = a.f10103g[ordinal()];
            if (i6 == 1) {
                return "d";
            }
            if (i6 == 2) {
                return "dd";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10103g[ordinal()];
            if (i6 == 1) {
                return "numeric";
            }
            if (i6 == 2) {
                return "2-digit";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum d {
        LONG,
        SHORT,
        NARROW,
        UNDEFINED;

        public String i() {
            int i6 = a.f10100d[ordinal()];
            if (i6 == 1) {
                return "GGGG";
            }
            if (i6 == 2) {
                return "GGG";
            }
            if (i6 == 3) {
                return "G5";
            }
            if (i6 == 4) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10100d[ordinal()];
            if (i6 == 1) {
                return "long";
            }
            if (i6 == 2) {
                return "short";
            }
            if (i6 == 3) {
                return "narrow";
            }
            if (i6 == 4) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum e {
        BESTFIT,
        BASIC;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10097a[ordinal()];
            if (i6 == 1) {
                return "best fit";
            }
            if (i6 == 2) {
                return "basic";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum f {
        NUMERIC,
        DIGIT2,
        UNDEFINED;

        public String i() {
            int i6 = a.f10104h[ordinal()];
            if (i6 == 1) {
                return "h";
            }
            if (i6 == 2) {
                return "hh";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        public String j() {
            int i6 = a.f10104h[ordinal()];
            if (i6 == 1) {
                return "k";
            }
            if (i6 == 2) {
                return "kk";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10104h[ordinal()];
            if (i6 == 1) {
                return "numeric";
            }
            if (i6 == 2) {
                return "2-digit";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum g {
        H11,
        H12,
        H23,
        H24,
        UNDEFINED;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10098b[ordinal()];
            if (i6 == 1) {
                return "h11";
            }
            if (i6 == 2) {
                return "h12";
            }
            if (i6 == 3) {
                return "h23";
            }
            if (i6 == 4) {
                return "h24";
            }
            if (i6 == 5) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum h {
        NUMERIC,
        DIGIT2,
        UNDEFINED;

        public String i() {
            int i6 = a.f10105i[ordinal()];
            if (i6 == 1) {
                return "m";
            }
            if (i6 == 2) {
                return "mm";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10105i[ordinal()];
            if (i6 == 1) {
                return "numeric";
            }
            if (i6 == 2) {
                return "2-digit";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum i {
        NUMERIC,
        DIGIT2,
        LONG,
        SHORT,
        NARROW,
        UNDEFINED;

        public String i() {
            switch (a.f10102f[ordinal()]) {
                case 1:
                    return "M";
                case 2:
                    return "MM";
                case 3:
                    return "MMMM";
                case 4:
                    return "MMM";
                case 5:
                    return "MMMMM";
                case 6:
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            switch (a.f10102f[ordinal()]) {
                case 1:
                    return "numeric";
                case 2:
                    return "2-digit";
                case 3:
                    return "long";
                case 4:
                    return "short";
                case 5:
                    return "narrow";
                case 6:
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum j {
        NUMERIC,
        DIGIT2,
        UNDEFINED;

        public String i() {
            int i6 = a.f10106j[ordinal()];
            if (i6 == 1) {
                return "s";
            }
            if (i6 == 2) {
                return "ss";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10106j[ordinal()];
            if (i6 == 1) {
                return "numeric";
            }
            if (i6 == 2) {
                return "2-digit";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum k {
        FULL,
        LONG,
        MEDIUM,
        SHORT,
        UNDEFINED;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10109m[ordinal()];
            if (i6 == 1) {
                return "full";
            }
            if (i6 == 2) {
                return "long";
            }
            if (i6 == 3) {
                return "medium";
            }
            if (i6 == 4) {
                return "short";
            }
            if (i6 == 5) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum l {
        LONG,
        LONGOFFSET,
        LONGGENERIC,
        SHORT,
        SHORTOFFSET,
        SHORTGENERIC,
        UNDEFINED;

        public String i() {
            switch (a.f10107k[ordinal()]) {
                case 1:
                    return "zzzz";
                case 2:
                    return "OOOO";
                case 3:
                    return "vvvv";
                case 4:
                    return "z";
                case 5:
                    return "O";
                case 6:
                    return "v";
                case 7:
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            switch (a.f10107k[ordinal()]) {
                case 1:
                    return "long";
                case 2:
                    return "longOffset";
                case 3:
                    return "longGeneric";
                case 4:
                    return "short";
                case 5:
                    return "shortOffset";
                case 6:
                    return "shortGeneric";
                case 7:
                    return PointerEventHelper.POINTER_TYPE_UNKNOWN;
                default:
                    throw new IllegalArgumentException();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum m {
        LONG,
        SHORT,
        NARROW,
        UNDEFINED;

        public String i() {
            int i6 = a.f10099c[ordinal()];
            if (i6 == 1) {
                return "EEEE";
            }
            if (i6 == 2) {
                return "EEE";
            }
            if (i6 == 3) {
                return "EEEEE";
            }
            if (i6 == 4) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10099c[ordinal()];
            if (i6 == 1) {
                return "long";
            }
            if (i6 == 2) {
                return "short";
            }
            if (i6 == 3) {
                return "narrow";
            }
            if (i6 == 4) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum n {
        NUMERIC,
        DIGIT2,
        UNDEFINED;

        public String i() {
            int i6 = a.f10101e[ordinal()];
            if (i6 == 1) {
                return "yyyy";
            }
            if (i6 == 2) {
                return "yy";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10101e[ordinal()];
            if (i6 == 1) {
                return "numeric";
            }
            if (i6 == 2) {
                return "2-digit";
            }
            if (i6 == 3) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    AttributedCharacterIterator a(double d6);

    String b(double d6);

    String c(S0.b bVar);

    String d(S0.b bVar);

    void e(S0.b bVar, String str, String str2, e eVar, m mVar, d dVar, n nVar, i iVar, c cVar, f fVar, h hVar, j jVar, l lVar, g gVar, Object obj, EnumC0200b enumC0200b, k kVar, Object obj2);

    String f(S0.b bVar);

    String g(AttributedCharacterIterator.Attribute attribute, String str);

    g h(S0.b bVar);
}
