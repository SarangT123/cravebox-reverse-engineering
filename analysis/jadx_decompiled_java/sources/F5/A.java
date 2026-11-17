package F5;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: o, reason: collision with root package name */
    public static final A f1197o = new A("OBJ", 0, '{', '}');

    /* renamed from: p, reason: collision with root package name */
    public static final A f1198p = new A("LIST", 1, '[', ']');

    /* renamed from: q, reason: collision with root package name */
    public static final A f1199q = new A("MAP", 2, '{', '}');

    /* renamed from: r, reason: collision with root package name */
    public static final A f1200r = new A("POLY_OBJ", 3, '[', ']');

    /* renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ A[] f1201s;

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f1202t;

    /* renamed from: m, reason: collision with root package name */
    public final char f1203m;

    /* renamed from: n, reason: collision with root package name */
    public final char f1204n;

    static {
        A[] aArrE = e();
        f1201s = aArrE;
        f1202t = Z4.a.a(aArrE);
    }

    private A(String str, int i6, char c6, char c7) {
        this.f1203m = c6;
        this.f1204n = c7;
    }

    private static final /* synthetic */ A[] e() {
        return new A[]{f1197o, f1198p, f1199q, f1200r};
    }

    public static EnumEntries i() {
        return f1202t;
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f1201s.clone();
    }
}
