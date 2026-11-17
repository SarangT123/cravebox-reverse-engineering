package com.facebook.common.time;

import q0.InterfaceC1818d;
import x0.InterfaceC2038c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class AwakeTimeSinceBootClock implements InterfaceC2038c {

    @InterfaceC1818d
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @InterfaceC1818d
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // x0.InterfaceC2038c, x0.InterfaceC2037b
    @InterfaceC1818d
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // x0.InterfaceC2038c, x0.InterfaceC2037b
    @InterfaceC1818d
    public long nowNanos() {
        return System.nanoTime();
    }
}
