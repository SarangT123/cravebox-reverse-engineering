package S4;

import g5.InterfaceC1490a;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class n implements Lazy, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private InterfaceC1490a f4424m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Object f4425n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f4426o;

    public n(InterfaceC1490a initializer, Object obj) {
        kotlin.jvm.internal.m.f(initializer, "initializer");
        this.f4424m = initializer;
        this.f4425n = s.f4427a;
        this.f4426o = obj == null ? this : obj;
    }

    @Override // kotlin.Lazy
    public boolean a() {
        return this.f4425n != s.f4427a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f4425n;
        s sVar = s.f4427a;
        if (obj != sVar) {
            return obj;
        }
        synchronized (this.f4426o) {
            objInvoke = this.f4425n;
            if (objInvoke == sVar) {
                InterfaceC1490a interfaceC1490a = this.f4424m;
                kotlin.jvm.internal.m.c(interfaceC1490a);
                objInvoke = interfaceC1490a.invoke();
                this.f4425n = objInvoke;
                this.f4424m = null;
            }
        }
        return objInvoke;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ n(InterfaceC1490a interfaceC1490a, Object obj, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1490a, (i6 & 2) != 0 ? null : obj);
    }
}
