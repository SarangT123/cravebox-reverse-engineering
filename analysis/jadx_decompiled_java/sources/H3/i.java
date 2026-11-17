package H3;

import E5.b;
import S4.v;
import androidx.datastore.core.CorruptionException;
import d5.AbstractC1417a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import m5.AbstractC1715h;
import y.InterfaceC2062D;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i implements InterfaceC2062D {

    /* renamed from: a, reason: collision with root package name */
    public static final i f1894a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final h f1895b = new h(null, null, null, null, null);

    private i() {
    }

    @Override // y.InterfaceC2062D
    public Object c(InputStream inputStream, X4.e eVar) throws CorruptionException {
        try {
            b.a aVar = E5.b.f897d;
            String strS = AbstractC1715h.s(AbstractC1417a.c(inputStream));
            aVar.d();
            return (h) aVar.a(h.Companion.serializer(), strS);
        } catch (Exception e6) {
            throw new CorruptionException("Cannot parse session configs", e6);
        }
    }

    @Override // y.InterfaceC2062D
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public h b() {
        return f1895b;
    }

    @Override // y.InterfaceC2062D
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object a(h hVar, OutputStream outputStream, X4.e eVar) throws IOException {
        outputStream.write(AbstractC1715h.t(E5.b.f897d.b(h.Companion.serializer(), hVar)));
        return v.f4429a;
    }
}
