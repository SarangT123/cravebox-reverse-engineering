package G2;

import G2.a;
import android.content.Context;
import android.os.Bundle;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.internal.measurement.C1073t1;
import com.google.firebase.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import o3.C1746a;
import t2.C1929a;
import u2.H;
import u2.t;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b implements G2.a {

    /* renamed from: c, reason: collision with root package name */
    private static volatile G2.a f1394c;

    /* renamed from: a, reason: collision with root package name */
    final C1929a f1395a;

    /* renamed from: b, reason: collision with root package name */
    final Map f1396b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements a.InterfaceC0030a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f1397a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f1398b;

        a(b bVar, String str) {
            this.f1397a = str;
            Objects.requireNonNull(bVar);
            this.f1398b = bVar;
        }
    }

    b(C1929a c1929a) {
        AbstractC0733p.l(c1929a);
        this.f1395a = c1929a;
        this.f1396b = new ConcurrentHashMap();
    }

    public static G2.a h(f fVar, Context context, o3.d dVar) {
        AbstractC0733p.l(fVar);
        AbstractC0733p.l(context);
        AbstractC0733p.l(dVar);
        AbstractC0733p.l(context.getApplicationContext());
        if (f1394c == null) {
            synchronized (b.class) {
                try {
                    if (f1394c == null) {
                        Bundle bundle = new Bundle(1);
                        if (fVar.y()) {
                            dVar.d(com.google.firebase.b.class, d.f1400m, c.f1399a);
                            bundle.putBoolean("dataCollectionDefaultEnabled", fVar.x());
                        }
                        f1394c = new b(C1073t1.p(context, bundle).q());
                    }
                } finally {
                }
            }
        }
        return f1394c;
    }

    static /* synthetic */ void i(C1746a c1746a) {
        boolean z6 = ((com.google.firebase.b) c1746a.a()).f13536a;
        synchronized (b.class) {
            ((b) AbstractC0733p.l(f1394c)).f1395a.i(z6);
        }
    }

    private final boolean j(String str) {
        if (str.isEmpty()) {
            return false;
        }
        Map map = this.f1396b;
        return map.containsKey(str) && map.get(str) != null;
    }

    @Override // G2.a
    public Map a(boolean z6) {
        return this.f1395a.d(null, null, z6);
    }

    @Override // G2.a
    public a.InterfaceC0030a b(String str, a.b bVar) {
        AbstractC0733p.l(bVar);
        if (com.google.firebase.analytics.connector.internal.b.a(str) && !j(str)) {
            C1929a c1929a = this.f1395a;
            Object dVar = "fiam".equals(str) ? new com.google.firebase.analytics.connector.internal.d(c1929a, bVar) : "clx".equals(str) ? new com.google.firebase.analytics.connector.internal.f(c1929a, bVar) : null;
            if (dVar != null) {
                this.f1396b.put(str, dVar);
                return new a(this, str);
            }
        }
        return null;
    }

    @Override // G2.a
    public void c(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.b(str2, bundle) && com.google.firebase.analytics.connector.internal.b.e(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.f1395a.e(str, str2, bundle);
        }
    }

    @Override // G2.a
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.b.b(str2, bundle)) {
            this.f1395a.a(str, str2, bundle);
        }
    }

    @Override // G2.a
    public int d(String str) {
        return this.f1395a.c(str);
    }

    @Override // G2.a
    public List e(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.f1395a.b(str, str2)) {
            int i6 = com.google.firebase.analytics.connector.internal.b.f13526g;
            AbstractC0733p.l(bundle);
            a.c cVar = new a.c();
            cVar.f1379a = (String) AbstractC0733p.l((String) t.b(bundle, "origin", String.class, null));
            cVar.f1380b = (String) AbstractC0733p.l((String) t.b(bundle, StackTraceHelper.NAME_KEY, String.class, null));
            cVar.f1381c = t.b(bundle, "value", Object.class, null);
            cVar.f1382d = (String) t.b(bundle, "trigger_event_name", String.class, null);
            cVar.f1383e = ((Long) t.b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            cVar.f1384f = (String) t.b(bundle, "timed_out_event_name", String.class, null);
            cVar.f1385g = (Bundle) t.b(bundle, "timed_out_event_params", Bundle.class, null);
            cVar.f1386h = (String) t.b(bundle, "triggered_event_name", String.class, null);
            cVar.f1387i = (Bundle) t.b(bundle, "triggered_event_params", Bundle.class, null);
            cVar.f1388j = ((Long) t.b(bundle, "time_to_live", Long.class, 0L)).longValue();
            cVar.f1389k = (String) t.b(bundle, "expired_event_name", String.class, null);
            cVar.f1390l = (Bundle) t.b(bundle, "expired_event_params", Bundle.class, null);
            cVar.f1392n = ((Boolean) t.b(bundle, AppStateModule.APP_STATE_ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.f1391m = ((Long) t.b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            cVar.f1393o = ((Long) t.b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // G2.a
    public void f(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.d(str, str2)) {
            this.f1395a.h(str, str2, obj);
        }
    }

    @Override // G2.a
    public void g(a.c cVar) {
        String str;
        int i6 = com.google.firebase.analytics.connector.internal.b.f13526g;
        if (cVar == null || (str = cVar.f1379a) == null || str.isEmpty()) {
            return;
        }
        Object obj = cVar.f1381c;
        if ((obj == null || H.b(obj) != null) && com.google.firebase.analytics.connector.internal.b.a(str) && com.google.firebase.analytics.connector.internal.b.d(str, cVar.f1380b)) {
            String str2 = cVar.f1389k;
            if (str2 == null || (com.google.firebase.analytics.connector.internal.b.b(str2, cVar.f1390l) && com.google.firebase.analytics.connector.internal.b.e(str, cVar.f1389k, cVar.f1390l))) {
                String str3 = cVar.f1386h;
                if (str3 == null || (com.google.firebase.analytics.connector.internal.b.b(str3, cVar.f1387i) && com.google.firebase.analytics.connector.internal.b.e(str, cVar.f1386h, cVar.f1387i))) {
                    String str4 = cVar.f1384f;
                    if (str4 == null || (com.google.firebase.analytics.connector.internal.b.b(str4, cVar.f1385g) && com.google.firebase.analytics.connector.internal.b.e(str, cVar.f1384f, cVar.f1385g))) {
                        C1929a c1929a = this.f1395a;
                        Bundle bundle = new Bundle();
                        String str5 = cVar.f1379a;
                        if (str5 != null) {
                            bundle.putString("origin", str5);
                        }
                        String str6 = cVar.f1380b;
                        if (str6 != null) {
                            bundle.putString(StackTraceHelper.NAME_KEY, str6);
                        }
                        Object obj2 = cVar.f1381c;
                        if (obj2 != null) {
                            t.a(bundle, obj2);
                        }
                        String str7 = cVar.f1382d;
                        if (str7 != null) {
                            bundle.putString("trigger_event_name", str7);
                        }
                        bundle.putLong("trigger_timeout", cVar.f1383e);
                        String str8 = cVar.f1384f;
                        if (str8 != null) {
                            bundle.putString("timed_out_event_name", str8);
                        }
                        Bundle bundle2 = cVar.f1385g;
                        if (bundle2 != null) {
                            bundle.putBundle("timed_out_event_params", bundle2);
                        }
                        String str9 = cVar.f1386h;
                        if (str9 != null) {
                            bundle.putString("triggered_event_name", str9);
                        }
                        Bundle bundle3 = cVar.f1387i;
                        if (bundle3 != null) {
                            bundle.putBundle("triggered_event_params", bundle3);
                        }
                        bundle.putLong("time_to_live", cVar.f1388j);
                        String str10 = cVar.f1389k;
                        if (str10 != null) {
                            bundle.putString("expired_event_name", str10);
                        }
                        Bundle bundle4 = cVar.f1390l;
                        if (bundle4 != null) {
                            bundle.putBundle("expired_event_params", bundle4);
                        }
                        bundle.putLong("creation_timestamp", cVar.f1391m);
                        bundle.putBoolean(AppStateModule.APP_STATE_ACTIVE, cVar.f1392n);
                        bundle.putLong("triggered_timestamp", cVar.f1393o);
                        c1929a.g(bundle);
                    }
                }
            }
        }
    }
}
