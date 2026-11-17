package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.r2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1258r2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13202a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13203b;

    /* renamed from: c, reason: collision with root package name */
    public final long f13204c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f13205d;

    public C1258r2(String str, String str2, Bundle bundle, long j6) {
        this.f13202a = str;
        this.f13203b = str2;
        this.f13205d = bundle;
        this.f13204c = j6;
    }

    public static C1258r2 a(G g6) {
        return new C1258r2(g6.f12396m, g6.f12398o, g6.f12397n.m(), g6.f12399p);
    }

    public final G b() {
        return new G(this.f13202a, new E(new Bundle(this.f13205d)), this.f13203b, this.f13204c);
    }

    public final String toString() {
        String str = this.f13203b;
        String string = this.f13205d.toString();
        int length = String.valueOf(str).length();
        String str2 = this.f13202a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(string);
        return sb.toString();
    }
}
