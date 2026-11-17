package b2;

import Z1.C0462d;
import c2.AbstractC0731n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0643D {

    /* renamed from: a, reason: collision with root package name */
    private final C0666b f9394a;

    /* renamed from: b, reason: collision with root package name */
    private final C0462d f9395b;

    /* synthetic */ C0643D(C0666b c0666b, C0462d c0462d, AbstractC0642C abstractC0642C) {
        this.f9394a = c0666b;
        this.f9395b = c0462d;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C0643D)) {
            C0643D c0643d = (C0643D) obj;
            if (AbstractC0731n.a(this.f9394a, c0643d.f9394a) && AbstractC0731n.a(this.f9395b, c0643d.f9395b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0731n.b(this.f9394a, this.f9395b);
    }

    public final String toString() {
        return AbstractC0731n.c(this).a("key", this.f9394a).a("feature", this.f9395b).toString();
    }
}
