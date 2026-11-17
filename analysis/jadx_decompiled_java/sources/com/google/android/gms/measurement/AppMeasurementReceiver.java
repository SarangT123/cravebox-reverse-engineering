package com.google.android.gms.measurement;

import android.content.Context;
import android.content.Intent;
import u2.m;
import u2.n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends I.a implements m {

    /* renamed from: c, reason: collision with root package name */
    private n f12230c;

    @Override // u2.m
    public void a(Context context, Intent intent) {
        I.a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f12230c == null) {
            this.f12230c = new n(this);
        }
        this.f12230c.a(context, intent);
    }
}
