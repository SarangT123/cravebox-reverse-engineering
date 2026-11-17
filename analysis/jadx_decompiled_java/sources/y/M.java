package y;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M extends OutputStream {

    /* renamed from: m, reason: collision with root package name */
    private final FileOutputStream f17813m;

    public M(FileOutputStream fileOutputStream) {
        kotlin.jvm.internal.m.f(fileOutputStream, "fileOutputStream");
        this.f17813m = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f17813m.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i6) throws IOException {
        this.f17813m.write(i6);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b6) throws IOException {
        kotlin.jvm.internal.m.f(b6, "b");
        this.f17813m.write(b6);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bytes, int i6, int i7) throws IOException {
        kotlin.jvm.internal.m.f(bytes, "bytes");
        this.f17813m.write(bytes, i6, i7);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
