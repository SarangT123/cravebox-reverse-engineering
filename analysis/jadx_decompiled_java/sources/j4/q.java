package j4;

import android.os.DeadObjectException;
import com.polidea.rxandroidble2.exceptions.BleException;
import com.polidea.rxandroidble2.exceptions.BleScanException;
import m4.C1694F;
import x4.InterfaceC2051c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q extends f4.i {

    /* renamed from: m, reason: collision with root package name */
    final C1694F f15955m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC2051c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Object f15956m;

        a(Object obj) {
            this.f15956m = obj;
        }

        @Override // x4.InterfaceC2051c
        public void cancel() {
            f4.p.k("Scan operation is requested to stop.", new Object[0]);
            q qVar = q.this;
            qVar.o(qVar.f15955m, this.f15956m);
        }
    }

    q(C1694F c1694f) {
        this.f15955m = c1694f;
    }

    @Override // f4.i
    protected final void i(u4.m mVar, l4.i iVar) {
        Object objM = m(mVar);
        try {
            mVar.g(new a(objM));
            f4.p.k("Scan operation is requested to start.", new Object[0]);
            if (!n(this.f15955m, objM)) {
                mVar.c(new BleScanException(0));
            }
        } catch (Throwable th) {
            try {
                f4.p.s(th, "Error while calling the start scan function", new Object[0]);
                mVar.c(new BleScanException(0, th));
            } finally {
                iVar.a();
            }
        }
    }

    @Override // f4.i
    protected BleException j(DeadObjectException deadObjectException) {
        return new BleScanException(1, deadObjectException);
    }

    abstract Object m(u4.m mVar);

    abstract boolean n(C1694F c1694f, Object obj);

    abstract void o(C1694F c1694f, Object obj);
}
