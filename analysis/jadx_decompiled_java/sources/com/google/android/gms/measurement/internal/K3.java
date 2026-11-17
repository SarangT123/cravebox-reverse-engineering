package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.util.SparseArray;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class K3 implements com.google.common.util.concurrent.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ S5 f12462a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12463b;

    K3(C1302x4 c1302x4, S5 s52) {
        this.f12462a = s52;
        Objects.requireNonNull(c1302x4);
        this.f12463b = c1302x4;
    }

    private final void c() {
        X2 x22 = this.f12463b.f12243a;
        SparseArray sparseArrayR = x22.x().r();
        S5 s52 = this.f12462a;
        sparseArrayR.put(s52.f12596o, Long.valueOf(s52.f12595n));
        E2 e2X = x22.x();
        int[] iArr = new int[sparseArrayR.size()];
        long[] jArr = new long[sparseArrayR.size()];
        for (int i6 = 0; i6 < sparseArrayR.size(); i6++) {
            iArr[i6] = sparseArrayR.keyAt(i6);
            jArr[i6] = ((Long) sparseArrayR.valueAt(i6)).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        e2X.f12358o.b(bundle);
    }

    @Override // com.google.common.util.concurrent.a
    public final void a(Object obj) {
        C1302x4 c1302x4 = this.f12463b;
        c1302x4.h();
        c();
        c1302x4.Z(false);
        c1302x4.b0(1);
        c1302x4.f12243a.a().v().b("Successfully registered trigger URI", this.f12462a.f12594m);
        c1302x4.x0();
    }

    @Override // com.google.common.util.concurrent.a
    public final void b(Throwable th) {
        C1302x4 c1302x4 = this.f12463b;
        c1302x4.h();
        c1302x4.Z(false);
        X2 x22 = c1302x4.f12243a;
        int iD0 = (x22.w().H(null, AbstractC1154d2.f12814U0) ? c1302x4.d0(th) : 2) - 1;
        if (iD0 == 0) {
            x22.a().r().c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", C1252q2.x(c1302x4.f12243a.L().q()), C1252q2.x(th.toString()));
            c1302x4.b0(1);
            c1302x4.w0().add(this.f12462a);
            return;
        }
        if (iD0 != 1) {
            x22.a().o().c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", C1252q2.x(c1302x4.f12243a.L().q()), th);
            c();
            c1302x4.b0(1);
            c1302x4.x0();
            return;
        }
        c1302x4.w0().add(this.f12462a);
        if (c1302x4.a0() > ((Integer) AbstractC1154d2.f12884x0.b(null)).intValue()) {
            c1302x4.b0(1);
            x22.a().r().c("registerTriggerAsync failed. May try later. App ID, throwable", C1252q2.x(c1302x4.f12243a.L().q()), C1252q2.x(th.toString()));
        } else {
            x22.a().r().d("registerTriggerAsync failed. App ID, delay in seconds, throwable", C1252q2.x(c1302x4.f12243a.L().q()), C1252q2.x(String.valueOf(c1302x4.a0())), C1252q2.x(th.toString()));
            c1302x4.V(c1302x4.a0());
            int iA0 = c1302x4.a0();
            c1302x4.b0(iA0 + iA0);
        }
    }
}
