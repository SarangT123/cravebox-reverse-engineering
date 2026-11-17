package t0;

import com.facebook.common.memory.PooledByteBuffer;
import java.io.InputStream;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i extends InputStream {

    /* renamed from: m, reason: collision with root package name */
    final PooledByteBuffer f17330m;

    /* renamed from: n, reason: collision with root package name */
    int f17331n;

    /* renamed from: o, reason: collision with root package name */
    int f17332o;

    public i(PooledByteBuffer pooledByteBuffer) {
        AbstractC1825k.b(Boolean.valueOf(!pooledByteBuffer.isClosed()));
        this.f17330m = (PooledByteBuffer) AbstractC1825k.g(pooledByteBuffer);
        this.f17331n = 0;
        this.f17332o = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f17330m.size() - this.f17331n;
    }

    @Override // java.io.InputStream
    public void mark(int i6) {
        this.f17332o = this.f17331n;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        PooledByteBuffer pooledByteBuffer = this.f17330m;
        int i6 = this.f17331n;
        this.f17331n = i6 + 1;
        return pooledByteBuffer.d(i6) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f17331n = this.f17332o;
    }

    @Override // java.io.InputStream
    public long skip(long j6) {
        AbstractC1825k.b(Boolean.valueOf(j6 >= 0));
        int iMin = Math.min((int) j6, available());
        this.f17331n += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i6, int i7) {
        if (i6 >= 0 && i7 >= 0 && i6 + i7 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i7 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i7);
            this.f17330m.g(this.f17331n, bArr, i6, iMin);
            this.f17331n += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i6 + "; regionLength=" + i7);
    }
}
