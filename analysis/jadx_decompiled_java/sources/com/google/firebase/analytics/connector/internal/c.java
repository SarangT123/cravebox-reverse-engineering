package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import java.util.Objects;
import t2.C1929a;
import u2.w;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c implements C1929a.InterfaceC0258a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f13527a;

    public c(d dVar) {
        Objects.requireNonNull(dVar);
        this.f13527a = dVar;
    }

    @Override // u2.InterfaceC1958A
    public final void a(String str, String str2, Bundle bundle, long j6) {
        d dVar = this.f13527a;
        if (dVar.f13528a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            int i6 = b.f13526g;
            String strA = w.a(str2);
            if (strA != null) {
                str2 = strA;
            }
            bundle2.putString("events", str2);
            dVar.a().a(2, bundle2);
        }
    }
}
