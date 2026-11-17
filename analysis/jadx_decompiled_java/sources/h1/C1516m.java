package h1;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1516m implements w, Closeable {

    /* renamed from: m, reason: collision with root package name */
    private ByteBuffer f15490m;

    /* renamed from: n, reason: collision with root package name */
    private final int f15491n;

    /* renamed from: o, reason: collision with root package name */
    private final long f15492o = System.identityHashCode(this);

    public C1516m(int i6) {
        this.f15490m = ByteBuffer.allocateDirect(i6);
        this.f15491n = i6;
    }

    private void y(int i6, w wVar, int i7, int i8) {
        if (!(wVar instanceof C1516m)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.i(!wVar.isClosed());
        AbstractC1825k.g(this.f15490m);
        x.b(i6, wVar.f(), i7, i8, this.f15491n);
        this.f15490m.position(i6);
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC1825k.g(wVar.t());
        byteBuffer.position(i7);
        byte[] bArr = new byte[i8];
        this.f15490m.get(bArr, 0, i8);
        byteBuffer.put(bArr, 0, i8);
    }

    @Override // h1.w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f15490m = null;
    }

    @Override // h1.w
    public synchronized byte d(int i6) {
        boolean z6 = true;
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        if (i6 >= this.f15491n) {
            z6 = false;
        }
        AbstractC1825k.b(Boolean.valueOf(z6));
        AbstractC1825k.g(this.f15490m);
        return this.f15490m.get(i6);
    }

    @Override // h1.w
    public int f() {
        return this.f15491n;
    }

    @Override // h1.w
    public synchronized int g(int i6, byte[] bArr, int i7, int i8) {
        int iA;
        AbstractC1825k.g(bArr);
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.g(this.f15490m);
        iA = x.a(i6, i8, this.f15491n);
        x.b(i6, bArr.length, i7, iA, this.f15491n);
        this.f15490m.position(i6);
        this.f15490m.get(bArr, i7, iA);
        return iA;
    }

    @Override // h1.w
    public long h() {
        return this.f15492o;
    }

    @Override // h1.w
    public synchronized int i(int i6, byte[] bArr, int i7, int i8) {
        int iA;
        AbstractC1825k.g(bArr);
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.g(this.f15490m);
        iA = x.a(i6, i8, this.f15491n);
        x.b(i6, bArr.length, i7, iA, this.f15491n);
        this.f15490m.position(i6);
        this.f15490m.put(bArr, i7, iA);
        return iA;
    }

    @Override // h1.w
    public synchronized boolean isClosed() {
        return this.f15490m == null;
    }

    @Override // h1.w
    public void k(int i6, w wVar, int i7, int i8) {
        AbstractC1825k.g(wVar);
        if (wVar.h() == h()) {
            Log.w("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(h()) + " to BufferMemoryChunk " + Long.toHexString(wVar.h()) + " which are the same ");
            AbstractC1825k.b(Boolean.FALSE);
        }
        if (wVar.h() < h()) {
            synchronized (wVar) {
                synchronized (this) {
                    y(i6, wVar, i7, i8);
                }
            }
        } else {
            synchronized (this) {
                synchronized (wVar) {
                    y(i6, wVar, i7, i8);
                }
            }
        }
    }

    @Override // h1.w
    public synchronized ByteBuffer t() {
        return this.f15490m;
    }

    @Override // h1.w
    public long x() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }
}
