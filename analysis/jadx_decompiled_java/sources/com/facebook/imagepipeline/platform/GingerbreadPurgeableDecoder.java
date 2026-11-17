package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.MemoryFile;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import q0.AbstractC1815a;
import q0.AbstractC1816b;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;
import q0.p;
import t0.i;
import u0.AbstractC1951a;
import w0.C2015a;
import z0.AbstractC2139b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class GingerbreadPurgeableDecoder extends DalvikPurgeableDecoder {

    /* renamed from: c, reason: collision with root package name */
    private static Method f10287c;

    @InterfaceC1818d
    public GingerbreadPurgeableDecoder() {
        AbstractC2139b.i();
    }

    private static MemoryFile h(AbstractC1951a abstractC1951a, int i6, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        C2015a c2015a;
        i iVar;
        i iVar2 = null;
        OutputStream outputStream2 = null;
        MemoryFile memoryFile = new MemoryFile(null, (bArr == null ? 0 : bArr.length) + i6);
        memoryFile.allowPurging(false);
        try {
            iVar = new i((PooledByteBuffer) abstractC1951a.V());
            try {
                c2015a = new C2015a(iVar, i6);
            } catch (Throwable th) {
                th = th;
                outputStream = null;
                c2015a = null;
            }
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
            c2015a = null;
        }
        try {
            outputStream2 = memoryFile.getOutputStream();
            AbstractC1815a.a(c2015a, outputStream2);
            if (bArr != null) {
                memoryFile.writeBytes(bArr, 0, i6, bArr.length);
            }
            AbstractC1951a.T(abstractC1951a);
            AbstractC1816b.b(iVar);
            AbstractC1816b.b(c2015a);
            AbstractC1816b.a(outputStream2, true);
            return memoryFile;
        } catch (Throwable th3) {
            th = th3;
            outputStream = outputStream2;
            iVar2 = iVar;
            AbstractC1951a.T(abstractC1951a);
            AbstractC1816b.b(iVar2);
            AbstractC1816b.b(c2015a);
            AbstractC1816b.a(outputStream, true);
            throw th;
        }
    }

    private Bitmap i(AbstractC1951a abstractC1951a, int i6, byte[] bArr, BitmapFactory.Options options) {
        MemoryFile memoryFileH = null;
        try {
            try {
                memoryFileH = h(abstractC1951a, i6, bArr);
                k(memoryFileH);
                throw new IllegalStateException("WebpBitmapFactory is null");
            } catch (IOException e6) {
                throw p.a(e6);
            }
        } catch (Throwable th) {
            if (memoryFileH != null) {
                memoryFileH.close();
            }
            throw th;
        }
    }

    private synchronized Method j() {
        if (f10287c == null) {
            try {
                f10287c = MemoryFile.class.getDeclaredMethod("getFileDescriptor", null);
            } catch (Exception e6) {
                throw p.a(e6);
            }
        }
        return f10287c;
    }

    private FileDescriptor k(MemoryFile memoryFile) {
        try {
            return (FileDescriptor) AbstractC1825k.g(j().invoke(memoryFile, null));
        } catch (Exception e6) {
            throw p.a(e6);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap c(AbstractC1951a abstractC1951a, BitmapFactory.Options options) {
        return i(abstractC1951a, ((PooledByteBuffer) abstractC1951a.V()).size(), null, options);
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap d(AbstractC1951a abstractC1951a, int i6, BitmapFactory.Options options) {
        return i(abstractC1951a, i6, DalvikPurgeableDecoder.e(abstractC1951a, i6) ? null : DalvikPurgeableDecoder.f10276b, options);
    }
}
