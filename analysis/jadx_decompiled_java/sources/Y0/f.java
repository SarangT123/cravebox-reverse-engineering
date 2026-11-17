package Y0;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: m, reason: collision with root package name */
    public static final a f5514m;

    /* renamed from: n, reason: collision with root package name */
    public static final f f5515n = new f("LOW", 0);

    /* renamed from: o, reason: collision with root package name */
    public static final f f5516o = new f("MEDIUM", 1);

    /* renamed from: p, reason: collision with root package name */
    public static final f f5517p = new f("HIGH", 2);

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ f[] f5518q;

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f5519r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(f priority1, f priority2) {
            m.f(priority1, "priority1");
            m.f(priority2, "priority2");
            return priority1.ordinal() > priority2.ordinal() ? priority1 : priority2;
        }

        private a() {
        }
    }

    static {
        f[] fVarArrE = e();
        f5518q = fVarArrE;
        f5519r = Z4.a.a(fVarArrE);
        f5514m = new a(null);
    }

    private f(String str, int i6) {
    }

    private static final /* synthetic */ f[] e() {
        return new f[]{f5515n, f5516o, f5517p};
    }

    public static final f i(f fVar, f fVar2) {
        return f5514m.a(fVar, fVar2);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f5518q.clone();
    }
}
