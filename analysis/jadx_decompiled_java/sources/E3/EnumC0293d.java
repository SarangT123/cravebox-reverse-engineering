package E3;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0293d implements m3.f {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0293d f815n = new EnumC0293d("COLLECTION_UNKNOWN", 0, 0);

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0293d f816o = new EnumC0293d("COLLECTION_SDK_NOT_INSTALLED", 1, 1);

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0293d f817p = new EnumC0293d("COLLECTION_ENABLED", 2, 2);

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0293d f818q = new EnumC0293d("COLLECTION_DISABLED", 3, 3);

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC0293d f819r = new EnumC0293d("COLLECTION_DISABLED_REMOTE", 4, 4);

    /* renamed from: s, reason: collision with root package name */
    public static final EnumC0293d f820s = new EnumC0293d("COLLECTION_SAMPLED", 5, 5);

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ EnumC0293d[] f821t;

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f822u;

    /* renamed from: m, reason: collision with root package name */
    private final int f823m;

    static {
        EnumC0293d[] enumC0293dArrE = e();
        f821t = enumC0293dArrE;
        f822u = Z4.a.a(enumC0293dArrE);
    }

    private EnumC0293d(String str, int i6, int i7) {
        this.f823m = i7;
    }

    private static final /* synthetic */ EnumC0293d[] e() {
        return new EnumC0293d[]{f815n, f816o, f817p, f818q, f819r, f820s};
    }

    public static EnumC0293d valueOf(String str) {
        return (EnumC0293d) Enum.valueOf(EnumC0293d.class, str);
    }

    public static EnumC0293d[] values() {
        return (EnumC0293d[]) f821t.clone();
    }

    @Override // m3.f
    public int c() {
        return this.f823m;
    }
}
