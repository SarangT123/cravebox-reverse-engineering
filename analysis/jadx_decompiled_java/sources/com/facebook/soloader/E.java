package com.facebook.soloader;

import android.os.StrictMode;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class E extends D {
    @Override // com.facebook.soloader.D
    public String c() {
        return "SystemLoadWrapperSoSource";
    }

    @Override // com.facebook.soloader.D
    public int d(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        try {
            System.loadLibrary(str.substring(3, str.length() - 3));
            return 1;
        } catch (Exception e6) {
            p.c("SoLoader", "Error loading library: " + str, e6);
            return 0;
        }
    }

    @Override // com.facebook.soloader.D
    public String toString() {
        return c() + "[" + SysUtil.getClassLoaderLdLoadLibrary() + "]";
    }
}
