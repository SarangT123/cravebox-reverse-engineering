package com.polidea.rxandroidble2.internal;

import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleIllegalOperationException extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    public final UUID f14207m;

    /* renamed from: n, reason: collision with root package name */
    public final int f14208n;

    /* renamed from: o, reason: collision with root package name */
    public final int f14209o;

    public BleIllegalOperationException(String str, UUID uuid, int i6, int i7) {
        super(str);
        this.f14207m = uuid;
        this.f14208n = i6;
        this.f14209o = i7;
    }
}
