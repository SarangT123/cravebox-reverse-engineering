package b2;

import c2.AbstractC0731n;
import com.google.android.gms.common.api.a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0666b {

    /* renamed from: a, reason: collision with root package name */
    private final int f9440a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f9441b;

    /* renamed from: c, reason: collision with root package name */
    private final a.d f9442c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9443d;

    private C0666b(com.google.android.gms.common.api.a aVar, a.d dVar, String str) {
        this.f9441b = aVar;
        this.f9442c = dVar;
        this.f9443d = str;
        this.f9440a = AbstractC0731n.b(aVar, dVar, str);
    }

    public static C0666b a(com.google.android.gms.common.api.a aVar, a.d dVar, String str) {
        return new C0666b(aVar, dVar, str);
    }

    public final String b() {
        return this.f9441b.c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0666b)) {
            return false;
        }
        C0666b c0666b = (C0666b) obj;
        return AbstractC0731n.a(this.f9441b, c0666b.f9441b) && AbstractC0731n.a(this.f9442c, c0666b.f9442c) && AbstractC0731n.a(this.f9443d, c0666b.f9443d);
    }

    public final int hashCode() {
        return this.f9440a;
    }
}
