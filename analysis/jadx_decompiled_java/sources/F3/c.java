package F3;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface c {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: m, reason: collision with root package name */
        public static final a f1183m = new a("CRASHLYTICS", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final a f1184n = new a("PERFORMANCE", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final a f1185o = new a("MATT_SAYS_HI", 2);

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ a[] f1186p;

        /* renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f1187q;

        static {
            a[] aVarArrE = e();
            f1186p = aVarArrE;
            f1187q = Z4.a.a(aVarArrE);
        }

        private a(String str, int i6) {
        }

        private static final /* synthetic */ a[] e() {
            return new a[]{f1183m, f1184n, f1185o};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f1186p.clone();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f1188a;

        public b(String sessionId) {
            m.f(sessionId, "sessionId");
            this.f1188a = sessionId;
        }

        public final String a() {
            return this.f1188a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && m.b(this.f1188a, ((b) obj).f1188a);
        }

        public int hashCode() {
            return this.f1188a.hashCode();
        }

        public String toString() {
            return "SessionDetails(sessionId=" + this.f1188a + ')';
        }
    }

    boolean a();

    a b();

    void c(b bVar);
}
