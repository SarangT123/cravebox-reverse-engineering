package com.facebook.react.views.imagehelper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.res.f;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ResourceDrawableIdHelper {
    private static final String LOCAL_RESOURCE_SCHEME = "res";
    public static final ResourceDrawableIdHelper INSTANCE = new ResourceDrawableIdHelper();
    private static final Map<String, Integer> resourceDrawableIdMap = new HashMap();

    private ResourceDrawableIdHelper() {
    }

    private final int addDrawableId(Context context, String str) {
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        resourceDrawableIdMap.put(str, Integer.valueOf(identifier));
        return identifier;
    }

    public static final synchronized void clear() {
        resourceDrawableIdMap.clear();
    }

    public static final ResourceDrawableIdHelper getInstance() {
        return INSTANCE;
    }

    public static final Drawable getResourceDrawable(Context context, String str) {
        m.f(context, "context");
        int resourceDrawableId = getResourceDrawableId(context, str);
        if (resourceDrawableId > 0) {
            return f.e(context.getResources(), resourceDrawableId, null);
        }
        return null;
    }

    public static final int getResourceDrawableId(Context context, String str) {
        m.f(context, "context");
        if (str == null || str.length() == 0) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        m.e(lowerCase, "toLowerCase(...)");
        String strD = AbstractC1715h.D(lowerCase, "-", "_", false, 4, null);
        try {
            return Integer.parseInt(strD);
        } catch (NumberFormatException unused) {
            synchronized (INSTANCE) {
                try {
                    Integer num = resourceDrawableIdMap.get(strD);
                    return num != null ? num.intValue() : INSTANCE.addDrawableId(context, strD);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final Uri getResourceDrawableUri(Context context, String str) {
        m.f(context, "context");
        int resourceDrawableId = getResourceDrawableId(context, str);
        if (resourceDrawableId > 0) {
            Uri uriBuild = new Uri.Builder().scheme(LOCAL_RESOURCE_SCHEME).path(String.valueOf(resourceDrawableId)).build();
            m.c(uriBuild);
            return uriBuild;
        }
        Uri uri = Uri.EMPTY;
        m.c(uri);
        return uri;
    }

    public static /* synthetic */ void getInstance$annotations() {
    }

    public final ResourceDrawableIdHelper DEPRECATED$getInstance() {
        return this;
    }
}
