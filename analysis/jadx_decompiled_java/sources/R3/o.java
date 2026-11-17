package R3;

import com.nimbusds.jose.shaded.gson.JsonIOException;
import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends o {
        a() {
        }

        @Override // R3.o
        public Object b(Z3.a aVar) throws IOException {
            if (aVar.y0() != Z3.b.NULL) {
                return o.this.b(aVar);
            }
            aVar.n0();
            return null;
        }

        @Override // R3.o
        public void d(Z3.c cVar, Object obj) throws IOException {
            if (obj == null) {
                cVar.W();
            } else {
                o.this.d(cVar, obj);
            }
        }
    }

    public final o a() {
        return new a();
    }

    public abstract Object b(Z3.a aVar);

    public final g c(Object obj) {
        try {
            U3.f fVar = new U3.f();
            d(fVar, obj);
            return fVar.D0();
        } catch (IOException e6) {
            throw new JsonIOException(e6);
        }
    }

    public abstract void d(Z3.c cVar, Object obj);
}
