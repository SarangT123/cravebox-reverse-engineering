package com.facebook.yoga;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e extends c {

    /* renamed from: c, reason: collision with root package name */
    long f11145c;

    private e(long j6) {
        if (j6 == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f11145c = j6;
    }

    @Override // com.facebook.yoga.c
    public void a(k kVar) {
        YogaNative.jni_YGConfigSetErrataJNI(this.f11145c, kVar.i());
    }

    @Override // com.facebook.yoga.c
    public void b(float f6) {
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(this.f11145c, f6);
    }

    e() {
        this(YogaNative.jni_YGConfigNewJNI());
    }
}
