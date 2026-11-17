package n3;

import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import l3.InterfaceC1666a;
import l3.InterfaceC1667b;
import n3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final Map f16642a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f16643b;

    /* renamed from: c, reason: collision with root package name */
    private final k3.c f16644c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements InterfaceC1667b {

        /* renamed from: d, reason: collision with root package name */
        private static final k3.c f16645d = new k3.c() { // from class: n3.g
            @Override // k3.c
            public final void a(Object obj, Object obj2) {
                h.a.b(obj, (k3.d) obj2);
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private final Map f16646a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private final Map f16647b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private k3.c f16648c = f16645d;

        public static /* synthetic */ void b(Object obj, k3.d dVar) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f16646a), new HashMap(this.f16647b), this.f16648c);
        }

        public a d(InterfaceC1666a interfaceC1666a) {
            interfaceC1666a.a(this);
            return this;
        }

        @Override // l3.InterfaceC1667b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, k3.c cVar) {
            this.f16646a.put(cls, cVar);
            this.f16647b.remove(cls);
            return this;
        }
    }

    h(Map map, Map map2, k3.c cVar) {
        this.f16642a = map;
        this.f16643b = map2;
        this.f16644c = cVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f16642a, this.f16643b, this.f16644c).t(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
