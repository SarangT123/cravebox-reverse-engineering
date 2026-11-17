package f0;

import d0.f0;
import d0.h0;
import e0.C1425a;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private final h0 f15358a;

    /* renamed from: b, reason: collision with root package name */
    private final f0 f15359b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f15360c = new AtomicBoolean(false);

    public j(h0 h0Var, f0 f0Var) {
        this.f15358a = h0Var;
        this.f15359b = f0Var;
    }

    public void a(C1425a c1425a) {
        f0 f0Var;
        if (!this.f15360c.compareAndSet(false, true) || (f0Var = this.f15359b) == null) {
            return;
        }
        f0Var.a(c1425a);
    }

    public void b(Object obj) {
        h0 h0Var;
        if (!this.f15360c.compareAndSet(false, true) || (h0Var = this.f15358a) == null) {
            return;
        }
        h0Var.a(obj);
    }
}
