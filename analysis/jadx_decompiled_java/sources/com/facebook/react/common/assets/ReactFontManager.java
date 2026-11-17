package com.facebook.react.common.assets;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.util.SparseArray;
import androidx.core.content.res.f;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactFontManager {
    private static final String FONTS_ASSET_PATH = "fonts/";
    public static final Companion Companion = new Companion(null);
    private static final String[] EXTENSIONS = {PointerEventHelper.POINTER_TYPE_UNKNOWN, "_bold", "_italic", "_bold_italic"};
    private static final String[] FILE_EXTENSIONS = {".ttf", ".otf"};
    private static final ReactFontManager _instance = new ReactFontManager();
    private final Map<String, AssetFontFamily> fontCache = new LinkedHashMap();
    private final Map<String, Typeface> customTypefaceCache = new LinkedHashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class AssetFontFamily {
        private final SparseArray<Typeface> typefaceSparseArray = new SparseArray<>(4);

        public final Typeface getTypefaceForStyle(int i6) {
            return this.typefaceSparseArray.get(i6);
        }

        public final void setTypefaceForStyle(int i6, Typeface typeface) {
            this.typefaceSparseArray.put(i6, typeface);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Typeface createAssetTypeface(String str, int i6, AssetManager assetManager) {
            if (assetManager != null) {
                String str2 = ReactFontManager.EXTENSIONS[i6];
                for (String str3 : ReactFontManager.FILE_EXTENSIONS) {
                    try {
                        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assetManager, ReactFontManager.FONTS_ASSET_PATH + str + str2 + str3);
                        m.e(typefaceCreateFromAsset, "createFromAsset(...)");
                        return typefaceCreateFromAsset;
                    } catch (RuntimeException unused) {
                    }
                }
            }
            Typeface typefaceCreate = Typeface.create(str, i6);
            m.e(typefaceCreate, "create(...)");
            return typefaceCreate;
        }

        public final ReactFontManager getInstance() {
            return ReactFontManager._instance;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class TypefaceStyle {
        public static final int BOLD = 700;
        public static final Companion Companion = new Companion(null);
        public static final int NORMAL = 400;
        private final boolean italic;
        private final int weight;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public TypefaceStyle(int i6) {
            this(i6, 0, 2, null);
        }

        public final Typeface apply(Typeface typeface) {
            if (Build.VERSION.SDK_INT < 28) {
                Typeface typefaceCreate = Typeface.create(typeface, getNearestStyle());
                m.c(typefaceCreate);
                return typefaceCreate;
            }
            Typeface typefaceCreate2 = Typeface.create(typeface, this.weight, this.italic);
            m.c(typefaceCreate2);
            return typefaceCreate2;
        }

        public final int getNearestStyle() {
            return this.weight < 700 ? this.italic ? 2 : 0 : this.italic ? 3 : 1;
        }

        public TypefaceStyle(int i6, boolean z6) {
            this.italic = z6;
            this.weight = i6 == -1 ? NORMAL : i6;
        }

        public /* synthetic */ TypefaceStyle(int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(i6, (i8 & 2) != 0 ? -1 : i7);
        }

        public TypefaceStyle(int i6, int i7) {
            i6 = i6 == -1 ? 0 : i6;
            this.italic = (i6 & 2) != 0;
            this.weight = i7 == -1 ? (i6 & 1) != 0 ? BOLD : NORMAL : i7;
        }
    }

    public static final ReactFontManager getInstance() {
        return Companion.getInstance();
    }

    public final void addCustomFont(Context context, String fontFamily, int i6) {
        m.f(context, "context");
        m.f(fontFamily, "fontFamily");
        addCustomFont(fontFamily, f.g(context, i6));
    }

    public final Typeface getTypeface(String fontFamilyName, int i6, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        return getTypeface(fontFamilyName, new TypefaceStyle(i6, 0, 2, null), assetManager);
    }

    public final void setTypeface(String fontFamilyName, int i6, Typeface typeface) {
        m.f(fontFamilyName, "fontFamilyName");
        if (typeface != null) {
            Map<String, AssetFontFamily> map = this.fontCache;
            AssetFontFamily assetFontFamily = map.get(fontFamilyName);
            if (assetFontFamily == null) {
                assetFontFamily = new AssetFontFamily();
                map.put(fontFamilyName, assetFontFamily);
            }
            assetFontFamily.setTypefaceForStyle(i6, typeface);
        }
    }

    public final void addCustomFont(String fontFamily, Typeface typeface) {
        m.f(fontFamily, "fontFamily");
        if (typeface != null) {
            this.customTypefaceCache.put(fontFamily, typeface);
        }
    }

    public final Typeface getTypeface(String fontFamilyName, int i6, boolean z6, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        return getTypeface(fontFamilyName, new TypefaceStyle(i6, z6), assetManager);
    }

    public final Typeface getTypeface(String fontFamilyName, int i6, int i7, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        return getTypeface(fontFamilyName, new TypefaceStyle(i6, i7), assetManager);
    }

    public final Typeface getTypeface(String fontFamilyName, TypefaceStyle typefaceStyle, AssetManager assetManager) {
        m.f(fontFamilyName, "fontFamilyName");
        m.f(typefaceStyle, "typefaceStyle");
        if (this.customTypefaceCache.containsKey(fontFamilyName)) {
            return typefaceStyle.apply(this.customTypefaceCache.get(fontFamilyName));
        }
        Map<String, AssetFontFamily> map = this.fontCache;
        AssetFontFamily assetFontFamily = map.get(fontFamilyName);
        if (assetFontFamily == null) {
            assetFontFamily = new AssetFontFamily();
            map.put(fontFamilyName, assetFontFamily);
        }
        AssetFontFamily assetFontFamily2 = assetFontFamily;
        int nearestStyle = typefaceStyle.getNearestStyle();
        Typeface typefaceForStyle = assetFontFamily2.getTypefaceForStyle(nearestStyle);
        if (typefaceForStyle != null) {
            return typefaceForStyle;
        }
        Typeface typefaceCreateAssetTypeface = Companion.createAssetTypeface(fontFamilyName, nearestStyle, assetManager);
        assetFontFamily2.setTypefaceForStyle(nearestStyle, typefaceCreateAssetTypeface);
        return typefaceCreateAssetTypeface;
    }
}
