package U3;

import R3.o;
import R3.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements p {

    /* renamed from: m, reason: collision with root package name */
    private final T3.c f4669m;

    public e(T3.c cVar) {
        this.f4669m = cVar;
    }

    @Override // R3.p
    public o a(R3.d dVar, Y3.a aVar) {
        S3.b bVar = (S3.b) aVar.d().getAnnotation(S3.b.class);
        if (bVar == null) {
            return null;
        }
        return b(this.f4669m, dVar, aVar, bVar);
    }

    o b(T3.c cVar, R3.d dVar, Y3.a aVar, S3.b bVar) {
        o oVarA;
        Object objA = cVar.b(Y3.a.a(bVar.value())).a();
        boolean zNullSafe = bVar.nullSafe();
        if (objA instanceof o) {
            oVarA = (o) objA;
        } else {
            if (!(objA instanceof p)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objA.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            oVarA = ((p) objA).a(dVar, aVar);
        }
        return (oVarA == null || !zNullSafe) ? oVarA : oVarA.a();
    }
}
