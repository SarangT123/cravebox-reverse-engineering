package N5;

import H5.B;
import H5.C;
import H5.D;
import H5.E;
import H5.n;
import H5.v;
import H5.x;
import T4.AbstractC0390o;
import W5.p;
import W5.s;
import java.util.List;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements v {

    /* renamed from: a, reason: collision with root package name */
    private final n f3436a;

    public a(n cookieJar) {
        m.f(cookieJar, "cookieJar");
        this.f3436a = cookieJar;
    }

    private final String a(List list) {
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC0390o.p();
            }
            H5.m mVar = (H5.m) obj;
            if (i6 > 0) {
                sb.append("; ");
            }
            sb.append(mVar.g());
            sb.append('=');
            sb.append(mVar.i());
            i6 = i7;
        }
        String string = sb.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // H5.v
    public D intercept(v.a chain) {
        E eT;
        m.f(chain, "chain");
        B bF = chain.f();
        B.a aVarM = bF.m();
        C cE = bF.e();
        if (cE != null) {
            x xVarContentType = cE.contentType();
            if (xVarContentType != null) {
                aVarM.e("Content-Type", xVarContentType.toString());
            }
            long jContentLength = cE.contentLength();
            if (jContentLength != -1) {
                aVarM.e("Content-Length", String.valueOf(jContentLength));
                aVarM.i("Transfer-Encoding");
            } else {
                aVarM.e("Transfer-Encoding", "chunked");
                aVarM.i("Content-Length");
            }
        }
        boolean z6 = false;
        if (bF.h("Host") == null) {
            aVarM.e("Host", I5.c.Q(bF.p(), false, 1, null));
        }
        if (bF.h("Connection") == null) {
            aVarM.e("Connection", "Keep-Alive");
        }
        if (bF.h("Accept-Encoding") == null && bF.h("Range") == null) {
            aVarM.e("Accept-Encoding", "gzip");
            z6 = true;
        }
        List listLoadForRequest = this.f3436a.loadForRequest(bF.p());
        if (!listLoadForRequest.isEmpty()) {
            aVarM.e("Cookie", a(listLoadForRequest));
        }
        if (bF.h("User-Agent") == null) {
            aVarM.e("User-Agent", "okhttp/4.9.2");
        }
        D dA = chain.a(aVarM.b());
        e.f(this.f3436a, bF.p(), dA.Y());
        D.a aVarR = dA.h0().r(bF);
        if (z6 && AbstractC1715h.w("gzip", D.W(dA, "Content-Encoding", null, 2, null), true) && e.b(dA) && (eT = dA.t()) != null) {
            p pVar = new p(eT.source());
            aVarR.k(dA.Y().i().h("Content-Encoding").h("Content-Length").e());
            aVarR.b(new h(D.W(dA, "Content-Type", null, 2, null), -1L, s.d(pVar)));
        }
        return aVarR.c();
    }
}
