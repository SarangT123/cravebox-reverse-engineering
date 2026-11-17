package com.facebook.imagepipeline.producers;

import android.util.Pair;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.imagepipeline.producers.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0785h extends T {

    /* renamed from: f, reason: collision with root package name */
    private final X0.k f10460f;

    public C0785h(X0.k kVar, c0 c0Var) {
        super(c0Var, "BitmapMemoryCacheKeyMultiplexProducer", "multiplex_bmp_cnt");
        this.f10460f = kVar;
    }

    @Override // com.facebook.imagepipeline.producers.T
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC1951a g(AbstractC1951a abstractC1951a) {
        return AbstractC1951a.R(abstractC1951a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.producers.T
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Pair j(d0 d0Var) {
        return Pair.create(this.f10460f.a(d0Var.i(), d0Var.f()), d0Var.Y());
    }
}
