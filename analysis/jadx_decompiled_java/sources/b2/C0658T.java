package b2;

import Z1.C0462d;
import b2.AbstractC0680p;
import com.google.android.gms.common.api.a;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0658T extends AbstractC0680p {

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ AbstractC0680p.a f9431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0658T(AbstractC0680p.a aVar, C0462d[] c0462dArr, boolean z6, int i6) {
        super(c0462dArr, z6, i6);
        this.f9431d = aVar;
    }

    @Override // b2.AbstractC0680p
    protected final void b(a.b bVar, C2125k c2125k) {
        this.f9431d.f9491a.accept(bVar, c2125k);
    }
}
