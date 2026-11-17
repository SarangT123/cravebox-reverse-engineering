package com.facebook.imagepipeline.memory;

import h1.w;
import h1.y;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import t0.j;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MemoryPooledByteBufferOutputStream extends j {

    /* renamed from: m, reason: collision with root package name */
    private final d f10262m;

    /* renamed from: n, reason: collision with root package name */
    private AbstractC1951a f10263n;

    /* renamed from: o, reason: collision with root package name */
    private int f10264o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class InvalidStreamException extends RuntimeException {
        public InvalidStreamException() {
            super("OutputStream no longer valid");
        }
    }

    public /* synthetic */ MemoryPooledByteBufferOutputStream(d dVar, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, (i7 & 2) != 0 ? dVar.A() : i6);
    }

    private final void h() {
        if (!AbstractC1951a.Z(this.f10263n)) {
            throw new InvalidStreamException();
        }
    }

    @Override // t0.j, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        AbstractC1951a.T(this.f10263n);
        this.f10263n = null;
        this.f10264o = -1;
        super.close();
    }

    public final void i(int i6) throws Throwable {
        h();
        AbstractC1951a abstractC1951a = this.f10263n;
        if (abstractC1951a == null) {
            throw new IllegalStateException("Required value was null.");
        }
        m.c(abstractC1951a);
        if (i6 <= ((w) abstractC1951a.V()).f()) {
            return;
        }
        Object obj = this.f10262m.get(i6);
        m.e(obj, "get(...)");
        w wVar = (w) obj;
        AbstractC1951a abstractC1951a2 = this.f10263n;
        if (abstractC1951a2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        m.c(abstractC1951a2);
        ((w) abstractC1951a2.V()).k(0, wVar, 0, this.f10264o);
        AbstractC1951a abstractC1951a3 = this.f10263n;
        m.c(abstractC1951a3);
        abstractC1951a3.close();
        this.f10263n = AbstractC1951a.h0(wVar, this.f10262m);
    }

    @Override // t0.j
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public y f() {
        h();
        AbstractC1951a abstractC1951a = this.f10263n;
        if (abstractC1951a != null) {
            return new y(abstractC1951a, this.f10264o);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // t0.j
    public int size() {
        return this.f10264o;
    }

    @Override // java.io.OutputStream
    public void write(int i6) throws IOException {
        write(new byte[]{(byte) i6});
    }

    public MemoryPooledByteBufferOutputStream(d pool, int i6) {
        m.f(pool, "pool");
        if (i6 > 0) {
            this.f10262m = pool;
            this.f10264o = 0;
            this.f10263n = AbstractC1951a.h0(pool.get(i6), pool);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i6, int i7) throws Throwable {
        m.f(buffer, "buffer");
        if (i6 >= 0 && i7 >= 0 && i6 + i7 <= buffer.length) {
            h();
            i(this.f10264o + i7);
            AbstractC1951a abstractC1951a = this.f10263n;
            if (abstractC1951a != null) {
                ((w) abstractC1951a.V()).i(this.f10264o, buffer, i6, i7);
                this.f10264o += i7;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new ArrayIndexOutOfBoundsException("length=" + buffer.length + "; regionStart=" + i6 + "; regionLength=" + i7);
    }
}
