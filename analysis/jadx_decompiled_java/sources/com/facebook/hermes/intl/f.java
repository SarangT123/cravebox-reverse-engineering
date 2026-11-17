package com.facebook.hermes.intl;

import com.facebook.hermes.intl.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f {
    public static HashMap a(List list, Object obj, List list2) {
        HashMap map = new HashMap();
        e.a aVarF = S0.d.h(S0.d.a(obj, "localeMatcher")).equals("lookup") ? e.f((String[]) list.toArray(new String[list.size()])) : e.c((String[]) list.toArray(new String[list.size()]));
        HashSet<String> hashSet = new HashSet();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Object objB = S0.d.b();
            Object obj2 = objB;
            if (!aVarF.f10218b.isEmpty()) {
                obj2 = objB;
                if (aVarF.f10218b.containsKey(str)) {
                    String str2 = (String) aVarF.f10218b.get(str);
                    boolean zIsEmpty = str2.isEmpty();
                    Object objR = str2;
                    if (zIsEmpty) {
                        objR = S0.d.r("true");
                    }
                    hashSet.add(str);
                    obj2 = objR;
                }
            }
            Object obj3 = obj2;
            if (S0.d.g(obj).containsKey(str)) {
                Object objA = S0.d.a(obj, str);
                boolean zM = S0.d.m(objA);
                Object objO = objA;
                if (zM) {
                    boolean zIsEmpty2 = S0.d.h(objA).isEmpty();
                    objO = objA;
                    if (zIsEmpty2) {
                        objO = S0.d.o(true);
                    }
                }
                obj3 = obj2;
                if (!S0.d.n(objO)) {
                    boolean zEquals = objO.equals(obj2);
                    obj3 = obj2;
                    if (!zEquals) {
                        hashSet.remove(str);
                        obj3 = objO;
                    }
                }
            }
            boolean zJ = S0.d.j(obj3);
            Object objF = obj3;
            if (!zJ) {
                objF = S0.i.f(str, obj3);
            }
            if (!S0.d.m(objF) || S0.i.c(str, S0.d.h(objF), aVarF.f10217a)) {
                map.put(str, objF);
            } else {
                map.put(str, S0.d.b());
            }
        }
        for (String str3 : hashSet) {
            ArrayList arrayList = new ArrayList();
            String strH = S0.d.h(S0.i.f(str3, S0.d.r((String) aVarF.f10218b.get(str3))));
            if (!S0.d.m(strH) || S0.i.c(str3, S0.d.h(strH), aVarF.f10217a)) {
                arrayList.add(strH);
                aVarF.f10217a.g(str3, arrayList);
            }
        }
        map.put("locale", aVarF.f10217a);
        return map;
    }
}
