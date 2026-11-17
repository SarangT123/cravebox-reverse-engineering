package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.C0913a2;
import com.google.android.gms.internal.measurement.C0922b2;
import com.google.android.gms.internal.measurement.C0940d2;
import com.google.android.gms.internal.measurement.C0947e0;
import com.google.android.gms.internal.measurement.C0949e2;
import com.google.android.gms.internal.measurement.C0970g5;
import com.google.android.gms.internal.measurement.C1019m2;
import com.google.android.gms.internal.measurement.C1075t3;
import com.google.android.gms.internal.measurement.C1099w3;
import com.google.android.gms.internal.measurement.D7;
import com.google.android.gms.internal.measurement.E7;
import com.google.android.gms.internal.measurement.InterfaceC0990i7;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class P2 extends AbstractC1142b6 implements InterfaceC1214l {

    /* renamed from: d, reason: collision with root package name */
    private final Map f12529d;

    /* renamed from: e, reason: collision with root package name */
    final Map f12530e;

    /* renamed from: f, reason: collision with root package name */
    final Map f12531f;

    /* renamed from: g, reason: collision with root package name */
    final Map f12532g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f12533h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f12534i;

    /* renamed from: j, reason: collision with root package name */
    final m.e f12535j;

    /* renamed from: k, reason: collision with root package name */
    final InterfaceC0990i7 f12536k;

    /* renamed from: l, reason: collision with root package name */
    private final Map f12537l;

    /* renamed from: m, reason: collision with root package name */
    private final Map f12538m;

    /* renamed from: n, reason: collision with root package name */
    private final Map f12539n;

    P2(q6 q6Var) {
        super(q6Var);
        this.f12529d = new C1679a();
        this.f12530e = new C1679a();
        this.f12531f = new C1679a();
        this.f12532g = new C1679a();
        this.f12533h = new C1679a();
        this.f12537l = new C1679a();
        this.f12538m = new C1679a();
        this.f12539n = new C1679a();
        this.f12534i = new C1679a();
        this.f12535j = new I2(this, 20);
        this.f12536k = new J2(this);
    }

    private final void q(String str) throws Throwable {
        j();
        h();
        AbstractC0733p.f(str);
        Map map = this.f12533h;
        if (map.get(str) == null) {
            C1242p c1242pN0 = this.f12642b.F0().N0(str);
            if (c1242pN0 != null) {
                C0940d2 c0940d2 = (C0940d2) t(str, c1242pN0.f13117a).p();
                r(str, c0940d2);
                this.f12529d.put(str, u((C0949e2) c0940d2.p()));
                map.put(str, (C0949e2) c0940d2.p());
                s(str, (C0949e2) c0940d2.p());
                this.f12537l.put(str, c0940d2.C());
                this.f12538m.put(str, c1242pN0.f13118b);
                this.f12539n.put(str, c1242pN0.f13119c);
                return;
            }
            this.f12529d.put(str, null);
            this.f12531f.put(str, null);
            this.f12530e.put(str, null);
            this.f12532g.put(str, null);
            map.put(str, null);
            this.f12537l.put(str, null);
            this.f12538m.put(str, null);
            this.f12539n.put(str, null);
            this.f12534i.put(str, null);
        }
    }

    private final void r(String str, C0940d2 c0940d2) {
        HashSet hashSet = new HashSet();
        C1679a c1679a = new C1679a();
        C1679a c1679a2 = new C1679a();
        C1679a c1679a3 = new C1679a();
        Iterator it = c0940d2.B().iterator();
        while (it.hasNext()) {
            hashSet.add(((C0913a2) it.next()).E());
        }
        for (int i6 = 0; i6 < c0940d2.s(); i6++) {
            C0922b2 c0922b2 = (C0922b2) c0940d2.u(i6).p();
            if (c0922b2.s().isEmpty()) {
                this.f12243a.a().r().a("EventConfig contained null event name");
            } else {
                String strS = c0922b2.s();
                String strB = u2.w.b(c0922b2.s());
                if (!TextUtils.isEmpty(strB)) {
                    c0922b2.u(strB);
                    c0940d2.v(i6, c0922b2);
                }
                if (c0922b2.v() && c0922b2.w()) {
                    c1679a.put(strS, Boolean.TRUE);
                }
                if (c0922b2.z() && c0922b2.A()) {
                    c1679a2.put(c0922b2.s(), Boolean.TRUE);
                }
                if (c0922b2.B()) {
                    if (c0922b2.C() < 2 || c0922b2.C() > 65535) {
                        this.f12243a.a().r().c("Invalid sampling rate. Event name, sample rate", c0922b2.s(), Integer.valueOf(c0922b2.C()));
                    } else {
                        c1679a3.put(c0922b2.s(), Integer.valueOf(c0922b2.C()));
                    }
                }
            }
        }
        this.f12530e.put(str, hashSet);
        this.f12531f.put(str, c1679a);
        this.f12532g.put(str, c1679a2);
        this.f12534i.put(str, c1679a3);
    }

    private final void s(final String str, C0949e2 c0949e2) {
        if (c0949e2.O() == 0) {
            this.f12535j.e(str);
            return;
        }
        X2 x22 = this.f12243a;
        x22.a().w().b("EES programs found", Integer.valueOf(c0949e2.O()));
        C1099w3 c1099w3 = (C1099w3) c0949e2.N().get(0);
        try {
            C0947e0 c0947e0 = new C0947e0();
            c0947e0.a("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.O2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C0970g5("internal.remoteConfig", new K2(this.f12517m, str));
                }
            });
            c0947e0.a("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.L2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final P2 p22 = this.f12473m;
                    final String str2 = str;
                    return new E7("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.N2
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            P2 p23 = p22;
                            C1276u c1276uF0 = p23.f12642b.F0();
                            String str3 = str2;
                            C1293w2 c1293w2J0 = c1276uF0.J0(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            p23.f12243a.w().A();
                            map.put("gmp_version", 133005L);
                            if (c1293w2J0 != null) {
                                String strD0 = c1293w2J0.D0();
                                if (strD0 != null) {
                                    map.put("app_version", strD0);
                                }
                                map.put("app_version_int", Long.valueOf(c1293w2J0.F0()));
                                map.put("dynamite_version", Long.valueOf(c1293w2J0.b()));
                            }
                            return map;
                        }
                    });
                }
            });
            c0947e0.a("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.M2
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new D7(this.f12484m.f12536k);
                }
            });
            c0947e0.f(c1099w3);
            this.f12535j.d(str, c0947e0);
            x22.a().w().c("EES program loaded for appId, activities", str, Integer.valueOf(c1099w3.G().G()));
            Iterator it = c1099w3.G().E().iterator();
            while (it.hasNext()) {
                x22.a().w().b("EES program activity", ((C1075t3) it.next()).E());
            }
        } catch (zzd unused) {
            this.f12243a.a().o().b("Failed to load EES program. appId", str);
        }
    }

    private final C0949e2 t(String str, byte[] bArr) {
        if (bArr == null) {
            return C0949e2.W();
        }
        try {
            C0949e2 c0949e2 = (C0949e2) ((C0940d2) u6.W(C0949e2.V(), bArr)).p();
            this.f12243a.a().w().c("Parsed config. version, gmp_app_id", c0949e2.E() ? Long.valueOf(c0949e2.G()) : null, c0949e2.H() ? c0949e2.I() : null);
            return c0949e2;
        } catch (zzmr e6) {
            this.f12243a.a().r().c("Unable to merge remote config. appId", C1252q2.x(str), e6);
            return C0949e2.W();
        } catch (RuntimeException e7) {
            this.f12243a.a().r().c("Unable to merge remote config. appId", C1252q2.x(str), e7);
            return C0949e2.W();
        }
    }

    private static final Map u(C0949e2 c0949e2) {
        C1679a c1679a = new C1679a();
        if (c0949e2 != null) {
            for (C1019m2 c1019m2 : c0949e2.J()) {
                c1679a.put(c1019m2.E(), c1019m2.G());
            }
        }
        return c1679a;
    }

    private static final u2.v v(int i6) {
        int i7 = i6 - 1;
        if (i7 == 1) {
            return u2.v.AD_STORAGE;
        }
        if (i7 == 2) {
            return u2.v.ANALYTICS_STORAGE;
        }
        if (i7 == 3) {
            return u2.v.AD_USER_DATA;
        }
        if (i7 != 4) {
            return null;
        }
        return u2.v.AD_PERSONALIZATION;
    }

    protected final void A(String str) {
        h();
        this.f12538m.put(str, null);
    }

    final void B(String str) {
        h();
        this.f12533h.remove(str);
    }

    protected final boolean C(String str, byte[] bArr, String str2, String str3) throws Throwable {
        j();
        h();
        AbstractC0733p.f(str);
        C0940d2 c0940d2 = (C0940d2) t(str, bArr).p();
        r(str, c0940d2);
        s(str, (C0949e2) c0940d2.p());
        this.f12533h.put(str, (C0949e2) c0940d2.p());
        this.f12537l.put(str, c0940d2.C());
        this.f12538m.put(str, str2);
        this.f12539n.put(str, str3);
        this.f12529d.put(str, u((C0949e2) c0940d2.p()));
        this.f12642b.F0().Y(str, new ArrayList(c0940d2.w()));
        try {
            c0940d2.z();
            bArr = ((C0949e2) c0940d2.p()).e();
        } catch (RuntimeException e6) {
            this.f12243a.a().r().c("Unable to serialize reduced-size config. Storing full config instead. appId", C1252q2.x(str), e6);
        }
        C1276u c1276uF0 = this.f12642b.F0();
        AbstractC0733p.f(str);
        c1276uF0.h();
        c1276uF0.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        contentValues.put("e_tag", str3);
        try {
            if (c1276uF0.u0().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c1276uF0.f12243a.a().o().b("Failed to update remote config (got 0). appId", C1252q2.x(str));
            }
        } catch (SQLiteException e7) {
            c1276uF0.f12243a.a().o().c("Error storing remote config. appId", C1252q2.x(str), e7);
        }
        c0940d2.A();
        this.f12533h.put(str, (C0949e2) c0940d2.p());
        return true;
    }

    final boolean D(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        q(str);
        if (H(str) && z6.N(str2)) {
            return true;
        }
        if (I(str) && z6.r0(str2)) {
            return true;
        }
        Map map = (Map) this.f12531f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        q(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f12532g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final Set F(String str) {
        h();
        q(str);
        return (Set) this.f12530e.get(str);
    }

    final int G(String str, String str2) throws Throwable {
        Integer num;
        h();
        q(str);
        Map map = (Map) this.f12534i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    final boolean H(String str) {
        return "1".equals(d(str, "measurement.upload.blacklist_internal"));
    }

    final boolean I(String str) {
        return "1".equals(d(str, "measurement.upload.blacklist_public"));
    }

    final boolean J(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f12530e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("device_model") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f12530e;
        if (map.get(str) != null) {
            return ((Set) map.get(str)).contains("os_version") || ((Set) map.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean L(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f12530e;
        return map.get(str) != null && ((Set) map.get(str)).contains("user_id");
    }

    final boolean M(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f12530e;
        return map.get(str) != null && ((Set) map.get(str)).contains("google_signals");
    }

    final boolean N(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f12530e;
        return map.get(str) != null && ((Set) map.get(str)).contains("app_instance_id");
    }

    final boolean O(String str) throws Throwable {
        h();
        q(str);
        Map map = this.f12530e;
        return map.get(str) != null && ((Set) map.get(str)).contains("enhanced_user_id");
    }

    final boolean P(String str, u2.v vVar) throws Throwable {
        h();
        q(str);
        com.google.android.gms.internal.measurement.Y1 y1R = R(str);
        if (y1R == null) {
            return false;
        }
        Iterator it = y1R.E().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.google.android.gms.internal.measurement.M1 m12 = (com.google.android.gms.internal.measurement.M1) it.next();
            if (vVar == v(m12.G())) {
                if (m12.H() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    final u2.v Q(String str, u2.v vVar) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.Y1 y1R = R(str);
        if (y1R == null) {
            return null;
        }
        for (com.google.android.gms.internal.measurement.O1 o12 : y1R.G()) {
            if (vVar == v(o12.G())) {
                return v(o12.H());
            }
        }
        return null;
    }

    final com.google.android.gms.internal.measurement.Y1 R(String str) {
        h();
        q(str);
        C0949e2 c0949e2W = w(str);
        if (c0949e2W == null || !c0949e2W.R()) {
            return null;
        }
        return c0949e2W.S();
    }

    final boolean S(String str) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.Y1 y1R = R(str);
        return y1R == null || !y1R.I() || y1R.J();
    }

    final SortedSet T(String str) {
        h();
        q(str);
        TreeSet treeSet = new TreeSet();
        com.google.android.gms.internal.measurement.Y1 y1R = R(str);
        if (y1R != null) {
            Iterator it = y1R.H().iterator();
            while (it.hasNext()) {
                treeSet.add(((com.google.android.gms.internal.measurement.V1) it.next()).E());
            }
        }
        return treeSet;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1214l
    public final String d(String str, String str2) throws Throwable {
        h();
        q(str);
        Map map = (Map) this.f12529d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1142b6
    protected final boolean l() {
        return false;
    }

    final u2.u m(String str, u2.v vVar) {
        h();
        q(str);
        com.google.android.gms.internal.measurement.Y1 y1R = R(str);
        if (y1R == null) {
            return u2.u.UNINITIALIZED;
        }
        for (com.google.android.gms.internal.measurement.M1 m12 : y1R.K()) {
            if (v(m12.G()) == vVar) {
                int iH = m12.H() - 1;
                return iH != 1 ? iH != 2 ? u2.u.UNINITIALIZED : u2.u.DENIED : u2.u.GRANTED;
            }
        }
        return u2.u.UNINITIALIZED;
    }

    final boolean n(String str) throws Throwable {
        h();
        q(str);
        com.google.android.gms.internal.measurement.Y1 y1R = R(str);
        if (y1R == null) {
            return false;
        }
        for (com.google.android.gms.internal.measurement.M1 m12 : y1R.E()) {
            if (m12.G() == 3 && m12.I() == 3) {
                return true;
            }
        }
        return false;
    }

    final /* synthetic */ C0947e0 o(String str) throws Throwable {
        j();
        AbstractC0733p.f(str);
        C1242p c1242pN0 = this.f12642b.F0().N0(str);
        if (c1242pN0 == null) {
            return null;
        }
        this.f12243a.a().w().b("Populate EES config from database on cache miss. appId", str);
        s(str, t(str, c1242pN0.f13117a));
        return (C0947e0) this.f12535j.h().get(str);
    }

    final /* synthetic */ Map p() {
        return this.f12529d;
    }

    protected final C0949e2 w(String str) {
        j();
        h();
        AbstractC0733p.f(str);
        q(str);
        return (C0949e2) this.f12533h.get(str);
    }

    final String x(String str) {
        h();
        q(str);
        return (String) this.f12537l.get(str);
    }

    protected final String y(String str) {
        h();
        return (String) this.f12538m.get(str);
    }

    protected final String z(String str) {
        h();
        return (String) this.f12539n.get(str);
    }
}
