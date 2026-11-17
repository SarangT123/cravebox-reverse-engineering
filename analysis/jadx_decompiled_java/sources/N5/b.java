package N5;

import H5.B;
import H5.C;
import H5.D;
import H5.E;
import H5.v;
import W5.s;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements v {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3437a;

    public b(boolean z6) {
        this.f3437a = z6;
    }

    @Override // H5.v
    public D intercept(v.a chain) throws IOException {
        boolean z6;
        D.a aVarQ;
        m.f(chain, "chain");
        g gVar = (g) chain;
        M5.c cVarG = gVar.g();
        m.c(cVarG);
        B bI = gVar.i();
        C cE = bI.e();
        long jCurrentTimeMillis = System.currentTimeMillis();
        cVarG.v(bI);
        if (!f.b(bI.l()) || cE == null) {
            cVarG.o();
            z6 = true;
            aVarQ = null;
        } else {
            if (AbstractC1715h.w("100-continue", bI.h("Expect"), true)) {
                cVarG.f();
                aVarQ = cVarG.q(true);
                cVarG.s();
                z6 = false;
            } else {
                z6 = true;
                aVarQ = null;
            }
            if (aVarQ != null) {
                cVarG.o();
                if (!cVarG.h().v()) {
                    cVarG.n();
                }
            } else if (cE.isDuplex()) {
                cVarG.f();
                cE.writeTo(s.c(cVarG.c(bI, true)));
            } else {
                W5.i iVarC = s.c(cVarG.c(bI, false));
                cE.writeTo(iVarC);
                iVarC.close();
            }
        }
        if (cE == null || !cE.isDuplex()) {
            cVarG.e();
        }
        if (aVarQ == null) {
            aVarQ = cVarG.q(false);
            m.c(aVarQ);
            if (z6) {
                cVarG.s();
                z6 = false;
            }
        }
        D dC = aVarQ.r(bI).i(cVarG.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
        int iF = dC.F();
        if (iF == 100) {
            D.a aVarQ2 = cVarG.q(false);
            m.c(aVarQ2);
            if (z6) {
                cVarG.s();
            }
            dC = aVarQ2.r(bI).i(cVarG.h().r()).s(jCurrentTimeMillis).q(System.currentTimeMillis()).c();
            iF = dC.F();
        }
        cVarG.r(dC);
        D dC2 = (this.f3437a && iF == 101) ? dC.h0().b(I5.c.f2527c).c() : dC.h0().b(cVarG.p(dC)).c();
        if (AbstractC1715h.w("close", dC2.p0().h("Connection"), true) || AbstractC1715h.w("close", D.W(dC2, "Connection", null, 2, null), true)) {
            cVarG.n();
        }
        if (iF == 204 || iF == 205) {
            E eT = dC2.t();
            if ((eT != null ? eT.contentLength() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(iF);
                sb.append(" had non-zero Content-Length: ");
                E eT2 = dC2.t();
                sb.append(eT2 != null ? Long.valueOf(eT2.contentLength()) : null);
                throw new ProtocolException(sb.toString());
            }
        }
        return dC2;
    }
}
