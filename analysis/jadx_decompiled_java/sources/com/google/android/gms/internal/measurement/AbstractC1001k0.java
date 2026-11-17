package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1001k0 {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f11985a = new C0992j0();

    public static SharedPreferences a(Context context, String str, int i6, AbstractC0956f0 abstractC0956f0) {
        Z.a();
        SharedPreferencesC0983i0 sharedPreferencesC0983i0 = str.equals(PointerEventHelper.POINTER_TYPE_UNKNOWN) ? new SharedPreferencesC0983i0() : null;
        if (sharedPreferencesC0983i0 != null) {
            return sharedPreferencesC0983i0;
        }
        ThreadLocal threadLocal = f11985a;
        C2.h.d(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(Boolean.TRUE);
            return sharedPreferences;
        } catch (Throwable th) {
            f11985a.set(Boolean.TRUE);
            throw th;
        }
    }
}
