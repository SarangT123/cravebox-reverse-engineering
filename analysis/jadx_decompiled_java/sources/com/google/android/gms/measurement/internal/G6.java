package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.X6;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G6 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final X2 f12417a;

    public G6(X2 x22) {
        this.f12417a = x22;
    }

    final /* synthetic */ void a() {
        this.f12417a.N().o(((Long) AbstractC1154d2.f12779D.b(null)).longValue());
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            this.f12417a.a().r().a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.f12417a.a().r().a("App receiver called with null action");
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -1928239649) {
            if (iHashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                X2 x22 = this.f12417a;
                x22.a().w().a("[sgtm] App Receiver notified batches are available");
                x22.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.D6
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f12342m.a();
                    }
                });
                return;
            }
        } else if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            final X2 x23 = this.f12417a;
            X6.a();
            if (x23.w().H(null, AbstractC1154d2.f12808R0)) {
                x23.a().w().a("App receiver notified triggers are available");
                x23.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.E6
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        X2 x24 = x23;
                        if (!x24.C().G()) {
                            x24.a().r().a("registerTrigger called but app not eligible");
                            return;
                        }
                        x24.B().t0();
                        final C1302x4 c1302x4B = x24.B();
                        Objects.requireNonNull(c1302x4B);
                        new Thread(new Runnable() { // from class: com.google.android.gms.measurement.internal.F6
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                c1302x4B.u0();
                            }
                        }).start();
                    }
                });
                return;
            }
            return;
        }
        this.f12417a.a().r().a("App receiver called with unknown action");
    }
}
