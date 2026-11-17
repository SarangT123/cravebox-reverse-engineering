package com.facebook.react.bridge;

import com.facebook.yoga.YogaValue;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DimensionPropConverter {
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final YogaValue getDimension(Object obj) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof Double) {
                return new YogaValue((float) ((Number) obj).doubleValue(), com.facebook.yoga.w.POINT);
            }
            if (obj instanceof String) {
                return YogaValue.f11124c.a((String) obj);
            }
            throw new JSApplicationCausedNativeException("DimensionValue: the value must be a number or string.");
        }

        private Companion() {
        }
    }

    public static final YogaValue getDimension(Object obj) {
        return Companion.getDimension(obj);
    }
}
