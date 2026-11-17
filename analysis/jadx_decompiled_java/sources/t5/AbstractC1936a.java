package t5;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1936a {

    /* renamed from: a, reason: collision with root package name */
    private static final C f17385a = new C("CLOSED");

    public static final AbstractC1937b b(AbstractC1937b abstractC1937b) {
        while (true) {
            Object objG = abstractC1937b.g();
            if (objG == f17385a) {
                return abstractC1937b;
            }
            AbstractC1937b abstractC1937b2 = (AbstractC1937b) objG;
            if (abstractC1937b2 != null) {
                abstractC1937b = abstractC1937b2;
            } else if (abstractC1937b.m()) {
                return abstractC1937b;
            }
        }
    }

    public static final Object c(z zVar, long j6, Function2 function2) {
        while (true) {
            if (zVar.f17428c >= j6 && !zVar.k()) {
                return AbstractC1935A.a(zVar);
            }
            Object objG = zVar.g();
            if (objG == f17385a) {
                return AbstractC1935A.a(f17385a);
            }
            z zVar2 = (z) ((AbstractC1937b) objG);
            if (zVar2 == null) {
                zVar2 = (z) function2.invoke(Long.valueOf(zVar.f17428c + 1), zVar);
                if (zVar.o(zVar2)) {
                    if (zVar.k()) {
                        zVar.n();
                    }
                }
            }
            zVar = zVar2;
        }
    }
}
