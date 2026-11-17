package r5;

import S4.k;
import java.util.concurrent.atomic.AtomicReference;
import o5.C1777n;
import s5.AbstractC1911b;
import s5.AbstractC1912c;
import t5.AbstractC1938c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class u extends AbstractC1912c {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f17179a = new AtomicReference(null);

    @Override // s5.AbstractC1912c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(s sVar) {
        if (AbstractC1938c.a(this.f17179a) != null) {
            return false;
        }
        AbstractC1938c.b(this.f17179a, t.f17177a);
        return true;
    }

    public final Object e(X4.e eVar) {
        C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
        c1777n.E();
        if (!com.facebook.jni.a.a(this.f17179a, t.f17177a, c1777n)) {
            k.a aVar = S4.k.f4417m;
            c1777n.resumeWith(S4.k.a(S4.v.f4429a));
        }
        Object objY = c1777n.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Y4.b.e() ? objY : S4.v.f4429a;
    }

    @Override // s5.AbstractC1912c
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public X4.e[] b(s sVar) {
        AbstractC1938c.b(this.f17179a, null);
        return AbstractC1911b.f17281a;
    }

    public final void g() {
        AtomicReference atomicReference = this.f17179a;
        while (true) {
            Object objA = AbstractC1938c.a(atomicReference);
            if (objA == null || objA == t.f17178b) {
                return;
            }
            if (objA == t.f17177a) {
                if (com.facebook.jni.a.a(this.f17179a, objA, t.f17178b)) {
                    return;
                }
            } else if (com.facebook.jni.a.a(this.f17179a, objA, t.f17177a)) {
                k.a aVar = S4.k.f4417m;
                ((C1777n) objA).resumeWith(S4.k.a(S4.v.f4429a));
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f17179a.getAndSet(t.f17177a);
        kotlin.jvm.internal.m.c(andSet);
        return andSet == t.f17178b;
    }
}
