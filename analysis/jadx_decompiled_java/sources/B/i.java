package B;

import C.f;
import S4.l;
import S4.v;
import T4.AbstractC0390o;
import android.content.Context;
import g5.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static final Set f97a = new LinkedHashSet();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends k implements o {

        /* renamed from: m, reason: collision with root package name */
        int f98m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f99n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f100o;

        a(X4.e eVar) {
            super(3, eVar);
        }

        @Override // g5.o
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object c(A.c cVar, C.f fVar, X4.e eVar) {
            a aVar = new a(eVar);
            aVar.f99n = cVar;
            aVar.f100o = fVar;
            return aVar.invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f98m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            A.c cVar = (A.c) this.f99n;
            C.f fVar = (C.f) this.f100o;
            Set setKeySet = fVar.a().keySet();
            ArrayList arrayList = new ArrayList(AbstractC0390o.q(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((f.a) it.next()).a());
            }
            Map mapA = cVar.a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapA.entrySet()) {
                if (!arrayList.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C.c cVarC = fVar.c();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    cVarC.i(C.i.a(str), value);
                } else if (value instanceof Float) {
                    cVarC.i(C.i.d(str), value);
                } else if (value instanceof Integer) {
                    cVarC.i(C.i.e(str), value);
                } else if (value instanceof Long) {
                    cVarC.i(C.i.f(str), value);
                } else if (value instanceof String) {
                    cVarC.i(C.i.g(str), value);
                } else if (value instanceof Set) {
                    f.a aVarH = C.i.h(str);
                    m.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    cVarC.i(aVarH, (Set) value);
                }
            }
            return cVarC.d();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f101m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f102n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Set f103o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, X4.e eVar) {
            super(2, eVar);
            this.f103o = set;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            b bVar = new b(this.f103o, eVar);
            bVar.f102n = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C.f fVar, X4.e eVar) {
            return ((b) create(fVar, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f101m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            Set setKeySet = ((C.f) this.f102n).a().keySet();
            ArrayList arrayList = new ArrayList(AbstractC0390o.q(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((f.a) it.next()).a());
            }
            boolean z6 = true;
            if (this.f103o != i.c()) {
                Set set = this.f103o;
                if (set == null || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                            break;
                        }
                    }
                    z6 = false;
                } else {
                    z6 = false;
                }
            }
            return kotlin.coroutines.jvm.internal.b.a(z6);
        }
    }

    public static final A.a a(Context context, String sharedPreferencesName, Set keysToMigrate) {
        m.f(context, "context");
        m.f(sharedPreferencesName, "sharedPreferencesName");
        m.f(keysToMigrate, "keysToMigrate");
        return keysToMigrate == f97a ? new A.a(context, sharedPreferencesName, null, e(keysToMigrate), d(), 4, null) : new A.a(context, sharedPreferencesName, keysToMigrate, e(keysToMigrate), d());
    }

    public static /* synthetic */ A.a b(Context context, String str, Set set, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            set = f97a;
        }
        return a(context, str, set);
    }

    public static final Set c() {
        return f97a;
    }

    private static final o d() {
        return new a(null);
    }

    private static final Function2 e(Set set) {
        return new b(set, null);
    }
}
