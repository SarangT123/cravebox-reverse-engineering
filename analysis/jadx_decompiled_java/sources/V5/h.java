package V5;

import W5.C0432h;
import W5.i;
import W5.k;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private final C0432h f4934m;

    /* renamed from: n, reason: collision with root package name */
    private final C0432h f4935n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4936o;

    /* renamed from: p, reason: collision with root package name */
    private a f4937p;

    /* renamed from: q, reason: collision with root package name */
    private final byte[] f4938q;

    /* renamed from: r, reason: collision with root package name */
    private final C0432h.a f4939r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f4940s;

    /* renamed from: t, reason: collision with root package name */
    private final i f4941t;

    /* renamed from: u, reason: collision with root package name */
    private final Random f4942u;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f4943v;

    /* renamed from: w, reason: collision with root package name */
    private final boolean f4944w;

    /* renamed from: x, reason: collision with root package name */
    private final long f4945x;

    public h(boolean z6, i sink, Random random, boolean z7, boolean z8, long j6) {
        m.f(sink, "sink");
        m.f(random, "random");
        this.f4940s = z6;
        this.f4941t = sink;
        this.f4942u = random;
        this.f4943v = z7;
        this.f4944w = z8;
        this.f4945x = j6;
        this.f4934m = new C0432h();
        this.f4935n = sink.c();
        this.f4938q = z6 ? new byte[4] : null;
        this.f4939r = z6 ? new C0432h.a() : null;
    }

    private final void h(int i6, k kVar) throws IOException {
        if (this.f4936o) {
            throw new IOException("closed");
        }
        int iC = kVar.C();
        if (!(((long) iC) <= 125)) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f4935n.writeByte(i6 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        if (this.f4940s) {
            this.f4935n.writeByte(iC | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            Random random = this.f4942u;
            byte[] bArr = this.f4938q;
            m.c(bArr);
            random.nextBytes(bArr);
            this.f4935n.write(this.f4938q);
            if (iC > 0) {
                long size = this.f4935n.size();
                this.f4935n.E(kVar);
                C0432h c0432h = this.f4935n;
                C0432h.a aVar = this.f4939r;
                m.c(aVar);
                c0432h.w0(aVar);
                this.f4939r.k(size);
                f.f4917a.b(this.f4939r, this.f4938q);
                this.f4939r.close();
            }
        } else {
            this.f4935n.writeByte(iC);
            this.f4935n.E(kVar);
        }
        this.f4941t.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        a aVar = this.f4937p;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void f(int i6, k kVar) {
        k kVarP = k.f5305q;
        if (i6 != 0 || kVar != null) {
            if (i6 != 0) {
                f.f4917a.c(i6);
            }
            C0432h c0432h = new C0432h();
            c0432h.writeShort(i6);
            if (kVar != null) {
                c0432h.E(kVar);
            }
            kVarP = c0432h.P();
        }
        try {
            h(8, kVarP);
        } finally {
            this.f4936o = true;
        }
    }

    public final void i(int i6, k data) throws IOException {
        m.f(data, "data");
        if (this.f4936o) {
            throw new IOException("closed");
        }
        this.f4934m.E(data);
        int i7 = i6 | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        if (this.f4943v && data.C() >= this.f4945x) {
            a aVar = this.f4937p;
            if (aVar == null) {
                aVar = new a(this.f4944w);
                this.f4937p = aVar;
            }
            aVar.f(this.f4934m);
            i7 = i6 | JfifUtil.MARKER_SOFn;
        }
        long size = this.f4934m.size();
        this.f4935n.writeByte(i7);
        int i8 = this.f4940s ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0;
        if (size <= 125) {
            this.f4935n.writeByte(i8 | ((int) size));
        } else if (size <= 65535) {
            this.f4935n.writeByte(i8 | 126);
            this.f4935n.writeShort((int) size);
        } else {
            this.f4935n.writeByte(i8 | 127);
            this.f4935n.N0(size);
        }
        if (this.f4940s) {
            Random random = this.f4942u;
            byte[] bArr = this.f4938q;
            m.c(bArr);
            random.nextBytes(bArr);
            this.f4935n.write(this.f4938q);
            if (size > 0) {
                C0432h c0432h = this.f4934m;
                C0432h.a aVar2 = this.f4939r;
                m.c(aVar2);
                c0432h.w0(aVar2);
                this.f4939r.k(0L);
                f.f4917a.b(this.f4939r, this.f4938q);
                this.f4939r.close();
            }
        }
        this.f4935n.r(this.f4934m, size);
        this.f4941t.n();
    }

    public final void k(k payload) {
        m.f(payload, "payload");
        h(9, payload);
    }

    public final void t(k payload) throws IOException {
        m.f(payload, "payload");
        h(10, payload);
    }
}
