package com.facebook.react.views.image;

import android.graphics.Shader;
import com.facebook.drawee.drawable.q;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ImageResizeMode {
    public static final ImageResizeMode INSTANCE = new ImageResizeMode();
    private static final String RESIZE_MODE_CENTER = "center";
    private static final String RESIZE_MODE_CONTAIN = "contain";
    private static final String RESIZE_MODE_COVER = "cover";
    private static final String RESIZE_MODE_NONE = "none";
    private static final String RESIZE_MODE_REPEAT = "repeat";
    private static final String RESIZE_MODE_STRETCH = "stretch";

    private ImageResizeMode() {
    }

    public static final Shader.TileMode defaultTileMode() {
        return Shader.TileMode.CLAMP;
    }

    public static final q defaultValue() {
        q CENTER_CROP = q.f10006i;
        m.e(CENTER_CROP, "CENTER_CROP");
        return CENTER_CROP;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final q toScaleType(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals(RESIZE_MODE_STRETCH)) {
                        q FIT_XY = q.f9998a;
                        m.e(FIT_XY, "FIT_XY");
                        return FIT_XY;
                    }
                    break;
                case -1364013995:
                    if (str.equals(RESIZE_MODE_CENTER)) {
                        q CENTER_INSIDE = q.f10005h;
                        m.e(CENTER_INSIDE, "CENTER_INSIDE");
                        return CENTER_INSIDE;
                    }
                    break;
                case -934531685:
                    if (str.equals(RESIZE_MODE_REPEAT)) {
                        return ScaleTypeStartInside.Companion.getINSTANCE();
                    }
                    break;
                case 3387192:
                    if (str.equals("none")) {
                        return ScaleTypeStartInside.Companion.getINSTANCE();
                    }
                    break;
                case 94852023:
                    if (str.equals(RESIZE_MODE_COVER)) {
                        q CENTER_CROP = q.f10006i;
                        m.e(CENTER_CROP, "CENTER_CROP");
                        return CENTER_CROP;
                    }
                    break;
                case 951526612:
                    if (str.equals(RESIZE_MODE_CONTAIN)) {
                        q FIT_CENTER = q.f10002e;
                        m.e(FIT_CENTER, "FIT_CENTER");
                        return FIT_CENTER;
                    }
                    break;
            }
        }
        if (str != null) {
            AbstractC1855a.I("ReactNative", "Invalid resize mode: '" + str + "'");
        }
        return defaultValue();
    }

    public static final Shader.TileMode toTileMode(String str) {
        if (m.b(RESIZE_MODE_CONTAIN, str) || m.b(RESIZE_MODE_COVER, str) || m.b(RESIZE_MODE_STRETCH, str) || m.b(RESIZE_MODE_CENTER, str) || m.b("none", str)) {
            return Shader.TileMode.CLAMP;
        }
        if (m.b(RESIZE_MODE_REPEAT, str)) {
            return Shader.TileMode.REPEAT;
        }
        if (str != null) {
            AbstractC1855a.I("ReactNative", "Invalid resize mode: '" + str + "'");
        }
        return defaultTileMode();
    }

    public final /* synthetic */ String fromInt(int i6) {
        return i6 != 0 ? i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? "none" : RESIZE_MODE_REPEAT : RESIZE_MODE_CENTER : RESIZE_MODE_STRETCH : RESIZE_MODE_CONTAIN : RESIZE_MODE_COVER;
    }
}
