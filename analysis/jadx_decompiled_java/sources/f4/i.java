package f4;

import android.os.DeadObjectException;
import com.polidea.rxandroidble2.exceptions.BleException;
import j4.InterfaceC1610k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i implements InterfaceC1610k {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements u4.n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l4.i f15387a;

        a(l4.i iVar) {
            this.f15387a = iVar;
        }

        @Override // u4.n
        public void a(u4.m mVar) {
            try {
                i.this.i(mVar, this.f15387a);
            } catch (DeadObjectException e6) {
                mVar.c(i.this.j(e6));
                p.e(e6, "QueueOperation terminated with a DeadObjectException", new Object[0]);
            } catch (Throwable th) {
                mVar.c(th);
                p.e(th, "QueueOperation terminated with an unexpected exception", new Object[0]);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC1610k interfaceC1610k) {
        return interfaceC1610k.h().f15386a - h().f15386a;
    }

    @Override // j4.InterfaceC1610k
    public h h() {
        return h.f15384c;
    }

    protected abstract void i(u4.m mVar, l4.i iVar);

    protected abstract BleException j(DeadObjectException deadObjectException);

    @Override // j4.InterfaceC1610k
    public final u4.l l(l4.i iVar) {
        return u4.l.n(new a(iVar));
    }
}
