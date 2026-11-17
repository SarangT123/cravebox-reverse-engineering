package com.facebook.hermes.intl;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.hermes.intl.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0199a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10081a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10082b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f10083c;

        static {
            int[] iArr = new int[b.values().length];
            f10083c = iArr;
            try {
                iArr[b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10083c[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10083c[b.FALSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.values().length];
            f10082b = iArr2;
            try {
                iArr2[d.SORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10082b[d.SEARCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr3 = new int[c.values().length];
            f10081a = iArr3;
            try {
                iArr3[c.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10081a[c.ACCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f10081a[c.CASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10081a[c.VARIANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10081a[c.LOCALE.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b {
        UPPER,
        LOWER,
        FALSE;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = C0199a.f10083c[ordinal()];
            if (i6 == 1) {
                return "upper";
            }
            if (i6 == 2) {
                return "lower";
            }
            if (i6 == 3) {
                return "false";
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum c {
        BASE,
        ACCENT,
        CASE,
        VARIANT,
        LOCALE;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = C0199a.f10081a[ordinal()];
            if (i6 == 1) {
                return "base";
            }
            if (i6 == 2) {
                return "accent";
            }
            if (i6 == 3) {
                return "case";
            }
            if (i6 == 4) {
                return "variant";
            }
            if (i6 == 5) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            throw new IllegalArgumentException();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum d {
        SORT,
        SEARCH;

        @Override // java.lang.Enum
        public String toString() {
            int i6 = C0199a.f10082b[ordinal()];
            if (i6 == 1) {
                return "sort";
            }
            if (i6 == 2) {
                return "search";
            }
            throw new IllegalArgumentException();
        }
    }

    a a(S0.b bVar);

    int b(String str, String str2);

    c c();

    a d(b bVar);

    a e(boolean z6);

    a f(c cVar);

    a g(boolean z6);
}
