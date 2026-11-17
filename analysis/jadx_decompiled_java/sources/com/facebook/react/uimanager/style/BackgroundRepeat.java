package com.facebook.react.uimanager.style;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BackgroundRepeat {
    public static final Companion Companion = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    private final BackgroundRepeatKeyword f10985x;

    /* renamed from: y, reason: collision with root package name */
    private final BackgroundRepeatKeyword f10986y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        private final BackgroundRepeatKeyword parseRepeatStyle(ReadableMap readableMap, String str) {
            String string;
            if (readableMap.hasKey(str) && readableMap.getType(str) == ReadableType.String && (string = readableMap.getString(str)) != null) {
                switch (string.hashCode()) {
                    case -934531685:
                        if (string.equals("repeat")) {
                            return BackgroundRepeatKeyword.Repeat;
                        }
                        break;
                    case -724648153:
                        if (string.equals("no-repeat")) {
                            return BackgroundRepeatKeyword.NoRepeat;
                        }
                        break;
                    case 108704142:
                        if (string.equals("round")) {
                            return BackgroundRepeatKeyword.Round;
                        }
                        break;
                    case 109637894:
                        if (string.equals("space")) {
                            return BackgroundRepeatKeyword.Space;
                        }
                        break;
                }
            }
            return null;
        }

        public final BackgroundRepeat parse(ReadableMap readableMap) {
            if (readableMap == null) {
                return null;
            }
            BackgroundRepeatKeyword repeatStyle = parseRepeatStyle(readableMap, "x");
            if (repeatStyle == null) {
                repeatStyle = BackgroundRepeatKeyword.Repeat;
            }
            BackgroundRepeatKeyword repeatStyle2 = parseRepeatStyle(readableMap, "y");
            if (repeatStyle2 == null) {
                repeatStyle2 = BackgroundRepeatKeyword.Repeat;
            }
            return new BackgroundRepeat(repeatStyle, repeatStyle2);
        }

        private Companion() {
        }
    }

    public BackgroundRepeat(BackgroundRepeatKeyword x6, BackgroundRepeatKeyword y6) {
        m.f(x6, "x");
        m.f(y6, "y");
        this.f10985x = x6;
        this.f10986y = y6;
    }

    public final BackgroundRepeatKeyword getX() {
        return this.f10985x;
    }

    public final BackgroundRepeatKeyword getY() {
        return this.f10986y;
    }
}
