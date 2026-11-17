package B;

import T4.AbstractC0390o;
import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import o5.K;
import o5.L;
import o5.L0;
import o5.Z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: B.a$a, reason: collision with other inner class name */
    public static final class C0004a extends n implements Function1 {

        /* renamed from: n, reason: collision with root package name */
        public static final C0004a f74n = new C0004a();

        C0004a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List d(Context it) {
            m.f(it, "it");
            return AbstractC0390o.i();
        }
    }

    public static final kotlin.properties.b a(String name, z.b bVar, Function1 produceMigrations, K scope) {
        m.f(name, "name");
        m.f(produceMigrations, "produceMigrations");
        m.f(scope, "scope");
        return new c(name, bVar, produceMigrations, scope);
    }

    public static /* synthetic */ kotlin.properties.b b(String str, z.b bVar, Function1 function1, K k6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            bVar = null;
        }
        if ((i6 & 4) != 0) {
            function1 = C0004a.f74n;
        }
        if ((i6 & 8) != 0) {
            k6 = L.a(Z.b().Z(L0.b(null, 1, null)));
        }
        return a(str, bVar, function1, k6);
    }
}
