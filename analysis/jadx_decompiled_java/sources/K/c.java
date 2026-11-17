package K;

import androidx.lifecycle.E;
import f5.AbstractC1472a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import k5.InterfaceC1643c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final List f2774a = new ArrayList();

    public final void a(InterfaceC1643c clazz, Function1 initializer) {
        m.f(clazz, "clazz");
        m.f(initializer, "initializer");
        this.f2774a.add(new f(AbstractC1472a.a(clazz), initializer));
    }

    public final E.b b() {
        f[] fVarArr = (f[]) this.f2774a.toArray(new f[0]);
        return new b((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
    }
}
