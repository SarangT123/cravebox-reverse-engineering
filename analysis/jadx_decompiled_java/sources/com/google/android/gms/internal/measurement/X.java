package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class X extends AbstractC0938d0 {

    /* renamed from: a, reason: collision with root package name */
    private String f11787a;

    /* renamed from: b, reason: collision with root package name */
    private byte f11788b;

    /* renamed from: c, reason: collision with root package name */
    private int f11789c;

    /* renamed from: d, reason: collision with root package name */
    private int f11790d;

    X() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0938d0
    public final AbstractC0938d0 a(boolean z6) {
        this.f11788b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0938d0
    public final AbstractC0956f0 b() {
        if (this.f11788b == 1 && this.f11787a != null && this.f11789c != 0 && this.f11790d != 0) {
            return new Y(this.f11787a, false, this.f11789c, null, null, this.f11790d, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f11787a == null) {
            sb.append(" fileOwner");
        }
        if (this.f11788b == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.f11789c == 0) {
            sb.append(" fileChecks");
        }
        if (this.f11790d == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0938d0
    final AbstractC0938d0 c(int i6) {
        this.f11789c = i6;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0938d0
    public final AbstractC0938d0 d(int i6) {
        this.f11790d = 1;
        return this;
    }

    public final AbstractC0938d0 e(String str) {
        this.f11787a = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        return this;
    }
}
