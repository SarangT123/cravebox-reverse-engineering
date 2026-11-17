package androidx.privacysandbox.ads.adservices.measurement;

import S4.v;
import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import kotlin.jvm.functions.Function2;
import o5.C1777n;
import o5.K;
import o5.L;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l extends b {

    /* renamed from: b, reason: collision with root package name */
    private final MeasurementManager f9231b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f9232m;

        /* renamed from: n, reason: collision with root package name */
        private /* synthetic */ Object f9233n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ l f9234o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, l lVar, X4.e eVar) {
            super(2, eVar);
            this.f9234o = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = new a(null, this.f9234o, eVar);
            aVar.f9233n = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f9232m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, X4.e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(v.f4429a);
        }
    }

    public l(MeasurementManager mMeasurementManager) {
        kotlin.jvm.internal.m.f(mMeasurementManager, "mMeasurementManager");
        this.f9231b = mMeasurementManager;
    }

    static /* synthetic */ Object h(l lVar, androidx.privacysandbox.ads.adservices.measurement.a aVar, X4.e eVar) {
        new C1777n(Y4.b.c(eVar), 1).E();
        lVar.i();
        throw null;
    }

    static /* synthetic */ Object j(l lVar, X4.e eVar) {
        C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
        c1777n.E();
        lVar.i().getMeasurementApiStatus(new k(), androidx.core.os.k.a(c1777n));
        Object objY = c1777n.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY;
    }

    static /* synthetic */ Object k(l lVar, Uri uri, InputEvent inputEvent, X4.e eVar) {
        C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
        c1777n.E();
        lVar.i().registerSource(uri, inputEvent, new k(), androidx.core.os.k.a(c1777n));
        Object objY = c1777n.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Y4.b.e() ? objY : v.f4429a;
    }

    static /* synthetic */ Object l(l lVar, m mVar, X4.e eVar) {
        Object objB = L.b(new a(mVar, lVar, null), eVar);
        return objB == Y4.b.e() ? objB : v.f4429a;
    }

    static /* synthetic */ Object m(l lVar, Uri uri, X4.e eVar) {
        C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
        c1777n.E();
        lVar.i().registerTrigger(uri, new k(), androidx.core.os.k.a(c1777n));
        Object objY = c1777n.y();
        if (objY == Y4.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Y4.b.e() ? objY : v.f4429a;
    }

    static /* synthetic */ Object n(l lVar, n nVar, X4.e eVar) {
        new C1777n(Y4.b.c(eVar), 1).E();
        lVar.i();
        throw null;
    }

    static /* synthetic */ Object o(l lVar, o oVar, X4.e eVar) {
        new C1777n(Y4.b.c(eVar), 1).E();
        lVar.i();
        throw null;
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object a(androidx.privacysandbox.ads.adservices.measurement.a aVar, X4.e eVar) {
        return h(this, aVar, eVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object b(X4.e eVar) {
        return j(this, eVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object c(Uri uri, InputEvent inputEvent, X4.e eVar) {
        return k(this, uri, inputEvent, eVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object d(m mVar, X4.e eVar) {
        return l(this, mVar, eVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object e(Uri uri, X4.e eVar) {
        return m(this, uri, eVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object f(n nVar, X4.e eVar) {
        return n(this, nVar, eVar);
    }

    @Override // androidx.privacysandbox.ads.adservices.measurement.b
    public Object g(o oVar, X4.e eVar) {
        return o(this, oVar, eVar);
    }

    protected final MeasurementManager i() {
        return this.f9231b;
    }
}
