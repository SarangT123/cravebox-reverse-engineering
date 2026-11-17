package r5;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q5.EnumC1853a;
import s5.AbstractC1913d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: r5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1871b extends AbstractC1913d {

    /* renamed from: p, reason: collision with root package name */
    private final Function2 f17091p;

    public /* synthetic */ C1871b(Function2 function2, X4.i iVar, int i6, EnumC1853a enumC1853a, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i7 & 2) != 0 ? X4.j.f5475m : iVar, (i7 & 4) != 0 ? -2 : i6, (i7 & 8) != 0 ? EnumC1853a.f17010m : enumC1853a);
    }

    static /* synthetic */ Object k(C1871b c1871b, q5.t tVar, X4.e eVar) {
        Object objInvoke = c1871b.f17091p.invoke(tVar, eVar);
        return objInvoke == Y4.b.e() ? objInvoke : S4.v.f4429a;
    }

    @Override // s5.AbstractC1913d
    protected Object f(q5.t tVar, X4.e eVar) {
        return k(this, tVar, eVar);
    }

    @Override // s5.AbstractC1913d
    protected AbstractC1913d g(X4.i iVar, int i6, EnumC1853a enumC1853a) {
        return new C1871b(this.f17091p, iVar, i6, enumC1853a);
    }

    @Override // s5.AbstractC1913d
    public String toString() {
        return "block[" + this.f17091p + "] -> " + super.toString();
    }

    public C1871b(Function2 function2, X4.i iVar, int i6, EnumC1853a enumC1853a) {
        super(iVar, i6, enumC1853a);
        this.f17091p = function2;
    }
}
