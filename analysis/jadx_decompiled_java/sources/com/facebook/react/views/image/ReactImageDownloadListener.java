package com.facebook.react.views.image;

import J0.d;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactImageDownloadListener<INFO> extends g implements d {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_LEVEL = 10000;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ReactImageDownloadListener() {
        super(new EmptyDrawable());
    }

    @Override // J0.d
    public void onFailure(String id, Throwable throwable) {
        m.f(id, "id");
        m.f(throwable, "throwable");
    }

    @Override // J0.d
    public void onFinalImageSet(String id, INFO info, Animatable animatable) {
        m.f(id, "id");
    }

    @Override // J0.d
    public void onIntermediateImageFailed(String id, Throwable throwable) {
        m.f(id, "id");
        m.f(throwable, "throwable");
    }

    @Override // J0.d
    public void onIntermediateImageSet(String id, INFO info) {
        m.f(id, "id");
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        onProgressChange(i6, MAX_LEVEL);
        return super.onLevelChange(i6);
    }

    @Override // J0.d
    public void onRelease(String id) {
        m.f(id, "id");
    }

    @Override // J0.d
    public void onSubmit(String id, Object obj) {
        m.f(id, "id");
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class EmptyDrawable extends Drawable {
        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            m.f(canvas, "canvas");
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i6) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }

    public void onProgressChange(int i6, int i7) {
    }
}
