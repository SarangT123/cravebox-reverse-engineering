package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.ViewDefaults;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class C4 extends D4 {

    /* renamed from: b, reason: collision with root package name */
    private int f11455b;

    /* renamed from: c, reason: collision with root package name */
    private int f11456c;

    /* renamed from: d, reason: collision with root package name */
    private int f11457d;

    /* synthetic */ C4(byte[] bArr, int i6, int i7, boolean z6, byte[] bArr2) {
        super(null);
        this.f11457d = ViewDefaults.NUMBER_OF_LINES;
        this.f11455b = 0;
    }

    public final int c(int i6) {
        int i7 = this.f11457d;
        this.f11457d = 0;
        int i8 = this.f11455b + this.f11456c;
        this.f11455b = i8;
        if (i8 <= 0) {
            this.f11456c = 0;
            return i7;
        }
        this.f11456c = i8;
        this.f11455b = 0;
        return i7;
    }
}
