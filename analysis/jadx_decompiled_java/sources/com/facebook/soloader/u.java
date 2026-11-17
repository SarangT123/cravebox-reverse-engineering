package com.facebook.soloader;

import z1.InterfaceC2141b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u implements InterfaceC2141b {
    @Override // z1.InterfaceC2141b
    public boolean a(String str, int i6) {
        return SoLoader.u(str, (i6 & 1) != 0 ? 16 : 0);
    }
}
