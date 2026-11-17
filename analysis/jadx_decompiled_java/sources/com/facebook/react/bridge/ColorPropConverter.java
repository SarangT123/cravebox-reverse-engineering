package com.facebook.react.bridge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.os.Build;
import android.util.TypedValue;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.List;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ColorPropConverter {
    private static final String ATTR = "attr";
    private static final String ATTR_SEGMENT = "attr/";
    public static final ColorPropConverter INSTANCE = new ColorPropConverter();
    private static final String JSON_KEY = "resource_paths";
    private static final String PACKAGE_DELIMITER = ":";
    private static final String PATH_DELIMITER = "/";
    private static final String PREFIX_ATTR = "?";
    private static final String PREFIX_RESOURCE = "@";

    private ColorPropConverter() {
    }

    public static final Integer getColor(Object obj, Context context) {
        Color colorInstance;
        kotlin.jvm.internal.m.f(context, "context");
        try {
            if (INSTANCE.supportWideGamut() && (colorInstance = getColorInstance(obj, context)) != null) {
                return Integer.valueOf(colorInstance.toArgb());
            }
        } catch (JSApplicationCausedNativeException e6) {
            AbstractC1855a.L("ReactNative", e6, "Error extracting color from WideGamut", new Object[0]);
        }
        return INSTANCE.getColorInteger(obj, context);
    }

    public static final Color getColorInstance(Object obj, Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        if (obj == null) {
            return null;
        }
        ColorPropConverter colorPropConverter = INSTANCE;
        if (colorPropConverter.supportWideGamut() && (obj instanceof Double)) {
            return Color.valueOf((int) ((Number) obj).doubleValue());
        }
        if (!(obj instanceof ReadableMap)) {
            throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
        }
        if (colorPropConverter.supportWideGamut()) {
            ReadableMap readableMap = (ReadableMap) obj;
            if (readableMap.hasKey("space")) {
                ColorSpace colorSpace = ColorSpace.get(kotlin.jvm.internal.m.b(readableMap.getString("space"), "display-p3") ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
                kotlin.jvm.internal.m.e(colorSpace, "get(...)");
                return Color.valueOf(Color.pack((float) readableMap.getDouble("r"), (float) readableMap.getDouble("g"), (float) readableMap.getDouble("b"), (float) readableMap.getDouble("a"), colorSpace));
            }
        }
        ReadableArray array = ((ReadableMap) obj).getArray(JSON_KEY);
        if (array == null) {
            throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
        }
        int size = array.size();
        for (int i6 = 0; i6 < size; i6++) {
            Integer numResolveResourcePath = resolveResourcePath(context, array.getString(i6));
            if (INSTANCE.supportWideGamut() && numResolveResourcePath != null) {
                return Color.valueOf(numResolveResourcePath.intValue());
            }
        }
        throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
    }

    private final Integer getColorInteger(Object obj, Context context) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        if (context == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (!(obj instanceof ReadableMap)) {
            throw new JSApplicationCausedNativeException("ColorValue: the value must be a number or Object.");
        }
        ReadableMap readableMap = (ReadableMap) obj;
        if (readableMap.hasKey("space")) {
            float f6 = (float) readableMap.getDouble("r");
            float f7 = 255;
            return Integer.valueOf(Color.argb((int) (((float) readableMap.getDouble("a")) * f7), (int) (f6 * f7), (int) (((float) readableMap.getDouble("g")) * f7), (int) (((float) readableMap.getDouble("b")) * f7)));
        }
        ReadableArray array = readableMap.getArray(JSON_KEY);
        if (array == null) {
            throw new JSApplicationCausedNativeException("ColorValue: The `resource_paths` must be an array of color resource path strings.");
        }
        int size = array.size();
        for (int i6 = 0; i6 < size; i6++) {
            Integer numResolveResourcePath = resolveResourcePath(context, array.getString(i6));
            if (numResolveResourcePath != null) {
                return numResolveResourcePath;
            }
        }
        throw new JSApplicationCausedNativeException("ColorValue: None of the paths in the `resource_paths` array resolved to a color resource.");
    }

    private final int resolveResource(Context context, String str) {
        String str2;
        List listZ0 = AbstractC1715h.z0(str, new String[]{PACKAGE_DELIMITER}, false, 0, 6, null);
        String packageName = context.getPackageName();
        if (listZ0.size() > 1) {
            packageName = (String) listZ0.get(0);
            str2 = (String) listZ0.get(1);
        } else {
            str2 = str;
        }
        List listZ02 = AbstractC1715h.z0(str2, new String[]{PATH_DELIMITER}, false, 0, 6, null);
        String str3 = (String) listZ02.get(0);
        return androidx.core.content.res.f.c(context.getResources(), context.getResources().getIdentifier((String) listZ02.get(1), str3, packageName), context.getTheme());
    }

    public static final Integer resolveResourcePath(Context context, String str) {
        kotlin.jvm.internal.m.f(context, "context");
        if (str != null && str.length() != 0) {
            boolean zH = AbstractC1715h.H(str, PREFIX_RESOURCE, false, 2, null);
            boolean zH2 = AbstractC1715h.H(str, PREFIX_ATTR, false, 2, null);
            String strSubstring = str.substring(1);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            try {
                if (zH) {
                    return Integer.valueOf(INSTANCE.resolveResource(context, strSubstring));
                }
                if (zH2) {
                    return Integer.valueOf(INSTANCE.resolveThemeAttribute(context, strSubstring));
                }
            } catch (Resources.NotFoundException unused) {
            }
        }
        return null;
    }

    private final int resolveThemeAttribute(Context context, String str) {
        String strD = AbstractC1715h.D(str, ATTR_SEGMENT, PointerEventHelper.POINTER_TYPE_UNKNOWN, false, 4, null);
        List listZ0 = AbstractC1715h.z0(strD, new String[]{PACKAGE_DELIMITER}, false, 0, 6, null);
        String packageName = context.getPackageName();
        if (listZ0.size() > 1) {
            packageName = (String) listZ0.get(0);
            strD = (String) listZ0.get(1);
        }
        int identifier = context.getResources().getIdentifier(strD, ATTR, packageName);
        if (identifier == 0) {
            identifier = context.getResources().getIdentifier(strD, ATTR, "android");
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(identifier, typedValue, true)) {
            return typedValue.data;
        }
        throw new Resources.NotFoundException();
    }

    private final boolean supportWideGamut() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static final int getColor(Object obj, Context context, int i6) {
        kotlin.jvm.internal.m.f(context, "context");
        try {
            Integer color = getColor(obj, context);
            return color != null ? color.intValue() : i6;
        } catch (JSApplicationCausedNativeException e6) {
            AbstractC1855a.L("ReactNative", e6, "Error converting ColorValue", new Object[0]);
            return i6;
        }
    }
}
