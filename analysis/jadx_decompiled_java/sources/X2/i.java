package X2;

import X2.i;
import android.os.Looper;
import g5.InterfaceC1490a;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final a f5450e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static boolean f5451f;

    /* renamed from: a, reason: collision with root package name */
    public final e f5452a;

    /* renamed from: b, reason: collision with root package name */
    public final e f5453b;

    /* renamed from: c, reason: collision with root package name */
    public final e f5454c;

    /* renamed from: d, reason: collision with root package name */
    public final e f5455d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: X2.i$a$a, reason: collision with other inner class name */
        /* synthetic */ class C0106a extends k implements InterfaceC1490a {
            C0106a(Object obj) {
                super(0, obj, a.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            @Override // g5.InterfaceC1490a
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).p());
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* synthetic */ class b extends k implements InterfaceC1490a {
            b(Object obj) {
                super(0, obj, a.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            @Override // g5.InterfaceC1490a
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).q());
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* synthetic */ class c extends k implements InterfaceC1490a {
            c(Object obj) {
                super(0, obj, a.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            @Override // g5.InterfaceC1490a
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(((a) this.receiver).r());
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String h() {
            return "Must be called on a background thread, was called on " + i.f5450e.o() + '.';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String j() {
            return "Must be called on a blocking thread, was called on " + i.f5450e.o() + '.';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String l() {
            return "Must not be called on a main thread, was called on " + i.f5450e.o() + '.';
        }

        private final void m(InterfaceC1490a interfaceC1490a, InterfaceC1490a interfaceC1490a2) {
            if (((Boolean) interfaceC1490a.invoke()).booleanValue()) {
                return;
            }
            T2.g.f().b((String) interfaceC1490a2.invoke());
            n();
        }

        private final String o() {
            return Thread.currentThread().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean p() {
            String strO = o();
            m.e(strO, "<get-threadName>(...)");
            return AbstractC1715h.N(strO, "Firebase Background Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean q() {
            String strO = o();
            m.e(strO, "<get-threadName>(...)");
            return AbstractC1715h.N(strO, "Firebase Blocking Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean r() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        public final void g() {
            m(new C0106a(this), new InterfaceC1490a() { // from class: X2.f
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return i.a.h();
                }
            });
        }

        public final void i() {
            m(new b(this), new InterfaceC1490a() { // from class: X2.h
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return i.a.j();
                }
            });
        }

        public final void k() {
            m(new c(this), new InterfaceC1490a() { // from class: X2.g
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return i.a.l();
                }
            });
        }

        public final boolean n() {
            return i.f5451f;
        }

        public final void s(boolean z6) {
            i.f5451f = z6;
        }

        private a() {
        }
    }

    public i(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        m.f(backgroundExecutorService, "backgroundExecutorService");
        m.f(blockingExecutorService, "blockingExecutorService");
        this.f5452a = new e(backgroundExecutorService);
        this.f5453b = new e(backgroundExecutorService);
        this.f5454c = new e(backgroundExecutorService);
        this.f5455d = new e(blockingExecutorService);
    }

    public static final void c() {
        f5450e.g();
    }

    public static final void d() {
        f5450e.i();
    }

    public static final void e() {
        f5450e.k();
    }

    public static final void f(boolean z6) {
        f5450e.s(z6);
    }
}
