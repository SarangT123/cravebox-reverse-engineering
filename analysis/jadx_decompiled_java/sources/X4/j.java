package X4;

import X4.i;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements i, Serializable {

    /* renamed from: m, reason: collision with root package name */
    public static final j f5475m = new j();

    private j() {
    }

    @Override // X4.i
    public i Z(i context) {
        m.f(context, "context");
        return context;
    }

    @Override // X4.i
    public i.b f(i.c key) {
        m.f(key, "key");
        return null;
    }

    @Override // X4.i
    public i g0(i.c key) {
        m.f(key, "key");
        return this;
    }

    public int hashCode() {
        return 0;
    }

    @Override // X4.i
    public Object j0(Object obj, Function2 operation) {
        m.f(operation, "operation");
        return obj;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
