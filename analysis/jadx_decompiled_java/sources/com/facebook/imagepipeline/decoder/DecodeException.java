package com.facebook.imagepipeline.decoder;

import e1.C1435j;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DecodeException extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    private final C1435j f10249m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecodeException(String str, C1435j encodedImage) {
        super(str);
        m.f(encodedImage, "encodedImage");
        this.f10249m = encodedImage;
    }

    public final C1435j a() {
        return this.f10249m;
    }
}
