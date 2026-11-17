package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G3 {

    /* renamed from: a, reason: collision with root package name */
    final Context f12404a;

    /* renamed from: b, reason: collision with root package name */
    Boolean f12405b;

    /* renamed from: c, reason: collision with root package name */
    long f12406c;

    /* renamed from: d, reason: collision with root package name */
    com.google.android.gms.internal.measurement.H0 f12407d;

    /* renamed from: e, reason: collision with root package name */
    boolean f12408e;

    /* renamed from: f, reason: collision with root package name */
    final Long f12409f;

    /* renamed from: g, reason: collision with root package name */
    String f12410g;

    public G3(Context context, com.google.android.gms.internal.measurement.H0 h02, Long l6) {
        this.f12408e = true;
        AbstractC0733p.l(context);
        Context applicationContext = context.getApplicationContext();
        AbstractC0733p.l(applicationContext);
        this.f12404a = applicationContext;
        this.f12409f = l6;
        if (h02 != null) {
            this.f12407d = h02;
            this.f12408e = h02.f11509o;
            this.f12406c = h02.f11508n;
            this.f12410g = h02.f11511q;
            Bundle bundle = h02.f11510p;
            if (bundle != null) {
                this.f12405b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
