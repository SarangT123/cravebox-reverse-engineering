package com.facebook.react.uimanager.events;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes.dex */
public @interface EventCategoryDef {
    public static final int CONTINUOUS = 4;
    public static final int CONTINUOUS_END = 1;
    public static final int CONTINUOUS_START = 0;
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int DISCRETE = 3;
    public static final int UNSPECIFIED = 2;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int CONTINUOUS = 4;
        public static final int CONTINUOUS_END = 1;
        public static final int CONTINUOUS_START = 0;
        public static final int DISCRETE = 3;
        public static final int UNSPECIFIED = 2;

        private Companion() {
        }
    }
}
