package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractC1375a implements a.d, ReflectedParcelable {

    /* renamed from: C, reason: collision with root package name */
    public static final Scope f11265C;
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: D, reason: collision with root package name */
    public static final Scope f11266D;

    /* renamed from: E, reason: collision with root package name */
    private static final Comparator f11267E;

    /* renamed from: x, reason: collision with root package name */
    public static final GoogleSignInOptions f11268x;

    /* renamed from: y, reason: collision with root package name */
    public static final GoogleSignInOptions f11269y;

    /* renamed from: m, reason: collision with root package name */
    final int f11271m;

    /* renamed from: n, reason: collision with root package name */
    private final ArrayList f11272n;

    /* renamed from: o, reason: collision with root package name */
    private Account f11273o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f11274p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f11275q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f11276r;

    /* renamed from: s, reason: collision with root package name */
    private String f11277s;

    /* renamed from: t, reason: collision with root package name */
    private String f11278t;

    /* renamed from: u, reason: collision with root package name */
    private ArrayList f11279u;

    /* renamed from: v, reason: collision with root package name */
    private String f11280v;

    /* renamed from: w, reason: collision with root package name */
    private Map f11281w;

    /* renamed from: z, reason: collision with root package name */
    public static final Scope f11270z = new Scope("profile");

    /* renamed from: A, reason: collision with root package name */
    public static final Scope f11263A = new Scope("email");

    /* renamed from: B, reason: collision with root package name */
    public static final Scope f11264B = new Scope("openid");

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f11265C = scope;
        f11266D = new Scope("https://www.googleapis.com/auth/games");
        a aVar = new a();
        aVar.b();
        aVar.c();
        f11268x = aVar.a();
        a aVar2 = new a();
        aVar2.d(scope, new Scope[0]);
        f11269y = aVar2.a();
        CREATOR = new e();
        f11267E = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map E(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                W1.a aVar = (W1.a) it.next();
                map.put(Integer.valueOf(aVar.d()), aVar);
            }
        }
        return map;
    }

    public static GoogleSignInOptions r(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(jSONArray.getString(i6)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    public Account d() {
        return this.f11273o;
    }

    public ArrayList e() {
        return this.f11279u;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0052 A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d A[Catch: ClassCastException -> 0x0090, TryCatch #0 {ClassCastException -> 0x0090, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0035, B:17:0x0039, B:22:0x004a, B:24:0x0052, B:30:0x006a, B:32:0x0072, B:34:0x007a, B:36:0x0082, B:27:0x005d, B:20:0x0040), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r4     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r1 = r3.f11279u     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            java.util.ArrayList r1 = r4.f11279u     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L18
            goto L90
        L18:
            java.util.ArrayList r1 = r3.f11272n     // Catch: java.lang.ClassCastException -> L90
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.i()     // Catch: java.lang.ClassCastException -> L90
            int r2 = r2.size()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.util.ArrayList r1 = r3.f11272n     // Catch: java.lang.ClassCastException -> L90
            java.util.ArrayList r2 = r4.i()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.containsAll(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L35
            goto L90
        L35:
            android.accounts.Account r1 = r3.f11273o     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L40
            android.accounts.Account r1 = r4.d()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L90
            goto L4a
        L40:
            android.accounts.Account r2 = r4.d()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
        L4a:
            java.lang.String r1 = r3.f11277s     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L5d
            java.lang.String r1 = r4.l()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L90
            if (r1 == 0) goto L90
            goto L6a
        L5d:
            java.lang.String r1 = r3.f11277s     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r2 = r4.l()     // Catch: java.lang.ClassCastException -> L90
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L90
            if (r1 != 0) goto L6a
            goto L90
        L6a:
            boolean r1 = r3.f11276r     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.m()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f11274p     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.n()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            boolean r1 = r3.f11275q     // Catch: java.lang.ClassCastException -> L90
            boolean r2 = r4.o()     // Catch: java.lang.ClassCastException -> L90
            if (r1 != r2) goto L90
            java.lang.String r1 = r3.f11280v     // Catch: java.lang.ClassCastException -> L90
            java.lang.String r4 = r4.f()     // Catch: java.lang.ClassCastException -> L90
            boolean r4 = android.text.TextUtils.equals(r1, r4)     // Catch: java.lang.ClassCastException -> L90
            if (r4 == 0) goto L90
            r4 = 1
            return r4
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public String f() {
        return this.f11280v;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f11272n;
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(((Scope) arrayList2.get(i6)).d());
        }
        Collections.sort(arrayList);
        W1.b bVar = new W1.b();
        bVar.a(arrayList);
        bVar.a(this.f11273o);
        bVar.a(this.f11277s);
        bVar.c(this.f11276r);
        bVar.c(this.f11274p);
        bVar.c(this.f11275q);
        bVar.a(this.f11280v);
        return bVar.b();
    }

    public ArrayList i() {
        return new ArrayList(this.f11272n);
    }

    public String l() {
        return this.f11277s;
    }

    public boolean m() {
        return this.f11276r;
    }

    public boolean n() {
        return this.f11274p;
    }

    public boolean o() {
        return this.f11275q;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int i7 = this.f11271m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.t(parcel, 2, i(), false);
        AbstractC1376b.p(parcel, 3, d(), i6, false);
        AbstractC1376b.c(parcel, 4, n());
        AbstractC1376b.c(parcel, 5, o());
        AbstractC1376b.c(parcel, 6, m());
        AbstractC1376b.q(parcel, 7, l(), false);
        AbstractC1376b.q(parcel, 8, this.f11278t, false);
        AbstractC1376b.t(parcel, 9, e(), false);
        AbstractC1376b.q(parcel, 10, f(), false);
        AbstractC1376b.b(parcel, iA);
    }

    public final String x() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f11272n, f11267E);
            ArrayList arrayList = this.f11272n;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                jSONArray.put(((Scope) obj).d());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.f11273o;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f11274p);
            jSONObject.put("forceCodeForRefreshToken", this.f11276r);
            jSONObject.put("serverAuthRequested", this.f11275q);
            if (!TextUtils.isEmpty(this.f11277s)) {
                jSONObject.put("serverClientId", this.f11277s);
            }
            if (!TextUtils.isEmpty(this.f11278t)) {
                jSONObject.put("hostedDomain", this.f11278t);
            }
            return jSONObject.toString();
        } catch (JSONException e6) {
            throw new RuntimeException(e6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Set f11282a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f11283b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f11284c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f11285d;

        /* renamed from: e, reason: collision with root package name */
        private String f11286e;

        /* renamed from: f, reason: collision with root package name */
        private Account f11287f;

        /* renamed from: g, reason: collision with root package name */
        private String f11288g;

        /* renamed from: h, reason: collision with root package name */
        private Map f11289h;

        /* renamed from: i, reason: collision with root package name */
        private String f11290i;

        public a() {
            this.f11282a = new HashSet();
            this.f11289h = new HashMap();
        }

        public GoogleSignInOptions a() {
            if (this.f11282a.contains(GoogleSignInOptions.f11266D)) {
                Set set = this.f11282a;
                Scope scope = GoogleSignInOptions.f11265C;
                if (set.contains(scope)) {
                    this.f11282a.remove(scope);
                }
            }
            if (this.f11285d && (this.f11287f == null || !this.f11282a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(new ArrayList(this.f11282a), this.f11287f, this.f11285d, this.f11283b, this.f11284c, this.f11286e, this.f11288g, this.f11289h, this.f11290i);
        }

        public a b() {
            this.f11282a.add(GoogleSignInOptions.f11264B);
            return this;
        }

        public a c() {
            this.f11282a.add(GoogleSignInOptions.f11270z);
            return this;
        }

        public a d(Scope scope, Scope... scopeArr) {
            this.f11282a.add(scope);
            this.f11282a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public a e(String str) {
            this.f11290i = str;
            return this;
        }

        public a(GoogleSignInOptions googleSignInOptions) {
            this.f11282a = new HashSet();
            this.f11289h = new HashMap();
            AbstractC0733p.l(googleSignInOptions);
            this.f11282a = new HashSet(googleSignInOptions.f11272n);
            this.f11283b = googleSignInOptions.f11275q;
            this.f11284c = googleSignInOptions.f11276r;
            this.f11285d = googleSignInOptions.f11274p;
            this.f11286e = googleSignInOptions.f11277s;
            this.f11287f = googleSignInOptions.f11273o;
            this.f11288g = googleSignInOptions.f11278t;
            this.f11289h = GoogleSignInOptions.E(googleSignInOptions.f11279u);
            this.f11290i = googleSignInOptions.f11280v;
        }
    }

    GoogleSignInOptions(int i6, ArrayList arrayList, Account account, boolean z6, boolean z7, boolean z8, String str, String str2, ArrayList arrayList2, String str3) {
        this(i6, arrayList, account, z6, z7, z8, str, str2, E(arrayList2), str3);
    }

    private GoogleSignInOptions(int i6, ArrayList arrayList, Account account, boolean z6, boolean z7, boolean z8, String str, String str2, Map map, String str3) {
        this.f11271m = i6;
        this.f11272n = arrayList;
        this.f11273o = account;
        this.f11274p = z6;
        this.f11275q = z7;
        this.f11276r = z8;
        this.f11277s = str;
        this.f11278t = str2;
        this.f11279u = new ArrayList(map.values());
        this.f11281w = map;
        this.f11280v = str3;
    }
}
