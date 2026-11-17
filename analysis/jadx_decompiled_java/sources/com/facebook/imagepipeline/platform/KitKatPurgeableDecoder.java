package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import com.facebook.react.views.text.TextAttributeProps;
import h1.t;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
@TargetApi(TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR)
/* loaded from: classes.dex */
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {

    /* renamed from: c, reason: collision with root package name */
    private final t f10288c;

    @InterfaceC1818d
    public KitKatPurgeableDecoder(t tVar) {
        this.f10288c = tVar;
    }

    private static void h(byte[] bArr, int i6) {
        bArr[i6] = -1;
        bArr[i6 + 1] = -39;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap c(AbstractC1951a abstractC1951a, BitmapFactory.Options options) {
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) abstractC1951a.V();
        int size = pooledByteBuffer.size();
        AbstractC1951a abstractC1951aA = this.f10288c.a(size);
        try {
            byte[] bArr = (byte[]) abstractC1951aA.V();
            pooledByteBuffer.g(0, bArr, 0, size);
            return (Bitmap) AbstractC1825k.h(BitmapFactory.decodeByteArray(bArr, 0, size, options), "BitmapFactory returned null");
        } finally {
            AbstractC1951a.T(abstractC1951aA);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap d(AbstractC1951a abstractC1951a, int i6, BitmapFactory.Options options) {
        byte[] bArr = DalvikPurgeableDecoder.e(abstractC1951a, i6) ? null : DalvikPurgeableDecoder.f10276b;
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) abstractC1951a.V();
        AbstractC1825k.b(Boolean.valueOf(i6 <= pooledByteBuffer.size()));
        int i7 = i6 + 2;
        AbstractC1951a abstractC1951aA = this.f10288c.a(i7);
        try {
            byte[] bArr2 = (byte[]) abstractC1951aA.V();
            pooledByteBuffer.g(0, bArr2, 0, i6);
            if (bArr != null) {
                h(bArr2, i6);
                i6 = i7;
            }
            Bitmap bitmap = (Bitmap) AbstractC1825k.h(BitmapFactory.decodeByteArray(bArr2, 0, i6, options), "BitmapFactory returned null");
            AbstractC1951a.T(abstractC1951aA);
            return bitmap;
        } catch (Throwable th) {
            AbstractC1951a.T(abstractC1951aA);
            throw th;
        }
    }
}
