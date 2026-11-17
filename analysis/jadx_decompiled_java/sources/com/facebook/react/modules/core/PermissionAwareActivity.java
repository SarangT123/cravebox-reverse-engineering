package com.facebook.react.modules.core;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface PermissionAwareActivity {
    int checkPermission(String str, int i6, int i7);

    int checkSelfPermission(String str);

    void requestPermissions(String[] strArr, int i6, PermissionListener permissionListener);

    boolean shouldShowRequestPermissionRationale(String str);
}
