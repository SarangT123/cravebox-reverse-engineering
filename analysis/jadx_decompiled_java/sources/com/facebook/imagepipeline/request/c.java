package com.facebook.imagepipeline.request;

import android.graphics.Bitmap;
import k0.d;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface c {
    String getName();

    d getPostprocessorCacheKey();

    AbstractC1951a process(Bitmap bitmap, W0.b bVar);
}
