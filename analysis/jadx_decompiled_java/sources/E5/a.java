package E5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: m, reason: collision with root package name */
    public static final a f892m = new a("NONE", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final a f893n = new a("ALL_JSON_OBJECTS", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final a f894o = new a("POLYMORPHIC", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ a[] f895p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f896q;

    static {
        a[] aVarArrE = e();
        f895p = aVarArrE;
        f896q = Z4.a.a(aVarArrE);
    }

    private a(String str, int i6) {
    }

    private static final /* synthetic */ a[] e() {
        return new a[]{f892m, f893n, f894o};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f895p.clone();
    }
}
