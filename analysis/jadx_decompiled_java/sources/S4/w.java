package S4;

import g5.InterfaceC1490a;
import java.io.Serializable;
import kotlin.Lazy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements Lazy, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private InterfaceC1490a f4430m;

    /* renamed from: n, reason: collision with root package name */
    private Object f4431n;

    public w(InterfaceC1490a initializer) {
        kotlin.jvm.internal.m.f(initializer, "initializer");
        this.f4430m = initializer;
        this.f4431n = s.f4427a;
    }

    @Override // kotlin.Lazy
    public boolean a() {
        return this.f4431n != s.f4427a;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        if (this.f4431n == s.f4427a) {
            InterfaceC1490a interfaceC1490a = this.f4430m;
            kotlin.jvm.internal.m.c(interfaceC1490a);
            this.f4431n = interfaceC1490a.invoke();
            this.f4430m = null;
        }
        return this.f4431n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
