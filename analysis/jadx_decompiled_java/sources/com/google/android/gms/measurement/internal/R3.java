package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class R3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12566m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12567n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ long f12568o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ Bundle f12569p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ boolean f12570q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ boolean f12571r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ boolean f12572s;

    /* renamed from: t, reason: collision with root package name */
    final /* synthetic */ String f12573t;

    /* renamed from: u, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12574u;

    R3(C1302x4 c1302x4, String str, String str2, long j6, Bundle bundle, boolean z6, boolean z7, boolean z8, String str3) {
        this.f12566m = str;
        this.f12567n = str2;
        this.f12568o = j6;
        this.f12569p = bundle;
        this.f12570q = z6;
        this.f12571r = z7;
        this.f12572s = z8;
        this.f12573t = str3;
        Objects.requireNonNull(c1302x4);
        this.f12574u = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f12574u.v(this.f12566m, this.f12567n, this.f12568o, this.f12569p, this.f12570q, this.f12571r, this.f12572s, this.f12573t);
    }
}
