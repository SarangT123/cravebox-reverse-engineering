package com.google.firebase.remoteconfig.internal;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class x implements A3.r {

    /* renamed from: a, reason: collision with root package name */
    private final String f14122a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14123b;

    x(String str, int i6) {
        this.f14122a = str;
        this.f14123b = i6;
    }

    private void b() {
        if (this.f14122a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // A3.r
    public int a() {
        return this.f14123b;
    }

    @Override // A3.r
    public String asString() {
        if (this.f14123b == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        b();
        return this.f14122a;
    }
}
