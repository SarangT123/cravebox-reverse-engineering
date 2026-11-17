package q5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1853a {

    /* renamed from: m, reason: collision with root package name */
    public static final EnumC1853a f17010m = new EnumC1853a("SUSPEND", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1853a f17011n = new EnumC1853a("DROP_OLDEST", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1853a f17012o = new EnumC1853a("DROP_LATEST", 2);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ EnumC1853a[] f17013p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f17014q;

    static {
        EnumC1853a[] enumC1853aArrE = e();
        f17013p = enumC1853aArrE;
        f17014q = Z4.a.a(enumC1853aArrE);
    }

    private EnumC1853a(String str, int i6) {
    }

    private static final /* synthetic */ EnumC1853a[] e() {
        return new EnumC1853a[]{f17010m, f17011n, f17012o};
    }

    public static EnumC1853a valueOf(String str) {
        return (EnumC1853a) Enum.valueOf(EnumC1853a.class, str);
    }

    public static EnumC1853a[] values() {
        return (EnumC1853a[]) f17013p.clone();
    }
}
