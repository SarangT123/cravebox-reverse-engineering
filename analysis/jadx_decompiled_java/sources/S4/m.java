package S4;

import g5.InterfaceC1490a;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class m implements Lazy, Serializable {

    /* renamed from: p, reason: collision with root package name */
    public static final a f4419p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f4420q = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "n");

    /* renamed from: m, reason: collision with root package name */
    private volatile InterfaceC1490a f4421m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Object f4422n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f4423o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public m(InterfaceC1490a initializer) {
        kotlin.jvm.internal.m.f(initializer, "initializer");
        this.f4421m = initializer;
        s sVar = s.f4427a;
        this.f4422n = sVar;
        this.f4423o = sVar;
    }

    @Override // kotlin.Lazy
    public boolean a() {
        return this.f4422n != s.f4427a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj = this.f4422n;
        s sVar = s.f4427a;
        if (obj != sVar) {
            return obj;
        }
        InterfaceC1490a interfaceC1490a = this.f4421m;
        if (interfaceC1490a != null) {
            Object objInvoke = interfaceC1490a.invoke();
            if (androidx.concurrent.futures.b.a(f4420q, this, sVar, objInvoke)) {
                this.f4421m = null;
                return objInvoke;
            }
        }
        return this.f4422n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
