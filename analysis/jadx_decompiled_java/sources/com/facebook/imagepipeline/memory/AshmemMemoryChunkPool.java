package com.facebook.imagepipeline.memory;

import android.annotation.TargetApi;
import com.facebook.react.views.text.TextAttributeProps;
import h1.C1502F;
import h1.C1509f;
import h1.InterfaceC1503G;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
@TargetApi(TextAttributeProps.TA_KEY_TEXT_TRANSFORM)
/* loaded from: classes.dex */
public class AshmemMemoryChunkPool extends d {
    @InterfaceC1818d
    public AshmemMemoryChunkPool(t0.d dVar, C1502F c1502f, InterfaceC1503G interfaceC1503G) {
        super(dVar, c1502f, interfaceC1503G);
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public C1509f e(int i6) {
        return new C1509f(i6);
    }
}
