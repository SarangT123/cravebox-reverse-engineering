package k5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: m, reason: collision with root package name */
    public static final l f16139m = new l("PUBLIC", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final l f16140n = new l("PROTECTED", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final l f16141o = new l("INTERNAL", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final l f16142p = new l("PRIVATE", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ l[] f16143q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f16144r;

    static {
        l[] lVarArrE = e();
        f16143q = lVarArrE;
        f16144r = Z4.a.a(lVarArrE);
    }

    private l(String str, int i6) {
    }

    private static final /* synthetic */ l[] e() {
        return new l[]{f16139m, f16140n, f16141o, f16142p};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f16143q.clone();
    }
}
