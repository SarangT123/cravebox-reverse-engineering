package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactFontManager {
    public static final Companion Companion = new Companion(null);
    private static ReactFontManager instance;
    private final com.facebook.react.common.assets.ReactFontManager delegate;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReactFontManager getInstance() {
            ReactFontManager reactFontManager = ReactFontManager.instance;
            if (reactFontManager != null) {
                return reactFontManager;
            }
            ReactFontManager reactFontManager2 = new ReactFontManager(com.facebook.react.common.assets.ReactFontManager.Companion.getInstance(), null);
            ReactFontManager.instance = reactFontManager2;
            return reactFontManager2;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ReactFontManager(com.facebook.react.common.assets.ReactFontManager reactFontManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactFontManager);
    }

    public static final ReactFontManager getInstance() {
        return Companion.getInstance();
    }

    public final void addCustomFont(Context context, String fontFamily, int i6) {
        m.f(context, "context");
        m.f(fontFamily, "fontFamily");
        this.delegate.addCustomFont(context, fontFamily, i6);
    }

    public final Typeface getTypeface(String fontFamilyName, int i6, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        m.f(assetManager, "assetManager");
        return this.delegate.getTypeface(fontFamilyName, i6, assetManager);
    }

    public final void setTypeface(String fontFamilyName, int i6, Typeface typeface) {
        m.f(fontFamilyName, "fontFamilyName");
        m.f(typeface, "typeface");
        this.delegate.setTypeface(fontFamilyName, i6, typeface);
    }

    private ReactFontManager(com.facebook.react.common.assets.ReactFontManager reactFontManager) {
        this.delegate = reactFontManager;
    }

    public final void addCustomFont(String fontFamily, Typeface typeface) {
        m.f(fontFamily, "fontFamily");
        this.delegate.addCustomFont(fontFamily, typeface);
    }

    public final Typeface getTypeface(String fontFamilyName, int i6, boolean z6, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        m.f(assetManager, "assetManager");
        return this.delegate.getTypeface(fontFamilyName, i6, z6, assetManager);
    }

    public final Typeface getTypeface(String fontFamilyName, int i6, int i7, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        m.f(assetManager, "assetManager");
        return this.delegate.getTypeface(fontFamilyName, i6, i7, assetManager);
    }
}
