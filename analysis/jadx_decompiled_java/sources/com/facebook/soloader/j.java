package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j implements h {

    /* renamed from: m, reason: collision with root package name */
    private InputStream f11070m;

    /* renamed from: n, reason: collision with root package name */
    private final ZipEntry f11071n;

    /* renamed from: o, reason: collision with root package name */
    private final ZipFile f11072o;

    /* renamed from: p, reason: collision with root package name */
    private final long f11073p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f11074q = true;

    /* renamed from: r, reason: collision with root package name */
    private long f11075r = 0;

    public j(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.f11072o = zipFile;
        this.f11071n = zipEntry;
        this.f11073p = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f11070m = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // com.facebook.soloader.h
    public int B(ByteBuffer byteBuffer, long j6) throws IOException {
        if (this.f11070m == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j7 = this.f11073p - j6;
        if (j7 <= 0) {
            return -1;
        }
        int i6 = (int) j7;
        if (iRemaining > i6) {
            iRemaining = i6;
        }
        f(j6);
        if (byteBuffer.hasArray()) {
            this.f11070m.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f11070m.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f11075r += iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f11070m;
        if (inputStream != null) {
            inputStream.close();
            this.f11074q = false;
        }
    }

    public h f(long j6) throws IOException {
        InputStream inputStream = this.f11070m;
        if (inputStream == null) {
            throw new IOException(this.f11071n.getName() + "'s InputStream is null");
        }
        long j7 = this.f11075r;
        if (j6 == j7) {
            return this;
        }
        long j8 = this.f11073p;
        if (j6 > j8) {
            j6 = j8;
        }
        if (j6 >= j7) {
            inputStream.skip(j6 - j7);
        } else {
            inputStream.close();
            InputStream inputStream2 = this.f11072o.getInputStream(this.f11071n);
            this.f11070m = inputStream2;
            if (inputStream2 == null) {
                throw new IOException(this.f11071n.getName() + "'s InputStream is null");
            }
            inputStream2.skip(j6);
        }
        this.f11075r = j6;
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f11074q;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return B(byteBuffer, this.f11075r);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
