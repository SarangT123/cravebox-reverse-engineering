package T2;

import T4.AbstractC0390o;
import Y2.p;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements D3.f {

    /* renamed from: a, reason: collision with root package name */
    private final p f4489a;

    public e(p userMetadata) {
        m.f(userMetadata, "userMetadata");
        this.f4489a = userMetadata;
    }

    @Override // D3.f
    public void a(D3.e rolloutsState) {
        m.f(rolloutsState, "rolloutsState");
        p pVar = this.f4489a;
        Set<D3.d> setB = rolloutsState.b();
        m.e(setB, "getRolloutAssignments(...)");
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(setB, 10));
        for (D3.d dVar : setB) {
            arrayList.add(Y2.j.b(dVar.d(), dVar.b(), dVar.c(), dVar.f(), dVar.e()));
        }
        pVar.r(arrayList);
        g.f().b("Updated Crashlytics Rollout State");
    }
}
