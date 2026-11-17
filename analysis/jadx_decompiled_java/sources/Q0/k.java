package Q0;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: m, reason: collision with root package name */
    public static final k f3980m = new k("VITO_V2", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final k f3981n = new k("VITO_V1", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final k f3982o = new k("DRAWEE", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final k f3983p = new k("OTHER", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ k[] f3984q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f3985r;

    static {
        k[] kVarArrE = e();
        f3984q = kVarArrE;
        f3985r = Z4.a.a(kVarArrE);
    }

    private k(String str, int i6) {
    }

    private static final /* synthetic */ k[] e() {
        return new k[]{f3980m, f3981n, f3982o, f3983p};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f3984q.clone();
    }
}
