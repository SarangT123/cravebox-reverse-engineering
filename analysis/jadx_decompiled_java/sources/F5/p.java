package F5;

import B5.f;
import B5.g;
import F5.k;
import T4.AbstractC0390o;
import T4.E;
import g5.InterfaceC1490a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.json.internal.JsonException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    private static final k.a f1225a = new k.a();

    /* renamed from: b, reason: collision with root package name */
    private static final k.a f1226b = new k.a();

    private static final Map b(B5.d dVar, E5.b bVar) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(bVar, dVar);
        j(dVar, bVar);
        int iF = dVar.f();
        for (int i6 = 0; i6 < iF; i6++) {
            List listH = dVar.h(i6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listH) {
                if (obj instanceof E5.f) {
                    arrayList.add(obj);
                }
            }
            E5.f fVar = (E5.f) AbstractC0390o.b0(arrayList);
            if (fVar != null && (strArrNames = fVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, dVar, lowerCase2, i6);
                }
            }
            if (zD) {
                lowerCase = dVar.g(i6).toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, dVar, lowerCase, i6);
            }
        }
        return linkedHashMap.isEmpty() ? E.g() : linkedHashMap;
    }

    private static final void c(Map map, B5.d dVar, String str, int i6) {
        String str2 = kotlin.jvm.internal.m.b(dVar.e(), f.b.f201a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i6));
            return;
        }
        throw new JsonException("The suggested name '" + str + "' for " + str2 + ' ' + dVar.g(i6) + " is already one of the names for " + str2 + ' ' + dVar.g(((Number) E.h(map, str)).intValue()) + " in " + dVar);
    }

    private static final boolean d(E5.b bVar, B5.d dVar) {
        return bVar.c().h() && kotlin.jvm.internal.m.b(dVar.e(), f.b.f201a);
    }

    public static final Map e(final E5.b bVar, final B5.d descriptor) {
        kotlin.jvm.internal.m.f(bVar, "<this>");
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        return (Map) E5.h.a(bVar).b(descriptor, f1225a, new InterfaceC1490a() { // from class: F5.o
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return p.f(descriptor, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(B5.d dVar, E5.b bVar) {
        return b(dVar, bVar);
    }

    public static final String g(B5.d dVar, E5.b json, int i6) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        kotlin.jvm.internal.m.f(json, "json");
        j(dVar, json);
        return dVar.g(i6);
    }

    public static final int h(B5.d dVar, E5.b json, String name) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(name, "name");
        if (d(json, dVar)) {
            String lowerCase = name.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            return i(dVar, json, lowerCase);
        }
        j(dVar, json);
        int iD = dVar.d(name);
        return (iD == -3 && json.c().o()) ? i(dVar, json, name) : iD;
    }

    private static final int i(B5.d dVar, E5.b bVar, String str) {
        Integer num = (Integer) e(bVar, dVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final E5.g j(B5.d dVar, E5.b json) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        kotlin.jvm.internal.m.f(json, "json");
        if (kotlin.jvm.internal.m.b(dVar.e(), g.a.f202a)) {
            json.c().l();
        }
        return null;
    }
}
