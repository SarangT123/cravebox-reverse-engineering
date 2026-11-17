package w0;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2015a extends FilterInputStream {

    /* renamed from: m, reason: collision with root package name */
    private int f17638m;

    /* renamed from: n, reason: collision with root package name */
    private int f17639n;

    public C2015a(InputStream inputStream, int i6) {
        super(inputStream);
        inputStream.getClass();
        if (i6 < 0) {
            throw new IllegalArgumentException("limit must be >= 0");
        }
        this.f17638m = i6;
        this.f17639n = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return Math.min(((FilterInputStream) this).in.available(), this.f17638m);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i6) {
        if (((FilterInputStream) this).in.markSupported()) {
            ((FilterInputStream) this).in.mark(i6);
            this.f17639n = this.f17638m;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.f17638m == 0) {
            return -1;
        }
        int i6 = ((FilterInputStream) this).in.read();
        if (i6 != -1) {
            this.f17638m--;
        }
        return i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        if (this.f17639n == -1) {
            throw new IOException("mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f17638m = this.f17639n;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j6) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(Math.min(j6, this.f17638m));
        this.f17638m = (int) (this.f17638m - jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        int i8 = this.f17638m;
        if (i8 == 0) {
            return -1;
        }
        int i9 = ((FilterInputStream) this).in.read(bArr, i6, Math.min(i7, i8));
        if (i9 > 0) {
            this.f17638m -= i9;
        }
        return i9;
    }
}
