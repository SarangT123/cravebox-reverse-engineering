package com.google.firebase.analytics;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C1073t1;
import java.util.List;
import java.util.Map;
import u2.InterfaceC1962E;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a implements InterfaceC1962E {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C1073t1 f13518a;

    a(C1073t1 c1073t1) {
        this.f13518a = c1073t1;
    }

    @Override // u2.InterfaceC1962E
    public final void a(String str, String str2, Bundle bundle) {
        this.f13518a.t(str, str2, bundle);
    }

    @Override // u2.InterfaceC1962E
    public final void b(Bundle bundle) {
        this.f13518a.v(bundle);
    }

    @Override // u2.InterfaceC1962E
    public final void c(String str) {
        this.f13518a.A(str);
    }

    @Override // u2.InterfaceC1962E
    public final void d(String str) {
        this.f13518a.z(str);
    }

    @Override // u2.InterfaceC1962E
    public final void e(String str, String str2, Bundle bundle) {
        this.f13518a.w(str, str2, bundle);
    }

    @Override // u2.InterfaceC1962E
    public final List f(String str, String str2) {
        return this.f13518a.x(str, str2);
    }

    @Override // u2.InterfaceC1962E
    public final String g() {
        return this.f13518a.a();
    }

    @Override // u2.InterfaceC1962E
    public final String h() {
        return this.f13518a.b();
    }

    @Override // u2.InterfaceC1962E
    public final int i(String str) {
        return this.f13518a.e(str);
    }

    @Override // u2.InterfaceC1962E
    public final long j() {
        return this.f13518a.E();
    }

    @Override // u2.InterfaceC1962E
    public final String k() {
        return this.f13518a.D();
    }

    @Override // u2.InterfaceC1962E
    public final String l() {
        return this.f13518a.C();
    }

    @Override // u2.InterfaceC1962E
    public final Map m(String str, String str2, boolean z6) {
        return this.f13518a.c(str, str2, z6);
    }
}
