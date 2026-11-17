package h1;

import com.facebook.common.memory.PooledByteBuffer;
import q0.AbstractC1825k;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class y implements PooledByteBuffer {

    /* renamed from: m, reason: collision with root package name */
    private final int f15508m;

    /* renamed from: n, reason: collision with root package name */
    AbstractC1951a f15509n;

    public y(AbstractC1951a abstractC1951a, int i6) {
        AbstractC1825k.g(abstractC1951a);
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0 && i6 <= ((w) abstractC1951a.V()).f()));
        this.f15509n = abstractC1951a.clone();
        this.f15508m = i6;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        AbstractC1951a.T(this.f15509n);
        this.f15509n = null;
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized byte d(int i6) {
        f();
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        AbstractC1825k.b(Boolean.valueOf(i6 < this.f15508m));
        AbstractC1825k.g(this.f15509n);
        return ((w) this.f15509n.V()).d(i6);
    }

    synchronized void f() {
        if (isClosed()) {
            throw new PooledByteBuffer.ClosedException();
        }
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized int g(int i6, byte[] bArr, int i7, int i8) {
        f();
        AbstractC1825k.b(Boolean.valueOf(i6 + i8 <= this.f15508m));
        AbstractC1825k.g(this.f15509n);
        return ((w) this.f15509n.V()).g(i6, bArr, i7, i8);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized boolean isClosed() {
        return !AbstractC1951a.Z(this.f15509n);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized int size() {
        f();
        return this.f15508m;
    }
}
