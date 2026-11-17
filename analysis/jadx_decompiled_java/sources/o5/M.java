package o5;

import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import u5.AbstractC1989a;
import u5.AbstractC1990b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M {

    /* renamed from: m, reason: collision with root package name */
    public static final M f16758m = new M("DEFAULT", 0);

    /* renamed from: n, reason: collision with root package name */
    public static final M f16759n = new M("LAZY", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final M f16760o = new M("ATOMIC", 2);

    /* renamed from: p, reason: collision with root package name */
    public static final M f16761p = new M("UNDISPATCHED", 3);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ M[] f16762q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f16763r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16764a;

        static {
            int[] iArr = new int[M.values().length];
            try {
                iArr[M.f16758m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[M.f16760o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[M.f16761p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[M.f16759n.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f16764a = iArr;
        }
    }

    static {
        M[] mArrE = e();
        f16762q = mArrE;
        f16763r = Z4.a.a(mArrE);
    }

    private M(String str, int i6) {
    }

    private static final /* synthetic */ M[] e() {
        return new M[]{f16758m, f16759n, f16760o, f16761p};
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) f16762q.clone();
    }

    public final void i(Function2 function2, Object obj, X4.e eVar) {
        int i6 = a.f16764a[ordinal()];
        if (i6 == 1) {
            AbstractC1989a.c(function2, obj, eVar);
            return;
        }
        if (i6 == 2) {
            X4.g.a(function2, obj, eVar);
        } else if (i6 == 3) {
            AbstractC1990b.a(function2, obj, eVar);
        } else if (i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean j() {
        return this == f16759n;
    }
}
