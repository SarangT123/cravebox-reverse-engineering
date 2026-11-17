package D2;

import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static abstract class a implements C2.c {

        /* renamed from: m, reason: collision with root package name */
        public static final a f336m = new C0011a("KEY", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final a f337n = new b("VALUE", 1);

        /* renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ a[] f338o = e();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: D2.o$a$a, reason: collision with other inner class name */
        enum C0011a extends a {
            C0011a(String str, int i6) {
                super(str, i6, null);
            }

            @Override // C2.c
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        enum b extends a {
            b(String str, int i6) {
                super(str, i6, null);
            }

            @Override // C2.c
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }

        private a(String str, int i6) {
        }

        private static /* synthetic */ a[] e() {
            return new a[]{f336m, f337n};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f338o.clone();
        }

        /* synthetic */ a(String str, int i6, n nVar) {
            this(str, i6);
        }
    }

    static boolean a(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    static String b(Map map) {
        StringBuilder sbA = e.a(map.size());
        sbA.append('{');
        boolean z6 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z6) {
                sbA.append(", ");
            }
            sbA.append(entry.getKey());
            sbA.append('=');
            sbA.append(entry.getValue());
            z6 = false;
        }
        sbA.append('}');
        return sbA.toString();
    }

    static C2.c c() {
        return a.f337n;
    }
}
