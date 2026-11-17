package Z0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0438b implements InterfaceC0452p {

    /* renamed from: f, reason: collision with root package name */
    public static final a f5744f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Executor f5745a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f5746b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f5747c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f5748d;

    /* renamed from: e, reason: collision with root package name */
    private final ScheduledExecutorService f5749e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0438b(int i6) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new B(10, "FrescoIoBoundExecutor", true));
        kotlin.jvm.internal.m.e(executorServiceNewFixedThreadPool, "newFixedThreadPool(...)");
        this.f5745a = executorServiceNewFixedThreadPool;
        ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(i6, new B(10, "FrescoDecodeExecutor", true));
        kotlin.jvm.internal.m.e(executorServiceNewFixedThreadPool2, "newFixedThreadPool(...)");
        this.f5746b = executorServiceNewFixedThreadPool2;
        ExecutorService executorServiceNewFixedThreadPool3 = Executors.newFixedThreadPool(i6, new B(10, "FrescoBackgroundExecutor", true));
        kotlin.jvm.internal.m.e(executorServiceNewFixedThreadPool3, "newFixedThreadPool(...)");
        this.f5747c = executorServiceNewFixedThreadPool3;
        ExecutorService executorServiceNewFixedThreadPool4 = Executors.newFixedThreadPool(1, new B(10, "FrescoLightWeightBackgroundExecutor", true));
        kotlin.jvm.internal.m.e(executorServiceNewFixedThreadPool4, "newFixedThreadPool(...)");
        this.f5748d = executorServiceNewFixedThreadPool4;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i6, new B(10, "FrescoBackgroundExecutor", true));
        kotlin.jvm.internal.m.e(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        this.f5749e = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // Z0.InterfaceC0452p
    public Executor a() {
        return this.f5746b;
    }

    @Override // Z0.InterfaceC0452p
    public Executor b() {
        return this.f5748d;
    }

    @Override // Z0.InterfaceC0452p
    public Executor c() {
        return this.f5747c;
    }

    @Override // Z0.InterfaceC0452p
    public Executor d() {
        return this.f5745a;
    }

    @Override // Z0.InterfaceC0452p
    public Executor e() {
        return this.f5745a;
    }

    @Override // Z0.InterfaceC0452p
    public Executor f() {
        return this.f5745a;
    }

    @Override // Z0.InterfaceC0452p
    public ScheduledExecutorService g() {
        return this.f5749e;
    }
}
