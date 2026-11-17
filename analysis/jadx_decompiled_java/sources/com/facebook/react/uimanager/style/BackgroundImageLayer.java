package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BackgroundImageLayer {
    public static final Companion Companion = new Companion(null);
    private Gradient gradient;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Gradient parseGradient(ReadableMap readableMap, Context context) {
            if (readableMap.hasKey("type") && readableMap.getType("type") == ReadableType.String) {
                String string = readableMap.getString("type");
                if (m.b(string, "linear-gradient")) {
                    return LinearGradient.Companion.parse(readableMap, context);
                }
                if (m.b(string, "radial-gradient")) {
                    return RadialGradient.Companion.parse(readableMap, context);
                }
            }
            return null;
        }

        public final BackgroundImageLayer parse(ReadableMap readableMap, Context context) {
            Gradient gradient;
            m.f(context, "context");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (readableMap == null || (gradient = parseGradient(readableMap, context)) == null) {
                return null;
            }
            return new BackgroundImageLayer(gradient, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    public /* synthetic */ BackgroundImageLayer(Gradient gradient, DefaultConstructorMarker defaultConstructorMarker) {
        this(gradient);
    }

    public final Shader getShader(float f6, float f7) {
        Gradient gradient = this.gradient;
        if (gradient == null) {
            m.t("gradient");
            gradient = null;
        }
        return gradient.getShader(f6, f7);
    }

    public BackgroundImageLayer() {
    }

    private BackgroundImageLayer(Gradient gradient) {
        this();
        this.gradient = gradient;
    }
}
