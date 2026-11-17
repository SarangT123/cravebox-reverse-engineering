package y0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC2083d {
    YES,
    NO,
    UNSET;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y0.d$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18097a;

        static {
            int[] iArr = new int[EnumC2083d.values().length];
            f18097a = iArr;
            try {
                iArr[EnumC2083d.YES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18097a[EnumC2083d.NO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18097a[EnumC2083d.UNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static EnumC2083d j(boolean z6) {
        return z6 ? YES : NO;
    }

    public boolean e() {
        int i6 = a.f18097a[ordinal()];
        if (i6 == 1) {
            return true;
        }
        if (i6 == 2) {
            return false;
        }
        if (i6 == 3) {
            throw new IllegalStateException("No boolean equivalent for UNSET");
        }
        throw new IllegalStateException("Unrecognized TriState value: " + this);
    }

    public boolean i() {
        return this != UNSET;
    }
}
