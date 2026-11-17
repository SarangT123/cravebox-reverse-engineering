package b2;

import Z1.C0460b;
import android.os.SystemClock;
import c2.AbstractC0720c;
import c2.C0722e;
import c2.C0730m;
import c2.C0734q;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import y2.AbstractC2124j;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0651L implements InterfaceC2119e {

    /* renamed from: a, reason: collision with root package name */
    private final C0669e f9408a;

    /* renamed from: b, reason: collision with root package name */
    private final int f9409b;

    /* renamed from: c, reason: collision with root package name */
    private final C0666b f9410c;

    /* renamed from: d, reason: collision with root package name */
    private final long f9411d;

    /* renamed from: e, reason: collision with root package name */
    private final long f9412e;

    C0651L(C0669e c0669e, int i6, C0666b c0666b, long j6, long j7, String str, String str2) {
        this.f9408a = c0669e;
        this.f9409b = i6;
        this.f9410c = c0666b;
        this.f9411d = j6;
        this.f9412e = j7;
    }

    static C0651L b(C0669e c0669e, int i6, C0666b c0666b) {
        boolean zI;
        if (!c0669e.e()) {
            return null;
        }
        c2.r rVarA = C0734q.b().a();
        if (rVarA == null) {
            zI = true;
        } else {
            if (!rVarA.f()) {
                return null;
            }
            zI = rVarA.i();
            C0641B c0641bT = c0669e.t(c0666b);
            if (c0641bT != null) {
                if (!(c0641bT.v() instanceof AbstractC0720c)) {
                    return null;
                }
                AbstractC0720c abstractC0720c = (AbstractC0720c) c0641bT.v();
                if (abstractC0720c.J() && !abstractC0720c.e()) {
                    C0722e c0722eC = c(c0641bT, abstractC0720c, i6);
                    if (c0722eC == null) {
                        return null;
                    }
                    c0641bT.G();
                    zI = c0722eC.l();
                }
            }
        }
        return new C0651L(c0669e, i6, c0666b, zI ? System.currentTimeMillis() : 0L, zI ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C0722e c(C0641B c0641b, AbstractC0720c abstractC0720c, int i6) {
        int[] iArrE;
        int[] iArrF;
        C0722e c0722eH = abstractC0720c.H();
        if (c0722eH == null || !c0722eH.i() || ((iArrE = c0722eH.e()) != null ? !com.google.android.gms.common.util.b.a(iArrE, i6) : !((iArrF = c0722eH.f()) == null || !com.google.android.gms.common.util.b.a(iArrF, i6))) || c0641b.t() >= c0722eH.d()) {
            return null;
        }
        return c0722eH;
    }

    @Override // y2.InterfaceC2119e
    public final void a(AbstractC2124j abstractC2124j) {
        C0641B c0641bT;
        int iL;
        int i6;
        int i7;
        int iE;
        long j6;
        long j7;
        if (this.f9408a.e()) {
            c2.r rVarA = C0734q.b().a();
            if ((rVarA == null || rVarA.f()) && (c0641bT = this.f9408a.t(this.f9410c)) != null && (c0641bT.v() instanceof AbstractC0720c)) {
                AbstractC0720c abstractC0720c = (AbstractC0720c) c0641bT.v();
                int i8 = 0;
                boolean zI = this.f9411d > 0;
                int iZ = abstractC0720c.z();
                int iE2 = 100;
                if (rVarA != null) {
                    zI &= rVarA.i();
                    int iD = rVarA.d();
                    int iE3 = rVarA.e();
                    iL = rVarA.l();
                    if (abstractC0720c.J() && !abstractC0720c.e()) {
                        C0722e c0722eC = c(c0641bT, abstractC0720c, this.f9409b);
                        if (c0722eC == null) {
                            return;
                        }
                        boolean z6 = c0722eC.l() && this.f9411d > 0;
                        iE3 = c0722eC.d();
                        zI = z6;
                    }
                    i7 = iD;
                    i6 = iE3;
                } else {
                    iL = 0;
                    i6 = 100;
                    i7 = 5000;
                }
                C0669e c0669e = this.f9408a;
                int iElapsedRealtime = -1;
                if (abstractC2124j.n()) {
                    iE = 0;
                } else if (abstractC2124j.l()) {
                    i8 = iE2;
                    iE = -1;
                } else {
                    Exception excI = abstractC2124j.i();
                    if (excI instanceof ApiException) {
                        Status statusA = ((ApiException) excI).a();
                        iE2 = statusA.e();
                        C0460b c0460bD = statusA.d();
                        if (c0460bD != null) {
                            iE = c0460bD.e();
                            i8 = iE2;
                        }
                        i8 = iE2;
                        iE = -1;
                    } else {
                        i8 = 101;
                        iE = -1;
                    }
                }
                if (zI) {
                    long j8 = this.f9411d;
                    long j9 = this.f9412e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j9);
                    j7 = jCurrentTimeMillis;
                    j6 = j8;
                } else {
                    j6 = 0;
                    j7 = 0;
                }
                c0669e.C(new C0730m(this.f9409b, i8, iE, j6, j7, null, null, iZ, iElapsedRealtime), iL, i7, i6);
            }
        }
    }
}
