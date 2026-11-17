package com.facebook.react.uimanager;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Retention(RetentionPolicy.SOURCE)
/* loaded from: classes.dex */
public @interface ReactStage {
    public static final int BRIDGE_DID_LOAD = 1;
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int MODULE_DID_LOAD = 2;
    public static final int ON_ATTACH_TO_INSTANCE = 101;
    public static final int SURFACE_DID_INITIALIZE = 0;
    public static final int SURFACE_DID_INITIAL_LAYOUT = 5;
    public static final int SURFACE_DID_INITIAL_MOUNTING = 6;
    public static final int SURFACE_DID_INITIAL_RENDERING = 4;
    public static final int SURFACE_DID_RUN = 3;
    public static final int SURFACE_DID_STOP = 7;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int BRIDGE_DID_LOAD = 1;
        public static final int MODULE_DID_LOAD = 2;
        public static final int ON_ATTACH_TO_INSTANCE = 101;
        public static final int SURFACE_DID_INITIALIZE = 0;
        public static final int SURFACE_DID_INITIAL_LAYOUT = 5;
        public static final int SURFACE_DID_INITIAL_MOUNTING = 6;
        public static final int SURFACE_DID_INITIAL_RENDERING = 4;
        public static final int SURFACE_DID_RUN = 3;
        public static final int SURFACE_DID_STOP = 7;

        private Companion() {
        }
    }
}
