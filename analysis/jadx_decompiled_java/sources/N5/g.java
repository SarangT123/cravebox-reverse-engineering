package N5;

import H5.B;
import H5.D;
import H5.InterfaceC0346e;
import H5.v;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements v.a {

    /* renamed from: a, reason: collision with root package name */
    private int f3444a;

    /* renamed from: b, reason: collision with root package name */
    private final M5.e f3445b;

    /* renamed from: c, reason: collision with root package name */
    private final List f3446c;

    /* renamed from: d, reason: collision with root package name */
    private final int f3447d;

    /* renamed from: e, reason: collision with root package name */
    private final M5.c f3448e;

    /* renamed from: f, reason: collision with root package name */
    private final B f3449f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3450g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3451h;

    /* renamed from: i, reason: collision with root package name */
    private final int f3452i;

    public g(M5.e call, List interceptors, int i6, M5.c cVar, B request, int i7, int i8, int i9) {
        m.f(call, "call");
        m.f(interceptors, "interceptors");
        m.f(request, "request");
        this.f3445b = call;
        this.f3446c = interceptors;
        this.f3447d = i6;
        this.f3448e = cVar;
        this.f3449f = request;
        this.f3450g = i7;
        this.f3451h = i8;
        this.f3452i = i9;
    }

    public static /* synthetic */ g c(g gVar, int i6, M5.c cVar, B b6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = gVar.f3447d;
        }
        if ((i10 & 2) != 0) {
            cVar = gVar.f3448e;
        }
        if ((i10 & 4) != 0) {
            b6 = gVar.f3449f;
        }
        if ((i10 & 8) != 0) {
            i7 = gVar.f3450g;
        }
        if ((i10 & 16) != 0) {
            i8 = gVar.f3451h;
        }
        if ((i10 & 32) != 0) {
            i9 = gVar.f3452i;
        }
        int i11 = i8;
        int i12 = i9;
        return gVar.b(i6, cVar, b6, i7, i11, i12);
    }

    @Override // H5.v.a
    public D a(B request) {
        m.f(request, "request");
        if (!(this.f3447d < this.f3446c.size())) {
            throw new IllegalStateException("Check failed.");
        }
        this.f3444a++;
        M5.c cVar = this.f3448e;
        if (cVar != null) {
            if (!cVar.j().g(request.p())) {
                throw new IllegalStateException(("network interceptor " + ((v) this.f3446c.get(this.f3447d - 1)) + " must retain the same host and port").toString());
            }
            if (!(this.f3444a == 1)) {
                throw new IllegalStateException(("network interceptor " + ((v) this.f3446c.get(this.f3447d - 1)) + " must call proceed() exactly once").toString());
            }
        }
        g gVarC = c(this, this.f3447d + 1, null, request, 0, 0, 0, 58, null);
        v vVar = (v) this.f3446c.get(this.f3447d);
        D dIntercept = vVar.intercept(gVarC);
        if (dIntercept == null) {
            throw new NullPointerException("interceptor " + vVar + " returned null");
        }
        if (this.f3448e != null) {
            if (!(this.f3447d + 1 >= this.f3446c.size() || gVarC.f3444a == 1)) {
                throw new IllegalStateException(("network interceptor " + vVar + " must call proceed() exactly once").toString());
            }
        }
        if (dIntercept.t() != null) {
            return dIntercept;
        }
        throw new IllegalStateException(("interceptor " + vVar + " returned a response with no body").toString());
    }

    public final g b(int i6, M5.c cVar, B request, int i7, int i8, int i9) {
        m.f(request, "request");
        return new g(this.f3445b, this.f3446c, i6, cVar, request, i7, i8, i9);
    }

    @Override // H5.v.a
    public InterfaceC0346e call() {
        return this.f3445b;
    }

    public final M5.e d() {
        return this.f3445b;
    }

    public final int e() {
        return this.f3450g;
    }

    @Override // H5.v.a
    public B f() {
        return this.f3449f;
    }

    public final M5.c g() {
        return this.f3448e;
    }

    public final int h() {
        return this.f3451h;
    }

    public final B i() {
        return this.f3449f;
    }

    public final int j() {
        return this.f3452i;
    }

    public int k() {
        return this.f3451h;
    }
}
