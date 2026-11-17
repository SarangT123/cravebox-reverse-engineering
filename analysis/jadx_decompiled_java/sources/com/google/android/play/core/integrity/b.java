package com.google.android.play.core.integrity;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends m {

    /* renamed from: a, reason: collision with root package name */
    private String f13462a;

    /* renamed from: b, reason: collision with root package name */
    private t f13463b;

    b() {
    }

    @Override // com.google.android.play.core.integrity.m
    final m a(t tVar) {
        this.f13463b = tVar;
        return this;
    }

    @Override // com.google.android.play.core.integrity.m
    final m b(String str) {
        this.f13462a = str;
        return this;
    }

    @Override // com.google.android.play.core.integrity.m
    final n c() {
        t tVar;
        String str = this.f13462a;
        if (str != null && (tVar = this.f13463b) != null) {
            return new n(str, tVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f13462a == null) {
            sb.append(" token");
        }
        if (this.f13463b == null) {
            sb.append(" integrityDialogWrapper");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
