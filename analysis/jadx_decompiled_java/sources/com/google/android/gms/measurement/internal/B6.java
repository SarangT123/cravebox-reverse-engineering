package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c2.AbstractC0733p;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B6 extends AbstractC1375a {
    public static final Parcelable.Creator<B6> CREATOR = new C6();

    /* renamed from: A, reason: collision with root package name */
    public final boolean f12273A;

    /* renamed from: B, reason: collision with root package name */
    public final Boolean f12274B;

    /* renamed from: C, reason: collision with root package name */
    public final long f12275C;

    /* renamed from: D, reason: collision with root package name */
    public final List f12276D;

    /* renamed from: E, reason: collision with root package name */
    public final String f12277E;

    /* renamed from: F, reason: collision with root package name */
    public final String f12278F;

    /* renamed from: G, reason: collision with root package name */
    public final String f12279G;

    /* renamed from: H, reason: collision with root package name */
    public final boolean f12280H;

    /* renamed from: I, reason: collision with root package name */
    public final long f12281I;

    /* renamed from: J, reason: collision with root package name */
    public final int f12282J;

    /* renamed from: K, reason: collision with root package name */
    public final String f12283K;

    /* renamed from: L, reason: collision with root package name */
    public final int f12284L;

    /* renamed from: M, reason: collision with root package name */
    public final long f12285M;

    /* renamed from: N, reason: collision with root package name */
    public final String f12286N;

    /* renamed from: O, reason: collision with root package name */
    public final String f12287O;

    /* renamed from: P, reason: collision with root package name */
    public final long f12288P;

    /* renamed from: Q, reason: collision with root package name */
    public final int f12289Q;

    /* renamed from: m, reason: collision with root package name */
    public final String f12290m;

    /* renamed from: n, reason: collision with root package name */
    public final String f12291n;

    /* renamed from: o, reason: collision with root package name */
    public final String f12292o;

    /* renamed from: p, reason: collision with root package name */
    public final String f12293p;

    /* renamed from: q, reason: collision with root package name */
    public final long f12294q;

    /* renamed from: r, reason: collision with root package name */
    public final long f12295r;

    /* renamed from: s, reason: collision with root package name */
    public final String f12296s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f12297t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f12298u;

    /* renamed from: v, reason: collision with root package name */
    public final long f12299v;

    /* renamed from: w, reason: collision with root package name */
    public final String f12300w;

    /* renamed from: x, reason: collision with root package name */
    public final long f12301x;

    /* renamed from: y, reason: collision with root package name */
    public final int f12302y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f12303z;

    B6(String str, String str2, String str3, long j6, String str4, long j7, long j8, String str5, boolean z6, boolean z7, String str6, long j9, int i6, boolean z8, boolean z9, Boolean bool, long j10, List list, String str7, String str8, String str9, boolean z10, long j11, int i7, String str10, int i8, long j12, String str11, String str12, long j13, int i9) {
        AbstractC0733p.f(str);
        this.f12290m = str;
        this.f12291n = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f12292o = str3;
        this.f12299v = j6;
        this.f12293p = str4;
        this.f12294q = j7;
        this.f12295r = j8;
        this.f12296s = str5;
        this.f12297t = z6;
        this.f12298u = z7;
        this.f12300w = str6;
        this.f12301x = j9;
        this.f12302y = i6;
        this.f12303z = z8;
        this.f12273A = z9;
        this.f12274B = bool;
        this.f12275C = j10;
        this.f12276D = list;
        this.f12277E = str7;
        this.f12278F = str8;
        this.f12279G = str9;
        this.f12280H = z10;
        this.f12281I = j11;
        this.f12282J = i7;
        this.f12283K = str10;
        this.f12284L = i8;
        this.f12285M = j12;
        this.f12286N = str11;
        this.f12287O = str12;
        this.f12288P = j13;
        this.f12289Q = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f12290m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 2, str, false);
        AbstractC1376b.q(parcel, 3, this.f12291n, false);
        AbstractC1376b.q(parcel, 4, this.f12292o, false);
        AbstractC1376b.q(parcel, 5, this.f12293p, false);
        AbstractC1376b.n(parcel, 6, this.f12294q);
        AbstractC1376b.n(parcel, 7, this.f12295r);
        AbstractC1376b.q(parcel, 8, this.f12296s, false);
        AbstractC1376b.c(parcel, 9, this.f12297t);
        AbstractC1376b.c(parcel, 10, this.f12298u);
        AbstractC1376b.n(parcel, 11, this.f12299v);
        AbstractC1376b.q(parcel, 12, this.f12300w, false);
        AbstractC1376b.n(parcel, 14, this.f12301x);
        AbstractC1376b.j(parcel, 15, this.f12302y);
        AbstractC1376b.c(parcel, 16, this.f12303z);
        AbstractC1376b.c(parcel, 18, this.f12273A);
        AbstractC1376b.d(parcel, 21, this.f12274B, false);
        AbstractC1376b.n(parcel, 22, this.f12275C);
        AbstractC1376b.r(parcel, 23, this.f12276D, false);
        AbstractC1376b.q(parcel, 25, this.f12277E, false);
        AbstractC1376b.q(parcel, 26, this.f12278F, false);
        AbstractC1376b.q(parcel, 27, this.f12279G, false);
        AbstractC1376b.c(parcel, 28, this.f12280H);
        AbstractC1376b.n(parcel, 29, this.f12281I);
        AbstractC1376b.j(parcel, 30, this.f12282J);
        AbstractC1376b.q(parcel, 31, this.f12283K, false);
        AbstractC1376b.j(parcel, 32, this.f12284L);
        AbstractC1376b.n(parcel, 34, this.f12285M);
        AbstractC1376b.q(parcel, 35, this.f12286N, false);
        AbstractC1376b.q(parcel, 36, this.f12287O, false);
        AbstractC1376b.n(parcel, 37, this.f12288P);
        AbstractC1376b.j(parcel, 38, this.f12289Q);
        AbstractC1376b.b(parcel, iA);
    }

    B6(String str, String str2, String str3, String str4, long j6, long j7, String str5, boolean z6, boolean z7, long j8, String str6, long j9, int i6, boolean z8, boolean z9, Boolean bool, long j10, List list, String str7, String str8, String str9, boolean z10, long j11, int i7, String str10, int i8, long j12, String str11, String str12, long j13, int i9) {
        this.f12290m = str;
        this.f12291n = str2;
        this.f12292o = str3;
        this.f12299v = j8;
        this.f12293p = str4;
        this.f12294q = j6;
        this.f12295r = j7;
        this.f12296s = str5;
        this.f12297t = z6;
        this.f12298u = z7;
        this.f12300w = str6;
        this.f12301x = j9;
        this.f12302y = i6;
        this.f12303z = z8;
        this.f12273A = z9;
        this.f12274B = bool;
        this.f12275C = j10;
        this.f12276D = list;
        this.f12277E = str7;
        this.f12278F = str8;
        this.f12279G = str9;
        this.f12280H = z10;
        this.f12281I = j11;
        this.f12282J = i7;
        this.f12283K = str10;
        this.f12284L = i8;
        this.f12285M = j12;
        this.f12286N = str11;
        this.f12287O = str12;
        this.f12288P = j13;
        this.f12289Q = i9;
    }
}
