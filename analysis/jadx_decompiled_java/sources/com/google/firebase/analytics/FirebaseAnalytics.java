package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.C1073t1;
import com.google.android.gms.internal.measurement.J0;
import com.google.firebase.installations.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u2.InterfaceC1962E;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* renamed from: b, reason: collision with root package name */
    private static volatile FirebaseAnalytics f13516b;

    /* renamed from: a, reason: collision with root package name */
    private final C1073t1 f13517a;

    public FirebaseAnalytics(C1073t1 c1073t1) {
        AbstractC0733p.l(c1073t1);
        this.f13517a = c1073t1;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f13516b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f13516b == null) {
                        f13516b = new FirebaseAnalytics(C1073t1.p(context, null));
                    }
                } finally {
                }
            }
        }
        return f13516b;
    }

    @Keep
    public static InterfaceC1962E getScionFrontendApiImplementation(Context context, Bundle bundle) {
        C1073t1 c1073t1P = C1073t1.p(context, bundle);
        if (c1073t1P == null) {
            return null;
        }
        return new a(c1073t1P);
    }

    @Keep
    public String getFirebaseInstanceId() {
        try {
            return (String) AbstractC2127m.b(c.p().getId(), 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e6) {
            throw new IllegalStateException(e6);
        } catch (ExecutionException e7) {
            throw new IllegalStateException(e7.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        this.f13517a.y(J0.d(activity), str, str2);
    }
}
