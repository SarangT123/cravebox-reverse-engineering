package F0;

import X0.x;
import android.content.res.Resources;
import d1.InterfaceC1374a;
import java.util.concurrent.Executor;
import q0.C1820f;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private Resources f968a;

    /* renamed from: b, reason: collision with root package name */
    private I0.a f969b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC1374a f970c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC1374a f971d;

    /* renamed from: e, reason: collision with root package name */
    private Executor f972e;

    /* renamed from: f, reason: collision with root package name */
    private x f973f;

    /* renamed from: g, reason: collision with root package name */
    private C1820f f974g;

    /* renamed from: h, reason: collision with root package name */
    private InterfaceC1828n f975h;

    public void a(Resources resources, I0.a aVar, InterfaceC1374a interfaceC1374a, InterfaceC1374a interfaceC1374a2, Executor executor, x xVar, C1820f c1820f, InterfaceC1828n interfaceC1828n) {
        this.f968a = resources;
        this.f969b = aVar;
        this.f970c = interfaceC1374a;
        this.f971d = interfaceC1374a2;
        this.f972e = executor;
        this.f973f = xVar;
        this.f974g = c1820f;
        this.f975h = interfaceC1828n;
    }

    protected e b(Resources resources, I0.a aVar, InterfaceC1374a interfaceC1374a, InterfaceC1374a interfaceC1374a2, Executor executor, x xVar, C1820f c1820f) {
        return new e(resources, aVar, interfaceC1374a, interfaceC1374a2, executor, xVar, c1820f);
    }

    public e c() {
        e eVarB = b(this.f968a, this.f969b, this.f970c, this.f971d, this.f972e, this.f973f, this.f974g);
        InterfaceC1828n interfaceC1828n = this.f975h;
        if (interfaceC1828n != null) {
            eVarB.B0(((Boolean) interfaceC1828n.get()).booleanValue());
        }
        return eVarB;
    }
}
