package com.facebook.react.modules.i18nmanager;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.text.m;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class I18nUtil {
    private static final String KEY_FOR_PERFS_MAKE_RTL_FLIP_LEFT_AND_RIGHT_STYLES = "RCTI18nUtil_makeRTLFlipLeftAndRightStyles";
    private static final String KEY_FOR_PREFS_ALLOWRTL = "RCTI18nUtil_allowRTL";
    private static final String KEY_FOR_PREFS_FORCERTL = "RCTI18nUtil_forceRTL";
    private static final String SHARED_PREFS_NAME = "com.facebook.react.modules.i18nmanager.I18nUtil";
    public static final Companion Companion = new Companion(null);
    private static final I18nUtil instance = new I18nUtil();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final I18nUtil DEPRECATED$getInstance() {
            return getInstance();
        }

        public final I18nUtil getInstance() {
            return I18nUtil.instance;
        }

        private Companion() {
        }
    }

    private I18nUtil() {
    }

    private final boolean applicationHasRtlSupport(Context context) {
        return (context.getApplicationInfo().flags & 4194304) != 0;
    }

    public static final I18nUtil getInstance() {
        return Companion.getInstance();
    }

    private final boolean isDevicePreferredLanguageRTL() {
        return m.a(Locale.getAvailableLocales()[0]) == 1;
    }

    private final boolean isPrefSet(Context context, String str, boolean z6) {
        return context.getSharedPreferences(SHARED_PREFS_NAME, 0).getBoolean(str, z6);
    }

    private final boolean isRTLAllowed(Context context) {
        return isPrefSet(context, KEY_FOR_PREFS_ALLOWRTL, true);
    }

    private final boolean isRTLForced(Context context) {
        return isPrefSet(context, KEY_FOR_PREFS_FORCERTL, false) || AbstractC1715h.w(System.getProperty("FORCE_RTL_FOR_TESTING", "false"), "true", true);
    }

    private final void setPref(Context context, String str, boolean z6) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(SHARED_PREFS_NAME, 0).edit();
        editorEdit.putBoolean(str, z6);
        editorEdit.apply();
    }

    public final void allowRTL(Context context, boolean z6) {
        kotlin.jvm.internal.m.f(context, "context");
        setPref(context, KEY_FOR_PREFS_ALLOWRTL, z6);
    }

    public final boolean doLeftAndRightSwapInRTL(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        return isPrefSet(context, KEY_FOR_PERFS_MAKE_RTL_FLIP_LEFT_AND_RIGHT_STYLES, true);
    }

    public final void forceRTL(Context context, boolean z6) {
        kotlin.jvm.internal.m.f(context, "context");
        setPref(context, KEY_FOR_PREFS_FORCERTL, z6);
    }

    public final boolean isRTL(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        if (!applicationHasRtlSupport(context)) {
            return false;
        }
        if (isRTLForced(context)) {
            return true;
        }
        return isRTLAllowed(context) && isDevicePreferredLanguageRTL();
    }

    public final void swapLeftAndRightInRTL(Context context, boolean z6) {
        kotlin.jvm.internal.m.f(context, "context");
        setPref(context, KEY_FOR_PERFS_MAKE_RTL_FLIP_LEFT_AND_RIGHT_STYLES, z6);
    }
}
