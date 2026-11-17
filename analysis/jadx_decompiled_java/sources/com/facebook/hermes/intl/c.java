package com.facebook.hermes.intl;

import android.icu.text.MeasureFormat;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import java.text.AttributedCharacterIterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10176a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10177b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f10178c;

        /* renamed from: d, reason: collision with root package name */
        static final /* synthetic */ int[] f10179d;

        /* renamed from: e, reason: collision with root package name */
        static final /* synthetic */ int[] f10180e;

        /* renamed from: f, reason: collision with root package name */
        static final /* synthetic */ int[] f10181f;

        /* renamed from: g, reason: collision with root package name */
        static final /* synthetic */ int[] f10182g;

        static {
            int[] iArr = new int[d.values().length];
            f10182g = iArr;
            try {
                iArr[d.ACCOUNTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10182g[d.STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0201c.values().length];
            f10181f = iArr2;
            try {
                iArr2[EnumC0201c.SYMBOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10181f[EnumC0201c.NARROWSYMBOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10181f[EnumC0201c.CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10181f[EnumC0201c.NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[i.values().length];
            f10180e = iArr3;
            try {
                iArr3[i.SHORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10180e[i.NARROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10180e[i.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[g.values().length];
            f10179d = iArr4;
            try {
                iArr4[g.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10179d[g.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10179d[g.NEVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10179d[g.EXCEPTZERO.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr5 = new int[b.values().length];
            f10178c = iArr5;
            try {
                iArr5[b.SHORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f10178c[b.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr6 = new int[e.values().length];
            f10177b = iArr6;
            try {
                iArr6[e.STANDARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f10177b[e.SCIENTIFIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f10177b[e.ENGINEERING.ordinal()] = 3;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f10177b[e.COMPACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused19) {
            }
            int[] iArr7 = new int[h.values().length];
            f10176a = iArr7;
            try {
                iArr7[h.DECIMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f10176a[h.PERCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f10176a[h.CURRENCY.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f10176a[h.UNIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b {
        SHORT,
        LONG;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10178c[ordinal()];
            if (i6 == 1) {
                return "short";
            }
            if (i6 == 2) {
                return "long";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.hermes.intl.c$c, reason: collision with other inner class name */
    public enum EnumC0201c {
        SYMBOL,
        NARROWSYMBOL,
        CODE,
        NAME;

        public int i() {
            return a.f10181f[ordinal()] != 4 ? 0 : 1;
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10181f[ordinal()];
            if (i6 == 1) {
                return "symbol";
            }
            if (i6 == 2) {
                return "narrowSymbol";
            }
            if (i6 == 3) {
                return "code";
            }
            if (i6 == 4) {
                return StackTraceHelper.NAME_KEY;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum d {
        STANDARD,
        ACCOUNTING;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10182g[ordinal()];
            if (i6 == 1) {
                return "accounting";
            }
            if (i6 == 2) {
                return "standard";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum e {
        STANDARD,
        SCIENTIFIC,
        ENGINEERING,
        COMPACT;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10177b[ordinal()];
            if (i6 == 1) {
                return "standard";
            }
            if (i6 == 2) {
                return "scientific";
            }
            if (i6 == 3) {
                return "engineering";
            }
            if (i6 == 4) {
                return "compact";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum f {
        SIGNIFICANT_DIGITS,
        FRACTION_DIGITS,
        COMPACT_ROUNDING
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum g {
        AUTO,
        ALWAYS,
        NEVER,
        EXCEPTZERO;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10179d[ordinal()];
            if (i6 == 1) {
                return "auto";
            }
            if (i6 == 2) {
                return ReactScrollViewHelper.OVER_SCROLL_ALWAYS;
            }
            if (i6 == 3) {
                return ReactScrollViewHelper.OVER_SCROLL_NEVER;
            }
            if (i6 == 4) {
                return "exceptZero";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum h {
        DECIMAL,
        PERCENT,
        CURRENCY,
        UNIT;

        public int i(e eVar, d dVar) throws JSRangeErrorException {
            int i6 = a.f10176a[ordinal()];
            if (i6 == 2) {
                return 2;
            }
            if (i6 != 3) {
                return (eVar == e.SCIENTIFIC || eVar == e.ENGINEERING) ? 3 : 0;
            }
            if (dVar == d.ACCOUNTING) {
                return 7;
            }
            if (dVar == d.STANDARD) {
                return 1;
            }
            throw new JSRangeErrorException("Unrecognized formatting style requested.");
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10176a[ordinal()];
            if (i6 == 1) {
                return "decimal";
            }
            if (i6 == 2) {
                return "percent";
            }
            if (i6 == 3) {
                return "currency";
            }
            if (i6 == 4) {
                return "unit";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum i {
        SHORT,
        NARROW,
        LONG;

        public MeasureFormat.FormatWidth i() {
            int i6 = a.f10180e[ordinal()];
            return i6 != 2 ? i6 != 3 ? MeasureFormat.FormatWidth.SHORT : MeasureFormat.FormatWidth.WIDE : MeasureFormat.FormatWidth.NARROW;
        }

        @Override // java.lang.Enum
        public String toString() {
            int i6 = a.f10180e[ordinal()];
            if (i6 == 1) {
                return "short";
            }
            if (i6 == 2) {
                return "narrow";
            }
            if (i6 == 3) {
                return "long";
            }
            throw new IllegalArgumentException();
        }
    }

    AttributedCharacterIterator a(double d6);

    String b(double d6);

    String c(S0.b bVar);

    c d(String str, i iVar);

    c e(g gVar);

    c f(S0.b bVar, String str, h hVar, d dVar, e eVar, b bVar2);

    c g(String str, EnumC0201c enumC0201c);

    c h(f fVar, int i6, int i7);

    String i(AttributedCharacterIterator.Attribute attribute, double d6);

    c j(int i6);

    c k(boolean z6);

    c l(f fVar, int i6, int i7);
}
