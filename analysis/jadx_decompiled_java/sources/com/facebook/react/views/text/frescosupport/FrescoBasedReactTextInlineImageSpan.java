package com.facebook.react.views.text.frescosupport;

import J0.b;
import M0.a;
import android.content.res.Resources;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.fresco.ReactNetworkImageRequest;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.w;
import com.facebook.react.uimanager.x;
import com.facebook.react.views.image.ImageResizeMode;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FrescoBasedReactTextInlineImageSpan extends TextInlineImageSpan {
    private final int _height;
    private final Uri _uri;
    private final int _width;
    private final Object callerContext;
    private Drawable drawable;
    private final b draweeControllerBuilder;
    private final com.facebook.drawee.view.b draweeHolder;
    private final ReadableMap headers;
    private final String resizeMode;
    private TextView textView;
    private final int tintColor;

    public FrescoBasedReactTextInlineImageSpan(Resources resources, int i6, int i7, int i8, Uri EMPTY, ReadableMap readableMap, b draweeControllerBuilder, Object obj, String str) {
        m.f(resources, "resources");
        m.f(draweeControllerBuilder, "draweeControllerBuilder");
        this.tintColor = i8;
        this.headers = readableMap;
        this.draweeControllerBuilder = draweeControllerBuilder;
        this.callerContext = obj;
        this.resizeMode = str;
        if (EMPTY == null) {
            EMPTY = Uri.EMPTY;
            m.e(EMPTY, "EMPTY");
        }
        this._uri = EMPTY;
        this._width = (int) PixelUtil.toPixelFromDIP(i7);
        this._height = (int) PixelUtil.toPixelFromDIP(i6);
        this.draweeHolder = new com.facebook.drawee.view.b(M0.b.u(resources).a());
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int i6, int i7, float f6, int i8, int i9, int i10, Paint paint) {
        m.f(canvas, "canvas");
        m.f(text, "text");
        m.f(paint, "paint");
        if (getDrawable() == null) {
            ImageRequestBuilder imageRequestBuilderX = ImageRequestBuilder.x(this._uri);
            ReactNetworkImageRequest.Companion companion = ReactNetworkImageRequest.Companion;
            m.c(imageRequestBuilderX);
            ReactNetworkImageRequest reactNetworkImageRequestFromBuilderWithHeaders$default = ReactNetworkImageRequest.Companion.fromBuilderWithHeaders$default(companion, imageRequestBuilderX, this.headers, null, 4, null);
            ((a) this.draweeHolder.g()).t(ImageResizeMode.toScaleType(this.resizeMode));
            this.draweeControllerBuilder.x();
            this.draweeControllerBuilder.D(this.draweeHolder.e());
            Object obj = this.callerContext;
            if (obj != null) {
                m.e(this.draweeControllerBuilder.z(obj), "setCallerContext(...)");
            }
            this.draweeControllerBuilder.B(reactNetworkImageRequestFromBuilderWithHeaders$default);
            J0.a aVarA = this.draweeControllerBuilder.a();
            m.e(aVarA, "build(...)");
            this.draweeHolder.p(aVarA);
            this.draweeControllerBuilder.x();
            Drawable drawableH = this.draweeHolder.h();
            if (drawableH == null) {
                throw new IllegalStateException("Required value was null.");
            }
            drawableH.setBounds(0, 0, this._width, this._height);
            if (this.tintColor != 0) {
                if (Build.VERSION.SDK_INT >= 29) {
                    x.a();
                    drawableH.setColorFilter(w.a(this.tintColor, BlendMode.SRC_IN));
                } else {
                    drawableH.setColorFilter(new PorterDuffColorFilter(this.tintColor, PorterDuff.Mode.SRC_IN));
                }
            }
            drawableH.setCallback(this.textView);
            this.drawable = drawableH;
        }
        canvas.save();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            throw new IllegalStateException("Required value was null.");
        }
        canvas.translate(f6, ((i9 + ((int) paint.descent())) - (((int) (paint.descent() - paint.ascent())) / 2)) - (drawable.getBounds().height() / 2));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public Drawable getDrawable() {
        return this.drawable;
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public int getHeight() {
        return this._height;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        m.f(paint, "paint");
        m.f(text, "text");
        if (fontMetricsInt != null) {
            int i8 = -this._height;
            fontMetricsInt.ascent = i8;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i8;
            fontMetricsInt.bottom = 0;
        }
        return this._width;
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public int getWidth() {
        return this._width;
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onAttachedToWindow() {
        this.draweeHolder.k();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onDetachedFromWindow() {
        this.draweeHolder.l();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onFinishTemporaryDetach() {
        this.draweeHolder.k();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void onStartTemporaryDetach() {
        this.draweeHolder.l();
    }

    @Override // com.facebook.react.views.text.internal.span.TextInlineImageSpan
    public void setTextView(TextView textView) {
        this.textView = textView;
    }
}
