package com.facebook.imagepipeline.memory;

import android.util.Log;
import h1.w;
import h1.x;
import java.io.Closeable;
import java.nio.ByteBuffer;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;
import z1.AbstractC2140a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class NativeMemoryChunk implements w, Closeable {

    /* renamed from: m, reason: collision with root package name */
    private final long f10265m;

    /* renamed from: n, reason: collision with root package name */
    private final int f10266n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f10267o;

    static {
        AbstractC2140a.d("imagepipeline");
    }

    public NativeMemoryChunk(int i6) {
        AbstractC1825k.b(Boolean.valueOf(i6 > 0));
        this.f10266n = i6;
        this.f10265m = nativeAllocate(i6);
        this.f10267o = false;
    }

    @InterfaceC1818d
    private static native long nativeAllocate(int i6);

    @InterfaceC1818d
    private static native void nativeCopyFromByteArray(long j6, byte[] bArr, int i6, int i7);

    @InterfaceC1818d
    private static native void nativeCopyToByteArray(long j6, byte[] bArr, int i6, int i7);

    @InterfaceC1818d
    private static native void nativeFree(long j6);

    @InterfaceC1818d
    private static native void nativeMemcpy(long j6, long j7, int i6);

    @InterfaceC1818d
    private static native byte nativeReadByte(long j6);

    private void y(int i6, w wVar, int i7, int i8) {
        if (!(wVar instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.i(!wVar.isClosed());
        x.b(i6, wVar.f(), i7, i8, this.f10266n);
        nativeMemcpy(wVar.x() + i7, this.f10265m + i6, i8);
    }

    @Override // h1.w, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.f10267o) {
            this.f10267o = true;
            nativeFree(this.f10265m);
        }
    }

    @Override // h1.w
    public synchronized byte d(int i6) {
        boolean z6 = true;
        AbstractC1825k.i(!isClosed());
        AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
        if (i6 >= this.f10266n) {
            z6 = false;
        }
        AbstractC1825k.b(Boolean.valueOf(z6));
        return nativeReadByte(this.f10265m + i6);
    }

    @Override // h1.w
    public int f() {
        return this.f10266n;
    }

    protected void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        Log.w("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // h1.w
    public synchronized int g(int i6, byte[] bArr, int i7, int i8) {
        int iA;
        AbstractC1825k.g(bArr);
        AbstractC1825k.i(!isClosed());
        iA = x.a(i6, i8, this.f10266n);
        x.b(i6, bArr.length, i7, iA, this.f10266n);
        nativeCopyToByteArray(this.f10265m + i6, bArr, i7, iA);
        return iA;
    }

    @Override // h1.w
    public long h() {
        return this.f10265m;
    }

    @Override // h1.w
    public synchronized int i(int i6, byte[] bArr, int i7, int i8) {
        int iA;
        AbstractC1825k.g(bArr);
        AbstractC1825k.i(!isClosed());
        iA = x.a(i6, i8, this.f10266n);
        x.b(i6, bArr.length, i7, iA, this.f10266n);
        nativeCopyFromByteArray(this.f10265m + i6, bArr, i7, iA);
        return iA;
    }

    @Override // h1.w
    public synchronized boolean isClosed() {
        return this.f10267o;
    }

    @Override // h1.w
    public void k(int i6, w wVar, int i7, int i8) {
        AbstractC1825k.g(wVar);
        if (wVar.h() == h()) {
            Log.w("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(wVar)) + " which share the same address " + Long.toHexString(this.f10265m));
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
        return null;
    }

    @Override // h1.w
    public long x() {
        return this.f10265m;
    }

    public NativeMemoryChunk() {
        this.f10266n = 0;
        this.f10265m = 0L;
        this.f10267o = true;
    }
}
