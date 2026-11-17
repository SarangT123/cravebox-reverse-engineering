package io.invertase.firebase.config;

import A3.p;
import A3.q;
import A3.r;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.google.firebase.remoteconfig.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o extends io.invertase.firebase.common.b {
    o(Context context, String str) {
        super(context, str);
    }

    public static /* synthetic */ Void g(Bundle bundle, com.google.firebase.f fVar) {
        q.b bVar = new q.b();
        if (bundle.containsKey("minimumFetchInterval")) {
            bVar.e((long) bundle.getDouble("minimumFetchInterval"));
        }
        if (bundle.containsKey("fetchTimeout")) {
            bVar.d((long) bundle.getDouble("fetchTimeout"));
        }
        com.google.firebase.remoteconfig.b.s(fVar).x(bVar.c());
        return null;
    }

    public static /* synthetic */ Void h(com.google.firebase.f fVar, long j6) throws InterruptedException {
        com.google.firebase.remoteconfig.b bVarS = com.google.firebase.remoteconfig.b.s(fVar);
        AbstractC2127m.a(j6 == -1 ? bVarS.n() : bVarS.o(j6));
        return null;
    }

    public static /* synthetic */ void i(HashMap map, com.google.firebase.f fVar, C2125k c2125k) {
        try {
            a.C0215a c0215a = new a.C0215a();
            for (Map.Entry entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    c0215a.e((String) entry.getKey(), (String) value);
                } else if (value instanceof Long) {
                    c0215a.d((String) entry.getKey(), ((Long) value).longValue());
                } else if (value instanceof Integer) {
                    c0215a.d((String) entry.getKey(), ((Integer) value).longValue());
                } else if (value instanceof Double) {
                    c0215a.c((String) entry.getKey(), ((Double) value).doubleValue());
                } else if (value == null) {
                    c0215a.e((String) entry.getKey(), null);
                }
            }
            AbstractC2127m.a(com.google.firebase.remoteconfig.b.s(fVar).z(c0215a.b()));
            c2125k.c(null);
        } catch (Exception e6) {
            c2125k.b(e6);
        }
    }

    private Bundle k(r rVar) {
        Bundle bundle = new Bundle(2);
        bundle.putString("value", rVar.asString());
        int iA = rVar.a();
        if (iA == 1) {
            bundle.putString("source", "default");
            return bundle;
        }
        if (iA != 2) {
            bundle.putString("source", "static");
            return bundle;
        }
        bundle.putString("source", "remote");
        return bundle;
    }

    private int q(String str) {
        return a().getResources().getIdentifier(str, "xml", a().getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void r(String str, com.google.firebase.f fVar) throws Exception {
        XmlResourceParser xml;
        int iQ = q(str);
        try {
            xml = a().getResources().getXml(iQ);
        } catch (Resources.NotFoundException unused) {
            xml = null;
        }
        if (xml == null) {
            throw new Exception("resource_not_found");
        }
        AbstractC2127m.a(com.google.firebase.remoteconfig.b.s(fVar).A(iQ));
        return null;
    }

    private String s(int i6) {
        return i6 != -1 ? i6 != 0 ? i6 != 1 ? i6 != 2 ? "unknown" : "throttled" : "failure" : "no_fetch_yet" : "success";
    }

    AbstractC2124j j(String str) {
        return com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).k();
    }

    AbstractC2124j l(String str) {
        AbstractC2124j abstractC2124jM = com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).m();
        try {
            AbstractC2127m.a(n(str));
        } catch (Exception unused) {
        }
        return abstractC2124jM;
    }

    AbstractC2124j m(String str, final long j6) {
        final com.google.firebase.f fVarP = com.google.firebase.f.p(str);
        return AbstractC2127m.c(d(), new Callable() { // from class: io.invertase.firebase.config.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return o.h(fVarP, j6);
            }
        });
    }

    AbstractC2124j n(String str) {
        return com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).p();
    }

    Map o(String str) {
        Map mapQ = com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).q();
        HashMap map = new HashMap(mapQ.size());
        for (Map.Entry entry : mapQ.entrySet()) {
            map.put((String) entry.getKey(), k((r) entry.getValue()));
        }
        return map;
    }

    public Map p(String str) {
        HashMap map = new HashMap();
        p pVarR = com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).r();
        q qVarC = pVarR.c();
        map.put("values", o(str));
        map.put("lastFetchTime", Long.valueOf(pVarR.b()));
        map.put("lastFetchStatus", s(pVarR.a()));
        map.put("minimumFetchInterval", Long.valueOf(qVarC.b()));
        map.put("fetchTimeout", Long.valueOf(qVarC.a()));
        return map;
    }

    AbstractC2124j t(String str) {
        return com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).w();
    }

    AbstractC2124j u(String str, final Bundle bundle) {
        final com.google.firebase.f fVarP = com.google.firebase.f.p(str);
        return AbstractC2127m.c(d(), new Callable() { // from class: io.invertase.firebase.config.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return o.g(bundle, fVarP);
            }
        });
    }

    AbstractC2124j v(String str, final HashMap map) {
        final C2125k c2125k = new C2125k();
        final com.google.firebase.f fVarP = com.google.firebase.f.p(str);
        d().execute(new Runnable() { // from class: io.invertase.firebase.config.m
            @Override // java.lang.Runnable
            public final void run() {
                o.i(map, fVarP, c2125k);
            }
        });
        return c2125k.a();
    }

    AbstractC2124j w(String str, HashMap map) {
        return com.google.firebase.remoteconfig.b.s(com.google.firebase.f.p(str)).B(map);
    }

    AbstractC2124j x(String str, final String str2) {
        final com.google.firebase.f fVarP = com.google.firebase.f.p(str);
        return AbstractC2127m.c(d(), new Callable() { // from class: io.invertase.firebase.config.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f15843m.r(str2, fVarP);
            }
        });
    }
}
