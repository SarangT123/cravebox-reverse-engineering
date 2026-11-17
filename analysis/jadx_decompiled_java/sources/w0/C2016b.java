package w0;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2016b extends FilterInputStream {

    /* renamed from: m, reason: collision with root package name */
    private final byte[] f17640m;

    /* renamed from: n, reason: collision with root package name */
    private int f17641n;

    /* renamed from: o, reason: collision with root package name */
    private int f17642o;

    public C2016b(InputStream inputStream, byte[] bArr) {
        super(inputStream);
        inputStream.getClass();
        bArr.getClass();
        this.f17640m = bArr;
    }

    private int f() {
        int i6 = this.f17641n;
        byte[] bArr = this.f17640m;
        if (i6 >= bArr.length) {
            return -1;
        }
        this.f17641n = i6 + 1;
        return bArr[i6] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i6) {
        if (((FilterInputStream) this).in.markSupported()) {
            super.mark(i6);
            this.f17642o = this.f17641n;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i6 = ((FilterInputStream) this).in.read();
        return i6 != -1 ? i6 : f();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("mark is not supported");
        }
        ((FilterInputStream) this).in.reset();
        this.f17641n = this.f17642o;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        int i8 = ((FilterInputStream) this).in.read(bArr, i6, i7);
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        if (i7 == 0) {
            return 0;
        }
        while (i9 < i7) {
            int iF = f();
            if (iF == -1) {
                break;
            }
            bArr[i6 + i9] = (byte) iF;
            i9++;
        }
        if (i9 > 0) {
            return i9;
        }
        return -1;
    }
}
