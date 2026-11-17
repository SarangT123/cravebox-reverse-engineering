package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G2 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final String f12402a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ H2 f12403b;

    G2(H2 h22, String str) {
        Objects.requireNonNull(h22);
        this.f12403b = h22;
        this.f12402a = str;
    }

    final /* synthetic */ String a() {
        return this.f12402a;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f12403b.f12420a.a().r().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.U uG = com.google.android.gms.internal.measurement.T.g(iBinder);
            if (uG == null) {
                this.f12403b.f12420a.a().r().a("Install Referrer Service implementation was not found");
                return;
            }
            X2 x22 = this.f12403b.f12420a;
            x22.a().w().a("Install Referrer Service connected");
            x22.b().t(new F2(this, uG, this));
        } catch (RuntimeException e6) {
            this.f12403b.f12420a.a().r().b("Exception occurred while calling Install Referrer API", e6);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f12403b.f12420a.a().w().a("Install Referrer Service disconnected");
    }
}
