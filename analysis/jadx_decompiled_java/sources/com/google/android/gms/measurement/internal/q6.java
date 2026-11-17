package com.google.android.gms.measurement.internal;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import c2.AbstractC0733p;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.internal.measurement.AbstractC0956f0;
import com.google.android.gms.internal.measurement.C0949e2;
import com.google.android.gms.internal.measurement.C1036o3;
import com.google.android.gms.internal.measurement.C1044p3;
import com.google.android.gms.internal.measurement.C1051q2;
import com.google.android.gms.internal.measurement.C1082u2;
import com.google.android.gms.internal.measurement.C1094v6;
import com.google.android.gms.internal.measurement.EnumC0986i3;
import com.google.android.gms.internal.measurement.X6;
import com.google.android.gms.internal.measurement.zzmr;
import g2.C1482b;
import i2.C1582e;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import m.C1679a;
import u2.EnumC1963F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q6 implements C3 {

    /* renamed from: K, reason: collision with root package name */
    private static volatile q6 f13159K;

    /* renamed from: A, reason: collision with root package name */
    private long f13160A;

    /* renamed from: B, reason: collision with root package name */
    private final Map f13161B;

    /* renamed from: C, reason: collision with root package name */
    private final Map f13162C;

    /* renamed from: D, reason: collision with root package name */
    private final Map f13163D;

    /* renamed from: F, reason: collision with root package name */
    private E4 f13165F;

    /* renamed from: G, reason: collision with root package name */
    private String f13166G;

    /* renamed from: H, reason: collision with root package name */
    private AbstractC1297x f13167H;

    /* renamed from: I, reason: collision with root package name */
    private long f13168I;

    /* renamed from: a, reason: collision with root package name */
    private final P2 f13170a;

    /* renamed from: b, reason: collision with root package name */
    private final C1286v2 f13171b;

    /* renamed from: c, reason: collision with root package name */
    private C1276u f13172c;

    /* renamed from: d, reason: collision with root package name */
    private C1307y2 f13173d;

    /* renamed from: e, reason: collision with root package name */
    private V5 f13174e;

    /* renamed from: f, reason: collision with root package name */
    private C1159e f13175f;

    /* renamed from: g, reason: collision with root package name */
    private final u6 f13176g;

    /* renamed from: h, reason: collision with root package name */
    private C4 f13177h;

    /* renamed from: i, reason: collision with root package name */
    private C1310y5 f13178i;

    /* renamed from: j, reason: collision with root package name */
    private final C1158d6 f13179j;

    /* renamed from: k, reason: collision with root package name */
    private H2 f13180k;

    /* renamed from: l, reason: collision with root package name */
    private final X2 f13181l;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13183n;

    /* renamed from: o, reason: collision with root package name */
    long f13184o;

    /* renamed from: p, reason: collision with root package name */
    private List f13185p;

    /* renamed from: r, reason: collision with root package name */
    private int f13187r;

    /* renamed from: s, reason: collision with root package name */
    private int f13188s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f13189t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f13190u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f13191v;

    /* renamed from: w, reason: collision with root package name */
    private FileLock f13192w;

    /* renamed from: x, reason: collision with root package name */
    private FileChannel f13193x;

    /* renamed from: y, reason: collision with root package name */
    private List f13194y;

    /* renamed from: z, reason: collision with root package name */
    private List f13195z;

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f13182m = new AtomicBoolean(false);

    /* renamed from: q, reason: collision with root package name */
    private final Deque f13186q = new LinkedList();

    /* renamed from: E, reason: collision with root package name */
    private final Map f13164E = new HashMap();

    /* renamed from: J, reason: collision with root package name */
    private final y6 f13169J = new l6(this);

    q6(r6 r6Var, X2 x22) {
        AbstractC0733p.l(r6Var);
        this.f13181l = X2.O(r6Var.f13211a, null, null);
        this.f13160A = -1L;
        this.f13179j = new C1158d6(this);
        u6 u6Var = new u6(this);
        u6Var.k();
        this.f13176g = u6Var;
        C1286v2 c1286v2 = new C1286v2(this);
        c1286v2.k();
        this.f13171b = c1286v2;
        P2 p22 = new P2(this);
        p22.k();
        this.f13170a = p22;
        this.f13161B = new HashMap();
        this.f13162C = new HashMap();
        this.f13163D = new HashMap();
        b().t(new RunnableC1166e6(this, r6Var));
    }

    public static q6 F(Context context) {
        AbstractC0733p.l(context);
        AbstractC0733p.l(context.getApplicationContext());
        if (f13159K == null) {
            synchronized (q6.class) {
                try {
                    if (f13159K == null) {
                        f13159K = new q6((r6) AbstractC0733p.l(new r6(context)), null);
                    }
                } finally {
                }
            }
        }
        return f13159K;
    }

    static final void G(com.google.android.gms.internal.measurement.L2 l22, int i6, String str) {
        List listS = l22.s();
        for (int i7 = 0; i7 < listS.size(); i7++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.Q2) listS.get(i7)).G())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
        p2R.u("_err");
        p2R.A(i6);
        com.google.android.gms.internal.measurement.Q2 q22 = (com.google.android.gms.internal.measurement.Q2) p2R.p();
        com.google.android.gms.internal.measurement.P2 p2R2 = com.google.android.gms.internal.measurement.Q2.R();
        p2R2.u("_ev");
        p2R2.w(str);
        com.google.android.gms.internal.measurement.Q2 q23 = (com.google.android.gms.internal.measurement.Q2) p2R2.p();
        l22.A(q22);
        l22.A(q23);
    }

    static final void H(com.google.android.gms.internal.measurement.L2 l22, String str) {
        List listS = l22.s();
        for (int i6 = 0; i6 < listS.size(); i6++) {
            if (str.equals(((com.google.android.gms.internal.measurement.Q2) listS.get(i6)).G())) {
                l22.G(i6);
                return;
            }
        }
    }

    private final int I(String str, C1235o c1235o) {
        u2.v vVar;
        u2.u uVarM;
        P2 p22 = this.f13170a;
        if (p22.R(str) == null) {
            c1235o.c(u2.v.AD_PERSONALIZATION, EnumC1228n.FAILSAFE);
            return 1;
        }
        C1293w2 c1293w2J0 = F0().J0(str);
        if (c1293w2J0 != null && C1153d1.c(c1293w2J0.I()).a() == u2.u.POLICY && (uVarM = p22.m(str, (vVar = u2.v.AD_PERSONALIZATION))) != u2.u.UNINITIALIZED) {
            c1235o.c(vVar, EnumC1228n.REMOTE_ENFORCED_DEFAULT);
            return uVarM == u2.u.GRANTED ? 0 : 1;
        }
        u2.v vVar2 = u2.v.AD_PERSONALIZATION;
        c1235o.c(vVar2, EnumC1228n.REMOTE_DEFAULT);
        return p22.P(str, vVar2) ? 0 : 1;
    }

    private final Map J(com.google.android.gms.internal.measurement.M2 m22) {
        HashMap map = new HashMap();
        K0();
        for (Map.Entry entry : u6.t(m22, "gad_").entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    private final AbstractC1297x K() {
        if (this.f13167H == null) {
            this.f13167H = new C1190h6(this, this.f13181l);
        }
        return this.f13167H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public final void v0() {
        b().h();
        if (this.f13186q.isEmpty() || K().c()) {
            return;
        }
        long jMax = Math.max(0L, ((Integer) AbstractC1154d2.f12778C0.b(null)).intValue() - (f().c() - this.f13168I));
        a().w().b("Scheduling notify next app runnable, delay in ms", Long.valueOf(jMax));
        K().b(jMax);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private final boolean M(java.lang.String r44, long r45) {
        /*
            Method dump skipped, instructions count: 3598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.M(java.lang.String, long):boolean");
    }

    private final void N(com.google.android.gms.internal.measurement.X2 x22, long j6, boolean z6) {
        Object obj;
        String str = true != z6 ? "_lte" : "_se";
        x6 x6VarB0 = F0().B0(x22.H(), str);
        x6 x6Var = (x6VarB0 == null || (obj = x6VarB0.f13409e) == null) ? new x6(x22.H(), "auto", str, f().a(), Long.valueOf(j6)) : new x6(x22.H(), "auto", str, f().a(), Long.valueOf(((Long) obj).longValue() + j6));
        C1036o3 c1036o3Q = C1044p3.Q();
        c1036o3Q.u(str);
        c1036o3Q.s(f().a());
        Object obj2 = x6Var.f13409e;
        c1036o3Q.z(((Long) obj2).longValue());
        C1044p3 c1044p3 = (C1044p3) c1036o3Q.p();
        int iX = u6.X(x22, str);
        if (iX >= 0) {
            x22.b1(iX, c1044p3);
        } else {
            x22.c1(c1044p3);
        }
        if (j6 > 0) {
            F0().A0(x6Var);
            a().w().c("Updated engagement user property. scope, value", true != z6 ? "lifetime" : "session-scoped", obj2);
        }
    }

    private final boolean O(com.google.android.gms.internal.measurement.L2 l22, com.google.android.gms.internal.measurement.L2 l23) {
        AbstractC0733p.a("_e".equals(l22.H()));
        K0();
        com.google.android.gms.internal.measurement.Q2 q2R = u6.r((com.google.android.gms.internal.measurement.M2) l22.p(), "_sc");
        String strI = q2R == null ? null : q2R.I();
        K0();
        com.google.android.gms.internal.measurement.Q2 q2R2 = u6.r((com.google.android.gms.internal.measurement.M2) l23.p(), "_pc");
        String strI2 = q2R2 != null ? q2R2.I() : null;
        if (strI2 == null || !strI2.equals(strI)) {
            return false;
        }
        AbstractC0733p.a("_e".equals(l22.H()));
        K0();
        com.google.android.gms.internal.measurement.Q2 q2R3 = u6.r((com.google.android.gms.internal.measurement.M2) l22.p(), "_et");
        if (q2R3 == null || !q2R3.J() || q2R3.K() <= 0) {
            return true;
        }
        long jK = q2R3.K();
        K0();
        com.google.android.gms.internal.measurement.Q2 q2R4 = u6.r((com.google.android.gms.internal.measurement.M2) l23.p(), "_et");
        if (q2R4 != null && q2R4.K() > 0) {
            jK += q2R4.K();
        }
        K0();
        u6.o(l23, "_et", Long.valueOf(jK));
        K0();
        u6.o(l22, "_fr", 1L);
        return true;
    }

    private final boolean P() {
        b().h();
        O0();
        return F0().B() || !TextUtils.isEmpty(F0().r());
    }

    private static String Q(Map map, String str) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    private final void R() {
        long jMax;
        long jMax2;
        b().h();
        O0();
        if (this.f13184o > 0) {
            long jAbs = 3600000 - Math.abs(f().c() - this.f13184o);
            if (jAbs > 0) {
                a().w().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                G0().b();
                H0().n();
                return;
            }
            this.f13184o = 0L;
        }
        if (!this.f13181l.m() || !P()) {
            a().w().a("Nothing to upload or uploading impossible");
            G0().b();
            H0().n();
            return;
        }
        long jA = f().a();
        B0();
        long jMax3 = Math.max(0L, ((Long) AbstractC1154d2.f12803P.b(null)).longValue());
        boolean z6 = true;
        if (!F0().D() && !F0().s()) {
            z6 = false;
        }
        if (z6) {
            String strI = B0().i();
            if (TextUtils.isEmpty(strI) || ".none.".equals(strI)) {
                B0();
                jMax = Math.max(0L, ((Long) AbstractC1154d2.f12791J.b(null)).longValue());
            } else {
                B0();
                jMax = Math.max(0L, ((Long) AbstractC1154d2.f12793K.b(null)).longValue());
            }
        } else {
            B0();
            jMax = Math.max(0L, ((Long) AbstractC1154d2.f12789I.b(null)).longValue());
        }
        long jA2 = this.f13178i.f13427h.a();
        long jA3 = this.f13178i.f13428i.a();
        long j6 = 0;
        boolean z7 = z6;
        long jMax4 = Math.max(F0().y(), F0().A());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jA - Math.abs(jMax4 - jA);
            long jAbs3 = jA - Math.abs(jA2 - jA);
            long jAbs4 = jA - Math.abs(jA3 - jA);
            jMax2 = jMax3 + jAbs2;
            long jMax5 = Math.max(jAbs3, jAbs4);
            if (z7 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            if (!K0().S(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i6 = 0;
                while (true) {
                    B0();
                    if (i6 >= Math.min(20, Math.max(0, ((Integer) AbstractC1154d2.f12807R.b(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    B0();
                    jMax2 += Math.max(j6, ((Long) AbstractC1154d2.f12805Q.b(null)).longValue()) * (1 << i6);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i6++;
                    j6 = 0;
                }
            }
            j6 = 0;
        }
        if (jMax2 == j6) {
            a().w().a("Next upload time is 0");
            G0().b();
            H0().n();
            return;
        }
        if (!E0().m()) {
            a().w().a("No network");
            G0().a();
            H0().n();
            return;
        }
        long jA4 = this.f13178i.f13426g.a();
        B0();
        long jMax6 = Math.max(0L, ((Long) AbstractC1154d2.f12785G.b(null)).longValue());
        if (!K0().S(jA4, jMax6)) {
            jMax2 = Math.max(jMax2, jA4 + jMax6);
        }
        G0().b();
        long jA5 = jMax2 - f().a();
        if (jA5 <= 0) {
            B0();
            jA5 = Math.max(0L, ((Long) AbstractC1154d2.f12795L.b(null)).longValue());
            this.f13178i.f13427h.b(f().a());
        }
        a().w().b("Upload scheduled in approximately ms", Long.valueOf(jA5));
        H0().m(jA5);
    }

    private final void S() {
        b().h();
        if (this.f13189t || this.f13190u || this.f13191v) {
            a().w().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f13189t), Boolean.valueOf(this.f13190u), Boolean.valueOf(this.f13191v));
            return;
        }
        a().w().a("Stopping uploading service(s)");
        List list = this.f13185p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) AbstractC0733p.l(this.f13185p)).clear();
    }

    private final Boolean T(C1293w2 c1293w2) {
        try {
            if (c1293w2.F0() != -2147483648L) {
                if (c1293w2.F0() == C1582e.a(this.f13181l.e()).e(c1293w2.o0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = C1582e.a(this.f13181l.e()).e(c1293w2.o0(), 0).versionName;
                String strD0 = c1293w2.D0();
                if (strD0 != null && strD0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final B6 U(String str) {
        C1293w2 c1293w2J0 = F0().J0(str);
        if (c1293w2J0 == null || TextUtils.isEmpty(c1293w2J0.D0())) {
            a().v().b("No app data available; dropping", str);
            return null;
        }
        Boolean boolT = T(c1293w2J0);
        if (boolT == null || boolT.booleanValue()) {
            return new B6(str, c1293w2J0.r0(), c1293w2J0.D0(), c1293w2J0.F0(), c1293w2J0.H0(), c1293w2J0.J0(), c1293w2J0.L0(), (String) null, c1293w2J0.d(), false, c1293w2J0.x0(), 0L, 0, c1293w2J0.P(), false, c1293w2J0.R(), c1293w2J0.b(), c1293w2J0.T(), g(str).l(), PointerEventHelper.POINTER_TYPE_UNKNOWN, (String) null, c1293w2J0.V(), c1293w2J0.X(), g(str).b(), R0(str).e(), c1293w2J0.b0(), c1293w2J0.j0(), c1293w2J0.l0(), c1293w2J0.I(), 0L, c1293w2J0.M());
        }
        a().o().b("App version does not match; dropping. appId", C1252q2.x(str));
        return null;
    }

    private final boolean V(String str, String str2) {
        C cV0 = F0().v0(str, str2);
        return cV0 == null || cV0.f12306c < 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void W(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    private static final boolean X(B6 b6) {
        return !TextUtils.isEmpty(b6.f12291n);
    }

    private static final AbstractC1142b6 Y(AbstractC1142b6 abstractC1142b6) {
        if (abstractC1142b6 == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (abstractC1142b6.i()) {
            return abstractC1142b6;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1142b6.getClass())));
    }

    private static final Boolean Z(B6 b6) {
        Boolean bool = b6.f12274B;
        String str = b6.f12287O;
        if (!TextUtils.isEmpty(str)) {
            u2.u uVarA = C1153d1.c(str).a();
            u2.u uVar = u2.u.UNINITIALIZED;
            int iOrdinal = uVarA.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[Catch: all -> 0x0016, TryCatch #2 {all -> 0x0016, blocks: (B:4:0x0013, B:8:0x001b, B:16:0x0034, B:21:0x0080, B:20:0x0071, B:22:0x008c, B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7, B:88:0x0267), top: B:95:0x0013, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c A[Catch: all -> 0x0016, PHI: r0
      0x008c: PHI (r0v2 int) = (r0v0 int), (r0v37 int) binds: [B:9:0x0027, B:15:0x0032] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0016, blocks: (B:4:0x0013, B:8:0x001b, B:16:0x0034, B:21:0x0080, B:20:0x0071, B:22:0x008c, B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7, B:88:0x0267), top: B:95:0x0013, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d7 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fc A[Catch: all -> 0x0155, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0163 A[Catch: all -> 0x0155, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ba A[Catch: all -> 0x0155, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f8 A[Catch: all -> 0x0155, TRY_LEAVE, TryCatch #0 {all -> 0x0155, blocks: (B:32:0x00eb, B:33:0x00f4, B:35:0x00fc, B:37:0x0113, B:41:0x013d, B:43:0x0147, B:47:0x0158, B:48:0x015d, B:50:0x0163, B:52:0x017a, B:54:0x019f, B:56:0x01ba, B:58:0x01dd, B:59:0x01ee, B:60:0x01f2, B:62:0x01f8, B:63:0x01ff, B:66:0x020c, B:68:0x0210, B:71:0x0217, B:72:0x0218), top: B:93:0x00eb, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0242 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0256 A[Catch: all -> 0x0016, SQLiteException -> 0x00b3, TryCatch #1 {SQLiteException -> 0x00b3, blocks: (B:24:0x00a3, B:27:0x00b6, B:29:0x00c4, B:31:0x00e4, B:73:0x021f, B:75:0x0232, B:77:0x023c, B:85:0x025c, B:79:0x0242, B:81:0x024c, B:83:0x0252, B:84:0x0256, B:86:0x025f, B:87:0x0266, B:30:0x00d7), top: B:94:0x00a3, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void A(boolean r19, int r20, java.lang.Throwable r21, byte[] r22, java.lang.String r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.A(boolean, int, java.lang.Throwable, byte[], java.lang.String, java.util.List):void");
    }

    protected final void A0() {
        b().h();
        F0().u();
        C1276u c1276uF0 = F0();
        c1276uF0.h();
        c1276uF0.j();
        if (c1276uF0.a0()) {
            C1146c2 c1146c2 = AbstractC1154d2.f12882w0;
            if (((Long) c1146c2.b(null)).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseU0 = c1276uF0.u0();
                X2 x22 = c1276uF0.f12243a;
                int iDelete = sQLiteDatabaseU0.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(x22.f().a()), String.valueOf(c1146c2.b(null))});
                if (iDelete > 0) {
                    x22.a().w().b("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                }
            }
        }
        if (this.f13178i.f13427h.a() == 0) {
            this.f13178i.f13427h.b(f().a());
        }
        R();
    }

    final void B(C1293w2 c1293w2) {
        b().h();
        if (TextUtils.isEmpty(c1293w2.r0())) {
            C((String) AbstractC0733p.l(c1293w2.o0()), 204, null, null, null);
            return;
        }
        String str = (String) AbstractC0733p.l(c1293w2.o0());
        a().w().b("Fetching remote configuration", str);
        C0949e2 c0949e2W = D0().w(str);
        String strY = D0().y(str);
        C1679a c1679a = null;
        if (c0949e2W != null) {
            if (!TextUtils.isEmpty(strY)) {
                c1679a = new C1679a();
                c1679a.put("If-Modified-Since", strY);
            }
            String strZ = D0().z(str);
            if (!TextUtils.isEmpty(strZ)) {
                if (c1679a == null) {
                    c1679a = new C1679a();
                }
                c1679a.put("If-None-Match", strZ);
            }
        }
        this.f13189t = true;
        E0().o(c1293w2, c1679a, new InterfaceC1265s2() { // from class: com.google.android.gms.measurement.internal.p6
            @Override // com.google.android.gms.measurement.internal.InterfaceC1265s2
            public final /* synthetic */ void a(String str2, int i6, Throwable th, byte[] bArr, Map map) {
                this.f13130a.C(str2, i6, th, bArr, map);
            }
        });
    }

    public final C1221m B0() {
        return ((X2) AbstractC0733p.l(this.f13181l)).w();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void C(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.C(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    public final C1158d6 C0() {
        return this.f13179j;
    }

    final void D(Runnable runnable) {
        b().h();
        if (this.f13185p == null) {
            this.f13185p = new ArrayList();
        }
        this.f13185p.add(runnable);
    }

    public final P2 D0() {
        P2 p22 = this.f13170a;
        Y(p22);
        return p22;
    }

    final void E() throws IOException {
        b().h();
        O0();
        if (this.f13183n) {
            return;
        }
        this.f13183n = true;
        if (a0()) {
            FileChannel fileChannel = this.f13193x;
            b().h();
            int i6 = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                a().o().a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i7 = fileChannel.read(byteBufferAllocate);
                    if (i7 == 4) {
                        byteBufferAllocate.flip();
                        i6 = byteBufferAllocate.getInt();
                    } else if (i7 != -1) {
                        a().r().b("Unexpected data length. Bytes read", Integer.valueOf(i7));
                    }
                } catch (IOException e6) {
                    a().o().b("Failed to read from channel", e6);
                }
            }
            int iT = this.f13181l.L().t();
            b().h();
            if (i6 > iT) {
                a().o().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i6), Integer.valueOf(iT));
                return;
            }
            if (i6 < iT) {
                FileChannel fileChannel2 = this.f13193x;
                b().h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    a().o().a("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iT);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            a().o().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        a().w().c("Storage version upgraded. Previous, current version", Integer.valueOf(i6), Integer.valueOf(iT));
                        return;
                    } catch (IOException e7) {
                        a().o().b("Failed to write to channel", e7);
                    }
                }
                a().o().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i6), Integer.valueOf(iT));
            }
        }
    }

    public final C1286v2 E0() {
        C1286v2 c1286v2 = this.f13171b;
        Y(c1286v2);
        return c1286v2;
    }

    public final C1276u F0() {
        C1276u c1276u = this.f13172c;
        Y(c1276u);
        return c1276u;
    }

    public final C1307y2 G0() {
        C1307y2 c1307y2 = this.f13173d;
        if (c1307y2 != null) {
            return c1307y2;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final V5 H0() {
        V5 v52 = this.f13174e;
        Y(v52);
        return v52;
    }

    public final C1159e I0() {
        C1159e c1159e = this.f13175f;
        Y(c1159e);
        return c1159e;
    }

    public final C4 J0() {
        C4 c42 = this.f13177h;
        Y(c42);
        return c42;
    }

    public final u6 K0() {
        u6 u6Var = this.f13176g;
        Y(u6Var);
        return u6Var;
    }

    public final C1310y5 L0() {
        return this.f13178i;
    }

    public final C1202j2 M0() {
        return this.f13181l.D();
    }

    public final z6 N0() {
        return ((X2) AbstractC0733p.l(this.f13181l)).C();
    }

    final void O0() {
        if (!this.f13182m.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void P0(B6 b6) {
        b().h();
        O0();
        String str = b6.f12290m;
        AbstractC0733p.f(str);
        E3 e3F = E3.f(b6.f12277E, b6.f12282J);
        g(str);
        a().w().c("Setting storage consent for package", str, e3F);
        d(str, e3F);
    }

    final void Q0(B6 b6) throws NumberFormatException {
        b().h();
        O0();
        String str = b6.f12290m;
        AbstractC0733p.f(str);
        C1304y c1304yG = C1304y.g(b6.f12283K);
        a().w().c("Setting DMA consent for package", str, c1304yG);
        b().h();
        O0();
        u2.u uVarC = C1304y.h(S0(str), 100).c();
        this.f13162C.put(str, c1304yG);
        F0().V(str, c1304yG);
        u2.u uVarC2 = C1304y.h(S0(str), 100).c();
        b().h();
        O0();
        u2.u uVar = u2.u.DENIED;
        boolean z6 = uVarC == uVar && uVarC2 == u2.u.GRANTED;
        boolean z7 = uVarC == u2.u.GRANTED && uVarC2 == uVar;
        if (z6 || z7) {
            a().w().b("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            if (F0().L0(h(), str, false, false, false, false, false, false, false).f13136f < B0().E(str, AbstractC1154d2.f12864n0)) {
                bundle.putLong("_r", 1L);
                a().w().c("_dcu realtime event count", str, Long.valueOf(F0().L0(h(), str, false, false, false, false, false, true, false).f13136f));
            }
            this.f13169J.a(str, "_dcu", bundle);
        }
    }

    final C1304y R0(String str) {
        b().h();
        O0();
        Map map = this.f13162C;
        C1304y c1304y = (C1304y) map.get(str);
        if (c1304y != null) {
            return c1304y;
        }
        C1304y c1304yU = F0().U(str);
        map.put(str, c1304yU);
        return c1304yU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final Bundle S0(String str) {
        b().h();
        O0();
        if (D0().R(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        E3 e3G = g(str);
        bundle.putAll(e3G.n());
        bundle.putAll(T0(str, R0(str), e3G, new C1235o()).f());
        x6 x6VarB0 = F0().B0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (x6VarB0 != null ? x6VarB0.f13409e.equals(1L) : I(str, new C1235o())) ? "granted" : "denied");
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.measurement.internal.C1304y T0(java.lang.String r10, com.google.android.gms.measurement.internal.C1304y r11, com.google.android.gms.measurement.internal.E3 r12, com.google.android.gms.measurement.internal.C1235o r13) {
        /*
            r9 = this;
            com.google.android.gms.measurement.internal.P2 r0 = r9.D0()
            com.google.android.gms.internal.measurement.Y1 r0 = r0.R(r10)
            java.lang.String r1 = "-"
            r2 = 90
            if (r0 != 0) goto L31
            u2.u r10 = r11.c()
            u2.u r12 = u2.u.DENIED
            if (r10 != r12) goto L20
            int r2 = r11.b()
            u2.v r10 = u2.v.AD_USER_DATA
            r13.b(r10, r2)
            goto L27
        L20:
            u2.v r10 = u2.v.AD_USER_DATA
            com.google.android.gms.measurement.internal.n r11 = com.google.android.gms.measurement.internal.EnumC1228n.FAILSAFE
            r13.c(r10, r11)
        L27:
            com.google.android.gms.measurement.internal.y r10 = new com.google.android.gms.measurement.internal.y
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r10.<init>(r11, r2, r12, r1)
            return r10
        L31:
            u2.u r0 = r11.c()
            u2.u r3 = u2.u.GRANTED
            if (r0 == r3) goto L85
            u2.u r4 = u2.u.DENIED
            if (r0 != r4) goto L3e
            goto L85
        L3e:
            u2.u r11 = u2.u.POLICY
            if (r0 != r11) goto L55
            com.google.android.gms.measurement.internal.P2 r11 = r9.f13170a
            u2.v r0 = u2.v.AD_USER_DATA
            u2.u r11 = r11.m(r10, r0)
            u2.u r5 = u2.u.UNINITIALIZED
            if (r11 == r5) goto L55
            com.google.android.gms.measurement.internal.n r12 = com.google.android.gms.measurement.internal.EnumC1228n.REMOTE_ENFORCED_DEFAULT
            r13.c(r0, r12)
            r0 = r11
            goto L8e
        L55:
            com.google.android.gms.measurement.internal.P2 r11 = r9.f13170a
            u2.v r0 = u2.v.AD_USER_DATA
            u2.v r5 = r11.Q(r10, r0)
            u2.u r12 = r12.p()
            r6 = 1
            if (r12 == r3) goto L66
            if (r12 != r4) goto L68
        L66:
            r7 = r6
            goto L69
        L68:
            r7 = 0
        L69:
            u2.v r8 = u2.v.AD_STORAGE
            if (r5 != r8) goto L76
            if (r7 == 0) goto L76
            com.google.android.gms.measurement.internal.n r11 = com.google.android.gms.measurement.internal.EnumC1228n.REMOTE_DELEGATION
            r13.c(r0, r11)
            r0 = r12
            goto L8e
        L76:
            com.google.android.gms.measurement.internal.n r12 = com.google.android.gms.measurement.internal.EnumC1228n.REMOTE_DEFAULT
            r13.c(r0, r12)
            boolean r11 = r11.P(r10, r0)
            if (r6 == r11) goto L83
            r0 = r4
            goto L8e
        L83:
            r0 = r3
            goto L8e
        L85:
            int r2 = r11.b()
            u2.v r11 = u2.v.AD_USER_DATA
            r13.b(r11, r2)
        L8e:
            com.google.android.gms.measurement.internal.P2 r11 = r9.f13170a
            boolean r11 = r11.S(r10)
            com.google.android.gms.measurement.internal.P2 r12 = r9.D0()
            java.util.SortedSet r10 = r12.T(r10)
            u2.u r12 = u2.u.DENIED
            if (r0 == r12) goto Lbb
            boolean r12 = r10.isEmpty()
            if (r12 == 0) goto La7
            goto Lbb
        La7:
            com.google.android.gms.measurement.internal.y r12 = new com.google.android.gms.measurement.internal.y
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            java.lang.String r1 = ""
            if (r11 == 0) goto Lb7
            java.lang.String r1 = android.text.TextUtils.join(r1, r10)
        Lb7:
            r12.<init>(r13, r2, r0, r1)
            return r12
        Lbb:
            com.google.android.gms.measurement.internal.y r10 = new com.google.android.gms.measurement.internal.y
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r10.<init>(r12, r2, r11, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.T0(java.lang.String, com.google.android.gms.measurement.internal.y, com.google.android.gms.measurement.internal.E3, com.google.android.gms.measurement.internal.o):com.google.android.gms.measurement.internal.y");
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final C1252q2 a() {
        return ((X2) AbstractC0733p.l(this.f13181l)).a();
    }

    final boolean a0() throws IOException {
        b().h();
        FileLock fileLock = this.f13192w;
        if (fileLock != null && fileLock.isValid()) {
            a().w().a("Storage concurrent access okay");
            return true;
        }
        this.f13172c.f12243a.w();
        File filesDir = this.f13181l.e().getFilesDir();
        com.google.android.gms.internal.measurement.Z.a();
        int i6 = AbstractC0956f0.f11905b;
        try {
            FileChannel channel = new RandomAccessFile(new File(new File(filesDir, "google_app_measurement.db").getPath()), "rw").getChannel();
            this.f13193x = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.f13192w = fileLockTryLock;
            if (fileLockTryLock != null) {
                a().w().a("Storage concurrent access okay");
                return true;
            }
            a().o().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e6) {
            a().o().b("Failed to acquire storage lock", e6);
            return false;
        } catch (IOException e7) {
            a().o().b("Failed to access storage lock file", e7);
            return false;
        } catch (OverlappingFileLockException e8) {
            a().r().b("Storage lock already acquired", e8);
            return false;
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final T2 b() {
        return ((X2) AbstractC0733p.l(this.f13181l)).b();
    }

    final void b0(B6 b6) {
        if (this.f13194y != null) {
            ArrayList arrayList = new ArrayList();
            this.f13195z = arrayList;
            arrayList.addAll(this.f13194y);
        }
        C1276u c1276uF0 = F0();
        String str = (String) AbstractC0733p.l(b6.f12290m);
        AbstractC0733p.f(str);
        c1276uF0.h();
        c1276uF0.j();
        try {
            SQLiteDatabase sQLiteDatabaseU0 = c1276uF0.u0();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseU0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseU0.delete("events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseU0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseU0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseU0.delete("queue", "app_id=?", strArr) + sQLiteDatabaseU0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseU0.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseU0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseU0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseU0.delete("upload_queue", "app_id=?", strArr);
            C1094v6.a();
            X2 x22 = c1276uF0.f12243a;
            if (x22.w().H(null, AbstractC1154d2.f12851i1)) {
                iDelete += sQLiteDatabaseU0.delete("no_data_mode_events", "app_id=?", strArr);
            }
            if (iDelete > 0) {
                x22.a().w().c("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e6) {
            c1276uF0.f12243a.a().o().c("Error resetting analytics data. appId, error", C1252q2.x(str), e6);
        }
        if (b6.f12297t) {
            h0(b6);
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final C1167f c() {
        return this.f13181l.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void c0(com.google.android.gms.measurement.internal.v6 r22, com.google.android.gms.measurement.internal.B6 r23) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.c0(com.google.android.gms.measurement.internal.v6, com.google.android.gms.measurement.internal.B6):void");
    }

    final void d(String str, E3 e32) {
        b().h();
        O0();
        this.f13161B.put(str, e32);
        F0().L(str, e32);
    }

    final void d0(String str, B6 b6) {
        b().h();
        O0();
        if (X(b6)) {
            if (!b6.f12297t) {
                o0(b6);
                return;
            }
            Boolean boolZ = Z(b6);
            if ("_npa".equals(str) && boolZ != null) {
                a().v().a("Falling back to manifest metadata value for ad personalization");
                c0(new v6("_npa", f().a(), Long.valueOf(true != boolZ.booleanValue() ? 0L : 1L), "auto"), b6);
                return;
            }
            C1238o2 c1238o2V = a().v();
            X2 x22 = this.f13181l;
            c1238o2V.b("Removing user property", x22.D().c(str));
            F0().r0();
            try {
                o0(b6);
                if ("_id".equals(str)) {
                    F0().z0((String) AbstractC0733p.l(b6.f12290m), "_lair");
                }
                F0().z0((String) AbstractC0733p.l(b6.f12290m), str);
                F0().s0();
                a().v().b("User property removed", x22.D().c(str));
                F0().t0();
            } catch (Throwable th) {
                F0().t0();
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final Context e() {
        return this.f13181l.e();
    }

    final void e0() {
        this.f13187r++;
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final com.google.android.gms.common.util.e f() {
        return ((X2) AbstractC0733p.l(this.f13181l)).f();
    }

    final void f0() {
        this.f13188s++;
    }

    final E3 g(String str) {
        E3 e32 = E3.f12370c;
        b().h();
        O0();
        E3 e3J = (E3) this.f13161B.get(str);
        if (e3J == null) {
            e3J = F0().J(str);
            if (e3J == null) {
                e3J = E3.f12370c;
            }
            d(str, e3J);
        }
        return e3J;
    }

    final X2 g0() {
        return this.f13181l;
    }

    final long h() {
        long jA = f().a();
        C1310y5 c1310y5 = this.f13178i;
        c1310y5.j();
        c1310y5.h();
        B2 b22 = c1310y5.f13429j;
        long jA2 = b22.a();
        if (jA2 == 0) {
            jA2 = c1310y5.f12243a.C().q0().nextInt(86400000) + 1;
            b22.b(jA2);
        }
        return ((((jA + jA2) / 1000) / 60) / 60) / 24;
    }

    final void h0(B6 b6) {
        long j6;
        long j7;
        C cV0;
        boolean z6;
        String str;
        PackageInfo packageInfoE;
        ApplicationInfo applicationInfoC;
        long j8;
        boolean z7;
        b().h();
        O0();
        AbstractC0733p.l(b6);
        String str2 = b6.f12290m;
        AbstractC0733p.f(str2);
        if (X(b6)) {
            C1293w2 c1293w2J0 = F0().J0(str2);
            if (c1293w2J0 != null && TextUtils.isEmpty(c1293w2J0.r0()) && !TextUtils.isEmpty(b6.f12291n)) {
                c1293w2J0.i(0L);
                F0().K0(c1293w2J0, false, false);
                D0().B(str2);
            }
            if (!b6.f12297t) {
                o0(b6);
                return;
            }
            long jA = b6.f12301x;
            if (jA == 0) {
                jA = f().a();
            }
            long j9 = jA;
            int i6 = b6.f12302y;
            if (i6 != 0 && i6 != 1) {
                a().r().c("Incorrect app type, assuming installed app. appId, appType", C1252q2.x(str2), Integer.valueOf(i6));
                i6 = 0;
            }
            F0().r0();
            try {
                x6 x6VarB0 = F0().B0(str2, "_npa");
                Boolean boolZ = Z(b6);
                if (x6VarB0 != null && !"auto".equals(x6VarB0.f13406b)) {
                    j6 = j9;
                    j7 = 1;
                } else if (boolZ != null) {
                    v6 v6Var = new v6("_npa", j9, Long.valueOf(true != boolZ.booleanValue() ? 0L : 1L), "auto");
                    j7 = 1;
                    j6 = j9;
                    if (x6VarB0 == null || !x6VarB0.f13409e.equals(v6Var.f13303p)) {
                        c0(v6Var, b6);
                    }
                } else {
                    j6 = j9;
                    j7 = 1;
                    if (x6VarB0 != null) {
                        d0("_npa", b6);
                    }
                }
                if (B0().H(null, AbstractC1154d2.f12833c1)) {
                    n0(b6, b6.f12288P);
                } else {
                    n0(b6, j6);
                }
                o0(b6);
                if (i6 == 0) {
                    cV0 = F0().v0(str2, "_f");
                    z6 = false;
                } else {
                    cV0 = F0().v0(str2, "_v");
                    z6 = true;
                }
                if (cV0 == null) {
                    long j10 = ((j6 / 3600000) + j7) * 3600000;
                    if (z6) {
                        long j11 = j6;
                        c0(new v6("_fvt", j11, Long.valueOf(j10), "auto"), b6);
                        b().h();
                        O0();
                        Bundle bundle = new Bundle();
                        bundle.putLong("_c", 1L);
                        bundle.putLong("_r", 1L);
                        bundle.putLong("_et", 1L);
                        if (b6.f12273A) {
                            bundle.putLong("_dac", 1L);
                        }
                        if (B0().H(null, AbstractC1154d2.f12857k1)) {
                            bundle.putLong("_elt", f().a());
                        }
                        j(new G("_v", new E(bundle), "auto", j11), b6);
                    } else {
                        Long lValueOf = Long.valueOf(j10);
                        long j12 = j6;
                        c0(new v6("_fot", j12, lValueOf, "auto"), b6);
                        b().h();
                        H2 h22 = (H2) AbstractC0733p.l(this.f13180k);
                        if (str2 == null || str2.isEmpty()) {
                            str = "_elt";
                            h22.f12420a.a().s().a("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            X2 x22 = h22.f12420a;
                            x22.b().h();
                            if (h22.a()) {
                                G2 g22 = new G2(h22, str2);
                                x22.b().h();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                str = "_elt";
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = x22.e().getPackageManager();
                                if (packageManager == null) {
                                    x22.a().s().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        x22.a().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str3 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str3) && h22.a()) {
                                                try {
                                                    x22.a().w().b("Install Referrer Service is", C1482b.b().a(x22.e(), new Intent(intent), g22, 1) ? "available" : "not available");
                                                } catch (RuntimeException e6) {
                                                    h22.f12420a.a().o().b("Exception occurred while binding to Install Referrer Service", e6.getMessage());
                                                }
                                            } else {
                                                x22.a().r().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                x22.a().u().a("Install Referrer Reporter is not available");
                                str = "_elt";
                            }
                        }
                        b().h();
                        O0();
                        Bundle bundle2 = new Bundle();
                        long j13 = j7;
                        bundle2.putLong("_c", j13);
                        bundle2.putLong("_r", j13);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        bundle2.putLong("_et", j13);
                        if (b6.f12273A) {
                            bundle2.putLong("_dac", j13);
                        }
                        String str4 = (String) AbstractC0733p.l(b6.f12290m);
                        C1276u c1276uF0 = F0();
                        AbstractC0733p.f(str4);
                        c1276uF0.h();
                        c1276uF0.j();
                        long jZ = c1276uF0.z(str4, "first_open_count");
                        X2 x23 = this.f13181l;
                        if (x23.e().getPackageManager() == null) {
                            a().o().b("PackageManager is null, first open report might be inaccurate. appId", C1252q2.x(str4));
                        } else {
                            try {
                                packageInfoE = C1582e.a(x23.e()).e(str4, 0);
                            } catch (PackageManager.NameNotFoundException e7) {
                                a().o().c("Package info is null, first open report might be inaccurate. appId", C1252q2.x(str4), e7);
                                packageInfoE = null;
                            }
                            if (packageInfoE != null) {
                                long j14 = packageInfoE.firstInstallTime;
                                if (j14 != 0) {
                                    if (j14 != packageInfoE.lastUpdateTime) {
                                        if (!B0().H(null, AbstractC1154d2.f12792J0)) {
                                            bundle2.putLong("_uwa", 1L);
                                        } else if (jZ == 0) {
                                            bundle2.putLong("_uwa", 1L);
                                            jZ = 0;
                                        }
                                        z7 = false;
                                    } else {
                                        z7 = true;
                                    }
                                    c0(new v6("_fi", j12, Long.valueOf(true != z7 ? 0L : 1L), "auto"), b6);
                                }
                            }
                            try {
                                applicationInfoC = C1582e.a(this.f13181l.e()).c(str4, 0);
                            } catch (PackageManager.NameNotFoundException e8) {
                                a().o().c("Application info is null, first open report might be inaccurate. appId", C1252q2.x(str4), e8);
                                applicationInfoC = null;
                            }
                            if (applicationInfoC != null) {
                                if ((applicationInfoC.flags & 1) != 0) {
                                    j8 = 1;
                                    bundle2.putLong("_sys", 1L);
                                } else {
                                    j8 = 1;
                                }
                                if ((applicationInfoC.flags & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                                    bundle2.putLong("_sysu", j8);
                                }
                            }
                        }
                        if (jZ >= 0) {
                            bundle2.putLong("_pfo", jZ);
                        }
                        if (B0().H(null, AbstractC1154d2.f12857k1)) {
                            bundle2.putLong(str, f().a());
                        }
                        j(new G("_f", new E(bundle2), "auto", j12), b6);
                    }
                } else {
                    long j15 = j6;
                    if (b6.f12298u) {
                        j(new G("_cd", new E(new Bundle()), "auto", j15), b6);
                    }
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th) {
                F0().t0();
                throw th;
            }
        }
    }

    final void i(G g6, String str) {
        C1293w2 c1293w2J0 = F0().J0(str);
        if (c1293w2J0 == null || TextUtils.isEmpty(c1293w2J0.D0())) {
            a().v().b("No app data available; dropping event", str);
            return;
        }
        Boolean boolT = T(c1293w2J0);
        if (boolT == null) {
            if (!"_ui".equals(g6.f12396m)) {
                a().r().b("Could not find package. appId", C1252q2.x(str));
            }
        } else if (!boolT.booleanValue()) {
            a().o().b("App version does not match; dropping event. appId", C1252q2.x(str));
            return;
        }
        j(g6, new B6(str, c1293w2J0.r0(), c1293w2J0.D0(), c1293w2J0.F0(), c1293w2J0.H0(), c1293w2J0.J0(), c1293w2J0.L0(), (String) null, c1293w2J0.d(), false, c1293w2J0.x0(), 0L, 0, c1293w2J0.P(), false, c1293w2J0.R(), c1293w2J0.b(), c1293w2J0.T(), g(str).l(), PointerEventHelper.POINTER_TYPE_UNKNOWN, (String) null, c1293w2J0.V(), c1293w2J0.X(), g(str).b(), R0(str).e(), c1293w2J0.b0(), c1293w2J0.j0(), c1293w2J0.l0(), c1293w2J0.I(), 0L, c1293w2J0.M()));
    }

    final void i0(B6 b6) throws Throwable {
        b().h();
        O0();
        AbstractC0733p.l(b6);
        String str = b6.f12290m;
        AbstractC0733p.f(str);
        int i6 = 0;
        if (B0().H(null, AbstractC1154d2.f12774A0)) {
            long jA = f().a();
            int iE = B0().E(null, AbstractC1154d2.f12853j0);
            B0();
            long jN = jA - C1221m.n();
            while (i6 < iE && M(null, jN)) {
                i6++;
            }
        } else {
            B0();
            long jP = C1221m.p();
            while (i6 < jP && M(str, 0L)) {
                i6++;
            }
        }
        if (B0().H(null, AbstractC1154d2.f12776B0)) {
            b().h();
            v0();
        }
        if (this.f13179j.j(str, EnumC0986i3.e(b6.f12289Q))) {
            a().w().b("[sgtm] Going background, trigger client side upload. appId", str);
            s(str, f().a());
        }
    }

    final void j(G g6, B6 b6) {
        String str = b6.f12290m;
        AbstractC0733p.f(str);
        C1258r2 c1258r2A = C1258r2.a(g6);
        N0().w(c1258r2A.f13205d, F0().G(str));
        N0().u(c1258r2A, B0().w(str));
        G gB = c1258r2A.b();
        if (!B0().H(null, AbstractC1154d2.f12845g1) && "_cmp".equals(gB.f12396m)) {
            E e6 = gB.f12397n;
            if ("referrer API v2".equals(e6.i("_cis"))) {
                String strI = e6.i("gclid");
                if (!TextUtils.isEmpty(strI)) {
                    c0(new v6("_lgclid", gB.f12399p, strI, "auto"), b6);
                }
            }
        }
        k(gB, b6);
    }

    final void j0(C1191i c1191i) {
        B6 b6U = U((String) AbstractC0733p.l(c1191i.f12983m));
        if (b6U != null) {
            k0(c1191i, b6U);
        }
    }

    final void k(G g6, B6 b6) {
        G g7;
        List<C1191i> listI0;
        List<C1191i> listI02;
        List<C1191i> listI03;
        String str;
        AbstractC0733p.l(b6);
        String str2 = b6.f12290m;
        AbstractC0733p.f(str2);
        b().h();
        O0();
        long j6 = g6.f12399p;
        C1258r2 c1258r2A = C1258r2.a(g6);
        b().h();
        z6.k0((this.f13165F == null || (str = this.f13166G) == null || !str.equals(str2)) ? null : this.f13165F, c1258r2A.f13205d, false);
        G gB = c1258r2A.b();
        K0();
        if (u6.p(gB, b6)) {
            if (!b6.f12297t) {
                o0(b6);
                return;
            }
            List list = b6.f12276D;
            if (list != null) {
                String str3 = gB.f12396m;
                if (!list.contains(str3)) {
                    a().v().d("Dropping non-safelisted event. appId, event name, origin", str2, gB.f12396m, gB.f12398o);
                    return;
                } else {
                    Bundle bundleM = gB.f12397n.m();
                    bundleM.putLong("ga_safelisted", 1L);
                    g7 = new G(str3, new E(bundleM), gB.f12398o, gB.f12399p);
                }
            } else {
                g7 = gB;
            }
            F0().r0();
            try {
                String str4 = g7.f12396m;
                if ("_s".equals(str4) && !F0().C(str2, "_s") && g7.f12397n.e("_sid").longValue() != 0) {
                    if (F0().C(str2, "_f") || F0().C(str2, "_v")) {
                        F0().I(str2, null, "_sid", l(str2, g7));
                    } else {
                        F0().I(str2, Long.valueOf(f().a() - 15000), "_sid", l(str2, g7));
                    }
                }
                C1276u c1276uF0 = F0();
                AbstractC0733p.f(str2);
                c1276uF0.h();
                c1276uF0.j();
                if (j6 < 0) {
                    c1276uF0.f12243a.a().r().c("Invalid time querying timed out conditional properties", C1252q2.x(str2), Long.valueOf(j6));
                    listI0 = Collections.EMPTY_LIST;
                } else {
                    listI0 = c1276uF0.I0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j6)});
                }
                for (C1191i c1191i : listI0) {
                    if (c1191i != null) {
                        a().w().d("User property timed out", c1191i.f12983m, this.f13181l.D().c(c1191i.f12985o.f13301n), c1191i.f12985o.d());
                        G g8 = c1191i.f12989s;
                        if (g8 != null) {
                            m(new G(g8, j6), b6);
                        }
                        F0().G0(str2, c1191i.f12985o.f13301n);
                    }
                }
                C1276u c1276uF02 = F0();
                AbstractC0733p.f(str2);
                c1276uF02.h();
                c1276uF02.j();
                if (j6 < 0) {
                    c1276uF02.f12243a.a().r().c("Invalid time querying expired conditional properties", C1252q2.x(str2), Long.valueOf(j6));
                    listI02 = Collections.EMPTY_LIST;
                } else {
                    listI02 = c1276uF02.I0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j6)});
                }
                ArrayList arrayList = new ArrayList(listI02.size());
                for (C1191i c1191i2 : listI02) {
                    if (c1191i2 != null) {
                        a().w().d("User property expired", c1191i2.f12983m, this.f13181l.D().c(c1191i2.f12985o.f13301n), c1191i2.f12985o.d());
                        F0().z0(str2, c1191i2.f12985o.f13301n);
                        G g9 = c1191i2.f12993w;
                        if (g9 != null) {
                            arrayList.add(g9);
                        }
                        F0().G0(str2, c1191i2.f12985o.f13301n);
                    }
                }
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    m(new G((G) obj, j6), b6);
                }
                C1276u c1276uF03 = F0();
                AbstractC0733p.f(str2);
                AbstractC0733p.f(str4);
                c1276uF03.h();
                c1276uF03.j();
                if (j6 < 0) {
                    X2 x22 = c1276uF03.f12243a;
                    x22.a().r().d("Invalid time querying triggered conditional properties", C1252q2.x(str2), x22.D().a(str4), Long.valueOf(j6));
                    listI03 = Collections.EMPTY_LIST;
                } else {
                    listI03 = c1276uF03.I0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j6)});
                }
                ArrayList arrayList2 = new ArrayList(listI03.size());
                for (C1191i c1191i3 : listI03) {
                    if (c1191i3 != null) {
                        v6 v6Var = c1191i3.f12985o;
                        x6 x6Var = new x6((String) AbstractC0733p.l(c1191i3.f12983m), c1191i3.f12984n, v6Var.f13301n, j6, AbstractC0733p.l(v6Var.d()));
                        if (F0().A0(x6Var)) {
                            a().w().d("User property triggered", c1191i3.f12983m, this.f13181l.D().c(x6Var.f13407c), x6Var.f13409e);
                        } else {
                            a().o().d("Too many active user properties, ignoring", C1252q2.x(c1191i3.f12983m), this.f13181l.D().c(x6Var.f13407c), x6Var.f13409e);
                        }
                        G g10 = c1191i3.f12991u;
                        if (g10 != null) {
                            arrayList2.add(g10);
                        }
                        c1191i3.f12985o = new v6(x6Var);
                        c1191i3.f12987q = true;
                        F0().E0(c1191i3);
                    }
                }
                m(g7, b6);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    m(new G((G) obj2, j6), b6);
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th) {
                F0().t0();
                throw th;
            }
        }
    }

    final void k0(C1191i c1191i, B6 b6) {
        AbstractC0733p.l(c1191i);
        AbstractC0733p.f(c1191i.f12983m);
        AbstractC0733p.l(c1191i.f12984n);
        AbstractC0733p.l(c1191i.f12985o);
        AbstractC0733p.f(c1191i.f12985o.f13301n);
        b().h();
        O0();
        if (X(b6)) {
            if (!b6.f12297t) {
                o0(b6);
                return;
            }
            C1191i c1191i2 = new C1191i(c1191i);
            boolean z6 = false;
            c1191i2.f12987q = false;
            F0().r0();
            try {
                C1191i c1191iF0 = F0().F0((String) AbstractC0733p.l(c1191i2.f12983m), c1191i2.f12985o.f13301n);
                if (c1191iF0 != null && !c1191iF0.f12984n.equals(c1191i2.f12984n)) {
                    a().r().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f13181l.D().c(c1191i2.f12985o.f13301n), c1191i2.f12984n, c1191iF0.f12984n);
                }
                if (c1191iF0 != null && c1191iF0.f12987q) {
                    c1191i2.f12984n = c1191iF0.f12984n;
                    c1191i2.f12986p = c1191iF0.f12986p;
                    c1191i2.f12990t = c1191iF0.f12990t;
                    c1191i2.f12988r = c1191iF0.f12988r;
                    c1191i2.f12991u = c1191iF0.f12991u;
                    c1191i2.f12987q = true;
                    v6 v6Var = c1191i2.f12985o;
                    c1191i2.f12985o = new v6(v6Var.f13301n, c1191iF0.f12985o.f13302o, v6Var.d(), c1191iF0.f12985o.f13305r);
                } else if (TextUtils.isEmpty(c1191i2.f12988r)) {
                    v6 v6Var2 = c1191i2.f12985o;
                    c1191i2.f12985o = new v6(v6Var2.f13301n, c1191i2.f12986p, v6Var2.d(), c1191i2.f12985o.f13305r);
                    c1191i2.f12987q = true;
                    z6 = true;
                }
                if (c1191i2.f12987q) {
                    v6 v6Var3 = c1191i2.f12985o;
                    x6 x6Var = new x6((String) AbstractC0733p.l(c1191i2.f12983m), c1191i2.f12984n, v6Var3.f13301n, v6Var3.f13302o, AbstractC0733p.l(v6Var3.d()));
                    if (F0().A0(x6Var)) {
                        a().v().d("User property updated immediately", c1191i2.f12983m, this.f13181l.D().c(x6Var.f13407c), x6Var.f13409e);
                    } else {
                        a().o().d("(2)Too many active user properties, ignoring", C1252q2.x(c1191i2.f12983m), this.f13181l.D().c(x6Var.f13407c), x6Var.f13409e);
                    }
                    if (z6 && c1191i2.f12991u != null) {
                        m(new G(c1191i2.f12991u, c1191i2.f12986p), b6);
                    }
                }
                if (F0().E0(c1191i2)) {
                    a().v().d("Conditional property added", c1191i2.f12983m, this.f13181l.D().c(c1191i2.f12985o.f13301n), c1191i2.f12985o.d());
                } else {
                    a().o().d("Too many conditional properties, ignoring", C1252q2.x(c1191i2.f12983m), this.f13181l.D().c(c1191i2.f12985o.f13301n), c1191i2.f12985o.d());
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th) {
                F0().t0();
                throw th;
            }
        }
    }

    final Bundle l(String str, G g6) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", g6.f12397n.e("_sid").longValue());
        x6 x6VarB0 = F0().B0(str, "_sno");
        if (x6VarB0 != null) {
            Object obj = x6VarB0.f13409e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    final void l0(C1191i c1191i) {
        B6 b6U = U((String) AbstractC0733p.l(c1191i.f12983m));
        if (b6U != null) {
            m0(c1191i, b6U);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0366 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d A[PHI: r28 r29
      0x018d: PHI (r28v6 java.lang.String) = (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v7 java.lang.String) binds: [B:70:0x020c, B:72:0x021a, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]
      0x018d: PHI (r29v6 java.lang.String) = (r29v1 java.lang.String), (r29v1 java.lang.String), (r29v7 java.lang.String) binds: [B:70:0x020c, B:72:0x021a, B:52:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0306 A[Catch: all -> 0x0176, TryCatch #3 {all -> 0x0176, blocks: (B:36:0x0155, B:39:0x0164, B:41:0x016c, B:47:0x0179, B:89:0x02f2, B:98:0x0325, B:100:0x0366, B:102:0x036b, B:103:0x0382, B:105:0x038d, B:107:0x03a6, B:109:0x03ab, B:110:0x03c2, B:113:0x03e4, B:117:0x0407, B:118:0x041e, B:120:0x042a, B:123:0x0447, B:124:0x045b, B:126:0x0463, B:128:0x046f, B:130:0x0475, B:131:0x047c, B:133:0x0489, B:135:0x0491, B:137:0x0499, B:139:0x04a1, B:140:0x04ad, B:141:0x04ba, B:147:0x04fc, B:148:0x0511, B:150:0x0533, B:153:0x054a, B:156:0x0585, B:158:0x05b0, B:160:0x05e8, B:161:0x05eb, B:163:0x05f3, B:164:0x05f6, B:166:0x05fe, B:167:0x0601, B:169:0x0609, B:170:0x060c, B:172:0x0615, B:173:0x0619, B:175:0x0626, B:176:0x0629, B:178:0x0655, B:180:0x065f, B:184:0x0674, B:189:0x0680, B:192:0x0689, B:196:0x0696, B:200:0x06a4, B:204:0x06b2, B:208:0x06c0, B:212:0x06ce, B:216:0x06d9, B:220:0x06e6, B:221:0x06f2, B:223:0x06f8, B:224:0x06fb, B:226:0x071e, B:229:0x0727, B:232:0x0730, B:233:0x074a, B:235:0x0750, B:237:0x0764, B:239:0x0770, B:241:0x077d, B:244:0x0796, B:245:0x07a6, B:249:0x07af, B:250:0x07b2, B:252:0x07bf, B:253:0x07c4, B:255:0x07e2, B:257:0x07e6, B:259:0x07f6, B:261:0x0801, B:262:0x080a, B:264:0x0814, B:266:0x0820, B:268:0x082a, B:270:0x0830, B:272:0x083f, B:274:0x0855, B:276:0x085b, B:277:0x0864, B:279:0x0872, B:281:0x08ae, B:283:0x08b8, B:284:0x08bb, B:286:0x08c5, B:288:0x08e1, B:289:0x08ec, B:291:0x0924, B:293:0x092c, B:295:0x0936, B:296:0x0943, B:298:0x094d, B:299:0x095a, B:300:0x0963, B:302:0x0969, B:304:0x09a5, B:306:0x09af, B:308:0x09c1, B:310:0x09c7, B:311:0x0a0c, B:312:0x0a17, B:313:0x0a22, B:315:0x0a28, B:324:0x0a75, B:325:0x0ac0, B:327:0x0ad1, B:341:0x0b32, B:332:0x0ae9, B:333:0x0aec, B:318:0x0a35, B:320:0x0a61, B:338:0x0b05, B:339:0x0b1c, B:340:0x0b1d, B:227:0x0721, B:157:0x05a2, B:144:0x04e3, B:92:0x0306, B:93:0x030d, B:95:0x0313, B:97:0x031f, B:54:0x0191, B:56:0x019d, B:58:0x01b2, B:64:0x01d2, B:69:0x0208, B:71:0x020e, B:73:0x021c, B:75:0x022a, B:78:0x0236, B:86:0x02bb, B:88:0x02c5, B:80:0x025f, B:81:0x0278, B:85:0x029e, B:84:0x028b, B:67:0x01de, B:68:0x01fc), top: B:353:0x0155, inners: #0, #1, #4, #6, #7 }] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void m(com.google.android.gms.measurement.internal.G r45, com.google.android.gms.measurement.internal.B6 r46) {
        /*
            Method dump skipped, instructions count: 2923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.m(com.google.android.gms.measurement.internal.G, com.google.android.gms.measurement.internal.B6):void");
    }

    final void m0(C1191i c1191i, B6 b6) {
        AbstractC0733p.l(c1191i);
        AbstractC0733p.f(c1191i.f12983m);
        AbstractC0733p.l(c1191i.f12985o);
        AbstractC0733p.f(c1191i.f12985o.f13301n);
        b().h();
        O0();
        if (X(b6)) {
            if (!b6.f12297t) {
                o0(b6);
                return;
            }
            F0().r0();
            try {
                o0(b6);
                String str = (String) AbstractC0733p.l(c1191i.f12983m);
                C1191i c1191iF0 = F0().F0(str, c1191i.f12985o.f13301n);
                if (c1191iF0 != null) {
                    a().v().c("Removing conditional user property", c1191i.f12983m, this.f13181l.D().c(c1191i.f12985o.f13301n));
                    F0().G0(str, c1191i.f12985o.f13301n);
                    if (c1191iF0.f12987q) {
                        F0().z0(str, c1191i.f12985o.f13301n);
                    }
                    G g6 = c1191i.f12993w;
                    if (g6 != null) {
                        E e6 = g6.f12397n;
                        m((G) AbstractC0733p.l(N0().R(str, ((G) AbstractC0733p.l(g6)).f12396m, e6 != null ? e6.m() : null, c1191iF0.f12984n, g6.f12399p, true, true)), b6);
                    }
                } else {
                    a().r().c("Conditional user property doesn't exist", C1252q2.x(c1191i.f12983m), this.f13181l.D().c(c1191i.f12985o.f13301n));
                }
                F0().s0();
                F0().t0();
            } catch (Throwable th) {
                F0().t0();
                throw th;
            }
        }
    }

    final void n(C1293w2 c1293w2, com.google.android.gms.internal.measurement.X2 x22) {
        C1044p3 c1044p3;
        b().h();
        O0();
        C1235o c1235oD = C1235o.d(x22.Y());
        String strO0 = c1293w2.o0();
        b().h();
        O0();
        E3 e3G = g(strO0);
        u2.u uVar = u2.u.UNINITIALIZED;
        int iOrdinal = e3G.p().ordinal();
        if (iOrdinal == 1) {
            c1235oD.c(u2.v.AD_STORAGE, EnumC1228n.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            c1235oD.b(u2.v.AD_STORAGE, e3G.b());
        } else {
            c1235oD.c(u2.v.AD_STORAGE, EnumC1228n.FAILSAFE);
        }
        int iOrdinal2 = e3G.q().ordinal();
        if (iOrdinal2 == 1) {
            c1235oD.c(u2.v.ANALYTICS_STORAGE, EnumC1228n.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            c1235oD.b(u2.v.ANALYTICS_STORAGE, e3G.b());
        } else {
            c1235oD.c(u2.v.ANALYTICS_STORAGE, EnumC1228n.FAILSAFE);
        }
        String strO02 = c1293w2.o0();
        b().h();
        O0();
        C1304y c1304yT0 = T0(strO02, R0(strO02), g(strO02), c1235oD);
        x22.b0(((Boolean) AbstractC0733p.l(c1304yT0.j())).booleanValue());
        if (!TextUtils.isEmpty(c1304yT0.k())) {
            x22.d0(c1304yT0.k());
        }
        b().h();
        O0();
        Iterator it = x22.Y0().iterator();
        while (true) {
            if (it.hasNext()) {
                c1044p3 = (C1044p3) it.next();
                if ("_npa".equals(c1044p3.H())) {
                    break;
                }
            } else {
                c1044p3 = null;
                break;
            }
        }
        if (c1044p3 != null) {
            u2.v vVar = u2.v.AD_PERSONALIZATION;
            if (c1235oD.a(vVar) == EnumC1228n.UNSET) {
                x6 x6VarB0 = F0().B0(c1293w2.o0(), "_npa");
                if (x6VarB0 != null) {
                    String str = x6VarB0.f13406b;
                    if ("tcf".equals(str)) {
                        c1235oD.c(vVar, EnumC1228n.TCF);
                    } else if ("app".equals(str)) {
                        c1235oD.c(vVar, EnumC1228n.API);
                    } else {
                        c1235oD.c(vVar, EnumC1228n.MANIFEST);
                    }
                } else {
                    Boolean boolR = c1293w2.R();
                    if (boolR == null || ((boolR.booleanValue() && c1044p3.L() != 1) || !(boolR.booleanValue() || c1044p3.L() == 0))) {
                        c1235oD.c(vVar, EnumC1228n.API);
                    } else {
                        c1235oD.c(vVar, EnumC1228n.MANIFEST);
                    }
                }
            }
        } else {
            int I6 = I(c1293w2.o0(), c1235oD);
            C1036o3 c1036o3Q = C1044p3.Q();
            c1036o3Q.u("_npa");
            c1036o3Q.s(f().a());
            c1036o3Q.z(I6);
            x22.c1((C1044p3) c1036o3Q.p());
            a().w().c("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(I6));
        }
        x22.Z(c1235oD.toString());
        boolean zS = this.f13170a.S(c1293w2.o0());
        List listP0 = x22.P0();
        int i6 = 0;
        for (int i7 = 0; i7 < listP0.size(); i7++) {
            if ("_tcf".equals(((com.google.android.gms.internal.measurement.M2) listP0.get(i7)).I())) {
                com.google.android.gms.internal.measurement.L2 l22 = (com.google.android.gms.internal.measurement.L2) ((com.google.android.gms.internal.measurement.M2) listP0.get(i7)).p();
                List listS = l22.s();
                int i8 = 0;
                while (true) {
                    if (i8 >= listS.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((com.google.android.gms.internal.measurement.Q2) listS.get(i8)).G())) {
                        String strI = ((com.google.android.gms.internal.measurement.Q2) listS.get(i8)).I();
                        if (zS && strI.length() > 4) {
                            char[] charArray = strI.toCharArray();
                            int i9 = 1;
                            while (true) {
                                if (i9 >= 64) {
                                    break;
                                }
                                if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i9)) {
                                    i6 = i9;
                                    break;
                                }
                                i9++;
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i6 | 1);
                            strI = String.valueOf(charArray);
                        }
                        com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
                        p2R.u("_tcfd");
                        p2R.w(strI);
                        l22.z(i8, p2R);
                    } else {
                        i8++;
                    }
                }
                x22.T0(i7, l22);
                return;
            }
        }
    }

    final void n0(B6 b6, long j6) {
        C1293w2 c1293w2J0 = F0().J0((String) AbstractC0733p.l(b6.f12290m));
        if (c1293w2J0 != null && N0().p(b6.f12291n, c1293w2J0.r0())) {
            a().r().b("New GMP App Id passed in. Removing cached database data. appId", C1252q2.x(c1293w2J0.o0()));
            C1276u c1276uF0 = F0();
            String strO0 = c1293w2J0.o0();
            c1276uF0.j();
            c1276uF0.h();
            AbstractC0733p.f(strO0);
            try {
                SQLiteDatabase sQLiteDatabaseU0 = c1276uF0.u0();
                String[] strArr = {strO0};
                int iDelete = sQLiteDatabaseU0.delete("events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseU0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseU0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseU0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseU0.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseU0.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseU0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseU0.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseU0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseU0.delete("trigger_uris", "app_id=?", strArr);
                C1094v6.a();
                X2 x22 = c1276uF0.f12243a;
                if (x22.w().H(null, AbstractC1154d2.f12851i1)) {
                    iDelete += sQLiteDatabaseU0.delete("no_data_mode_events", "app_id=?", strArr);
                }
                if (iDelete > 0) {
                    x22.a().w().c("Deleted application data. app, records", strO0, Integer.valueOf(iDelete));
                }
            } catch (SQLiteException e6) {
                c1276uF0.f12243a.a().o().c("Error deleting application data. appId, error", C1252q2.x(strO0), e6);
            }
            c1293w2J0 = null;
        }
        if (c1293w2J0 != null) {
            boolean z6 = (c1293w2J0.F0() == -2147483648L || c1293w2J0.F0() == b6.f12299v) ? false : true;
            String strD0 = c1293w2J0.D0();
            if (z6 || ((c1293w2J0.F0() != -2147483648L || strD0 == null || strD0.equals(b6.f12292o)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strD0);
                G g6 = new G("_au", new E(bundle), "auto", j6);
                if (B0().H(null, AbstractC1154d2.f12836d1)) {
                    j(g6, b6);
                } else {
                    k(g6, b6);
                }
            }
        }
    }

    final void o(C1293w2 c1293w2, com.google.android.gms.internal.measurement.X2 x22) {
        b().h();
        O0();
        C1051q2 c1051q2F0 = C1082u2.f0();
        byte[] bArrK = c1293w2.K();
        if (bArrK != null) {
            try {
                c1051q2F0 = (C1051q2) u6.W(c1051q2F0, bArrK);
            } catch (zzmr unused) {
                a().r().b("Failed to parse locally stored ad campaign info. appId", C1252q2.x(c1293w2.o0()));
            }
        }
        for (com.google.android.gms.internal.measurement.M2 m22 : x22.P0()) {
            if (m22.I().equals("_cmp")) {
                String str = (String) u6.v(m22, "gclid", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                String str2 = (String) u6.v(m22, "gbraid", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                String str3 = (String) u6.v(m22, "gad_source", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                String[] strArrSplit = ((String) AbstractC1154d2.f12848h1.b(null)).split(",");
                K0();
                if (!u6.s(m22, strArrSplit).isEmpty()) {
                    long jLongValue = ((Long) u6.v(m22, "click_timestamp", 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = m22.K();
                    }
                    if ("referrer API v2".equals(u6.u(m22, "_cis"))) {
                        if (jLongValue > c1051q2F0.L()) {
                            if (str.isEmpty()) {
                                c1051q2F0.G();
                            } else {
                                c1051q2F0.E(str);
                            }
                            if (str2.isEmpty()) {
                                c1051q2F0.I();
                            } else {
                                c1051q2F0.H(str2);
                            }
                            if (str3.isEmpty()) {
                                c1051q2F0.K();
                            } else {
                                c1051q2F0.J(str3);
                            }
                            c1051q2F0.M(jLongValue);
                            c1051q2F0.P();
                            c1051q2F0.Q(J(m22));
                        }
                    } else if (jLongValue > c1051q2F0.B()) {
                        if (str.isEmpty()) {
                            c1051q2F0.u();
                        } else {
                            c1051q2F0.s(str);
                        }
                        if (str2.isEmpty()) {
                            c1051q2F0.w();
                        } else {
                            c1051q2F0.v(str2);
                        }
                        if (str3.isEmpty()) {
                            c1051q2F0.A();
                        } else {
                            c1051q2F0.z(str3);
                        }
                        c1051q2F0.C(jLongValue);
                        c1051q2F0.N();
                        c1051q2F0.O(J(m22));
                    }
                }
            }
        }
        if (!((C1082u2) c1051q2F0.p()).equals(C1082u2.g0())) {
            x22.k0((C1082u2) c1051q2F0.p());
        }
        c1293w2.J(((C1082u2) c1051q2F0.p()).e());
        if (c1293w2.A()) {
            F0().K0(c1293w2, false, false);
        }
        if (B0().H(null, AbstractC1154d2.f12845g1)) {
            F0().z0(c1293w2.o0(), "_lgclid");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final com.google.android.gms.measurement.internal.C1293w2 o0(com.google.android.gms.measurement.internal.B6 r13) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.o0(com.google.android.gms.measurement.internal.B6):com.google.android.gms.measurement.internal.w2");
    }

    final String p(E3 e32) {
        if (!e32.o(u2.v.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        N0().q0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final String p0(B6 b6) {
        try {
            return (String) b().r(new CallableC1198i6(this, b6)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e6) {
            a().o().c("Failed to get app instance id. appId", C1252q2.x(b6.f12290m), e6);
            return null;
        }
    }

    final void q(List list) {
        AbstractC0733p.a(!list.isEmpty());
        if (this.f13194y != null) {
            a().o().a("Set uploading progress before finishing the previous upload");
        } else {
            this.f13194y = new ArrayList(list);
        }
    }

    final List q0(B6 b6, Bundle bundle) {
        b().h();
        X6.a();
        C1221m c1221mB0 = B0();
        String str = b6.f12290m;
        if (!c1221mB0.H(str, AbstractC1154d2.f12806Q0) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    a().o().a("Uri sources and timestamps do not match");
                } else {
                    for (int i6 = 0; i6 < intArray.length; i6++) {
                        C1276u c1276uF0 = F0();
                        int i7 = intArray[i6];
                        long j6 = longArray[i6];
                        AbstractC0733p.f(str);
                        c1276uF0.h();
                        c1276uF0.j();
                        try {
                            int iDelete = c1276uF0.u0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i7), String.valueOf(j6)});
                            C1238o2 c1238o2W = c1276uF0.f12243a.a().w();
                            StringBuilder sb = new StringBuilder(String.valueOf(iDelete).length() + 46);
                            sb.append("Pruned ");
                            sb.append(iDelete);
                            sb.append(" trigger URIs. appId, source, timestamp");
                            c1238o2W.d(sb.toString(), str, Integer.valueOf(i7), Long.valueOf(j6));
                        } catch (SQLiteException e6) {
                            c1276uF0.f12243a.a().o().c("Error pruning trigger URIs. appId", C1252q2.x(str), e6);
                        }
                    }
                }
            }
        }
        C1276u c1276uF02 = F0();
        String str2 = b6.f12290m;
        AbstractC0733p.f(str2);
        c1276uF02.h();
        c1276uF02.j();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = c1276uF02.u0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                        }
                        arrayList.add(new S5(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e7) {
                c1276uF02.f12243a.a().o().c("Error querying trigger uris. appId", C1252q2.x(str2), e7);
                arrayList = Collections.EMPTY_LIST;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.android.gms.measurement.internal.q6] */
    /* JADX WARN: Type inference failed for: r1v12, types: [long] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v35 */
    final void r() {
        C1276u c1276uF0;
        long jN;
        SQLiteException e6;
        C1293w2 c1293w2J0;
        b().h();
        O0();
        this.f13191v = true;
        try {
            X2 x22 = this.f13181l;
            x22.c();
            Boolean boolX = x22.J().x();
            if (boolX == null) {
                a().r().a("Upload data called on the client side before use of service was decided");
            } else if (boolX.booleanValue()) {
                a().o().a("Upload called in the client side when service should be used");
            } else if (this.f13184o > 0) {
                R();
            } else {
                b().h();
                if (this.f13194y != null) {
                    a().w().a("Uploading requested multiple times");
                } else if (E0().m()) {
                    ?? A6 = f().a();
                    Cursor cursor = null;
                    cursorRawQuery = null;
                    Cursor cursorRawQuery = null;
                    string = null;
                    string = null;
                    String string = null;
                    int iE = B0().E(null, AbstractC1154d2.f12853j0);
                    B0();
                    long jN2 = A6 - C1221m.n();
                    for (int i6 = 0; i6 < iE && M(null, jN2); i6++) {
                    }
                    X6.a();
                    b().h();
                    v0();
                    long jA = this.f13178i.f13427h.a();
                    if (jA != 0) {
                        a().v().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(A6 - jA)));
                    }
                    String strR = F0().r();
                    long j6 = -1;
                    if (TextUtils.isEmpty(strR)) {
                        try {
                            this.f13160A = -1L;
                            c1276uF0 = F0();
                            B0();
                            jN = A6 - C1221m.n();
                            c1276uF0.h();
                            c1276uF0.j();
                        } catch (Throwable th) {
                            th = th;
                            cursor = A6;
                        }
                        try {
                            A6 = c1276uF0.u0().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jN)});
                            try {
                                if (A6.moveToFirst()) {
                                    string = A6.getString(0);
                                } else {
                                    c1276uF0.f12243a.a().w().a("No expired configs for apps with pending events");
                                }
                            } catch (SQLiteException e7) {
                                e6 = e7;
                                A6 = A6;
                                c1276uF0.f12243a.a().o().b("Error selecting expired configs", e6);
                                if (A6 != 0) {
                                    A6.close();
                                }
                                if (!TextUtils.isEmpty(string)) {
                                    B(c1293w2J0);
                                }
                                this.f13191v = false;
                                S();
                            }
                        } catch (SQLiteException e8) {
                            e6 = e8;
                            A6 = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor == null) {
                                throw th;
                            }
                            throw th;
                        }
                        A6.close();
                        if (!TextUtils.isEmpty(string) && (c1293w2J0 = F0().J0(string)) != null) {
                            B(c1293w2J0);
                        }
                    } else {
                        if (this.f13160A == -1) {
                            C1276u c1276uF02 = F0();
                            try {
                                try {
                                    cursorRawQuery = c1276uF02.u0().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    if (cursorRawQuery.moveToFirst()) {
                                        j6 = cursorRawQuery.getLong(0);
                                    }
                                } catch (SQLiteException e9) {
                                    c1276uF02.f12243a.a().o().b("Error querying raw events", e9);
                                    if (cursorRawQuery != null) {
                                    }
                                }
                                cursorRawQuery.close();
                                this.f13160A = j6;
                            } finally {
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                            }
                        }
                        s(strR, A6);
                    }
                } else {
                    a().w().a("Network not connected, ignoring upload request");
                    R();
                }
            }
            this.f13191v = false;
            S();
        } catch (Throwable th3) {
            this.f13191v = false;
            S();
            throw th3;
        }
    }

    final void r0(String str, C1175g c1175g) {
        b().h();
        O0();
        C1276u c1276uF0 = F0();
        long j6 = c1175g.f12933m;
        t6 t6VarN = c1276uF0.n(j6);
        if (t6VarN == null) {
            a().r().c("[sgtm] Queued batch doesn't exist. appId, rowId", str, Long.valueOf(j6));
            return;
        }
        String strE = t6VarN.e();
        if (c1175g.f12934n != EnumC1963F.SUCCESS.a()) {
            if (c1175g.f12934n == EnumC1963F.BACKOFF.a()) {
                Map map = this.f13164E;
                o6 o6Var = (o6) map.get(strE);
                if (o6Var == null) {
                    o6Var = new o6(this);
                    map.put(strE, o6Var);
                } else {
                    o6Var.a();
                }
                a().w().d("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str, strE, Long.valueOf((o6Var.c() - f().a()) / 1000));
            }
            C1276u c1276uF02 = F0();
            Long lValueOf = Long.valueOf(c1175g.f12933m);
            c1276uF02.w(lValueOf);
            a().w().c("[sgtm] increased batch retry count after failed client upload. appId, rowId", str, lValueOf);
            return;
        }
        Map map2 = this.f13164E;
        if (map2.containsKey(strE)) {
            map2.remove(strE);
        }
        C1276u c1276uF03 = F0();
        Long lValueOf2 = Long.valueOf(j6);
        c1276uF03.q(lValueOf2);
        a().w().c("[sgtm] queued batch deleted after successful client upload. appId, rowId", str, lValueOf2);
        long j7 = c1175g.f12935o;
        if (j7 > 0) {
            C1276u c1276uF04 = F0();
            c1276uF04.h();
            c1276uF04.j();
            Long lValueOf3 = Long.valueOf(j7);
            AbstractC0733p.l(lValueOf3);
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(u2.G.GOOGLE_SIGNAL.a()));
            X2 x22 = c1276uF04.f12243a;
            contentValues.put("creation_timestamp", Long.valueOf(x22.f().a()));
            try {
                if (c1276uF04.u0().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j7), str, String.valueOf(u2.G.GOOGLE_SIGNAL_PENDING.a())}) != 1) {
                    x22.a().r().c("Google Signal pending batch not updated. appId, rowId", str, lValueOf3);
                }
                a().w().c("[sgtm] queued Google Signal batch updated. appId, signalRowId", str, Long.valueOf(c1175g.f12935o));
                u(str);
            } catch (SQLiteException e6) {
                c1276uF04.f12243a.a().o().d("Failed to update google Signal pending batch. appid, rowId", str, Long.valueOf(j7), e6);
                throw e6;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        r22 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x045e A[PHI: r10 r16 r23
      0x045e: PHI (r10v39 java.util.List) = (r10v53 java.util.List), (r10v38 java.util.List) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r16v7 java.util.List) = (r16v12 java.util.List), (r16v13 java.util.List) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x045e: PHI (r23v12 android.database.Cursor) = (r23v18 android.database.Cursor), (r23v22 android.database.Cursor) binds: [B:184:0x0484, B:176:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b A[PHI: r0 r10 r23
      0x006b: PHI (r0v117 java.util.List) = (r0v8 java.util.List), (r0v141 java.util.List) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r10v57 android.database.Cursor) = (r10v5 android.database.Cursor), (r10v59 android.database.Cursor) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x006b: PHI (r23v28 long) = (r23v2 long), (r23v29 long) binds: [B:108:0x022a, B:16:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:473:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:475:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:476:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void s(java.lang.String r33, long r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.s(java.lang.String, long):void");
    }

    final void s0(boolean z6) {
        R();
    }

    final boolean t(String str, String str2) {
        C1293w2 c1293w2J0 = F0().J0(str);
        if (c1293w2J0 != null && N0().P(str, c1293w2J0.l0())) {
            this.f13164E.remove(str2);
            return true;
        }
        o6 o6Var = (o6) this.f13164E.get(str2);
        if (o6Var == null) {
            return true;
        }
        return o6Var.b();
    }

    public final void t0(String str, E4 e42) {
        b().h();
        String str2 = this.f13166G;
        if (str2 == null || str2.equals(str) || e42 != null) {
            this.f13166G = str;
            this.f13165F = e42;
        }
    }

    final void u(String str) {
        com.google.android.gms.internal.measurement.W2 w2D;
        b().h();
        O0();
        this.f13191v = true;
        try {
            X2 x22 = this.f13181l;
            x22.c();
            Boolean boolX = x22.J().x();
            if (boolX == null) {
                a().r().a("Upload data called on the client side before use of service was decided");
            } else if (boolX.booleanValue()) {
                a().o().a("Upload called in the client side when service should be used");
            } else if (this.f13184o > 0) {
                R();
            } else if (!E0().m()) {
                a().w().a("Network not connected, ignoring upload request");
                R();
            } else if (F0().p(str)) {
                C1276u c1276uF0 = F0();
                AbstractC0733p.f(str);
                c1276uF0.h();
                c1276uF0.j();
                List listO = c1276uF0.o(str, u2.J.d(u2.G.GOOGLE_SIGNAL), 1);
                t6 t6Var = listO.isEmpty() ? null : (t6) listO.get(0);
                if (t6Var != null && (w2D = t6Var.d()) != null) {
                    a().w().d("[sgtm] Uploading data from upload queue. appId, type, url", str, t6Var.f(), t6Var.e());
                    byte[] bArrE = w2D.e();
                    if (Log.isLoggable(a().z(), 2)) {
                        a().w().d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrE.length), K0().K(w2D));
                    }
                    C1150c6 c1150c6A = t6Var.a();
                    this.f13190u = true;
                    E0().n(str, c1150c6A, w2D, new C1182g6(this, str, t6Var));
                }
            } else {
                a().w().b("[sgtm] Upload queue has no batches for appId", str);
            }
            this.f13191v = false;
            S();
        } catch (Throwable th) {
            this.f13191v = false;
            S();
            throw th;
        }
    }

    final /* synthetic */ void u0(r6 r6Var) {
        b().h();
        this.f13180k = new H2(this);
        C1276u c1276u = new C1276u(this);
        c1276u.k();
        this.f13172c = c1276u;
        B0().t((InterfaceC1214l) AbstractC0733p.l(this.f13170a));
        C1310y5 c1310y5 = new C1310y5(this);
        c1310y5.k();
        this.f13178i = c1310y5;
        C1159e c1159e = new C1159e(this);
        c1159e.k();
        this.f13175f = c1159e;
        C4 c42 = new C4(this);
        c42.k();
        this.f13177h = c42;
        V5 v52 = new V5(this);
        v52.k();
        this.f13174e = v52;
        this.f13173d = new C1307y2(this);
        if (this.f13187r != this.f13188s) {
            a().o().c("Not all upload components initialized", Integer.valueOf(this.f13187r), Integer.valueOf(this.f13188s));
        }
        this.f13182m.set(true);
        a().w().a("UploadController is now fully initialized");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001e A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000d, B:19:0x005a, B:22:0x0080, B:13:0x001e, B:15:0x0048, B:17:0x0052, B:18:0x0056), top: B:27:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void v(java.lang.String r4, int r5, java.lang.Throwable r6, byte[] r7, com.google.android.gms.measurement.internal.t6 r8) {
        /*
            r3 = this;
            com.google.android.gms.measurement.internal.T2 r0 = r3.b()
            r0.h()
            r3.O0()
            r0 = 0
            if (r7 != 0) goto L13
            byte[] r7 = new byte[r0]     // Catch: java.lang.Throwable -> L10
            goto L13
        L10:
            r4 = move-exception
            goto L9b
        L13:
            r1 = 200(0xc8, float:2.8E-43)
            if (r5 == r1) goto L1c
            r1 = 204(0xcc, float:2.86E-43)
            if (r5 != r1) goto L5a
            r5 = r1
        L1c:
            if (r6 != 0) goto L5a
            com.google.android.gms.measurement.internal.u r6 = r3.F0()     // Catch: java.lang.Throwable -> L10
            long r7 = r8.c()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L10
            r6.q(r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.q2 r6 = r3.a()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.o2 r6 = r6.w()     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = "Successfully uploaded batch from upload queue. appId, status"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r6.c(r7, r4, r5)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.v2 r5 = r3.E0()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.m()     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L56
            com.google.android.gms.measurement.internal.u r5 = r3.F0()     // Catch: java.lang.Throwable -> L10
            boolean r5 = r5.p(r4)     // Catch: java.lang.Throwable -> L10
            if (r5 == 0) goto L56
            r3.u(r4)     // Catch: java.lang.Throwable -> L10
            goto L95
        L56:
            r3.R()     // Catch: java.lang.Throwable -> L10
            goto L95
        L5a:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L10
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L10
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L10
            int r7 = r1.length()     // Catch: java.lang.Throwable -> L10
            r2 = 32
            int r7 = java.lang.Math.min(r2, r7)     // Catch: java.lang.Throwable -> L10
            java.lang.String r7 = r1.substring(r0, r7)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.q2 r1 = r3.a()     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.o2 r1 = r1.t()     // Catch: java.lang.Throwable -> L10
            java.lang.String r2 = "Network upload failed. Will retry later. appId, status, error"
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            if (r6 != 0) goto L80
            r6 = r7
        L80:
            r1.d(r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L10
            com.google.android.gms.measurement.internal.u r4 = r3.F0()     // Catch: java.lang.Throwable -> L10
            long r5 = r8.c()     // Catch: java.lang.Throwable -> L10
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L10
            r4.w(r5)     // Catch: java.lang.Throwable -> L10
            r3.R()     // Catch: java.lang.Throwable -> L10
        L95:
            r3.f13190u = r0
            r3.S()
            return
        L9b:
            r3.f13190u = r0
            r3.S()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.q6.v(java.lang.String, int, java.lang.Throwable, byte[], com.google.android.gms.measurement.internal.t6):void");
    }

    final void w(String str, boolean z6, Long l6, Long l7) {
        C1293w2 c1293w2J0 = F0().J0(str);
        if (c1293w2J0 != null) {
            c1293w2J0.e0(z6);
            c1293w2J0.g0(l6);
            c1293w2J0.i0(l7);
            if (c1293w2J0.A()) {
                F0().K0(c1293w2J0, false, false);
            }
        }
    }

    final void x(String str, com.google.android.gms.internal.measurement.X2 x22) {
        int iX;
        int iIndexOf;
        Set setF = D0().F(str);
        if (setF != null) {
            x22.L0(setF);
        }
        if (D0().J(str)) {
            x22.B();
        }
        if (D0().K(str)) {
            String strW = x22.w();
            if (!TextUtils.isEmpty(strW) && (iIndexOf = strW.indexOf(".")) != -1) {
                x22.z(strW.substring(0, iIndexOf));
            }
        }
        if (D0().L(str) && (iX = u6.X(x22, "_id")) != -1) {
            x22.f1(iX);
        }
        if (D0().M(str)) {
            x22.C0();
        }
        if (D0().N(str)) {
            x22.U();
            if (g(str).o(u2.v.ANALYTICS_STORAGE)) {
                Map map = this.f13163D;
                n6 n6Var = (n6) map.get(str);
                if (n6Var == null || n6Var.f13100b + B0().D(str, AbstractC1154d2.f12859l0) < f().c()) {
                    n6Var = new n6(this, (byte[]) null);
                    map.put(str, n6Var);
                }
                x22.M0(n6Var.f13099a);
            }
        }
        if (D0().O(str)) {
            x22.K0();
        }
    }

    final /* synthetic */ X2 x0() {
        return this.f13181l;
    }

    final void y(com.google.android.gms.internal.measurement.X2 x22, m6 m6Var) {
        for (int i6 = 0; i6 < x22.Q0(); i6++) {
            com.google.android.gms.internal.measurement.L2 l22 = (com.google.android.gms.internal.measurement.L2) x22.R0(i6).p();
            Iterator it = l22.s().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ("_c".equals(((com.google.android.gms.internal.measurement.Q2) it.next()).G())) {
                    if (m6Var.f13068a.X0() >= B0().E(m6Var.f13068a.E(), AbstractC1154d2.f12862m0)) {
                        int iE = B0().E(m6Var.f13068a.E(), AbstractC1154d2.f12888z0);
                        String strL0 = null;
                        if (iE <= 0) {
                            if (B0().H(m6Var.f13068a.E(), AbstractC1154d2.f12810S0)) {
                                strL0 = N0().l0();
                                com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
                                p2R.u("_tu");
                                p2R.w(strL0);
                                l22.A((com.google.android.gms.internal.measurement.Q2) p2R.p());
                            }
                            com.google.android.gms.internal.measurement.P2 p2R2 = com.google.android.gms.internal.measurement.Q2.R();
                            p2R2.u("_tr");
                            p2R2.A(1L);
                            l22.A((com.google.android.gms.internal.measurement.Q2) p2R2.p());
                            S5 s5I = K0().I(m6Var.f13068a.E(), x22, l22, strL0);
                            if (s5I != null) {
                                a().w().c("Generated trigger URI. appId, uri", m6Var.f13068a.E(), s5I.f12594m);
                                F0().K(m6Var.f13068a.E(), s5I);
                                Deque deque = this.f13186q;
                                if (!deque.contains(m6Var.f13068a.E())) {
                                    deque.add(m6Var.f13068a.E());
                                }
                            }
                        } else if (F0().L0(h(), m6Var.f13068a.E(), false, false, false, false, false, false, true).f13137g > iE) {
                            com.google.android.gms.internal.measurement.P2 p2R3 = com.google.android.gms.internal.measurement.Q2.R();
                            p2R3.u("_tnr");
                            p2R3.A(1L);
                            l22.A((com.google.android.gms.internal.measurement.Q2) p2R3.p());
                        } else {
                            if (B0().H(m6Var.f13068a.E(), AbstractC1154d2.f12810S0)) {
                                strL0 = N0().l0();
                                com.google.android.gms.internal.measurement.P2 p2R4 = com.google.android.gms.internal.measurement.Q2.R();
                                p2R4.u("_tu");
                                p2R4.w(strL0);
                                l22.A((com.google.android.gms.internal.measurement.Q2) p2R4.p());
                            }
                            com.google.android.gms.internal.measurement.P2 p2R5 = com.google.android.gms.internal.measurement.Q2.R();
                            p2R5.u("_tr");
                            p2R5.A(1L);
                            l22.A((com.google.android.gms.internal.measurement.Q2) p2R5.p());
                            S5 s5I2 = K0().I(m6Var.f13068a.E(), x22, l22, strL0);
                            if (s5I2 != null) {
                                a().w().c("Generated trigger URI. appId, uri", m6Var.f13068a.E(), s5I2.f12594m);
                                F0().K(m6Var.f13068a.E(), s5I2);
                                Deque deque2 = this.f13186q;
                                if (!deque2.contains(m6Var.f13068a.E())) {
                                    deque2.add(m6Var.f13068a.E());
                                }
                            }
                        }
                    }
                    x22.S0(i6, (com.google.android.gms.internal.measurement.M2) l22.p());
                }
            }
        }
    }

    final /* synthetic */ Deque y0() {
        return this.f13186q;
    }

    final void z(String str, com.google.android.gms.internal.measurement.P2 p22, Bundle bundle, String str2) {
        List listB = com.google.android.gms.common.util.f.b("_o", "_sn", "_sc", "_si");
        long jY = (z6.N(p22.s()) || z6.N(str)) ? B0().y(str2, true) : B0().x(str2, true);
        long jCodePointCount = p22.v().codePointCount(0, p22.v().length());
        z6 z6VarN0 = N0();
        String strS = p22.s();
        B0();
        String strQ = z6VarN0.q(strS, 40, true);
        if (jCodePointCount <= jY || listB.contains(p22.s())) {
            return;
        }
        if ("_ev".equals(p22.s())) {
            bundle.putString("_ev", N0().q(p22.v(), B0().y(str2, true), true));
            return;
        }
        a().t().c("Param value is too long; discarded. Name, value length", strQ, Long.valueOf(jCodePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strQ);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(p22.s());
    }

    final /* synthetic */ void z0(long j6) {
        this.f13168I = j6;
    }
}
