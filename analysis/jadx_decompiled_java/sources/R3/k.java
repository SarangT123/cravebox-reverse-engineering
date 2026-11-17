package R3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: m, reason: collision with root package name */
    public static final k f4259m;

    /* renamed from: n, reason: collision with root package name */
    public static final k f4260n;

    /* renamed from: o, reason: collision with root package name */
    private static final /* synthetic */ k[] f4261o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    enum a extends k {
        a(String str, int i6) {
            super(str, i6, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f4259m = aVar;
        k kVar = new k("STRING", 1) { // from class: R3.k.b
            {
                a aVar2 = null;
            }
        };
        f4260n = kVar;
        f4261o = new k[]{aVar, kVar};
    }

    private k(String str, int i6) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f4261o.clone();
    }

    /* synthetic */ k(String str, int i6, a aVar) {
        this(str, i6);
    }
}
