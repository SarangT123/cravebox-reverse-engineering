package n5;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1734d {

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1734d f16716n = new EnumC1734d("NANOSECONDS", 0, TimeUnit.NANOSECONDS);

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1734d f16717o = new EnumC1734d("MICROSECONDS", 1, TimeUnit.MICROSECONDS);

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC1734d f16718p = new EnumC1734d("MILLISECONDS", 2, TimeUnit.MILLISECONDS);

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC1734d f16719q = new EnumC1734d("SECONDS", 3, TimeUnit.SECONDS);

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC1734d f16720r = new EnumC1734d("MINUTES", 4, TimeUnit.MINUTES);

    /* renamed from: s, reason: collision with root package name */
    public static final EnumC1734d f16721s = new EnumC1734d("HOURS", 5, TimeUnit.HOURS);

    /* renamed from: t, reason: collision with root package name */
    public static final EnumC1734d f16722t = new EnumC1734d("DAYS", 6, TimeUnit.DAYS);

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ EnumC1734d[] f16723u;

    /* renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f16724v;

    /* renamed from: m, reason: collision with root package name */
    private final TimeUnit f16725m;

    static {
        EnumC1734d[] enumC1734dArrE = e();
        f16723u = enumC1734dArrE;
        f16724v = Z4.a.a(enumC1734dArrE);
    }

    private EnumC1734d(String str, int i6, TimeUnit timeUnit) {
        this.f16725m = timeUnit;
    }

    private static final /* synthetic */ EnumC1734d[] e() {
        return new EnumC1734d[]{f16716n, f16717o, f16718p, f16719q, f16720r, f16721s, f16722t};
    }

    public static EnumC1734d valueOf(String str) {
        return (EnumC1734d) Enum.valueOf(EnumC1734d.class, str);
    }

    public static EnumC1734d[] values() {
        return (EnumC1734d[]) f16723u.clone();
    }

    public final TimeUnit i() {
        return this.f16725m;
    }
}
