package com.facebook.react.views.common;

import android.content.Context;
import android.content.ContextWrapper;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ContextUtils {
    public static final ContextUtils INSTANCE = new ContextUtils();

    private ContextUtils() {
    }

    public static final <T> T findContextOfType(Context context, Class<? extends T> clazz) {
        Context baseContext;
        m.f(clazz, "clazz");
        Object obj = context;
        while (!clazz.isInstance(obj)) {
            if (!(obj instanceof ContextWrapper) || obj == (baseContext = obj.getBaseContext())) {
                return null;
            }
            obj = (T) baseContext;
        }
        return (T) obj;
    }
}
