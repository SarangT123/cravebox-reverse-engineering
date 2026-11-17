package C;

import S4.l;
import S4.v;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import r5.InterfaceC1872c;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements InterfaceC2072h {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2072h f210a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f211m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f212n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2 f213o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, X4.e eVar) {
            super(2, eVar);
            this.f213o = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = new a(this.f213o, eVar);
            aVar.f212n = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, X4.e eVar) {
            return ((a) create(fVar, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f211m;
            if (i6 == 0) {
                l.b(obj);
                f fVar = (f) this.f212n;
                Function2 function2 = this.f213o;
                this.f211m = 1;
                obj = function2.invoke(fVar, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            f fVar2 = (f) obj;
            m.d(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((c) fVar2).f();
            return fVar2;
        }
    }

    public d(InterfaceC2072h delegate) {
        m.f(delegate, "delegate");
        this.f210a = delegate;
    }

    @Override // y.InterfaceC2072h
    public Object a(Function2 function2, X4.e eVar) {
        return this.f210a.a(new a(function2, null), eVar);
    }

    @Override // y.InterfaceC2072h
    public InterfaceC1872c getData() {
        return this.f210a.getData();
    }
}
