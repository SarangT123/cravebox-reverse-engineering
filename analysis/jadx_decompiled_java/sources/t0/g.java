package t0;

import java.io.IOException;
import java.io.InputStream;
import q0.AbstractC1825k;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g extends InputStream {

    /* renamed from: m, reason: collision with root package name */
    private final InputStream f17324m;

    /* renamed from: n, reason: collision with root package name */
    private final byte[] f17325n;

    /* renamed from: o, reason: collision with root package name */
    private final u0.g f17326o;

    /* renamed from: p, reason: collision with root package name */
    private int f17327p = 0;

    /* renamed from: q, reason: collision with root package name */
    private int f17328q = 0;

    /* renamed from: r, reason: collision with root package name */
    private boolean f17329r = false;

    public g(InputStream inputStream, byte[] bArr, u0.g gVar) {
        this.f17324m = (InputStream) AbstractC1825k.g(inputStream);
        this.f17325n = (byte[]) AbstractC1825k.g(bArr);
        this.f17326o = (u0.g) AbstractC1825k.g(gVar);
    }

    private boolean f() throws IOException {
        if (this.f17328q < this.f17327p) {
            return true;
        }
        int i6 = this.f17324m.read(this.f17325n);
        if (i6 <= 0) {
            return false;
        }
        this.f17327p = i6;
        this.f17328q = 0;
        return true;
    }

    private void h() throws IOException {
        if (this.f17329r) {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        AbstractC1825k.i(this.f17328q <= this.f17327p);
        h();
        return (this.f17327p - this.f17328q) + this.f17324m.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f17329r) {
            return;
        }
        this.f17329r = true;
        this.f17326o.release(this.f17325n);
        super.close();
    }

    protected void finalize() throws Throwable {
        if (!this.f17329r) {
            AbstractC1855a.m("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        AbstractC1825k.i(this.f17328q <= this.f17327p);
        h();
        if (!f()) {
            return -1;
        }
        byte[] bArr = this.f17325n;
        int i6 = this.f17328q;
        this.f17328q = i6 + 1;
        return bArr[i6] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j6) throws IOException {
        AbstractC1825k.i(this.f17328q <= this.f17327p);
        h();
        int i6 = this.f17327p;
        int i7 = this.f17328q;
        long j7 = i6 - i7;
        if (j7 >= j6) {
            this.f17328q = (int) (i7 + j6);
            return j6;
        }
        this.f17328q = i6;
        return j7 + this.f17324m.skip(j6 - j7);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        AbstractC1825k.i(this.f17328q <= this.f17327p);
        h();
        if (!f()) {
            return -1;
        }
        int iMin = Math.min(this.f17327p - this.f17328q, i7);
        System.arraycopy(this.f17325n, this.f17328q, bArr, i6, iMin);
        this.f17328q += iMin;
        return iMin;
    }
}
