package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.InterfaceC0634j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class FragmentManager$6 implements InterfaceC0634j {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f8845m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ AbstractC0631g f8846n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ x f8847o;

    @Override // androidx.lifecycle.InterfaceC0634j
    public void c(androidx.lifecycle.l lVar, AbstractC0631g.a aVar) {
        if (aVar == AbstractC0631g.a.ON_START && ((Bundle) this.f8847o.f9049k.get(this.f8845m)) != null) {
            throw null;
        }
        if (aVar == AbstractC0631g.a.ON_DESTROY) {
            this.f8846n.c(this);
            this.f8847o.f9050l.remove(this.f8845m);
        }
    }
}
