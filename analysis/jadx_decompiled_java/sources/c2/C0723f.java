package c2;

import Z1.C0462d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import c2.InterfaceC0727j;
import com.google.android.gms.common.api.Scope;
import d2.AbstractC1375a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0723f extends AbstractC1375a {

    /* renamed from: m, reason: collision with root package name */
    final int f9648m;

    /* renamed from: n, reason: collision with root package name */
    final int f9649n;

    /* renamed from: o, reason: collision with root package name */
    final int f9650o;

    /* renamed from: p, reason: collision with root package name */
    String f9651p;

    /* renamed from: q, reason: collision with root package name */
    IBinder f9652q;

    /* renamed from: r, reason: collision with root package name */
    Scope[] f9653r;

    /* renamed from: s, reason: collision with root package name */
    Bundle f9654s;

    /* renamed from: t, reason: collision with root package name */
    Account f9655t;

    /* renamed from: u, reason: collision with root package name */
    C0462d[] f9656u;

    /* renamed from: v, reason: collision with root package name */
    C0462d[] f9657v;

    /* renamed from: w, reason: collision with root package name */
    final boolean f9658w;

    /* renamed from: x, reason: collision with root package name */
    final int f9659x;

    /* renamed from: y, reason: collision with root package name */
    boolean f9660y;

    /* renamed from: z, reason: collision with root package name */
    private final String f9661z;
    public static final Parcelable.Creator<C0723f> CREATOR = new i0();

    /* renamed from: A, reason: collision with root package name */
    static final Scope[] f9646A = new Scope[0];

    /* renamed from: B, reason: collision with root package name */
    static final C0462d[] f9647B = new C0462d[0];

    C0723f(int i6, int i7, int i8, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C0462d[] c0462dArr, C0462d[] c0462dArr2, boolean z6, int i9, boolean z7, String str2) {
        scopeArr = scopeArr == null ? f9646A : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        c0462dArr = c0462dArr == null ? f9647B : c0462dArr;
        c0462dArr2 = c0462dArr2 == null ? f9647B : c0462dArr2;
        this.f9648m = i6;
        this.f9649n = i7;
        this.f9650o = i8;
        if ("com.google.android.gms".equals(str)) {
            this.f9651p = "com.google.android.gms";
        } else {
            this.f9651p = str;
        }
        if (i6 < 2) {
            this.f9655t = iBinder != null ? AbstractBinderC0718a.h(InterfaceC0727j.a.g(iBinder)) : null;
        } else {
            this.f9652q = iBinder;
            this.f9655t = account;
        }
        this.f9653r = scopeArr;
        this.f9654s = bundle;
        this.f9656u = c0462dArr;
        this.f9657v = c0462dArr2;
        this.f9658w = z6;
        this.f9659x = i9;
        this.f9660y = z7;
        this.f9661z = str2;
    }

    public String d() {
        return this.f9661z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        i0.a(this, parcel, i6);
    }
}
