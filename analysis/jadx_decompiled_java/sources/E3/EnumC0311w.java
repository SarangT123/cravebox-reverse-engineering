package E3;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0311w implements m3.f {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC0311w f857n = new EnumC0311w("LOG_ENVIRONMENT_UNKNOWN", 0, 0);

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC0311w f858o = new EnumC0311w("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC0311w f859p = new EnumC0311w("LOG_ENVIRONMENT_STAGING", 2, 2);

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC0311w f860q = new EnumC0311w("LOG_ENVIRONMENT_PROD", 3, 3);

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ EnumC0311w[] f861r;

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f862s;

    /* renamed from: m, reason: collision with root package name */
    private final int f863m;

    static {
        EnumC0311w[] enumC0311wArrE = e();
        f861r = enumC0311wArrE;
        f862s = Z4.a.a(enumC0311wArrE);
    }

    private EnumC0311w(String str, int i6, int i7) {
        this.f863m = i7;
    }

    private static final /* synthetic */ EnumC0311w[] e() {
        return new EnumC0311w[]{f857n, f858o, f859p, f860q};
    }

    public static EnumC0311w valueOf(String str) {
        return (EnumC0311w) Enum.valueOf(EnumC0311w.class, str);
    }

    public static EnumC0311w[] values() {
        return (EnumC0311w[]) f861r.clone();
    }

    @Override // m3.f
    public int c() {
        return this.f863m;
    }
}
