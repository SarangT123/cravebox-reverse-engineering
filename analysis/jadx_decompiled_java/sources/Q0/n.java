package Q0;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: n, reason: collision with root package name */
    public static final a f3987n;

    /* renamed from: o, reason: collision with root package name */
    private static final n[] f3988o;

    /* renamed from: p, reason: collision with root package name */
    public static final n f3989p = new n("UNKNOWN", 0, -1);

    /* renamed from: q, reason: collision with root package name */
    public static final n f3990q = new n("VISIBLE", 1, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final n f3991r = new n("INVISIBLE", 2, 2);

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ n[] f3992s;

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3993t;

    /* renamed from: m, reason: collision with root package name */
    private final int f3994m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        n[] nVarArrE = e();
        f3992s = nVarArrE;
        f3993t = Z4.a.a(nVarArrE);
        f3987n = new a(null);
        f3988o = values();
    }

    private n(String str, int i6, int i7) {
        this.f3994m = i7;
    }

    private static final /* synthetic */ n[] e() {
        return new n[]{f3989p, f3990q, f3991r};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f3992s.clone();
    }
}
