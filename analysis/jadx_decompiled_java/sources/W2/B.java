package W2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import e3.InterfaceC1448j;
import f3.C1467a;
import f3.C1469c;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import y2.AbstractC2124j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class B {

    /* renamed from: a, reason: collision with root package name */
    private final Context f5068a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.f f5069b;

    /* renamed from: c, reason: collision with root package name */
    private final H f5070c;

    /* renamed from: f, reason: collision with root package name */
    private C f5073f;

    /* renamed from: g, reason: collision with root package name */
    private C f5074g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5075h;

    /* renamed from: i, reason: collision with root package name */
    private r f5076i;

    /* renamed from: j, reason: collision with root package name */
    private final M f5077j;

    /* renamed from: k, reason: collision with root package name */
    private final c3.g f5078k;

    /* renamed from: l, reason: collision with root package name */
    public final V2.b f5079l;

    /* renamed from: m, reason: collision with root package name */
    private final U2.a f5080m;

    /* renamed from: n, reason: collision with root package name */
    private final C0413n f5081n;

    /* renamed from: o, reason: collision with root package name */
    private final T2.a f5082o;

    /* renamed from: p, reason: collision with root package name */
    private final T2.l f5083p;

    /* renamed from: q, reason: collision with root package name */
    private final X2.i f5084q;

    /* renamed from: e, reason: collision with root package name */
    private final long f5072e = System.currentTimeMillis();

    /* renamed from: d, reason: collision with root package name */
    private final S f5071d = new S();

    public B(com.google.firebase.f fVar, M m6, T2.a aVar, H h6, V2.b bVar, U2.a aVar2, c3.g gVar, C0413n c0413n, T2.l lVar, X2.i iVar) {
        this.f5069b = fVar;
        this.f5070c = h6;
        this.f5068a = fVar.m();
        this.f5077j = m6;
        this.f5082o = aVar;
        this.f5079l = bVar;
        this.f5080m = aVar2;
        this.f5078k = gVar;
        this.f5081n = c0413n;
        this.f5083p = lVar;
        this.f5084q = iVar;
    }

    private void i() {
        try {
            this.f5075h = Boolean.TRUE.equals((Boolean) this.f5084q.f5452a.c().submit(new Callable() { // from class: W2.w
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f5245m.f5076i.t());
                }
            }).get(3L, TimeUnit.SECONDS));
        } catch (Exception unused) {
            this.f5075h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(InterfaceC1448j interfaceC1448j) {
        X2.i.c();
        w();
        try {
            try {
                this.f5079l.a(new V2.a() { // from class: W2.z
                    @Override // V2.a
                    public final void a(String str) {
                        this.f5251a.t(str);
                    }
                });
                this.f5076i.S();
                if (!interfaceC1448j.b().f15297b.f15304a) {
                    T2.g.f().b("Collection of crash reports disabled in Crashlytics settings.");
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.f5076i.A(interfaceC1448j)) {
                    T2.g.f().k("Previous sessions could not be finalized.");
                }
                this.f5076i.X(interfaceC1448j.a());
                v();
            } catch (Exception e6) {
                T2.g.f().e("Crashlytics encountered a problem during asynchronous initialization.", e6);
                v();
            }
        } catch (Throwable th) {
            v();
            throw th;
        }
    }

    private void p(final InterfaceC1448j interfaceC1448j) throws ExecutionException, InterruptedException, TimeoutException {
        Future<?> futureSubmit = this.f5084q.f5452a.c().submit(new Runnable() { // from class: W2.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f5249m.n(interfaceC1448j);
            }
        });
        T2.g.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e6) {
            T2.g.f().e("Crashlytics was interrupted during initialization.", e6);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e7) {
            T2.g.f().e("Crashlytics encountered a problem during initialization.", e7);
        } catch (TimeoutException e8) {
            T2.g.f().e("Crashlytics timed out during initialization.", e8);
        }
    }

    public static String q() {
        return "20.0.4";
    }

    static boolean r(String str, boolean z6) {
        if (!z6) {
            T2.g.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    public void A(final String str, final String str2) {
        this.f5084q.f5452a.d(new Runnable() { // from class: W2.u
            @Override // java.lang.Runnable
            public final void run() {
                this.f5239m.f5076i.U(str, str2);
            }
        });
    }

    public void B(final String str) {
        this.f5084q.f5452a.d(new Runnable() { // from class: W2.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f5237m.f5076i.W(str);
            }
        });
    }

    public AbstractC2124j j() {
        return this.f5076i.n();
    }

    public AbstractC2124j k() {
        return this.f5076i.s();
    }

    public boolean l() {
        return this.f5075h;
    }

    boolean m() {
        return this.f5073f.c();
    }

    public AbstractC2124j o(final InterfaceC1448j interfaceC1448j) {
        return this.f5084q.f5452a.d(new Runnable() { // from class: W2.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f5235m.n(interfaceC1448j);
            }
        });
    }

    public boolean s() {
        return this.f5070c.d();
    }

    public void t(final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f5072e;
        this.f5084q.f5452a.d(new Runnable() { // from class: W2.x
            @Override // java.lang.Runnable
            public final void run() {
                B b6 = this.f5246m;
                b6.f5084q.f5453b.d(new Runnable() { // from class: W2.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5065m.f5076i.b0(j, str);
                    }
                });
            }
        });
    }

    public void u(final Throwable th, final Map map) {
        this.f5084q.f5452a.d(new Runnable() { // from class: W2.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f5242m.f5076i.a0(Thread.currentThread(), th, map);
            }
        });
    }

    void v() {
        X2.i.c();
        try {
            if (this.f5073f.d()) {
                return;
            }
            T2.g.f().k("Initialization marker file was not properly removed.");
        } catch (Exception e6) {
            T2.g.f().e("Problem encountered deleting Crashlytics initialization marker.", e6);
        }
    }

    void w() {
        X2.i.c();
        this.f5073f.a();
        T2.g.f().i("Initialization marker file was created.");
    }

    public boolean x(C0401b c0401b, InterfaceC1448j interfaceC1448j) {
        if (!r(c0401b.f5139b, AbstractC0409j.i(this.f5068a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String strC = new C0408i().c();
        try {
            this.f5074g = new C("crash_marker", this.f5078k);
            this.f5073f = new C("initialization_marker", this.f5078k);
            Y2.p pVar = new Y2.p(strC, this.f5078k, this.f5084q);
            Y2.f fVar = new Y2.f(this.f5078k);
            C1467a c1467a = new C1467a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, new C1469c(10));
            this.f5083p.b(pVar);
            this.f5076i = new r(this.f5068a, this.f5077j, this.f5070c, this.f5078k, this.f5074g, c0401b, pVar, fVar, g0.j(this.f5068a, this.f5077j, this.f5078k, c0401b, fVar, pVar, c1467a, interfaceC1448j, this.f5071d, this.f5081n, this.f5084q), this.f5082o, this.f5080m, this.f5081n, this.f5084q);
            boolean zM = m();
            i();
            this.f5076i.y(strC, Thread.getDefaultUncaughtExceptionHandler(), interfaceC1448j);
            if (!zM || !AbstractC0409j.d(this.f5068a)) {
                T2.g.f().b("Successfully configured exception handler.");
                return true;
            }
            T2.g.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            p(interfaceC1448j);
            return false;
        } catch (Exception e6) {
            T2.g.f().e("Crashlytics was not started due to an exception during initialization", e6);
            this.f5076i = null;
            return false;
        }
    }

    public AbstractC2124j y() {
        return this.f5076i.T();
    }

    public void z(Boolean bool) {
        this.f5070c.h(bool);
    }
}
