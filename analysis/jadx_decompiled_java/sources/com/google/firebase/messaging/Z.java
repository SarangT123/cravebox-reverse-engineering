package com.google.firebase.messaging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.Executor;
import m.C1679a;
import y2.AbstractC2124j;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class Z {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f13785a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f13786b = new C1679a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface a {
        AbstractC2124j start();
    }

    Z(Executor executor) {
        this.f13785a = executor;
    }

    public static /* synthetic */ AbstractC2124j a(Z z6, String str, AbstractC2124j abstractC2124j) {
        synchronized (z6) {
            z6.f13786b.remove(str);
        }
        return abstractC2124j;
    }

    synchronized AbstractC2124j b(final String str, a aVar) {
        AbstractC2124j abstractC2124j = (AbstractC2124j) this.f13786b.get(str);
        if (abstractC2124j != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return abstractC2124j;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        AbstractC2124j abstractC2124jH = aVar.start().h(this.f13785a, new InterfaceC2117c() { // from class: com.google.firebase.messaging.Y
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j2) {
                return Z.a(this.f13783a, str, abstractC2124j2);
            }
        });
        this.f13786b.put(str, abstractC2124jH);
        return abstractC2124jH;
    }
}
