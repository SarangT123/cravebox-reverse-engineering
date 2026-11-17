package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.firebase.messaging.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1331n {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f13894c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static q0 f13895d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f13896a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f13897b = new androidx.privacysandbox.ads.adservices.measurement.k();

    public C1331n(Context context) {
        this.f13896a = context;
    }

    public static /* synthetic */ AbstractC2124j a(Context context, Intent intent, boolean z6, AbstractC2124j abstractC2124j) {
        return (com.google.android.gms.common.util.l.e() && ((Integer) abstractC2124j.j()).intValue() == 402) ? e(context, intent, z6).g(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2117c() { // from class: com.google.firebase.messaging.l
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j2) {
                return C1331n.d(abstractC2124j2);
            }
        }) : abstractC2124j;
    }

    public static /* synthetic */ Integer c(AbstractC2124j abstractC2124j) {
        return -1;
    }

    public static /* synthetic */ Integer d(AbstractC2124j abstractC2124j) {
        return 403;
    }

    private static AbstractC2124j e(Context context, Intent intent, boolean z6) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        q0 q0VarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z6) {
            return q0VarF.d(intent).g(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2117c() { // from class: com.google.firebase.messaging.m
                @Override // y2.InterfaceC2117c
                public final Object a(AbstractC2124j abstractC2124j) {
                    return C1331n.c(abstractC2124j);
                }
            });
        }
        if (a0.b().e(context)) {
            l0.e(context, q0VarF, intent);
        } else {
            q0VarF.d(intent);
        }
        return AbstractC2127m.e(-1);
    }

    private static q0 f(Context context, String str) {
        q0 q0Var;
        synchronized (f13894c) {
            try {
                if (f13895d == null) {
                    f13895d = new q0(context, str);
                }
                q0Var = f13895d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return q0Var;
    }

    public AbstractC2124j g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f13896a, intent);
    }

    public AbstractC2124j h(final Context context, final Intent intent) {
        boolean z6 = com.google.android.gms.common.util.l.e() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z7 = (intent.getFlags() & 268435456) != 0;
        return (!z6 || z7) ? AbstractC2127m.c(this.f13897b, new Callable() { // from class: com.google.firebase.messaging.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(a0.b().g(context, intent));
            }
        }).h(this.f13897b, new InterfaceC2117c() { // from class: com.google.firebase.messaging.k
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return C1331n.a(context, intent, z7, abstractC2124j);
            }
        }) : e(context, intent, z7);
    }
}
