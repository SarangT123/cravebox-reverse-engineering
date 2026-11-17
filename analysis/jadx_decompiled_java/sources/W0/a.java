package W0;

import Z0.C0437a;
import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import h1.InterfaceC1512i;
import kotlin.jvm.internal.m;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends b {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1512i f5039a;

    /* renamed from: b, reason: collision with root package name */
    private final C0437a f5040b;

    public a(InterfaceC1512i bitmapPool, C0437a closeableReferenceFactory) {
        m.f(bitmapPool, "bitmapPool");
        m.f(closeableReferenceFactory, "closeableReferenceFactory");
        this.f5039a = bitmapPool;
        this.f5040b = closeableReferenceFactory;
    }

    @Override // W0.b
    public AbstractC1951a d(int i6, int i7, Bitmap.Config bitmapConfig) {
        m.f(bitmapConfig, "bitmapConfig");
        Bitmap bitmap = (Bitmap) this.f5039a.get(BitmapUtil.getSizeInByteForBitmap(i6, i7, bitmapConfig));
        if (bitmap.getAllocationByteCount() < i6 * i7 * BitmapUtil.getPixelSizeForBitmapConfig(bitmapConfig)) {
            throw new IllegalStateException("Check failed.");
        }
        bitmap.reconfigure(i6, i7, bitmapConfig);
        AbstractC1951a abstractC1951aC = this.f5040b.c(bitmap, this.f5039a);
        m.e(abstractC1951aC, "create(...)");
        return abstractC1951aC;
    }
}
