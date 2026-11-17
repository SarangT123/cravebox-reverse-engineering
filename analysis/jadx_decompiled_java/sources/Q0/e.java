package Q0;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: n, reason: collision with root package name */
    public static final a f3890n;

    /* renamed from: o, reason: collision with root package name */
    private static final e[] f3891o;

    /* renamed from: p, reason: collision with root package name */
    public static final e f3892p = new e("UNKNOWN", 0, -1);

    /* renamed from: q, reason: collision with root package name */
    public static final e f3893q = new e("REQUESTED", 1, 0);

    /* renamed from: r, reason: collision with root package name */
    public static final e f3894r = new e("INTERMEDIATE_AVAILABLE", 2, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final e f3895s = new e("SUCCESS", 3, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final e f3896t = new e("ERROR", 4, 5);

    /* renamed from: u, reason: collision with root package name */
    public static final e f3897u = new e("EMPTY_EVENT", 5, 7);

    /* renamed from: v, reason: collision with root package name */
    public static final e f3898v = new e("RELEASED", 6, 8);

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ e[] f3899w;

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3900x;

    /* renamed from: m, reason: collision with root package name */
    private final int f3901m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3902a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.f3893q.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.f3895s.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.f3894r.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.f3896t.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.f3898v.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f3902a = iArr;
        }
    }

    static {
        e[] eVarArrE = e();
        f3899w = eVarArrE;
        f3900x = Z4.a.a(eVarArrE);
        f3890n = new a(null);
        f3891o = values();
    }

    private e(String str, int i6, int i7) {
        this.f3901m = i7;
    }

    private static final /* synthetic */ e[] e() {
        return new e[]{f3892p, f3893q, f3894r, f3895s, f3896t, f3897u, f3898v};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f3899w.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int i6 = b.f3902a[ordinal()];
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? i6 != 5 ? "unknown" : "released" : "error" : "intermediate_available" : "success" : "requested";
    }
}
