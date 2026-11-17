package com.facebook.react.uimanager.style;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class BackgroundSize {
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Map.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BackgroundSize parse(Dynamic dynamic) {
            ReadableMap readableMapAsMap;
            BackgroundSizeLengthPercentage backgroundSizeLengthPercentage;
            if (dynamic == null) {
                return null;
            }
            if (WhenMappings.$EnumSwitchMapping$0[dynamic.getType().ordinal()] != 1 || (readableMapAsMap = dynamic.asMap()) == null || (backgroundSizeLengthPercentage = BackgroundSizeLengthPercentage.Companion.parse(readableMapAsMap)) == null) {
                return null;
            }
            return new LengthPercentageAuto(backgroundSizeLengthPercentage);
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class LengthPercentageAuto extends BackgroundSize {
        private final BackgroundSizeLengthPercentage lengthPercentage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LengthPercentageAuto(BackgroundSizeLengthPercentage lengthPercentage) {
            super(null);
            m.f(lengthPercentage, "lengthPercentage");
            this.lengthPercentage = lengthPercentage;
        }

        public final BackgroundSizeLengthPercentage getLengthPercentage() {
            return this.lengthPercentage;
        }
    }

    public /* synthetic */ BackgroundSize(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BackgroundSize() {
    }
}
