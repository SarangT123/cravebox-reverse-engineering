package com.google.android.gms.measurement;

import android.os.Bundle;
import c2.AbstractC0733p;
import com.google.android.gms.measurement.internal.C1302x4;
import com.google.android.gms.measurement.internal.X2;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    private final X2 f12232a;

    /* renamed from: b, reason: collision with root package name */
    private final C1302x4 f12233b;

    public a(X2 x22) {
        super(null);
        AbstractC0733p.l(x22);
        this.f12232a = x22;
        this.f12233b = x22.B();
    }

    @Override // u2.InterfaceC1962E
    public final void a(String str, String str2, Bundle bundle) {
        this.f12233b.p(str, str2, bundle);
    }

    @Override // u2.InterfaceC1962E
    public final void b(Bundle bundle) {
        this.f12233b.M(bundle);
    }

    @Override // u2.InterfaceC1962E
    public final void c(String str) {
        X2 x22 = this.f12232a;
        x22.M().j(str, x22.f().c());
    }

    @Override // u2.InterfaceC1962E
    public final void d(String str) {
        X2 x22 = this.f12232a;
        x22.M().i(str, x22.f().c());
    }

    @Override // u2.InterfaceC1962E
    public final void e(String str, String str2, Bundle bundle) {
        this.f12232a.B().O(str, str2, bundle);
    }

    @Override // u2.InterfaceC1962E
    public final List f(String str, String str2) {
        return this.f12233b.P(str, str2);
    }

    @Override // u2.InterfaceC1962E
    public final String g() {
        return this.f12233b.Q();
    }

    @Override // u2.InterfaceC1962E
    public final String h() {
        return this.f12233b.R();
    }

    @Override // u2.InterfaceC1962E
    public final int i(String str) {
        this.f12233b.L(str);
        return 25;
    }

    @Override // u2.InterfaceC1962E
    public final long j() {
        return this.f12232a.C().p0();
    }

    @Override // u2.InterfaceC1962E
    public final String k() {
        return this.f12233b.D();
    }

    @Override // u2.InterfaceC1962E
    public final String l() {
        return this.f12233b.S();
    }

    @Override // u2.InterfaceC1962E
    public final Map m(String str, String str2, boolean z6) {
        return this.f12233b.C(str, str2, z6);
    }
}
