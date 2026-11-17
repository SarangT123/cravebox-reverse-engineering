package com.facebook.react.uimanager.style;

import S4.j;
import T4.AbstractC0390o;
import Z4.a;
import android.graphics.Shader;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LinearGradient implements Gradient {
    public static final Companion Companion = new Companion(null);
    private final List<ColorStop> colorStops;
    private final Direction direction;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.facebook.react.uimanager.style.Gradient parse(com.facebook.react.bridge.ReadableMap r11, android.content.Context r12) {
            /*
                r10 = this;
                java.lang.String r0 = "gradientMap"
                kotlin.jvm.internal.m.f(r11, r0)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.m.f(r12, r0)
                java.lang.String r0 = "direction"
                boolean r1 = r11.hasKey(r0)
                r2 = 0
                if (r1 == 0) goto L15
                r1 = r11
                goto L16
            L15:
                r1 = r2
            L16:
                if (r1 == 0) goto L54
                com.facebook.react.bridge.ReadableMap r0 = r1.getMap(r0)
                if (r0 != 0) goto L1f
                return r2
            L1f:
                java.lang.String r1 = "type"
                java.lang.String r1 = r0.getString(r1)
                java.lang.String r3 = "angle"
                boolean r3 = kotlin.jvm.internal.m.b(r1, r3)
                java.lang.String r4 = "value"
                if (r3 == 0) goto L39
                double r0 = r0.getDouble(r4)
                com.facebook.react.uimanager.style.LinearGradient$Direction$Angle r3 = new com.facebook.react.uimanager.style.LinearGradient$Direction$Angle
                r3.<init>(r0)
                goto L55
            L39:
                java.lang.String r3 = "keyword"
                boolean r1 = kotlin.jvm.internal.m.b(r1, r3)
                if (r1 == 0) goto L54
                com.facebook.react.uimanager.style.LinearGradient$Direction$KeywordType$Companion r1 = com.facebook.react.uimanager.style.LinearGradient.Direction.KeywordType.Companion
                java.lang.String r0 = r0.getString(r4)
                com.facebook.react.uimanager.style.LinearGradient$Direction$KeywordType r0 = r1.fromString(r0)
                if (r0 == 0) goto L54
                com.facebook.react.uimanager.style.LinearGradient$Direction$Keyword r1 = new com.facebook.react.uimanager.style.LinearGradient$Direction$Keyword
                r1.<init>(r0)
                r3 = r1
                goto L55
            L54:
                r3 = r2
            L55:
                java.lang.String r0 = "colorStops"
                boolean r1 = r11.hasKey(r0)
                if (r1 == 0) goto L5e
                goto L5f
            L5e:
                r11 = r2
            L5f:
                if (r11 == 0) goto Lc2
                com.facebook.react.bridge.ReadableArray r11 = r11.getArray(r0)
                if (r11 != 0) goto L68
                return r2
            L68:
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r11.size()
                r0.<init>(r1)
                int r1 = r11.size()
                r4 = 0
                r5 = r4
            L77:
                if (r5 >= r1) goto Lc3
                com.facebook.react.bridge.ReadableMap r6 = r11.getMap(r5)
                if (r6 != 0) goto L80
                goto Lbf
            L80:
                java.lang.String r7 = "color"
                boolean r8 = r6.hasKey(r7)
                if (r8 == 0) goto La9
                boolean r8 = r6.isNull(r7)
                if (r8 == 0) goto L8f
                goto La9
            L8f:
                com.facebook.react.bridge.ReadableType r8 = r6.getType(r7)
                com.facebook.react.bridge.ReadableType r9 = com.facebook.react.bridge.ReadableType.Map
                if (r8 != r9) goto La0
                com.facebook.react.bridge.ReadableMap r7 = r6.getMap(r7)
                java.lang.Integer r7 = com.facebook.react.bridge.ColorPropConverter.getColor(r7, r12)
                goto Laa
            La0:
                int r7 = r6.getInt(r7)
                java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
                goto Laa
            La9:
                r7 = r2
            Laa:
                com.facebook.react.uimanager.LengthPercentage$Companion r8 = com.facebook.react.uimanager.LengthPercentage.Companion
                java.lang.String r9 = "position"
                com.facebook.react.bridge.Dynamic r6 = r6.getDynamic(r9)
                r9 = 2
                com.facebook.react.uimanager.LengthPercentage r6 = com.facebook.react.uimanager.LengthPercentage.Companion.setFromDynamic$default(r8, r6, r4, r9, r2)
                com.facebook.react.uimanager.style.ColorStop r8 = new com.facebook.react.uimanager.style.ColorStop
                r8.<init>(r7, r6)
                r0.add(r8)
            Lbf:
                int r5 = r5 + 1
                goto L77
            Lc2:
                r0 = r2
            Lc3:
                if (r3 == 0) goto Lcd
                if (r0 == 0) goto Lcd
                com.facebook.react.uimanager.style.LinearGradient r11 = new com.facebook.react.uimanager.style.LinearGradient
                r11.<init>(r3, r0)
                return r11
            Lcd:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.style.LinearGradient.Companion.parse(com.facebook.react.bridge.ReadableMap, android.content.Context):com.facebook.react.uimanager.style.Gradient");
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class Direction {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class Angle extends Direction {
            private final double angle;

            public Angle(double d6) {
                super(null);
                this.angle = d6;
            }

            public final double getAngle() {
                return this.angle;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class Keyword extends Direction {
            private final KeywordType keyword;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Keyword(KeywordType keyword) {
                super(null);
                m.f(keyword, "keyword");
                this.keyword = keyword;
            }

            public final KeywordType getKeyword() {
                return this.keyword;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class KeywordType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ KeywordType[] $VALUES;
            public static final Companion Companion;
            private final String value;
            public static final KeywordType TO_TOP_RIGHT = new KeywordType("TO_TOP_RIGHT", 0, "to top right");
            public static final KeywordType TO_BOTTOM_RIGHT = new KeywordType("TO_BOTTOM_RIGHT", 1, "to bottom right");
            public static final KeywordType TO_TOP_LEFT = new KeywordType("TO_TOP_LEFT", 2, "to top left");
            public static final KeywordType TO_BOTTOM_LEFT = new KeywordType("TO_BOTTOM_LEFT", 3, "to bottom left");

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final KeywordType fromString(String str) {
                    for (KeywordType keywordType : KeywordType.values()) {
                        if (m.b(keywordType.getValue(), str)) {
                            return keywordType;
                        }
                    }
                    return null;
                }

                private Companion() {
                }
            }

            private static final /* synthetic */ KeywordType[] $values() {
                return new KeywordType[]{TO_TOP_RIGHT, TO_BOTTOM_RIGHT, TO_TOP_LEFT, TO_BOTTOM_LEFT};
            }

            static {
                KeywordType[] keywordTypeArr$values = $values();
                $VALUES = keywordTypeArr$values;
                $ENTRIES = a.a(keywordTypeArr$values);
                Companion = new Companion(null);
            }

            private KeywordType(String str, int i6, String str2) {
                this.value = str2;
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static KeywordType valueOf(String str) {
                return (KeywordType) Enum.valueOf(KeywordType.class, str);
            }

            public static KeywordType[] values() {
                return (KeywordType[]) $VALUES.clone();
            }

            public final String getValue() {
                return this.value;
            }
        }

        public /* synthetic */ Direction(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Direction() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.KeywordType.values().length];
            try {
                iArr[Direction.KeywordType.TO_TOP_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.KeywordType.TO_BOTTOM_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Direction.KeywordType.TO_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Direction.KeywordType.TO_BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LinearGradient(Direction direction, List<ColorStop> colorStops) {
        m.f(direction, "direction");
        m.f(colorStops, "colorStops");
        this.direction = direction;
        this.colorStops = colorStops;
    }

    private final j endPointsFromAngle(double d6, float f6, float f7) {
        double d7 = 360;
        double d8 = d6 % d7;
        if (d8 < 0.0d) {
            d8 += d7;
        }
        if (d8 == 0.0d) {
            return new j(new float[]{0.0f, f6}, new float[]{0.0f, 0.0f});
        }
        if (d8 == 90.0d) {
            return new j(new float[]{0.0f, 0.0f}, new float[]{f7, 0.0f});
        }
        if (d8 == 180.0d) {
            return new j(new float[]{0.0f, 0.0f}, new float[]{0.0f, f6});
        }
        if (d8 == 270.0d) {
            return new j(new float[]{f7, 0.0f}, new float[]{0.0f, 0.0f});
        }
        float fTan = (float) Math.tan(Math.toRadians(90 - d8));
        float f8 = (-1) / fTan;
        float f9 = 2;
        float f10 = f6 / f9;
        float f11 = f7 / f9;
        float[] fArr = d8 < 90.0d ? new float[]{f11, f10} : d8 < 180.0d ? new float[]{f11, -f10} : d8 < 270.0d ? new float[]{-f11, -f10} : new float[]{-f11, f10};
        float f12 = fArr[1] - (fArr[0] * f8);
        float f13 = f12 / (fTan - f8);
        float f14 = (f8 * f13) + f12;
        return new j(new float[]{f11 - f13, f10 + f14}, new float[]{f11 + f13, f10 - f14});
    }

    private final double getAngleForKeyword(Direction.KeywordType keywordType, double d6, double d7) {
        double degrees;
        double d8;
        int i6;
        int i7 = WhenMappings.$EnumSwitchMapping$0[keywordType.ordinal()];
        if (i7 == 1) {
            return 90 - Math.toDegrees(Math.atan(d6 / d7));
        }
        if (i7 != 2) {
            if (i7 == 3) {
                degrees = Math.toDegrees(Math.atan(d6 / d7));
                i6 = 270;
            } else {
                if (i7 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                degrees = Math.toDegrees(Math.atan(d7 / d6));
                i6 = 180;
            }
            d8 = i6;
        } else {
            degrees = Math.toDegrees(Math.atan(d6 / d7));
            d8 = 90;
        }
        return degrees + d8;
    }

    public final List<ColorStop> getColorStops() {
        return this.colorStops;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    @Override // com.facebook.react.uimanager.style.Gradient
    public Shader getShader(float f6, float f7) {
        LinearGradient linearGradient;
        double angleForKeyword;
        Direction direction = this.direction;
        if (direction instanceof Direction.Angle) {
            angleForKeyword = ((Direction.Angle) direction).getAngle();
            linearGradient = this;
        } else {
            if (!(direction instanceof Direction.Keyword)) {
                throw new NoWhenBranchMatchedException();
            }
            linearGradient = this;
            angleForKeyword = linearGradient.getAngleForKeyword(((Direction.Keyword) direction).getKeyword(), f6, f7);
        }
        j jVarEndPointsFromAngle = endPointsFromAngle(angleForKeyword, f7, f6);
        float[] fArr = (float[]) jVarEndPointsFromAngle.a();
        float[] fArr2 = (float[]) jVarEndPointsFromAngle.b();
        float f8 = fArr2[0] - fArr[0];
        float f9 = fArr2[1] - fArr[1];
        List<ProcessedColorStop> fixedColorStops = ColorStopUtils.INSTANCE.getFixedColorStops(linearGradient.colorStops, (float) Math.sqrt((f8 * f8) + (f9 * f9)));
        int[] iArr = new int[fixedColorStops.size()];
        float[] fArr3 = new float[fixedColorStops.size()];
        int i6 = 0;
        for (Object obj : fixedColorStops) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC0390o.p();
            }
            ProcessedColorStop processedColorStop = (ProcessedColorStop) obj;
            Integer color = processedColorStop.getColor();
            if (color != null && processedColorStop.getPosition() != null) {
                iArr[i6] = color.intValue();
                fArr3[i6] = processedColorStop.getPosition().floatValue();
            }
            i6 = i7;
        }
        return new android.graphics.LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], iArr, fArr3, Shader.TileMode.CLAMP);
    }
}
