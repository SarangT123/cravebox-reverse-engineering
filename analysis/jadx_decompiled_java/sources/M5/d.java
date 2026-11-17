package M5;

import H5.C0342a;
import H5.F;
import H5.r;
import H5.u;
import H5.z;
import M5.j;
import java.io.IOException;
import kotlin.jvm.internal.m;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private j.b f3267a;

    /* renamed from: b, reason: collision with root package name */
    private j f3268b;

    /* renamed from: c, reason: collision with root package name */
    private int f3269c;

    /* renamed from: d, reason: collision with root package name */
    private int f3270d;

    /* renamed from: e, reason: collision with root package name */
    private int f3271e;

    /* renamed from: f, reason: collision with root package name */
    private F f3272f;

    /* renamed from: g, reason: collision with root package name */
    private final h f3273g;

    /* renamed from: h, reason: collision with root package name */
    private final C0342a f3274h;

    /* renamed from: i, reason: collision with root package name */
    private final e f3275i;

    /* renamed from: j, reason: collision with root package name */
    private final r f3276j;

    public d(h connectionPool, C0342a address, e call, r eventListener) {
        m.f(connectionPool, "connectionPool");
        m.f(address, "address");
        m.f(call, "call");
        m.f(eventListener, "eventListener");
        this.f3273g = connectionPool;
        this.f3274h = address;
        this.f3275i = call;
        this.f3276j = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final M5.f b(int r14, int r15, int r16, int r17, boolean r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M5.d.b(int, int, int, int, boolean):M5.f");
    }

    private final f c(int i6, int i7, int i8, int i9, boolean z6, boolean z7) throws IOException {
        while (true) {
            f fVarB = b(i6, i7, i8, i9, z6);
            boolean z8 = z6;
            int i10 = i9;
            int i11 = i8;
            int i12 = i7;
            int i13 = i6;
            if (fVarB.u(z7)) {
                return fVarB;
            }
            fVarB.z();
            if (this.f3272f == null) {
                j.b bVar = this.f3267a;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    j jVar = this.f3268b;
                    if (!(jVar != null ? jVar.b() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            i6 = i13;
            i7 = i12;
            i8 = i11;
            i9 = i10;
            z6 = z8;
        }
    }

    private final F f() {
        f fVarM;
        if (this.f3269c > 1 || this.f3270d > 1 || this.f3271e > 0 || (fVarM = this.f3275i.m()) == null) {
            return null;
        }
        synchronized (fVarM) {
            if (fVarM.q() != 0) {
                return null;
            }
            if (I5.c.g(fVarM.A().a().l(), this.f3274h.l())) {
                return fVarM.A();
            }
            return null;
        }
    }

    public final N5.d a(z client, N5.g chain) {
        m.f(client, "client");
        m.f(chain, "chain");
        try {
        } catch (IOException e6) {
            e = e6;
        } catch (RouteException e7) {
            e = e7;
        }
        try {
            return c(chain.e(), chain.h(), chain.j(), client.J(), client.P(), !m.b(chain.i().l(), "GET")).w(client, chain);
        } catch (IOException e8) {
            e = e8;
            IOException iOException = e;
            h(iOException);
            throw new RouteException(iOException);
        } catch (RouteException e9) {
            e = e9;
            RouteException routeException = e;
            h(routeException.c());
            throw routeException;
        }
    }

    public final C0342a d() {
        return this.f3274h;
    }

    public final boolean e() {
        j jVar;
        if (this.f3269c == 0 && this.f3270d == 0 && this.f3271e == 0) {
            return false;
        }
        if (this.f3272f != null) {
            return true;
        }
        F f6 = f();
        if (f6 != null) {
            this.f3272f = f6;
            return true;
        }
        j.b bVar = this.f3267a;
        if ((bVar == null || !bVar.b()) && (jVar = this.f3268b) != null) {
            return jVar.b();
        }
        return true;
    }

    public final boolean g(u url) {
        m.f(url, "url");
        u uVarL = this.f3274h.l();
        return url.l() == uVarL.l() && m.b(url.h(), uVarL.h());
    }

    public final void h(IOException e6) {
        m.f(e6, "e");
        this.f3272f = null;
        if ((e6 instanceof StreamResetException) && ((StreamResetException) e6).f16849m == P5.a.REFUSED_STREAM) {
            this.f3269c++;
        } else if (e6 instanceof ConnectionShutdownException) {
            this.f3270d++;
        } else {
            this.f3271e++;
        }
    }
}
