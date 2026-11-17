package com.facebook.react.defaults;

import com.facebook.soloader.SoLoader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DefaultSoLoader {
    public static final DefaultSoLoader INSTANCE = new DefaultSoLoader();

    private DefaultSoLoader() {
    }

    public static final synchronized void maybeLoadSoLibrary() {
        SoLoader.t("react_newarchdefaults");
        try {
            SoLoader.t("appmodules");
        } catch (UnsatisfiedLinkError unused) {
        }
    }
}
