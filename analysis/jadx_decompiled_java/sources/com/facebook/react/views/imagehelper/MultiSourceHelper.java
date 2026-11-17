package com.facebook.react.views.imagehelper;

import Z0.C0455t;
import Z0.y;
import com.facebook.react.modules.fresco.ImageCacheControl;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MultiSourceHelper {
    public static final MultiSourceHelper INSTANCE = new MultiSourceHelper();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class MultiSourceResult {
        public final ImageSource bestResult;
        public final ImageSource bestResultInCache;

        public MultiSourceResult(ImageSource imageSource, ImageSource imageSource2) {
            this.bestResult = imageSource;
            this.bestResultInCache = imageSource2;
        }
    }

    private MultiSourceHelper() {
    }

    public static final MultiSourceResult getBestSourceForSize(int i6, int i7, List<? extends ImageSource> sources) {
        m.f(sources, "sources");
        return getBestSourceForSize(i6, i7, sources, 1.0d);
    }

    public static final MultiSourceResult getBestSourceForSize(int i6, int i7, List<? extends ImageSource> sources, double d6) {
        m.f(sources, "sources");
        if (sources.isEmpty()) {
            return new MultiSourceResult(null, null);
        }
        if (sources.size() == 1) {
            return new MultiSourceResult(sources.get(0), null);
        }
        if (i6 <= 0 || i7 <= 0) {
            return new MultiSourceResult(null, null);
        }
        C0455t c0455tJ = y.l().j();
        m.e(c0455tJ, "getImagePipeline(...)");
        double d7 = i6 * i7 * d6;
        double d8 = Double.MAX_VALUE;
        double d9 = Double.MAX_VALUE;
        ImageSource imageSource = null;
        ImageSource imageSource2 = null;
        for (ImageSource imageSource3 : sources) {
            double dAbs = Math.abs(1.0d - (imageSource3.getSize() / d7));
            if (dAbs < d8) {
                imageSource2 = imageSource3;
                d8 = dAbs;
            }
            if (dAbs < d9 && imageSource3.getCacheControl() != ImageCacheControl.RELOAD && (c0455tJ.r(imageSource3.getUri()) || c0455tJ.s(imageSource3.getUri()))) {
                imageSource = imageSource3;
                d9 = dAbs;
            }
        }
        return new MultiSourceResult(imageSource2, (imageSource == null || imageSource2 == null || !m.b(imageSource.getSource(), imageSource2.getSource())) ? imageSource : null);
    }
}
