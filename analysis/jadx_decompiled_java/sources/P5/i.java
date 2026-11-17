package P5;

import P5.c;
import W5.C0432h;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private final C0432h f3853m;

    /* renamed from: n, reason: collision with root package name */
    private int f3854n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3855o;

    /* renamed from: p, reason: collision with root package name */
    private final c.b f3856p;

    /* renamed from: q, reason: collision with root package name */
    private final W5.i f3857q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f3858r;

    /* renamed from: t, reason: collision with root package name */
    public static final a f3852t = new a(null);

    /* renamed from: s, reason: collision with root package name */
    private static final Logger f3851s = Logger.getLogger(d.class.getName());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public i(W5.i sink, boolean z6) {
        m.f(sink, "sink");
        this.f3857q = sink;
        this.f3858r = z6;
        C0432h c0432h = new C0432h();
        this.f3853m = c0432h;
        this.f3854n = 16384;
        this.f3856p = new c.b(0, false, c0432h, 3, null);
    }

    private final void W(int i6, long j6) {
        while (j6 > 0) {
            long jMin = Math.min(this.f3854n, j6);
            j6 -= jMin;
            t(i6, (int) jMin, 9, j6 == 0 ? 4 : 0);
            this.f3857q.r(this.f3853m, jMin);
        }
    }

    public final int D() {
        return this.f3854n;
    }

    public final synchronized void F(boolean z6, int i6, int i7) {
        if (this.f3855o) {
            throw new IOException("closed");
        }
        t(0, 8, 6, z6 ? 1 : 0);
        this.f3857q.writeInt(i6);
        this.f3857q.writeInt(i7);
        this.f3857q.flush();
    }

    public final synchronized void M(int i6, int i7, List requestHeaders) {
        m.f(requestHeaders, "requestHeaders");
        if (this.f3855o) {
            throw new IOException("closed");
        }
        this.f3856p.g(requestHeaders);
        long size = this.f3853m.size();
        int iMin = (int) Math.min(this.f3854n - 4, size);
        long j6 = iMin;
        t(i6, iMin + 4, 5, size == j6 ? 4 : 0);
        this.f3857q.writeInt(i7 & ViewDefaults.NUMBER_OF_LINES);
        this.f3857q.r(this.f3853m, j6);
        if (size > j6) {
            W(i6, size - j6);
        }
    }

    public final synchronized void R(int i6, P5.a errorCode) {
        m.f(errorCode, "errorCode");
        if (this.f3855o) {
            throw new IOException("closed");
        }
        if (!(errorCode.e() != -1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        t(i6, 4, 3, 0);
        this.f3857q.writeInt(errorCode.e());
        this.f3857q.flush();
    }

    public final synchronized void T(l settings) {
        try {
            m.f(settings, "settings");
            if (this.f3855o) {
                throw new IOException("closed");
            }
            int i6 = 0;
            t(0, settings.i() * 6, 4, 0);
            while (i6 < 10) {
                if (settings.f(i6)) {
                    this.f3857q.writeShort(i6 != 4 ? i6 != 7 ? i6 : 4 : 3);
                    this.f3857q.writeInt(settings.a(i6));
                }
                i6++;
            }
            this.f3857q.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void V(int i6, long j6) {
        if (this.f3855o) {
            throw new IOException("closed");
        }
        if (!(j6 != 0 && j6 <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j6).toString());
        }
        t(i6, 4, 8, 0);
        this.f3857q.writeInt((int) j6);
        this.f3857q.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f3855o = true;
        this.f3857q.close();
    }

    public final synchronized void f(l peerSettings) {
        try {
            m.f(peerSettings, "peerSettings");
            if (this.f3855o) {
                throw new IOException("closed");
            }
            this.f3854n = peerSettings.e(this.f3854n);
            if (peerSettings.b() != -1) {
                this.f3856p.e(peerSettings.b());
            }
            t(0, 0, 4, 1);
            this.f3857q.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void flush() {
        if (this.f3855o) {
            throw new IOException("closed");
        }
        this.f3857q.flush();
    }

    public final synchronized void h() {
        try {
            if (this.f3855o) {
                throw new IOException("closed");
            }
            if (this.f3858r) {
                Logger logger = f3851s;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(I5.c.q(">> CONNECTION " + d.f3689a.s(), new Object[0]));
                }
                this.f3857q.E(d.f3689a);
                this.f3857q.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i(boolean z6, int i6, C0432h c0432h, int i7) {
        if (this.f3855o) {
            throw new IOException("closed");
        }
        k(i6, z6 ? 1 : 0, c0432h, i7);
    }

    public final void k(int i6, int i7, C0432h c0432h, int i8) {
        t(i6, i8, 0, i7);
        if (i8 > 0) {
            W5.i iVar = this.f3857q;
            m.c(c0432h);
            iVar.r(c0432h, i8);
        }
    }

    public final void t(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        Logger logger = f3851s;
        if (logger.isLoggable(Level.FINE)) {
            i10 = i6;
            i11 = i7;
            i12 = i8;
            i13 = i9;
            logger.fine(d.f3693e.c(false, i10, i11, i12, i13));
        } else {
            i10 = i6;
            i11 = i7;
            i12 = i8;
            i13 = i9;
        }
        if (!(i11 <= this.f3854n)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f3854n + ": " + i11).toString());
        }
        if (!((((int) 2147483648L) & i10) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i10).toString());
        }
        I5.c.Y(this.f3857q, i11);
        this.f3857q.writeByte(i12 & 255);
        this.f3857q.writeByte(i13 & 255);
        this.f3857q.writeInt(Integer.MAX_VALUE & i10);
    }

    public final synchronized void x(int i6, P5.a errorCode, byte[] debugData) {
        try {
            m.f(errorCode, "errorCode");
            m.f(debugData, "debugData");
            if (this.f3855o) {
                throw new IOException("closed");
            }
            boolean z6 = true;
            if (!(errorCode.e() != -1)) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            t(0, debugData.length + 8, 7, 0);
            this.f3857q.writeInt(i6);
            this.f3857q.writeInt(errorCode.e());
            if (debugData.length != 0) {
                z6 = false;
            }
            if (!z6) {
                this.f3857q.write(debugData);
            }
            this.f3857q.flush();
        } finally {
        }
    }

    public final synchronized void y(boolean z6, int i6, List headerBlock) {
        m.f(headerBlock, "headerBlock");
        if (this.f3855o) {
            throw new IOException("closed");
        }
        this.f3856p.g(headerBlock);
        long size = this.f3853m.size();
        long jMin = Math.min(this.f3854n, size);
        int i7 = size == jMin ? 4 : 0;
        if (z6) {
            i7 |= 1;
        }
        t(i6, (int) jMin, 1, i7);
        this.f3857q.r(this.f3853m, jMin);
        if (size > jMin) {
            W(i6, size - jMin);
        }
    }
}
