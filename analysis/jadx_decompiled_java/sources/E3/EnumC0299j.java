package E3;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0299j implements m3.f {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0299j f831n = new EnumC0299j("EVENT_TYPE_UNKNOWN", 0, 0);

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0299j f832o = new EnumC0299j("SESSION_START", 1, 1);

    /* renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ EnumC0299j[] f833p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f834q;

    /* renamed from: m, reason: collision with root package name */
    private final int f835m;

    static {
        EnumC0299j[] enumC0299jArrE = e();
        f833p = enumC0299jArrE;
        f834q = Z4.a.a(enumC0299jArrE);
    }

    private EnumC0299j(String str, int i6, int i7) {
        this.f835m = i7;
    }

    private static final /* synthetic */ EnumC0299j[] e() {
        return new EnumC0299j[]{f831n, f832o};
    }

    public static EnumC0299j valueOf(String str) {
        return (EnumC0299j) Enum.valueOf(EnumC0299j.class, str);
    }

    public static EnumC0299j[] values() {
        return (EnumC0299j[]) f833p.clone();
    }

    @Override // m3.f
    public int c() {
        return this.f835m;
    }
}
