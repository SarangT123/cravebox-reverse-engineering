package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.a;
import z2.AbstractC2149g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class k extends a.AbstractC0212a {

    /* renamed from: a, reason: collision with root package name */
    private String f13486a;

    /* renamed from: b, reason: collision with root package name */
    private Long f13487b;

    k() {
    }

    @Override // com.google.android.play.core.integrity.a.AbstractC0212a
    public final a a() {
        String str = this.f13486a;
        if (str == null) {
            throw new IllegalStateException("Missing required properties: nonce");
        }
        AbstractC2149g abstractC2149g = null;
        return new l(str, this.f13487b, abstractC2149g, abstractC2149g);
    }

    @Override // com.google.android.play.core.integrity.a.AbstractC0212a
    public final a.AbstractC0212a b(long j6) {
        this.f13487b = Long.valueOf(j6);
        return this;
    }

    @Override // com.google.android.play.core.integrity.a.AbstractC0212a
    public final a.AbstractC0212a c(String str) {
        if (str == null) {
            throw new NullPointerException("Null nonce");
        }
        this.f13486a = str;
        return this;
    }
}
