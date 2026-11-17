package H5;

import H5.x;
import W5.C0432h;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class y extends C {

    /* renamed from: f, reason: collision with root package name */
    public static final x f2372f;

    /* renamed from: g, reason: collision with root package name */
    public static final x f2373g;

    /* renamed from: h, reason: collision with root package name */
    public static final x f2374h;

    /* renamed from: i, reason: collision with root package name */
    public static final x f2375i;

    /* renamed from: j, reason: collision with root package name */
    public static final x f2376j;

    /* renamed from: k, reason: collision with root package name */
    private static final byte[] f2377k;

    /* renamed from: l, reason: collision with root package name */
    private static final byte[] f2378l;

    /* renamed from: m, reason: collision with root package name */
    private static final byte[] f2379m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f2380n = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final x f2381a;

    /* renamed from: b, reason: collision with root package name */
    private long f2382b;

    /* renamed from: c, reason: collision with root package name */
    private final W5.k f2383c;

    /* renamed from: d, reason: collision with root package name */
    private final x f2384d;

    /* renamed from: e, reason: collision with root package name */
    private final List f2385e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c {

        /* renamed from: c, reason: collision with root package name */
        public static final a f2389c = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final t f2390a;

        /* renamed from: b, reason: collision with root package name */
        private final C f2391b;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a {
            private a() {
            }

            public final c a(t tVar, C body) {
                kotlin.jvm.internal.m.f(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if (!((tVar != null ? tVar.d("Content-Type") : null) == null)) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((tVar != null ? tVar.d("Content-Length") : null) == null) {
                    return new c(tVar, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        private c(t tVar, C c6) {
            this.f2390a = tVar;
            this.f2391b = c6;
        }

        public final C a() {
            return this.f2391b;
        }

        public final t b() {
            return this.f2390a;
        }

        public /* synthetic */ c(t tVar, C c6, DefaultConstructorMarker defaultConstructorMarker) {
            this(tVar, c6);
        }
    }

    static {
        x.a aVar = x.f2367g;
        f2372f = aVar.b("multipart/mixed");
        f2373g = aVar.b("multipart/alternative");
        f2374h = aVar.b("multipart/digest");
        f2375i = aVar.b("multipart/parallel");
        f2376j = aVar.b("multipart/form-data");
        f2377k = new byte[]{(byte) 58, (byte) 32};
        f2378l = new byte[]{(byte) 13, (byte) 10};
        byte b6 = (byte) 45;
        f2379m = new byte[]{b6, b6};
    }

    public y(W5.k boundaryByteString, x type, List parts) {
        kotlin.jvm.internal.m.f(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.m.f(type, "type");
        kotlin.jvm.internal.m.f(parts, "parts");
        this.f2383c = boundaryByteString;
        this.f2384d = type;
        this.f2385e = parts;
        this.f2381a = x.f2367g.b(type + "; boundary=" + a());
        this.f2382b = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long b(W5.i iVar, boolean z6) throws EOFException {
        C0432h c0432h;
        if (z6) {
            iVar = new C0432h();
            c0432h = iVar;
        } else {
            c0432h = 0;
        }
        int size = this.f2385e.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            c cVar = (c) this.f2385e.get(i6);
            t tVarB = cVar.b();
            C cA = cVar.a();
            kotlin.jvm.internal.m.c(iVar);
            iVar.write(f2379m);
            iVar.E(this.f2383c);
            iVar.write(f2378l);
            if (tVarB != null) {
                int size2 = tVarB.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    iVar.H(tVarB.e(i7)).write(f2377k).H(tVarB.l(i7)).write(f2378l);
                }
            }
            x xVarContentType = cA.contentType();
            if (xVarContentType != null) {
                iVar.H("Content-Type: ").H(xVarContentType.toString()).write(f2378l);
            }
            long jContentLength = cA.contentLength();
            if (jContentLength != -1) {
                iVar.H("Content-Length: ").q0(jContentLength).write(f2378l);
            } else if (z6) {
                kotlin.jvm.internal.m.c(c0432h);
                c0432h.k();
                return -1L;
            }
            byte[] bArr = f2378l;
            iVar.write(bArr);
            if (z6) {
                j6 += jContentLength;
            } else {
                cA.writeTo(iVar);
            }
            iVar.write(bArr);
        }
        kotlin.jvm.internal.m.c(iVar);
        byte[] bArr2 = f2379m;
        iVar.write(bArr2);
        iVar.E(this.f2383c);
        iVar.write(bArr2);
        iVar.write(f2378l);
        if (!z6) {
            return j6;
        }
        kotlin.jvm.internal.m.c(c0432h);
        long size3 = j6 + c0432h.size();
        c0432h.k();
        return size3;
    }

    public final String a() {
        return this.f2383c.G();
    }

    @Override // H5.C
    public long contentLength() throws EOFException {
        long j6 = this.f2382b;
        if (j6 != -1) {
            return j6;
        }
        long jB = b(null, true);
        this.f2382b = jB;
        return jB;
    }

    @Override // H5.C
    public x contentType() {
        return this.f2381a;
    }

    @Override // H5.C
    public void writeTo(W5.i sink) throws EOFException {
        kotlin.jvm.internal.m.f(sink, "sink");
        b(sink, false);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final W5.k f2386a;

        /* renamed from: b, reason: collision with root package name */
        private x f2387b;

        /* renamed from: c, reason: collision with root package name */
        private final List f2388c;

        public a(String boundary) {
            kotlin.jvm.internal.m.f(boundary, "boundary");
            this.f2386a = W5.k.f5304p.g(boundary);
            this.f2387b = y.f2372f;
            this.f2388c = new ArrayList();
        }

        public final a a(t tVar, C body) {
            kotlin.jvm.internal.m.f(body, "body");
            b(c.f2389c.a(tVar, body));
            return this;
        }

        public final a b(c part) {
            kotlin.jvm.internal.m.f(part, "part");
            this.f2388c.add(part);
            return this;
        }

        public final y c() {
            if (this.f2388c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.f2386a, this.f2387b, I5.c.R(this.f2388c));
        }

        public final a d(x type) {
            kotlin.jvm.internal.m.f(type, "type");
            if (kotlin.jvm.internal.m.b(type.f(), "multipart")) {
                this.f2387b = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i6 & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.m.e(str, "UUID.randomUUID().toString()");
            }
            this(str);
        }
    }
}
