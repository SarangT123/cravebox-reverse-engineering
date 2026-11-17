package h1;

import android.os.SharedMemory;
import android.system.ErrnoException;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1509f implements w, Closeable {

    /* renamed from: m, reason: collision with root package name */
    private SharedMemory f15469m;

    /* renamed from: n, reason: collision with root package name */
    private ByteBuffer f15470n;

    /* renamed from: o, reason: collision with root package name */
    private final long f15471o;

    public C1509f(int i6) throws ErrnoException {
        AbstractC1825k.b(Boolean.valueOf(i6 > 0));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i6);
            this.f15469m = sharedMemoryCreate;
            this.f15470n = sharedMemoryCreate.mapReadWrite();
            this.f15471o = System.identityHashCode(this);
        } catch (ErrnoException e6) {
            throw new RuntimeException("Fail to create AshmemMemory", e6);
        }
    }

    private void y(int i6, w wVar, int i7, int i8) {
        if (!(wVar instanceof C1509f)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.i(!wVar.isClosed());
        AbstractC1825k.g(this.f15470n);
        AbstractC1825k.g(wVar.t());
        x.b(i6, wVar.f(), i7, i8, f());
        this.f15470n.position(i6);
        wVar.t().position(i7);
        byte[] bArr = new byte[i8];
        this.f15470n.get(bArr, 0, i8);
        wVar.t().put(bArr, 0, i8);
    }

    @Override // h1.w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f15469m;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f15470n;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f15470n = null;
                this.f15469m = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // h1.w
    public synchronized byte d(int i6) {
        boolean z6 = true;
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        if (i6 >= f()) {
            z6 = false;
        }
        AbstractC1825k.b(Boolean.valueOf(z6));
        AbstractC1825k.g(this.f15470n);
        return this.f15470n.get(i6);
    }

    @Override // h1.w
    public int f() {
        AbstractC1825k.g(this.f15469m);
        return this.f15469m.getSize();
    }

    @Override // h1.w
    public synchronized int g(int i6, byte[] bArr, int i7, int i8) {
        int iA;
        AbstractC1825k.g(bArr);
        AbstractC1825k.g(this.f15470n);
        iA = x.a(i6, i8, f());
        x.b(i6, bArr.length, i7, iA, f());
        this.f15470n.position(i6);
        this.f15470n.get(bArr, i7, iA);
        return iA;
    }

    @Override // h1.w
    public long h() {
        return this.f15471o;
    }

    @Override // h1.w
    public synchronized int i(int i6, byte[] bArr, int i7, int i8) {
        int iA;
        AbstractC1825k.g(bArr);
        AbstractC1825k.g(this.f15470n);
        iA = x.a(i6, i8, f());
        x.b(i6, bArr.length, i7, iA, f());
        this.f15470n.position(i6);
        this.f15470n.put(bArr, i7, iA);
        return iA;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x000e  */
    @Override // h1.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean isClosed() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.nio.ByteBuffer r0 = r1.f15470n     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            android.os.SharedMemory r0 = r1.f15469m     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto La
            goto Le
        La:
            r0 = 0
            goto Lf
        Lc:
            r0 = move-exception
            goto L11
        Le:
            r0 = 1
        Lf:
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lc
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C1509f.isClosed():boolean");
    }

    @Override // h1.w
    public void k(int i6, w wVar, int i7, int i8) {
        AbstractC1825k.g(wVar);
        if (wVar.h() == h()) {
            Log.w("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(h()) + " to AshmemMemoryChunk " + Long.toHexString(wVar.h()) + " which are the same ");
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
    public ByteBuffer t() {
        return this.f15470n;
    }

    @Override // h1.w
    public long x() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }
}
