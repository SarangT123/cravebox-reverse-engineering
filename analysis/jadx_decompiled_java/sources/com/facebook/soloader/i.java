package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i implements h {

    /* renamed from: m, reason: collision with root package name */
    private File f11067m;

    /* renamed from: n, reason: collision with root package name */
    private FileInputStream f11068n;

    /* renamed from: o, reason: collision with root package name */
    private FileChannel f11069o;

    public i(File file) {
        this.f11067m = file;
        f();
    }

    @Override // com.facebook.soloader.h
    public int B(ByteBuffer byteBuffer, long j6) {
        return this.f11069o.read(byteBuffer, j6);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11068n.close();
    }

    public void f() {
        FileInputStream fileInputStream = new FileInputStream(this.f11067m);
        this.f11068n = fileInputStream;
        this.f11069o = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f11069o.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f11069o.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f11069o.write(byteBuffer);
    }
}
