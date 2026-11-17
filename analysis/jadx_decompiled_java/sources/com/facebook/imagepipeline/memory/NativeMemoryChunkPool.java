package com.facebook.imagepipeline.memory;

import h1.C1502F;
import h1.InterfaceC1503G;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class NativeMemoryChunkPool extends d {
    @InterfaceC1818d
    public NativeMemoryChunkPool(t0.d dVar, C1502F c1502f, InterfaceC1503G interfaceC1503G) {
        super(dVar, c1502f, interfaceC1503G);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public NativeMemoryChunk e(int i6) {
        return new NativeMemoryChunk(i6);
    }
}
