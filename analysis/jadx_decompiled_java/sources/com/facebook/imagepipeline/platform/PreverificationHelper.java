package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import com.facebook.react.views.text.TextAttributeProps;
import com.facebook.soloader.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@g
/* loaded from: classes.dex */
public final class PreverificationHelper {
    @g
    @TargetApi(TextAttributeProps.TA_KEY_ROLE)
    public final boolean shouldUseHardwareBitmapConfig(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }
}
