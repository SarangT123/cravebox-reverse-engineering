package E3;

import E5.b;
import androidx.datastore.core.CorruptionException;
import d5.AbstractC1417a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import y.InterfaceC2062D;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H implements InterfaceC2062D {

    /* renamed from: a, reason: collision with root package name */
    private final P f661a;

    public H(P sessionGenerator) {
        kotlin.jvm.internal.m.f(sessionGenerator, "sessionGenerator");
        this.f661a = sessionGenerator;
    }

    @Override // y.InterfaceC2062D
    public Object c(InputStream inputStream, X4.e eVar) throws CorruptionException {
        try {
            b.a aVar = E5.b.f897d;
            String strS = AbstractC1715h.s(AbstractC1417a.c(inputStream));
            aVar.d();
            return (G) aVar.a(G.Companion.serializer(), strS);
        } catch (Exception e6) {
            throw new CorruptionException("Cannot parse session data", e6);
        }
    }

    @Override // y.InterfaceC2062D
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public G b() {
        return new G(this.f661a.a(null), (Y) null, (Map) null, 6, (DefaultConstructorMarker) null);
    }

    @Override // y.InterfaceC2062D
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object a(G g6, OutputStream outputStream, X4.e eVar) throws IOException {
        outputStream.write(AbstractC1715h.t(E5.b.f897d.b(G.Companion.serializer(), g6)));
        return S4.v.f4429a;
    }
}
