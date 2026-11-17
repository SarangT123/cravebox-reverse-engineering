package n3;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import k3.C1626b;
import n3.InterfaceC1727d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f implements k3.d {

    /* renamed from: f, reason: collision with root package name */
    private static final Charset f16632f = Charset.forName("UTF-8");

    /* renamed from: g, reason: collision with root package name */
    private static final C1626b f16633g = C1626b.a("key").b(C1724a.b().c(1).a()).a();

    /* renamed from: h, reason: collision with root package name */
    private static final C1626b f16634h = C1626b.a("value").b(C1724a.b().c(2).a()).a();

    /* renamed from: i, reason: collision with root package name */
    private static final k3.c f16635i = new k3.c() { // from class: n3.e
        @Override // k3.c
        public final void a(Object obj, Object obj2) {
            f.d((Map.Entry) obj, (k3.d) obj2);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private OutputStream f16636a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f16637b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f16638c;

    /* renamed from: d, reason: collision with root package name */
    private final k3.c f16639d;

    /* renamed from: e, reason: collision with root package name */
    private final i f16640e = new i(this);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16641a;

        static {
            int[] iArr = new int[InterfaceC1727d.a.values().length];
            f16641a = iArr;
            try {
                iArr[InterfaceC1727d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16641a[InterfaceC1727d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16641a[InterfaceC1727d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map map, Map map2, k3.c cVar) {
        this.f16636a = outputStream;
        this.f16637b = map;
        this.f16638c = map2;
        this.f16639d = cVar;
    }

    public static /* synthetic */ void d(Map.Entry entry, k3.d dVar) {
        dVar.f(f16633g, entry.getKey());
        dVar.f(f16634h, entry.getValue());
    }

    private static ByteBuffer p(int i6) {
        return ByteBuffer.allocate(i6).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long q(k3.c cVar, Object obj) throws IOException {
        C1725b c1725b = new C1725b();
        try {
            OutputStream outputStream = this.f16636a;
            this.f16636a = c1725b;
            try {
                cVar.a(obj, this);
                this.f16636a = outputStream;
                long jF = c1725b.f();
                c1725b.close();
                return jF;
            } catch (Throwable th) {
                this.f16636a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c1725b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private f r(k3.c cVar, C1626b c1626b, Object obj, boolean z6) throws IOException {
        long jQ = q(cVar, obj);
        if (z6 && jQ == 0) {
            return this;
        }
        w((v(c1626b) << 3) | 2);
        x(jQ);
        cVar.a(obj, this);
        return this;
    }

    private f s(k3.e eVar, C1626b c1626b, Object obj, boolean z6) {
        this.f16640e.b(c1626b, z6);
        eVar.a(obj, this.f16640e);
        return this;
    }

    private static InterfaceC1727d u(C1626b c1626b) {
        InterfaceC1727d interfaceC1727d = (InterfaceC1727d) c1626b.c(InterfaceC1727d.class);
        if (interfaceC1727d != null) {
            return interfaceC1727d;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int v(C1626b c1626b) {
        InterfaceC1727d interfaceC1727d = (InterfaceC1727d) c1626b.c(InterfaceC1727d.class);
        if (interfaceC1727d != null) {
            return interfaceC1727d.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private void w(int i6) throws IOException {
        while ((i6 & (-128)) != 0) {
            this.f16636a.write((i6 & 127) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            i6 >>>= 7;
        }
        this.f16636a.write(i6 & 127);
    }

    private void x(long j6) throws IOException {
        while (((-128) & j6) != 0) {
            this.f16636a.write((((int) j6) & 127) | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            j6 >>>= 7;
        }
        this.f16636a.write(((int) j6) & 127);
    }

    @Override // k3.d
    public k3.d a(C1626b c1626b, double d6) {
        return e(c1626b, d6, true);
    }

    k3.d e(C1626b c1626b, double d6, boolean z6) throws IOException {
        if (z6 && d6 == 0.0d) {
            return this;
        }
        w((v(c1626b) << 3) | 1);
        this.f16636a.write(p(8).putDouble(d6).array());
        return this;
    }

    @Override // k3.d
    public k3.d f(C1626b c1626b, Object obj) {
        return i(c1626b, obj, true);
    }

    k3.d h(C1626b c1626b, float f6, boolean z6) throws IOException {
        if (z6 && f6 == 0.0f) {
            return this;
        }
        w((v(c1626b) << 3) | 5);
        this.f16636a.write(p(4).putFloat(f6).array());
        return this;
    }

    k3.d i(C1626b c1626b, Object obj, boolean z6) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z6 || charSequence.length() != 0) {
                    w((v(c1626b) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f16632f);
                    w(bytes.length);
                    this.f16636a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    i(c1626b, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    r(f16635i, c1626b, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return e(c1626b, ((Double) obj).doubleValue(), z6);
                }
                if (obj instanceof Float) {
                    return h(c1626b, ((Float) obj).floatValue(), z6);
                }
                if (obj instanceof Number) {
                    return m(c1626b, ((Number) obj).longValue(), z6);
                }
                if (obj instanceof Boolean) {
                    return o(c1626b, ((Boolean) obj).booleanValue(), z6);
                }
                if (!(obj instanceof byte[])) {
                    k3.c cVar = (k3.c) this.f16637b.get(obj.getClass());
                    if (cVar != null) {
                        return r(cVar, c1626b, obj, z6);
                    }
                    k3.e eVar = (k3.e) this.f16638c.get(obj.getClass());
                    return eVar != null ? s(eVar, c1626b, obj, z6) : obj instanceof InterfaceC1726c ? c(c1626b, ((InterfaceC1726c) obj).c()) : obj instanceof Enum ? c(c1626b, ((Enum) obj).ordinal()) : r(this.f16639d, c1626b, obj, z6);
                }
                byte[] bArr = (byte[]) obj;
                if (!z6 || bArr.length != 0) {
                    w((v(c1626b) << 3) | 2);
                    w(bArr.length);
                    this.f16636a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // k3.d
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public f c(C1626b c1626b, int i6) {
        return k(c1626b, i6, true);
    }

    f k(C1626b c1626b, int i6, boolean z6) throws IOException {
        if (!z6 || i6 != 0) {
            InterfaceC1727d interfaceC1727dU = u(c1626b);
            int i7 = a.f16641a[interfaceC1727dU.intEncoding().ordinal()];
            if (i7 == 1) {
                w(interfaceC1727dU.tag() << 3);
                w(i6);
                return this;
            }
            if (i7 == 2) {
                w(interfaceC1727dU.tag() << 3);
                w((i6 << 1) ^ (i6 >> 31));
                return this;
            }
            if (i7 == 3) {
                w((interfaceC1727dU.tag() << 3) | 5);
                this.f16636a.write(p(4).putInt(i6).array());
                return this;
            }
        }
        return this;
    }

    @Override // k3.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public f b(C1626b c1626b, long j6) {
        return m(c1626b, j6, true);
    }

    f m(C1626b c1626b, long j6, boolean z6) throws IOException {
        if (!z6 || j6 != 0) {
            InterfaceC1727d interfaceC1727dU = u(c1626b);
            int i6 = a.f16641a[interfaceC1727dU.intEncoding().ordinal()];
            if (i6 == 1) {
                w(interfaceC1727dU.tag() << 3);
                x(j6);
                return this;
            }
            if (i6 == 2) {
                w(interfaceC1727dU.tag() << 3);
                x((j6 >> 63) ^ (j6 << 1));
                return this;
            }
            if (i6 == 3) {
                w((interfaceC1727dU.tag() << 3) | 1);
                this.f16636a.write(p(8).putLong(j6).array());
                return this;
            }
        }
        return this;
    }

    @Override // k3.d
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public f g(C1626b c1626b, boolean z6) {
        return o(c1626b, z6, true);
    }

    f o(C1626b c1626b, boolean z6, boolean z7) {
        return k(c1626b, z6 ? 1 : 0, z7);
    }

    f t(Object obj) {
        if (obj == null) {
            return this;
        }
        k3.c cVar = (k3.c) this.f16637b.get(obj.getClass());
        if (cVar != null) {
            cVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }
}
