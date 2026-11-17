package h1;

import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class z implements t0.h {

    /* renamed from: a, reason: collision with root package name */
    private final com.facebook.imagepipeline.memory.d f15510a;

    /* renamed from: b, reason: collision with root package name */
    private final t0.k f15511b;

    public z(com.facebook.imagepipeline.memory.d pool, t0.k pooledByteStreams) {
        kotlin.jvm.internal.m.f(pool, "pool");
        kotlin.jvm.internal.m.f(pooledByteStreams, "pooledByteStreams");
        this.f15510a = pool;
        this.f15511b = pooledByteStreams;
    }

    public final y f(InputStream inputStream, MemoryPooledByteBufferOutputStream outputStream) {
        kotlin.jvm.internal.m.f(inputStream, "inputStream");
        kotlin.jvm.internal.m.f(outputStream, "outputStream");
        this.f15511b.a(inputStream, outputStream);
        return outputStream.f();
    }

    @Override // t0.h
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public y c(InputStream inputStream) throws Throwable {
        kotlin.jvm.internal.m.f(inputStream, "inputStream");
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.f15510a, 0, 2, null);
        try {
            return f(inputStream, memoryPooledByteBufferOutputStream);
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    @Override // t0.h
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public y d(InputStream inputStream, int i6) throws Throwable {
        kotlin.jvm.internal.m.f(inputStream, "inputStream");
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.f15510a, i6);
        try {
            return f(inputStream, memoryPooledByteBufferOutputStream);
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    @Override // t0.h
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public y b(byte[] bytes) throws Throwable {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream = new MemoryPooledByteBufferOutputStream(this.f15510a, bytes.length);
        try {
            try {
                memoryPooledByteBufferOutputStream.write(bytes, 0, bytes.length);
                return memoryPooledByteBufferOutputStream.f();
            } catch (IOException e6) {
                throw q0.p.a(e6);
            }
        } finally {
            memoryPooledByteBufferOutputStream.close();
        }
    }

    @Override // t0.h
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public MemoryPooledByteBufferOutputStream a() {
        return new MemoryPooledByteBufferOutputStream(this.f15510a, 0, 2, null);
    }

    @Override // t0.h
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public MemoryPooledByteBufferOutputStream e(int i6) {
        return new MemoryPooledByteBufferOutputStream(this.f15510a, i6);
    }
}
