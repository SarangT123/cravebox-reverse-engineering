package a1;

import com.facebook.imagepipeline.producers.c0;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.k0;
import g1.InterfaceC1479d;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0497b extends AbstractC0496a {
    private C0497b(c0 c0Var, k0 k0Var, InterfaceC1479d interfaceC1479d) {
        super(c0Var, k0Var, interfaceC1479d);
    }

    public static A0.c G(c0 c0Var, k0 k0Var, InterfaceC1479d interfaceC1479d) {
        if (k1.b.d()) {
            k1.b.a("CloseableProducerToDataSourceAdapter#create");
        }
        C0497b c0497b = new C0497b(c0Var, k0Var, interfaceC1479d);
        if (k1.b.d()) {
            k1.b.b();
        }
        return c0497b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // A0.a
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public void g(AbstractC1951a abstractC1951a) {
        AbstractC1951a.T(abstractC1951a);
    }

    @Override // A0.a, A0.c
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public AbstractC1951a getResult() {
        return AbstractC1951a.R((AbstractC1951a) super.getResult());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a1.AbstractC0496a
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void E(AbstractC1951a abstractC1951a, int i6, d0 d0Var) {
        super.E(AbstractC1951a.R(abstractC1951a), i6, d0Var);
    }
}
