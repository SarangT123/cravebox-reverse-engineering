package com.facebook.react.modules.debug.interfaces;

import com.facebook.react.packagerconnection.PackagerConnectionSettings;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface DeveloperSettings {
    void addMenuItem(String str);

    PackagerConnectionSettings getPackagerConnectionSettings();

    boolean isAnimationFpsDebugEnabled();

    boolean isDeviceDebugEnabled();

    boolean isElementInspectorEnabled();

    boolean isFpsDebugEnabled();

    boolean isHotModuleReplacementEnabled();

    boolean isJSDevModeEnabled();

    boolean isJSMinifyEnabled();

    void setAnimationFpsDebugEnabled(boolean z6);

    void setDeviceDebugEnabled(boolean z6);

    void setElementInspectorEnabled(boolean z6);

    void setFpsDebugEnabled(boolean z6);

    void setHotModuleReplacementEnabled(boolean z6);

    void setJSDevModeEnabled(boolean z6);

    void setJSMinifyEnabled(boolean z6);
}
