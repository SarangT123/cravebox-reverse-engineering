package K2;

import L2.m;
import L2.n;
import android.util.Log;
import c2.AbstractC0733p;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import r3.InterfaceC1868b;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e implements I2.a {

    /* renamed from: f, reason: collision with root package name */
    private static final String f2807f = "K2.e";

    /* renamed from: a, reason: collision with root package name */
    private final m f2808a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f2809b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f2810c;

    /* renamed from: d, reason: collision with root package name */
    private final n f2811d;

    /* renamed from: e, reason: collision with root package name */
    private final AbstractC2124j f2812e;

    public e(com.google.firebase.f fVar, InterfaceC1868b interfaceC1868b, Executor executor, Executor executor2, Executor executor3) {
        AbstractC0733p.l(fVar);
        this.f2808a = new m(fVar);
        this.f2809b = executor;
        this.f2810c = executor3;
        this.f2811d = new n();
        String strA = interfaceC1868b.get() != null ? ((J2.c) interfaceC1868b.get()).a() : null;
        this.f2812e = strA == null ? f(fVar, executor2) : AbstractC2127m.e(strA);
    }

    public static /* synthetic */ AbstractC2124j b(final e eVar, String str) {
        eVar.getClass();
        final f fVar = new f(str);
        return AbstractC2127m.c(eVar.f2810c, new Callable() { // from class: K2.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                e eVar2 = this.f2805m;
                return eVar2.f2808a.b(fVar.a().getBytes("UTF-8"), 2, eVar2.f2811d);
            }
        });
    }

    public static /* synthetic */ void e(com.google.firebase.f fVar, C2125k c2125k) {
        g gVar = new g(fVar.m(), fVar.s());
        String strA = gVar.a();
        if (strA == null) {
            strA = UUID.randomUUID().toString();
            gVar.b(strA);
        }
        Log.d(f2807f, "Enter this debug secret into the allow list in the Firebase Console for your project: " + strA);
        c2125k.c(strA);
    }

    static AbstractC2124j f(final com.google.firebase.f fVar, Executor executor) {
        final C2125k c2125k = new C2125k();
        executor.execute(new Runnable() { // from class: K2.a
            @Override // java.lang.Runnable
            public final void run() {
                e.e(fVar, c2125k);
            }
        });
        return c2125k.a();
    }

    @Override // I2.a
    public AbstractC2124j a() {
        return this.f2812e.o(this.f2809b, new InterfaceC2123i() { // from class: K2.b
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return e.b(this.f2804a, (String) obj);
            }
        }).o(this.f2809b, new InterfaceC2123i() { // from class: K2.c
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return AbstractC2127m.e(L2.b.c((L2.a) obj));
            }
        });
    }
}
