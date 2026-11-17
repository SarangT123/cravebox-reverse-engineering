package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.firebase.messaging.q0;
import y2.AbstractC2124j;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class n0 extends Binder {

    /* renamed from: a, reason: collision with root package name */
    private final a f13898a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface a {
        AbstractC2124j a(Intent intent);
    }

    n0(a aVar) {
        this.f13898a = aVar;
    }

    void b(final q0.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.f13898a.a(aVar.f13910a).b(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2119e() { // from class: com.google.firebase.messaging.m0
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                aVar.d();
            }
        });
    }
}
