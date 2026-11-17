package s5;

import S4.k;
import S4.v;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1910a {

    /* renamed from: m, reason: collision with root package name */
    private AbstractC1912c[] f17278m;

    /* renamed from: n, reason: collision with root package name */
    private int f17279n;

    /* renamed from: o, reason: collision with root package name */
    private int f17280o;

    protected final AbstractC1912c d() {
        AbstractC1912c abstractC1912cE;
        synchronized (this) {
            try {
                AbstractC1912c[] abstractC1912cArrG = this.f17278m;
                if (abstractC1912cArrG == null) {
                    abstractC1912cArrG = g(2);
                    this.f17278m = abstractC1912cArrG;
                } else if (this.f17279n >= abstractC1912cArrG.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC1912cArrG, abstractC1912cArrG.length * 2);
                    kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
                    this.f17278m = (AbstractC1912c[]) objArrCopyOf;
                    abstractC1912cArrG = (AbstractC1912c[]) objArrCopyOf;
                }
                int i6 = this.f17280o;
                do {
                    abstractC1912cE = abstractC1912cArrG[i6];
                    if (abstractC1912cE == null) {
                        abstractC1912cE = e();
                        abstractC1912cArrG[i6] = abstractC1912cE;
                    }
                    i6++;
                    if (i6 >= abstractC1912cArrG.length) {
                        i6 = 0;
                    }
                    kotlin.jvm.internal.m.d(abstractC1912cE, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!abstractC1912cE.a(this));
                this.f17280o = i6;
                this.f17279n++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC1912cE;
    }

    protected abstract AbstractC1912c e();

    protected abstract AbstractC1912c[] g(int i6);

    protected final void h(AbstractC1912c abstractC1912c) {
        int i6;
        X4.e[] eVarArrB;
        synchronized (this) {
            try {
                int i7 = this.f17279n - 1;
                this.f17279n = i7;
                if (i7 == 0) {
                    this.f17280o = 0;
                }
                kotlin.jvm.internal.m.d(abstractC1912c, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                eVarArrB = abstractC1912c.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (X4.e eVar : eVarArrB) {
            if (eVar != null) {
                k.a aVar = S4.k.f4417m;
                eVar.resumeWith(S4.k.a(v.f4429a));
            }
        }
    }

    protected final AbstractC1912c[] i() {
        return this.f17278m;
    }
}
