package K;

import androidx.lifecycle.D;
import androidx.lifecycle.E;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements E.b {

    /* renamed from: b, reason: collision with root package name */
    private final f[] f2773b;

    public b(f... initializers) {
        m.f(initializers, "initializers");
        this.f2773b = initializers;
    }

    @Override // androidx.lifecycle.E.b
    public D b(Class modelClass, a extras) {
        m.f(modelClass, "modelClass");
        m.f(extras, "extras");
        D d6 = null;
        for (f fVar : this.f2773b) {
            if (m.b(fVar.a(), modelClass)) {
                Object objD = fVar.b().d(extras);
                d6 = objD instanceof D ? (D) objD : null;
            }
        }
        if (d6 != null) {
            return d6;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
