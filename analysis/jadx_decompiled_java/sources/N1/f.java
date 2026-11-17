package N1;

import N1.c;
import android.app.job.JobInfo;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Q1.a f3372a;

        /* renamed from: b, reason: collision with root package name */
        private Map f3373b = new HashMap();

        public a a(E1.f fVar, b bVar) {
            this.f3373b.put(fVar, bVar);
            return this;
        }

        public f b() {
            if (this.f3372a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f3373b.keySet().size() < E1.f.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f3373b;
            this.f3373b = new HashMap();
            return f.d(this.f3372a, map);
        }

        public a c(Q1.a aVar) {
            this.f3372a = aVar;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class b {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j6);

            public abstract a c(Set set);

            public abstract a d(long j6);
        }

        public static a a() {
            return new c.b().c(Collections.EMPTY_SET);
        }

        abstract long b();

        abstract Set c();

        abstract long d();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i6, long j6) {
        return (long) (Math.pow(3.0d, i6 - 1) * j6 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j6 > 1 ? j6 : 2L) * r7)));
    }

    public static a b() {
        return new a();
    }

    static f d(Q1.a aVar, Map map) {
        return new N1.b(aVar, map);
    }

    public static f f(Q1.a aVar) {
        return b().a(E1.f.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(E1.f.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(E1.f.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static Set i(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    private void j(JobInfo.Builder builder, Set set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, E1.f fVar, long j6, int i6) {
        builder.setMinimumLatency(g(fVar, j6, i6));
        j(builder, ((b) h().get(fVar)).c());
        return builder;
    }

    abstract Q1.a e();

    public long g(E1.f fVar, long j6, int i6) {
        long jA = j6 - e().a();
        b bVar = (b) h().get(fVar);
        return Math.min(Math.max(a(i6, bVar.b()), jA), bVar.d());
    }

    abstract Map h();
}
