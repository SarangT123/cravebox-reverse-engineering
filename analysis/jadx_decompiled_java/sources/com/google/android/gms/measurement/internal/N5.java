package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC1056r0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N5 extends AbstractC1170f2 {

    /* renamed from: c, reason: collision with root package name */
    private Handler f12509c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f12510d;

    /* renamed from: e, reason: collision with root package name */
    protected final M5 f12511e;

    /* renamed from: f, reason: collision with root package name */
    protected final L5 f12512f;

    /* renamed from: g, reason: collision with root package name */
    protected final I5 f12513g;

    N5(X2 x22) {
        super(x22);
        this.f12510d = true;
        this.f12511e = new M5(this);
        this.f12512f = new L5(this);
        this.f12513g = new I5(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void q() {
        h();
        if (this.f12509c == null) {
            this.f12509c = new HandlerC1056r0(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1170f2
    protected final boolean m() {
        return false;
    }

    final void o(boolean z6) {
        h();
        this.f12510d = z6;
    }

    final boolean p() {
        h();
        return this.f12510d;
    }

    final /* synthetic */ void r(long j6) {
        h();
        q();
        X2 x22 = this.f12243a;
        x22.a().w().b("Activity resumed, time", Long.valueOf(j6));
        if (x22.w().H(null, AbstractC1154d2.f12816V0)) {
            if (x22.w().N() || this.f12510d) {
                this.f12512f.a(j6);
            }
        } else if (x22.w().N() || x22.x().f12363t.a()) {
            this.f12512f.a(j6);
        }
        this.f12513g.a();
        M5 m52 = this.f12511e;
        N5 n52 = m52.f12497a;
        n52.h();
        if (n52.f12243a.g()) {
            m52.b(n52.f12243a.f().a(), false);
        }
    }

    final /* synthetic */ void s(long j6) {
        h();
        q();
        X2 x22 = this.f12243a;
        x22.a().w().b("Activity paused, time", Long.valueOf(j6));
        this.f12513g.b(j6);
        if (x22.w().N()) {
            this.f12512f.b(j6);
        }
    }

    final /* synthetic */ Handler t() {
        return this.f12509c;
    }
}
