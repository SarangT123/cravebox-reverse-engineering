package o5;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1794z {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16835a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1771k f16836b;

    /* renamed from: c, reason: collision with root package name */
    public final g5.o f16837c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f16838d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f16839e;

    public C1794z(Object obj, InterfaceC1771k interfaceC1771k, g5.o oVar, Object obj2, Throwable th) {
        this.f16835a = obj;
        this.f16836b = interfaceC1771k;
        this.f16837c = oVar;
        this.f16838d = obj2;
        this.f16839e = th;
    }

    public static /* synthetic */ C1794z b(C1794z c1794z, Object obj, InterfaceC1771k interfaceC1771k, g5.o oVar, Object obj2, Throwable th, int i6, Object obj3) {
        if ((i6 & 1) != 0) {
            obj = c1794z.f16835a;
        }
        if ((i6 & 2) != 0) {
            interfaceC1771k = c1794z.f16836b;
        }
        if ((i6 & 4) != 0) {
            oVar = c1794z.f16837c;
        }
        if ((i6 & 8) != 0) {
            obj2 = c1794z.f16838d;
        }
        if ((i6 & 16) != 0) {
            th = c1794z.f16839e;
        }
        Throwable th2 = th;
        g5.o oVar2 = oVar;
        return c1794z.a(obj, interfaceC1771k, oVar2, obj2, th2);
    }

    public final C1794z a(Object obj, InterfaceC1771k interfaceC1771k, g5.o oVar, Object obj2, Throwable th) {
        return new C1794z(obj, interfaceC1771k, oVar, obj2, th);
    }

    public final boolean c() {
        return this.f16839e != null;
    }

    public final void d(C1777n c1777n, Throwable th) {
        InterfaceC1771k interfaceC1771k = this.f16836b;
        if (interfaceC1771k != null) {
            c1777n.n(interfaceC1771k, th);
        }
        g5.o oVar = this.f16837c;
        if (oVar != null) {
            c1777n.p(oVar, th, this.f16835a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1794z)) {
            return false;
        }
        C1794z c1794z = (C1794z) obj;
        return kotlin.jvm.internal.m.b(this.f16835a, c1794z.f16835a) && kotlin.jvm.internal.m.b(this.f16836b, c1794z.f16836b) && kotlin.jvm.internal.m.b(this.f16837c, c1794z.f16837c) && kotlin.jvm.internal.m.b(this.f16838d, c1794z.f16838d) && kotlin.jvm.internal.m.b(this.f16839e, c1794z.f16839e);
    }

    public int hashCode() {
        Object obj = this.f16835a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC1771k interfaceC1771k = this.f16836b;
        int iHashCode2 = (iHashCode + (interfaceC1771k == null ? 0 : interfaceC1771k.hashCode())) * 31;
        g5.o oVar = this.f16837c;
        int iHashCode3 = (iHashCode2 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        Object obj2 = this.f16838d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f16839e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f16835a + ", cancelHandler=" + this.f16836b + ", onCancellation=" + this.f16837c + ", idempotentResume=" + this.f16838d + ", cancelCause=" + this.f16839e + ')';
    }

    public /* synthetic */ C1794z(Object obj, InterfaceC1771k interfaceC1771k, g5.o oVar, Object obj2, Throwable th, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i6 & 2) != 0 ? null : interfaceC1771k, (i6 & 4) != 0 ? null : oVar, (i6 & 8) != 0 ? null : obj2, (i6 & 16) != 0 ? null : th);
    }
}
