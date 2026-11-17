package i1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imageutils.BitmapUtil;
import h1.InterfaceC1512i;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends AbstractC1576c {

    /* renamed from: h, reason: collision with root package name */
    private final h f15773h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC1512i bitmapPool, r.d decodeBuffers, h platformDecoderOptions) {
        super(bitmapPool, decodeBuffers, platformDecoderOptions);
        m.f(bitmapPool, "bitmapPool");
        m.f(decodeBuffers, "decodeBuffers");
        m.f(platformDecoderOptions, "platformDecoderOptions");
        this.f15773h = platformDecoderOptions;
    }

    @Override // i1.AbstractC1576c
    public int d(int i6, int i7, BitmapFactory.Options options) {
        m.f(options, "options");
        Bitmap.Config config = options.outConfig;
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return BitmapUtil.getSizeInByteForBitmap(i6, i7, config);
    }
}
