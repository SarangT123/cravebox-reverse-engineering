package P2;

import L2.m;
import L2.n;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2123i;
import z2.AbstractC2144b;
import z2.AbstractC2145c;
import z2.InterfaceC2143a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i implements I2.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f3618a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2143a f3619b;

    /* renamed from: c, reason: collision with root package name */
    private final m f3620c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f3621d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f3622e;

    /* renamed from: f, reason: collision with root package name */
    private final n f3623f;

    public i(com.google.firebase.f fVar, Executor executor, Executor executor2) {
        this(fVar.r().f(), AbstractC2144b.a(fVar.m()), new m(fVar), executor, executor2, new n());
    }

    public static /* synthetic */ AbstractC2124j e(final i iVar, AbstractC2145c abstractC2145c) {
        iVar.getClass();
        final a aVar = new a(abstractC2145c.a());
        return AbstractC2127m.c(iVar.f3622e, new Callable() { // from class: P2.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                i iVar2 = this.f3613m;
                return iVar2.f3620c.b(aVar.a().getBytes("UTF-8"), 3, iVar2.f3623f);
            }
        });
    }

    private AbstractC2124j g() {
        final b bVar = new b();
        return AbstractC2127m.c(this.f3622e, new Callable() { // from class: P2.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                i iVar = this.f3615m;
                return c.a(iVar.f3620c.c(bVar.a().getBytes("UTF-8"), iVar.f3623f));
            }
        }).o(this.f3621d, new InterfaceC2123i() { // from class: P2.h
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                i iVar = this.f3617a;
                return iVar.f3619b.a(com.google.android.play.core.integrity.a.a().b(Long.parseLong(iVar.f3618a)).c(((c) obj).b()).a());
            }
        });
    }

    @Override // I2.a
    public AbstractC2124j a() {
        return g().o(this.f3621d, new InterfaceC2123i() { // from class: P2.d
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return i.e(this.f3612a, (AbstractC2145c) obj);
            }
        }).o(this.f3621d, new InterfaceC2123i() { // from class: P2.e
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return AbstractC2127m.e(L2.b.c((L2.a) obj));
            }
        });
    }

    i(String str, InterfaceC2143a interfaceC2143a, m mVar, Executor executor, Executor executor2, n nVar) {
        this.f3618a = str;
        this.f3619b = interfaceC2143a;
        this.f3620c = mVar;
        this.f3621d = executor;
        this.f3622e = executor2;
        this.f3623f = nVar;
    }
}
