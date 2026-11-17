package M5;

import H5.D;
import H5.v;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements v {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3245a = new a();

    private a() {
    }

    @Override // H5.v
    public D intercept(v.a chain) {
        m.f(chain, "chain");
        N5.g gVar = (N5.g) chain;
        return N5.g.c(gVar, 0, gVar.d().s(gVar), null, 0, 0, 0, 61, null).a(gVar.i());
    }
}
