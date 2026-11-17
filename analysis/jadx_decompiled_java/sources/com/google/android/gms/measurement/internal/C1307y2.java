package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1307y2 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final q6 f13418a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f13419b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f13420c;

    C1307y2(q6 q6Var) {
        AbstractC0733p.l(q6Var);
        this.f13418a = q6Var;
    }

    public final void a() {
        q6 q6Var = this.f13418a;
        q6Var.O0();
        q6Var.b().h();
        if (this.f13419b) {
            return;
        }
        q6Var.e().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f13420c = q6Var.E0().m();
        q6Var.a().w().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f13420c));
        this.f13419b = true;
    }

    public final void b() {
        q6 q6Var = this.f13418a;
        q6Var.O0();
        q6Var.b().h();
        q6Var.b().h();
        if (this.f13419b) {
            q6Var.a().w().a("Unregistering connectivity change receiver");
            this.f13419b = false;
            this.f13420c = false;
            try {
                q6Var.e().unregisterReceiver(this);
            } catch (IllegalArgumentException e6) {
                this.f13418a.a().o().b("Failed to unregister the network broadcast receiver", e6);
            }
        }
    }

    final /* synthetic */ q6 c() {
        return this.f13418a;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        q6 q6Var = this.f13418a;
        q6Var.O0();
        String action = intent.getAction();
        q6Var.a().w().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            q6Var.a().r().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM = q6Var.E0().m();
        if (this.f13420c != zM) {
            this.f13420c = zM;
            q6Var.b().t(new RunnableC1300x2(this, zM));
        }
    }
}
