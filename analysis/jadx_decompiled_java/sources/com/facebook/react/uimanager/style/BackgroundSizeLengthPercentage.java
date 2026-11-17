package com.facebook.react.uimanager.style;

import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LengthPercentage;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BackgroundSizeLengthPercentage {
    public static final Companion Companion = new Companion(null);

    /* renamed from: x, reason: collision with root package name */
    private final LengthPercentage f10987x;

    /* renamed from: y, reason: collision with root package name */
    private final LengthPercentage f10988y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage parse(com.facebook.react.bridge.ReadableMap r11) {
            /*
                r10 = this;
                r0 = 0
                if (r11 != 0) goto L4
                return r0
            L4:
                java.lang.String r1 = "x"
                boolean r2 = r11.hasKey(r1)
                java.lang.String r3 = "%"
                java.lang.String r4 = "auto"
                r5 = 1
                r6 = 0
                r7 = 2
                if (r2 == 0) goto L2b
                com.facebook.react.bridge.ReadableType r2 = r11.getType(r1)
                com.facebook.react.bridge.ReadableType r8 = com.facebook.react.bridge.ReadableType.Null
                if (r2 == r8) goto L2b
                com.facebook.react.bridge.ReadableType r2 = r11.getType(r1)
                int[] r8 = com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage.Companion.WhenMappings.$EnumSwitchMapping$0
                int r2 = r2.ordinal()
                r2 = r8[r2]
                if (r2 == r5) goto L4b
                if (r2 == r7) goto L2d
            L2b:
                r1 = r0
                goto L55
            L2d:
                java.lang.String r2 = r11.getString(r1)
                boolean r8 = kotlin.jvm.internal.m.b(r2, r4)
                if (r8 == 0) goto L38
                goto L2b
            L38:
                if (r2 == 0) goto L2b
                boolean r2 = m5.AbstractC1715h.v(r2, r3, r6, r7, r0)
                if (r2 == 0) goto L2b
                com.facebook.react.uimanager.LengthPercentage$Companion r2 = com.facebook.react.uimanager.LengthPercentage.Companion
                com.facebook.react.bridge.Dynamic r1 = r11.getDynamic(r1)
                com.facebook.react.uimanager.LengthPercentage r1 = com.facebook.react.uimanager.LengthPercentage.Companion.setFromDynamic$default(r2, r1, r6, r7, r0)
                goto L55
            L4b:
                com.facebook.react.uimanager.LengthPercentage$Companion r2 = com.facebook.react.uimanager.LengthPercentage.Companion
                com.facebook.react.bridge.Dynamic r1 = r11.getDynamic(r1)
                com.facebook.react.uimanager.LengthPercentage r1 = com.facebook.react.uimanager.LengthPercentage.Companion.setFromDynamic$default(r2, r1, r6, r7, r0)
            L55:
                java.lang.String r2 = "y"
                boolean r8 = r11.hasKey(r2)
                if (r8 == 0) goto L9e
                com.facebook.react.bridge.ReadableType r8 = r11.getType(r2)
                com.facebook.react.bridge.ReadableType r9 = com.facebook.react.bridge.ReadableType.Null
                if (r8 == r9) goto L9e
                com.facebook.react.bridge.ReadableType r8 = r11.getType(r2)
                int[] r9 = com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage.Companion.WhenMappings.$EnumSwitchMapping$0
                int r8 = r8.ordinal()
                r8 = r9[r8]
                if (r8 == r5) goto L94
                if (r8 == r7) goto L76
                goto L9e
            L76:
                java.lang.String r5 = r11.getString(r2)
                boolean r4 = kotlin.jvm.internal.m.b(r5, r4)
                if (r4 == 0) goto L81
                goto L9e
            L81:
                if (r5 == 0) goto L9e
                boolean r3 = m5.AbstractC1715h.v(r5, r3, r6, r7, r0)
                if (r3 == 0) goto L9e
                com.facebook.react.uimanager.LengthPercentage$Companion r3 = com.facebook.react.uimanager.LengthPercentage.Companion
                com.facebook.react.bridge.Dynamic r11 = r11.getDynamic(r2)
                com.facebook.react.uimanager.LengthPercentage r0 = com.facebook.react.uimanager.LengthPercentage.Companion.setFromDynamic$default(r3, r11, r6, r7, r0)
                goto L9e
            L94:
                com.facebook.react.uimanager.LengthPercentage$Companion r3 = com.facebook.react.uimanager.LengthPercentage.Companion
                com.facebook.react.bridge.Dynamic r11 = r11.getDynamic(r2)
                com.facebook.react.uimanager.LengthPercentage r0 = com.facebook.react.uimanager.LengthPercentage.Companion.setFromDynamic$default(r3, r11, r6, r7, r0)
            L9e:
                com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage r11 = new com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage
                r11.<init>(r1, r0)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage.Companion.parse(com.facebook.react.bridge.ReadableMap):com.facebook.react.uimanager.style.BackgroundSizeLengthPercentage");
        }

        private Companion() {
        }
    }

    public BackgroundSizeLengthPercentage(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2) {
        this.f10987x = lengthPercentage;
        this.f10988y = lengthPercentage2;
    }

    public final LengthPercentage getX() {
        return this.f10987x;
    }

    public final LengthPercentage getY() {
        return this.f10988y;
    }

    public final boolean isXAuto() {
        return this.f10987x == null;
    }

    public final boolean isYAuto() {
        return this.f10988y == null;
    }
}
