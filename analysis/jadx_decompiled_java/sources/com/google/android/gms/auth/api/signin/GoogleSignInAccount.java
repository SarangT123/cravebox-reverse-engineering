package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.util.h;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Deprecated
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractC1375a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();

    /* renamed from: z, reason: collision with root package name */
    public static final com.google.android.gms.common.util.e f11249z = h.d();

    /* renamed from: m, reason: collision with root package name */
    final int f11250m;

    /* renamed from: n, reason: collision with root package name */
    private final String f11251n;

    /* renamed from: o, reason: collision with root package name */
    private final String f11252o;

    /* renamed from: p, reason: collision with root package name */
    private final String f11253p;

    /* renamed from: q, reason: collision with root package name */
    private final String f11254q;

    /* renamed from: r, reason: collision with root package name */
    private final Uri f11255r;

    /* renamed from: s, reason: collision with root package name */
    private String f11256s;

    /* renamed from: t, reason: collision with root package name */
    private final long f11257t;

    /* renamed from: u, reason: collision with root package name */
    private final String f11258u;

    /* renamed from: v, reason: collision with root package name */
    final List f11259v;

    /* renamed from: w, reason: collision with root package name */
    private final String f11260w;

    /* renamed from: x, reason: collision with root package name */
    private final String f11261x;

    /* renamed from: y, reason: collision with root package name */
    private final Set f11262y = new HashSet();

    GoogleSignInAccount(int i6, String str, String str2, String str3, String str4, Uri uri, String str5, long j6, String str6, List list, String str7, String str8) {
        this.f11250m = i6;
        this.f11251n = str;
        this.f11252o = str2;
        this.f11253p = str3;
        this.f11254q = str4;
        this.f11255r = uri;
        this.f11256s = str5;
        this.f11257t = j6;
        this.f11258u = str6;
        this.f11259v = list;
        this.f11260w = str7;
        this.f11261x = str8;
    }

    public static GoogleSignInAccount r(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l6, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l6.longValue(), AbstractC0733p.f(str7), new ArrayList((Collection) AbstractC0733p.l(set)), str5, str6);
    }

    public static GoogleSignInAccount t(String str) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j6 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            hashSet.add(new Scope(jSONArray.getString(i6)));
        }
        GoogleSignInAccount googleSignInAccountR = r(jSONObject.optString(StackTraceHelper.ID_KEY), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j6), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountR.f11256s = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountR;
    }

    public String d() {
        return this.f11254q;
    }

    public String e() {
        return this.f11253p;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f11258u.equals(this.f11258u) && googleSignInAccount.o().equals(o());
    }

    public String f() {
        return this.f11261x;
    }

    public int hashCode() {
        return ((this.f11258u.hashCode() + 527) * 31) + o().hashCode();
    }

    public String i() {
        return this.f11260w;
    }

    public String l() {
        return this.f11251n;
    }

    public String m() {
        return this.f11252o;
    }

    public Uri n() {
        return this.f11255r;
    }

    public Set o() {
        HashSet hashSet = new HashSet(this.f11259v);
        hashSet.addAll(this.f11262y);
        return hashSet;
    }

    public String q() {
        return this.f11256s;
    }

    public final String v() {
        return this.f11258u;
    }

    public final String w() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (l() != null) {
                jSONObject.put(StackTraceHelper.ID_KEY, l());
            }
            if (m() != null) {
                jSONObject.put("tokenId", m());
            }
            if (e() != null) {
                jSONObject.put("email", e());
            }
            if (d() != null) {
                jSONObject.put("displayName", d());
            }
            if (i() != null) {
                jSONObject.put("givenName", i());
            }
            if (f() != null) {
                jSONObject.put("familyName", f());
            }
            Uri uriN = n();
            if (uriN != null) {
                jSONObject.put("photoUrl", uriN.toString());
            }
            if (q() != null) {
                jSONObject.put("serverAuthCode", q());
            }
            jSONObject.put("expirationTime", this.f11257t);
            jSONObject.put("obfuscatedIdentifier", this.f11258u);
            JSONArray jSONArray = new JSONArray();
            List list = this.f11259v;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: V1.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).d().compareTo(((Scope) obj2).d());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.d());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, this.f11250m);
        AbstractC1376b.q(parcel, 2, l(), false);
        AbstractC1376b.q(parcel, 3, m(), false);
        AbstractC1376b.q(parcel, 4, e(), false);
        AbstractC1376b.q(parcel, 5, d(), false);
        AbstractC1376b.p(parcel, 6, n(), i6, false);
        AbstractC1376b.q(parcel, 7, q(), false);
        AbstractC1376b.n(parcel, 8, this.f11257t);
        AbstractC1376b.q(parcel, 9, this.f11258u, false);
        AbstractC1376b.t(parcel, 10, this.f11259v, false);
        AbstractC1376b.q(parcel, 11, i(), false);
        AbstractC1376b.q(parcel, 12, f(), false);
        AbstractC1376b.b(parcel, iA);
    }
}
