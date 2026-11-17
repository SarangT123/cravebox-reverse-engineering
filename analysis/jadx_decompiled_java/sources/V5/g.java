package V5;

import W5.C0432h;
import W5.j;
import W5.k;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import java.util.zip.DataFormatException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements Closeable {

    /* renamed from: A, reason: collision with root package name */
    private final boolean f4918A;

    /* renamed from: B, reason: collision with root package name */
    private final boolean f4919B;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4920m;

    /* renamed from: n, reason: collision with root package name */
    private int f4921n;

    /* renamed from: o, reason: collision with root package name */
    private long f4922o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4923p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4924q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4925r;

    /* renamed from: s, reason: collision with root package name */
    private final C0432h f4926s;

    /* renamed from: t, reason: collision with root package name */
    private final C0432h f4927t;

    /* renamed from: u, reason: collision with root package name */
    private c f4928u;

    /* renamed from: v, reason: collision with root package name */
    private final byte[] f4929v;

    /* renamed from: w, reason: collision with root package name */
    private final C0432h.a f4930w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f4931x;

    /* renamed from: y, reason: collision with root package name */
    private final j f4932y;

    /* renamed from: z, reason: collision with root package name */
    private final a f4933z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a(String str);

        void b(k kVar);

        void d(k kVar);

        void e(k kVar);

        void g(int i6, String str);
    }

    public g(boolean z6, j source, a frameCallback, boolean z7, boolean z8) {
        m.f(source, "source");
        m.f(frameCallback, "frameCallback");
        this.f4931x = z6;
        this.f4932y = source;
        this.f4933z = frameCallback;
        this.f4918A = z7;
        this.f4919B = z8;
        this.f4926s = new C0432h();
        this.f4927t = new C0432h();
        this.f4929v = z6 ? null : new byte[4];
        this.f4930w = z6 ? null : new C0432h.a();
    }

    private final void h() throws ProtocolException, EOFException {
        short s6;
        String strC0;
        long j6 = this.f4922o;
        if (j6 > 0) {
            this.f4932y.k0(this.f4926s, j6);
            if (!this.f4931x) {
                C0432h c0432h = this.f4926s;
                C0432h.a aVar = this.f4930w;
                m.c(aVar);
                c0432h.w0(aVar);
                this.f4930w.k(0L);
                f fVar = f.f4917a;
                C0432h.a aVar2 = this.f4930w;
                byte[] bArr = this.f4929v;
                m.c(bArr);
                fVar.b(aVar2, bArr);
                this.f4930w.close();
            }
        }
        switch (this.f4921n) {
            case 8:
                long size = this.f4926s.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s6 = this.f4926s.readShort();
                    strC0 = this.f4926s.c0();
                    String strA = f.f4917a.a(s6);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s6 = 1005;
                    strC0 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
                this.f4933z.g(s6, strC0);
                this.f4920m = true;
                return;
            case 9:
                this.f4933z.e(this.f4926s.P());
                return;
            case 10:
                this.f4933z.b(this.f4926s.P());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + I5.c.N(this.f4921n));
        }
    }

    private final void i() throws IOException {
        boolean z6;
        if (this.f4920m) {
            throw new IOException("closed");
        }
        long jH = this.f4932y.timeout().h();
        this.f4932y.timeout().b();
        try {
            int iB = I5.c.b(this.f4932y.readByte(), 255);
            this.f4932y.timeout().g(jH, TimeUnit.NANOSECONDS);
            int i6 = iB & 15;
            this.f4921n = i6;
            boolean z7 = (iB & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
            this.f4923p = z7;
            boolean z8 = (iB & 8) != 0;
            this.f4924q = z8;
            if (z8 && !z7) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z9 = (iB & 64) != 0;
            if (i6 == 1 || i6 == 2) {
                if (!z9) {
                    z6 = false;
                } else {
                    if (!this.f4918A) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z6 = true;
                }
                this.f4925r = z6;
            } else if (z9) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iB & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iB & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iB2 = I5.c.b(this.f4932y.readByte(), 255);
            boolean z10 = (iB2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
            if (z10 == this.f4931x) {
                throw new ProtocolException(this.f4931x ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j6 = iB2 & 127;
            this.f4922o = j6;
            if (j6 == 126) {
                this.f4922o = I5.c.c(this.f4932y.readShort(), 65535);
            } else if (j6 == 127) {
                long j7 = this.f4932y.readLong();
                this.f4922o = j7;
                if (j7 < 0) {
                    throw new ProtocolException("Frame length 0x" + I5.c.O(this.f4922o) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f4924q && this.f4922o > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z10) {
                j jVar = this.f4932y;
                byte[] bArr = this.f4929v;
                m.c(bArr);
                jVar.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f4932y.timeout().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void k() throws IOException {
        while (!this.f4920m) {
            long j6 = this.f4922o;
            if (j6 > 0) {
                this.f4932y.k0(this.f4927t, j6);
                if (!this.f4931x) {
                    C0432h c0432h = this.f4927t;
                    C0432h.a aVar = this.f4930w;
                    m.c(aVar);
                    c0432h.w0(aVar);
                    this.f4930w.k(this.f4927t.size() - this.f4922o);
                    f fVar = f.f4917a;
                    C0432h.a aVar2 = this.f4930w;
                    byte[] bArr = this.f4929v;
                    m.c(bArr);
                    fVar.b(aVar2, bArr);
                    this.f4930w.close();
                }
            }
            if (this.f4923p) {
                return;
            }
            x();
            if (this.f4921n != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + I5.c.N(this.f4921n));
            }
        }
        throw new IOException("closed");
    }

    private final void t() throws DataFormatException, IOException {
        int i6 = this.f4921n;
        if (i6 != 1 && i6 != 2) {
            throw new ProtocolException("Unknown opcode: " + I5.c.N(i6));
        }
        k();
        if (this.f4925r) {
            c cVar = this.f4928u;
            if (cVar == null) {
                cVar = new c(this.f4919B);
                this.f4928u = cVar;
            }
            cVar.f(this.f4927t);
        }
        if (i6 == 1) {
            this.f4933z.a(this.f4927t.c0());
        } else {
            this.f4933z.d(this.f4927t.P());
        }
    }

    private final void x() throws IOException {
        while (!this.f4920m) {
            i();
            if (!this.f4924q) {
                return;
            } else {
                h();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c cVar = this.f4928u;
        if (cVar != null) {
            cVar.close();
        }
    }

    public final void f() {
        i();
        if (this.f4924q) {
            h();
        } else {
            t();
        }
    }
}
