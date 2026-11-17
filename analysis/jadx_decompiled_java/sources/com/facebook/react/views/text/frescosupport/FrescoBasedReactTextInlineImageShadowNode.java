package com.facebook.react.views.text.frescosupport;

import J0.b;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogger;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.text.internal.ReactTextInlineImageShadowNode;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import com.facebook.yoga.g;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FrescoBasedReactTextInlineImageShadowNode extends ReactTextInlineImageShadowNode {
    public static final Companion Companion = new Companion(null);
    private final Object callerContext;
    private final b draweeControllerBuilder;
    private ReadableMap headers;
    private float height;
    private String resizeMode;
    private int tintColor;
    private Uri uri;
    private float width;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Uri getResourceDrawableUri(Context context, String str) {
            m.f(context, "context");
            if (str == null || str.length() == 0) {
                return null;
            }
            Locale locale = Locale.getDefault();
            m.e(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            m.e(lowerCase, "toLowerCase(...)");
            return new Uri.Builder().scheme("res").path(String.valueOf(context.getResources().getIdentifier(AbstractC1715h.D(lowerCase, "-", "_", false, 4, null), "drawable", context.getPackageName()))).build();
        }

        private Companion() {
        }
    }

    static {
        LegacyArchitectureLogger.assertLegacyArchitecture("FrescoBasedReactTextInlineImageShadowNode", LegacyArchitectureLogLevel.ERROR);
    }

    public FrescoBasedReactTextInlineImageShadowNode(b draweeControllerBuilder, Object obj) {
        m.f(draweeControllerBuilder, "draweeControllerBuilder");
        this.draweeControllerBuilder = draweeControllerBuilder;
        this.callerContext = obj;
        float f6 = g.f11147b;
        this.width = f6;
        this.height = f6;
    }

    @Override // com.facebook.react.views.text.internal.ReactTextInlineImageShadowNode
    public TextInlineImageSpan buildInlineImageSpan() {
        Resources resources = getThemedContext().getResources();
        int iCeil = (int) Math.ceil(this.width);
        int iCeil2 = (int) Math.ceil(this.height);
        m.c(resources);
        return new FrescoBasedReactTextInlineImageSpan(resources, iCeil2, iCeil, this.tintColor, getUri(), getHeaders(), getDraweeControllerBuilder(), getCallerContext(), this.resizeMode);
    }

    public final Object getCallerContext() {
        return this.callerContext;
    }

    public final b getDraweeControllerBuilder() {
        return this.draweeControllerBuilder;
    }

    public final ReadableMap getHeaders() {
        return this.headers;
    }

    public final Uri getUri() {
        return this.uri;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtual() {
        return true;
    }

    @ReactProp(name = "headers")
    public final void setHeaders(ReadableMap readableMap) {
        this.headers = readableMap;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    public void setHeight(Dynamic newHeight) {
        m.f(newHeight, "newHeight");
        if (newHeight.getType() == ReadableType.Number) {
            this.height = (float) newHeight.asDouble();
        } else {
            AbstractC1855a.I("ReactNative", "Inline images must not have percentage based height");
            this.height = g.f11147b;
        }
    }

    @ReactProp(name = ViewProps.RESIZE_MODE)
    public final void setResizeMode(String str) {
        this.resizeMode = str;
    }

    @ReactProp(name = "src")
    public final void setSource(ReadableArray readableArray) {
        String string;
        Uri resourceDrawableUri = null;
        if (readableArray == null || readableArray.size() == 0 || readableArray.getType(0) != ReadableType.Map) {
            string = null;
        } else {
            ReadableMap map = readableArray.getMap(0);
            if (map == null) {
                throw new IllegalStateException("Required value was null.");
            }
            string = map.getString("uri");
        }
        if (string != null) {
            try {
                Uri uri = Uri.parse(string);
                if (uri.getScheme() != null) {
                    resourceDrawableUri = uri;
                }
            } catch (Exception unused) {
            }
            if (resourceDrawableUri == null) {
                Companion companion = Companion;
                ThemedReactContext themedContext = getThemedContext();
                m.e(themedContext, "getThemedContext(...)");
                resourceDrawableUri = companion.getResourceDrawableUri(themedContext, string);
            }
        }
        if (!m.b(resourceDrawableUri, this.uri)) {
            markUpdated();
        }
        this.uri = resourceDrawableUri;
    }

    @ReactProp(customType = "Color", name = "tintColor")
    public final void setTintColor(int i6) {
        this.tintColor = i6;
    }

    @Override // com.facebook.react.uimanager.LayoutShadowNode
    public void setWidth(Dynamic newWidth) {
        m.f(newWidth, "newWidth");
        if (newWidth.getType() == ReadableType.Number) {
            this.width = (float) newWidth.asDouble();
        } else {
            AbstractC1855a.I("ReactNative", "Inline images must not have percentage based width");
            this.width = g.f11147b;
        }
    }
}
