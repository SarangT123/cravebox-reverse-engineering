package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import android.util.Log;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class j {

    /* renamed from: a, reason: collision with root package name */
    final int f11321a;

    /* renamed from: b, reason: collision with root package name */
    final C2125k f11322b = new C2125k();

    /* renamed from: c, reason: collision with root package name */
    final int f11323c;

    /* renamed from: d, reason: collision with root package name */
    final Bundle f11324d;

    j(int i6, int i7, Bundle bundle) {
        this.f11321a = i6;
        this.f11323c = i7;
        this.f11324d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + zztVar.toString());
        }
        this.f11322b.b(zztVar);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f11322b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f11323c + " id=" + this.f11321a + " oneWay=" + b() + "}";
    }
}
