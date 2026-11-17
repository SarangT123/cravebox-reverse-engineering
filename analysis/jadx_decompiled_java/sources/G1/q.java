package G1;

import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class q implements E1.j {

    /* renamed from: a, reason: collision with root package name */
    private final Set f1361a;

    /* renamed from: b, reason: collision with root package name */
    private final p f1362b;

    /* renamed from: c, reason: collision with root package name */
    private final t f1363c;

    q(Set set, p pVar, t tVar) {
        this.f1361a = set;
        this.f1362b = pVar;
        this.f1363c = tVar;
    }

    @Override // E1.j
    public E1.i a(String str, Class cls, E1.c cVar, E1.h hVar) {
        if (this.f1361a.contains(cVar)) {
            return new s(this.f1362b, str, cVar, hVar, this.f1363c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f1361a));
    }
}
