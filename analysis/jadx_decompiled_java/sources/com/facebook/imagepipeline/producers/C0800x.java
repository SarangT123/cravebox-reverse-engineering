package com.facebook.imagepipeline.producers;

import android.util.Pair;
import e1.C1435j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0800x extends T {

    /* renamed from: f, reason: collision with root package name */
    private final X0.k f10592f;

    public C0800x(X0.k kVar, boolean z6, c0 c0Var) {
        super(c0Var, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", z6);
        this.f10592f = kVar;
    }

    @Override // com.facebook.imagepipeline.producers.T
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C1435j g(C1435j c1435j) {
        return C1435j.h(c1435j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.T
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair j(d0 d0Var) {
        return Pair.create(this.f10592f.d(d0Var.i(), d0Var.f()), d0Var.Y());
    }
}
