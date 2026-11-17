package com.facebook.imagepipeline.nativecode;

import l1.InterfaceC1656c;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class NativeJpegTranscoderFactory implements l1.d {

    /* renamed from: a, reason: collision with root package name */
    private final int f10281a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f10282b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f10283c;

    @InterfaceC1818d
    public NativeJpegTranscoderFactory(int i6, boolean z6, boolean z7) {
        this.f10281a = i6;
        this.f10282b = z6;
        this.f10283c = z7;
    }

    @Override // l1.d
    @InterfaceC1818d
    public InterfaceC1656c createImageTranscoder(U0.c cVar, boolean z6) {
        if (cVar != U0.b.f4623b) {
            return null;
        }
        return new NativeJpegTranscoder(z6, this.f10281a, this.f10282b, this.f10283c);
    }
}
