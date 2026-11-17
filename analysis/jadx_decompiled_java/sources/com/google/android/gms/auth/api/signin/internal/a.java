package com.google.android.gms.auth.api.signin.internal;

import L.b;
import W1.g;
import android.os.Bundle;
import androidx.loader.app.a;
import com.google.android.gms.common.api.c;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a implements a.InterfaceC0184a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SignInHubActivity f11304a;

    /* synthetic */ a(SignInHubActivity signInHubActivity, byte[] bArr) {
        Objects.requireNonNull(signInHubActivity);
        this.f11304a = signInHubActivity;
    }

    @Override // androidx.loader.app.a.InterfaceC0184a
    public final b a(int i6, Bundle bundle) {
        return new g(this.f11304a, c.b());
    }

    @Override // androidx.loader.app.a.InterfaceC0184a
    public final /* bridge */ /* synthetic */ void c(b bVar, Object obj) {
        SignInHubActivity signInHubActivity = this.f11304a;
        signInHubActivity.setResult(signInHubActivity.m(), signInHubActivity.n());
        signInHubActivity.finish();
    }

    @Override // androidx.loader.app.a.InterfaceC0184a
    public final void b(b bVar) {
    }
}
