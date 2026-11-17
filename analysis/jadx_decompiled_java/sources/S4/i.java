package S4;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: m, reason: collision with root package name */
    public static final i f4410m = new i("SYNCHRONIZED", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final i f4411n = new i("PUBLICATION", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final i f4412o = new i("NONE", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ i[] f4413p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f4414q;

    static {
        i[] iVarArrE = e();
        f4413p = iVarArrE;
        f4414q = Z4.a.a(iVarArrE);
    }

    private i(String str, int i6) {
    }

    private static final /* synthetic */ i[] e() {
        return new i[]{f4410m, f4411n, f4412o};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f4413p.clone();
    }
}
