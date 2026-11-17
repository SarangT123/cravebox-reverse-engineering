package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class k6 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f13037m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f13038n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ Bundle f13039o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ l6 f13040p;

    k6(l6 l6Var, String str, String str2, Bundle bundle) {
        this.f13037m = str;
        this.f13038n = str2;
        this.f13039o = bundle;
        Objects.requireNonNull(l6Var);
        this.f13040p = l6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q6 q6Var = this.f13040p.f13050a;
        z6 z6VarN0 = q6Var.N0();
        long jA = q6Var.f().a();
        String str = this.f13037m;
        q6Var.i((G) AbstractC0733p.l(z6VarN0.R(str, this.f13038n, this.f13039o, "auto", jA, false, true)), str);
    }
}
