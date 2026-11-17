package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import c2.AbstractC0733p;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import j2.BinderC1597b;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Q0 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Context f11725q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ Bundle f11726r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11727s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Q0(C1073t1 c1073t1, Context context, Bundle bundle) {
        super(c1073t1, true);
        this.f11725q = context;
        this.f11726r = bundle;
        Objects.requireNonNull(c1073t1);
        this.f11727s = c1073t1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    public final void a() {
        try {
            Context context = this.f11725q;
            AbstractC0733p.l(context);
            String strA = u2.o.a(context);
            AbstractC0733p.l(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strA)) {
                strA = u2.o.a(context);
            }
            Boolean boolC = u2.o.c("google_analytics_force_disable_updates", resources, strA);
            C1073t1 c1073t1 = this.f11727s;
            c1073t1.l(c1073t1.r(context, boolC == null || !boolC.booleanValue()));
            if (c1073t1.k() == null) {
                Log.w(c1073t1.i(), "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(context, ModuleDescriptor.MODULE_ID);
            ((InterfaceC1088v0) AbstractC0733p.l(c1073t1.k())).initialize(BinderC1597b.e0(context), new H0(133005L, Math.max(iA, r0), Boolean.TRUE.equals(boolC) || DynamiteModule.b(context, ModuleDescriptor.MODULE_ID) < iA, this.f11726r, u2.o.a(context)), this.f11950m);
        } catch (Exception e6) {
            this.f11727s.h(e6, true, false);
        }
    }
}
