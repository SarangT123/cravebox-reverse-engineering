package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.media.ExifInterface;
import android.net.Uri;
import android.util.Pair;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import e1.C1435j;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import q0.AbstractC1825k;
import q0.C1821g;
import r0.AbstractC1855a;
import u0.AbstractC1951a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class LocalExifThumbnailProducer implements t0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10353a;

    /* renamed from: b, reason: collision with root package name */
    private final t0.h f10354b;

    /* renamed from: c, reason: collision with root package name */
    private final ContentResolver f10355c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    @com.facebook.soloader.g
    private class Api24Utils {
        ExifInterface a(FileDescriptor fileDescriptor) {
            return new ExifInterface(fileDescriptor);
        }

        private Api24Utils() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends l0 {

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ com.facebook.imagepipeline.request.b f10357r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC0791n interfaceC0791n, f0 f0Var, d0 d0Var, String str, com.facebook.imagepipeline.request.b bVar) {
            super(interfaceC0791n, f0Var, d0Var, str);
            this.f10357r = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void b(C1435j c1435j) {
            C1435j.i(c1435j);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.l0
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map i(C1435j c1435j) {
            return C1821g.of("createdThumbnail", Boolean.toString(c1435j != null));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // o0.f
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public C1435j c() throws IOException {
            ExifInterface exifInterfaceG = LocalExifThumbnailProducer.this.g(this.f10357r.getSourceUri());
            if (exifInterfaceG == null || !exifInterfaceG.hasThumbnail()) {
                return null;
            }
            return LocalExifThumbnailProducer.this.e(LocalExifThumbnailProducer.this.f10354b.b((byte[]) AbstractC1825k.g(exifInterfaceG.getThumbnail())), exifInterfaceG);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ l0 f10359a;

        b(l0 l0Var) {
            this.f10359a = l0Var;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10359a.a();
        }
    }

    public LocalExifThumbnailProducer(Executor executor, t0.h hVar, ContentResolver contentResolver) {
        this.f10353a = executor;
        this.f10354b = hVar;
        this.f10355c = contentResolver;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1435j e(PooledByteBuffer pooledByteBuffer, ExifInterface exifInterface) {
        Pair<Integer, Integer> pairDecodeDimensions = BitmapUtil.decodeDimensions(new t0.i(pooledByteBuffer));
        int iH = h(exifInterface);
        int iIntValue = pairDecodeDimensions != null ? ((Integer) pairDecodeDimensions.first).intValue() : -1;
        int iIntValue2 = pairDecodeDimensions != null ? ((Integer) pairDecodeDimensions.second).intValue() : -1;
        AbstractC1951a abstractC1951aE0 = AbstractC1951a.e0(pooledByteBuffer);
        try {
            C1435j c1435j = new C1435j(abstractC1951aE0);
            AbstractC1951a.T(abstractC1951aE0);
            c1435j.A0(U0.b.f4623b);
            c1435j.B0(iH);
            c1435j.E0(iIntValue);
            c1435j.z0(iIntValue2);
            return c1435j;
        } catch (Throwable th) {
            AbstractC1951a.T(abstractC1951aE0);
            throw th;
        }
    }

    private int h(ExifInterface exifInterface) {
        return JfifUtil.getAutoRotateAngleFromOrientation(Integer.parseInt((String) AbstractC1825k.g(exifInterface.getAttribute("Orientation"))));
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        f0 f0VarV = d0Var.V();
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        d0Var.x("local", "exif");
        a aVar = new a(interfaceC0791n, f0VarV, d0Var, "LocalExifThumbnailProducer", bVarI);
        d0Var.k(new b(aVar));
        this.f10353a.execute(aVar);
    }

    @Override // com.facebook.imagepipeline.producers.t0
    public boolean b(Y0.g gVar) {
        return u0.b(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, gVar);
    }

    boolean f(String str) {
        if (str == null) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.canRead();
    }

    ExifInterface g(Uri uri) throws IOException {
        String strE = AbstractC2084e.e(this.f10355c, uri);
        if (strE == null) {
            return null;
        }
        try {
        } catch (IOException unused) {
        } catch (StackOverflowError unused2) {
            AbstractC1855a.i(LocalExifThumbnailProducer.class, "StackOverflowError in ExifInterface constructor");
        }
        if (f(strE)) {
            return new ExifInterface(strE);
        }
        AssetFileDescriptor assetFileDescriptorA = AbstractC2084e.a(this.f10355c, uri);
        if (assetFileDescriptorA != null) {
            ExifInterface exifInterfaceA = new Api24Utils().a(assetFileDescriptorA.getFileDescriptor());
            assetFileDescriptorA.close();
            return exifInterfaceA;
        }
        return null;
    }
}
