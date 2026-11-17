package com.google.firebase.crashlytics.ndk;

import Z2.F;
import com.google.firebase.crashlytics.ndk.f;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class g implements T2.h {

    /* renamed from: a, reason: collision with root package name */
    private final f f13629a;

    g(f fVar) {
        this.f13629a = fVar;
    }

    @Override // T2.h
    public File a() {
        return this.f13629a.f13617e;
    }

    @Override // T2.h
    public File b() {
        return this.f13629a.f13619g;
    }

    @Override // T2.h
    public File c() {
        return this.f13629a.f13618f;
    }

    @Override // T2.h
    public F.a d() {
        f.c cVar = this.f13629a.f13613a;
        if (cVar != null) {
            return cVar.f13628b;
        }
        return null;
    }

    @Override // T2.h
    public File e() {
        return this.f13629a.f13613a.f13627a;
    }

    @Override // T2.h
    public File f() {
        return this.f13629a.f13616d;
    }

    @Override // T2.h
    public File g() {
        return this.f13629a.f13615c;
    }
}
