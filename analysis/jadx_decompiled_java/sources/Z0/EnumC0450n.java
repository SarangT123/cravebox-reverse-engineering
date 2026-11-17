package Z0;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0450n {

    /* renamed from: m, reason: collision with root package name */
    public static final EnumC0450n f5777m = new EnumC0450n("ALWAYS", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0450n f5778n = new EnumC0450n("AUTO", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0450n f5779o = new EnumC0450n("NEVER", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ EnumC0450n[] f5780p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f5781q;

    static {
        EnumC0450n[] enumC0450nArrE = e();
        f5780p = enumC0450nArrE;
        f5781q = Z4.a.a(enumC0450nArrE);
    }

    private EnumC0450n(String str, int i6) {
    }

    private static final /* synthetic */ EnumC0450n[] e() {
        return new EnumC0450n[]{f5777m, f5778n, f5779o};
    }

    public static EnumC0450n valueOf(String str) {
        return (EnumC0450n) Enum.valueOf(EnumC0450n.class, str);
    }

    public static EnumC0450n[] values() {
        return (EnumC0450n[]) f5780p.clone();
    }
}
