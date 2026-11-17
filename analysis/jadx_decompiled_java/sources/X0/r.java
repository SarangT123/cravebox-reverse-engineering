package X0;

import X0.x;
import com.facebook.common.memory.PooledByteBuffer;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements D {
        a() {
        }

        @Override // X0.D
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(PooledByteBuffer pooledByteBuffer) {
            return pooledByteBuffer.size();
        }
    }

    public static n a(InterfaceC1828n interfaceC1828n, t0.d dVar, x.a aVar) {
        w wVar = new w(new a(), aVar, interfaceC1828n, null, false, false);
        dVar.a(wVar);
        return wVar;
    }
}
