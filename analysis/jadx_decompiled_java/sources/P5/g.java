package P5;

import P5.c;
import W5.C0432h;
import W5.E;
import W5.F;
import com.facebook.react.uimanager.ViewDefaults;
import j5.C1615a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements Closeable {

    /* renamed from: q, reason: collision with root package name */
    private static final Logger f3811q;

    /* renamed from: r, reason: collision with root package name */
    public static final a f3812r = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final b f3813m;

    /* renamed from: n, reason: collision with root package name */
    private final c.a f3814n;

    /* renamed from: o, reason: collision with root package name */
    private final W5.j f3815o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f3816p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public final Logger a() {
            return g.f3811q;
        }

        public final int b(int i6, int i7, int i8) throws IOException {
            if ((i7 & 8) != 0) {
                i6--;
            }
            if (i8 <= i6) {
                return i6 - i8;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i8 + " > remaining length " + i6);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface c {
        void b();

        void e(boolean z6, int i6, int i7, List list);

        void f(boolean z6, l lVar);

        void g(int i6, long j6);

        void h(int i6, P5.a aVar);

        void i(int i6, P5.a aVar, W5.k kVar);

        void j(boolean z6, int i6, int i7);

        void k(int i6, int i7, int i8, boolean z6);

        void l(int i6, int i7, List list);

        void m(boolean z6, int i6, W5.j jVar, int i7);
    }

    static {
        Logger logger = Logger.getLogger(d.class.getName());
        m.e(logger, "Logger.getLogger(Http2::class.java.name)");
        f3811q = logger;
    }

    public g(W5.j source, boolean z6) {
        m.f(source, "source");
        this.f3815o = source;
        this.f3816p = z6;
        b bVar = new b(source);
        this.f3813m = bVar;
        this.f3814n = new c.a(bVar, 4096, 0, 4, null);
    }

    private final void D(c cVar, int i6, int i7, int i8) throws IOException {
        if (i6 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i6);
        }
        if (i8 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.j((i7 & 1) != 0, this.f3815o.readInt(), this.f3815o.readInt());
    }

    private final void F(c cVar, int i6) {
        int i7 = this.f3815o.readInt();
        cVar.k(i6, i7 & ViewDefaults.NUMBER_OF_LINES, I5.c.b(this.f3815o.readByte(), 255) + 1, (((int) 2147483648L) & i7) != 0);
    }

    private final void M(c cVar, int i6, int i7, int i8) throws IOException {
        if (i6 == 5) {
            if (i8 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            F(cVar, i8);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i6 + " != 5");
        }
    }

    private final void R(c cVar, int i6, int i7, int i8) throws IOException {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iB = (i7 & 8) != 0 ? I5.c.b(this.f3815o.readByte(), 255) : 0;
        cVar.l(i8, this.f3815o.readInt() & ViewDefaults.NUMBER_OF_LINES, x(f3812r.b(i6 - 4, i7, iB), iB, i7, i8));
    }

    private final void T(c cVar, int i6, int i7, int i8) throws IOException {
        if (i6 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i6 + " != 4");
        }
        if (i8 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i9 = this.f3815o.readInt();
        P5.a aVarA = P5.a.f3643C.a(i9);
        if (aVarA != null) {
            cVar.h(i8, aVarA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i9);
    }

    private final void V(c cVar, int i6, int i7, int i8) throws IOException {
        int i9;
        if (i8 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i7 & 1) != 0) {
            if (i6 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.b();
            return;
        }
        if (i6 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i6);
        }
        l lVar = new l();
        C1615a c1615aK = j5.d.k(j5.d.l(0, i6), 6);
        int iC = c1615aK.c();
        int iD = c1615aK.d();
        int iE = c1615aK.e();
        if (iE < 0 ? iC >= iD : iC <= iD) {
            while (true) {
                int iC2 = I5.c.c(this.f3815o.readShort(), 65535);
                i9 = this.f3815o.readInt();
                if (iC2 != 2) {
                    if (iC2 == 3) {
                        iC2 = 4;
                    } else if (iC2 != 4) {
                        if (iC2 == 5 && (i9 < 16384 || i9 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i9 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iC2 = 7;
                    }
                } else if (i9 != 0 && i9 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                lVar.h(iC2, i9);
                if (iC == iD) {
                    break;
                } else {
                    iC += iE;
                }
            }
            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i9);
        }
        cVar.f(false, lVar);
    }

    private final void W(c cVar, int i6, int i7, int i8) throws IOException {
        if (i6 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i6);
        }
        long jD = I5.c.d(this.f3815o.readInt(), 2147483647L);
        if (jD == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.g(i8, jD);
    }

    private final void k(c cVar, int i6, int i7, int i8) throws IOException {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z6 = (i7 & 1) != 0;
        if ((i7 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iB = (i7 & 8) != 0 ? I5.c.b(this.f3815o.readByte(), 255) : 0;
        cVar.m(z6, i8, this.f3815o, f3812r.b(i6, i7, iB));
        this.f3815o.skip(iB);
    }

    private final void t(c cVar, int i6, int i7, int i8) throws IOException {
        if (i6 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i6);
        }
        if (i8 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i9 = this.f3815o.readInt();
        int i10 = this.f3815o.readInt();
        int i11 = i6 - 8;
        P5.a aVarA = P5.a.f3643C.a(i10);
        if (aVarA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i10);
        }
        W5.k kVarM = W5.k.f5305q;
        if (i11 > 0) {
            kVarM = this.f3815o.m(i11);
        }
        cVar.i(i9, aVarA, kVarM);
    }

    private final List x(int i6, int i7, int i8, int i9) throws IOException {
        this.f3813m.k(i6);
        b bVar = this.f3813m;
        bVar.t(bVar.f());
        this.f3813m.x(i7);
        this.f3813m.i(i8);
        this.f3813m.y(i9);
        this.f3814n.k();
        return this.f3814n.e();
    }

    private final void y(c cVar, int i6, int i7, int i8) throws IOException {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z6 = (i7 & 1) != 0;
        int iB = (i7 & 8) != 0 ? I5.c.b(this.f3815o.readByte(), 255) : 0;
        if ((i7 & 32) != 0) {
            F(cVar, i8);
            i6 -= 5;
        }
        cVar.e(z6, i8, -1, x(f3812r.b(i6, i7, iB), iB, i7, i8));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f3815o.close();
    }

    public final boolean h(boolean z6, c handler) throws IOException {
        m.f(handler, "handler");
        try {
            this.f3815o.o0(9L);
            int iH = I5.c.H(this.f3815o);
            if (iH > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iH);
            }
            int iB = I5.c.b(this.f3815o.readByte(), 255);
            int iB2 = I5.c.b(this.f3815o.readByte(), 255);
            int i6 = this.f3815o.readInt() & ViewDefaults.NUMBER_OF_LINES;
            Logger logger = f3811q;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(d.f3693e.c(true, i6, iH, iB, iB2));
            }
            if (z6 && iB != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + d.f3693e.b(iB));
            }
            switch (iB) {
                case 0:
                    k(handler, iH, iB2, i6);
                    return true;
                case 1:
                    y(handler, iH, iB2, i6);
                    return true;
                case 2:
                    M(handler, iH, iB2, i6);
                    return true;
                case 3:
                    T(handler, iH, iB2, i6);
                    return true;
                case 4:
                    V(handler, iH, iB2, i6);
                    return true;
                case 5:
                    R(handler, iH, iB2, i6);
                    return true;
                case 6:
                    D(handler, iH, iB2, i6);
                    return true;
                case 7:
                    t(handler, iH, iB2, i6);
                    return true;
                case 8:
                    W(handler, iH, iB2, i6);
                    return true;
                default:
                    this.f3815o.skip(iH);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void i(c handler) throws IOException {
        m.f(handler, "handler");
        if (this.f3816p) {
            if (!h(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        W5.j jVar = this.f3815o;
        W5.k kVar = d.f3689a;
        W5.k kVarM = jVar.m(kVar.C());
        Logger logger = f3811q;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(I5.c.q("<< CONNECTION " + kVarM.s(), new Object[0]));
        }
        if (m.b(kVar, kVarM)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + kVarM.G());
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements E {

        /* renamed from: m, reason: collision with root package name */
        private int f3817m;

        /* renamed from: n, reason: collision with root package name */
        private int f3818n;

        /* renamed from: o, reason: collision with root package name */
        private int f3819o;

        /* renamed from: p, reason: collision with root package name */
        private int f3820p;

        /* renamed from: q, reason: collision with root package name */
        private int f3821q;

        /* renamed from: r, reason: collision with root package name */
        private final W5.j f3822r;

        public b(W5.j source) {
            m.f(source, "source");
            this.f3822r = source;
        }

        private final void h() throws IOException {
            int i6 = this.f3819o;
            int iH = I5.c.H(this.f3822r);
            this.f3820p = iH;
            this.f3817m = iH;
            int iB = I5.c.b(this.f3822r.readByte(), 255);
            this.f3818n = I5.c.b(this.f3822r.readByte(), 255);
            a aVar = g.f3812r;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(d.f3693e.c(true, this.f3819o, this.f3817m, iB, this.f3818n));
            }
            int i7 = this.f3822r.readInt() & ViewDefaults.NUMBER_OF_LINES;
            this.f3819o = i7;
            if (iB == 9) {
                if (i7 != i6) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iB + " != TYPE_CONTINUATION");
            }
        }

        public final int f() {
            return this.f3820p;
        }

        public final void i(int i6) {
            this.f3818n = i6;
        }

        public final void k(int i6) {
            this.f3820p = i6;
        }

        @Override // W5.E
        public long read(C0432h sink, long j6) throws IOException {
            m.f(sink, "sink");
            while (true) {
                int i6 = this.f3820p;
                if (i6 != 0) {
                    long j7 = this.f3822r.read(sink, Math.min(j6, i6));
                    if (j7 == -1) {
                        return -1L;
                    }
                    this.f3820p -= (int) j7;
                    return j7;
                }
                this.f3822r.skip(this.f3821q);
                this.f3821q = 0;
                if ((this.f3818n & 4) != 0) {
                    return -1L;
                }
                h();
            }
        }

        public final void t(int i6) {
            this.f3817m = i6;
        }

        @Override // W5.E
        public F timeout() {
            return this.f3822r.timeout();
        }

        public final void x(int i6) {
            this.f3821q = i6;
        }

        public final void y(int i6) {
            this.f3819o = i6;
        }

        @Override // W5.E, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
