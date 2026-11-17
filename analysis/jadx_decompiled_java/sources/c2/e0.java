package c2;

import Z1.C0460b;
import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e0 extends Q {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ AbstractC0720c f9645g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(AbstractC0720c abstractC0720c, int i6, Bundle bundle) {
        super(abstractC0720c, i6, bundle);
        Objects.requireNonNull(abstractC0720c);
        this.f9645g = abstractC0720c;
    }

    @Override // c2.Q
    protected final boolean e() {
        this.f9645g.f9608p.a(C0460b.f6023r);
        return true;
    }

    @Override // c2.Q
    protected final void f(C0460b c0460b) {
        AbstractC0720c abstractC0720c = this.f9645g;
        if (abstractC0720c.t() && abstractC0720c.Z()) {
            abstractC0720c.Y(16);
        } else {
            abstractC0720c.f9608p.a(c0460b);
            abstractC0720c.L(c0460b);
        }
    }
}
