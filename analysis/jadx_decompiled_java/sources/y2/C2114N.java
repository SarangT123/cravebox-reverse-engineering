package y2;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2114N implements InterfaceC2117c {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ Collection f18128a;

    C2114N(Collection collection) {
        this.f18128a = collection;
    }

    @Override // y2.InterfaceC2117c
    public final /* bridge */ /* synthetic */ Object a(AbstractC2124j abstractC2124j) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f18128a);
        return AbstractC2127m.e(arrayList);
    }
}
