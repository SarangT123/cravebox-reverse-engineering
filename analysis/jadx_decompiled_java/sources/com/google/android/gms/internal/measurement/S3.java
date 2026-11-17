package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S3 implements P3 {

    /* renamed from: d, reason: collision with root package name */
    private static S3 f11743d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f11744a;

    /* renamed from: b, reason: collision with root package name */
    private final ContentObserver f11745b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11746c;

    private S3() {
        this.f11746c = false;
        this.f11744a = null;
        this.f11745b = null;
    }

    static S3 c(Context context) {
        S3 s32;
        synchronized (S3.class) {
            try {
                if (f11743d == null) {
                    f11743d = androidx.core.content.e.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new S3(context) : new S3();
                }
                S3 s33 = f11743d;
                if (s33 != null && s33.f11745b != null && !s33.f11746c) {
                    try {
                        context.getContentResolver().registerContentObserver(C3.f11451a, true, f11743d.f11745b);
                        ((S3) C2.h.h(f11743d)).f11746c = true;
                    } catch (SecurityException e6) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e6);
                    }
                }
                s32 = (S3) C2.h.h(f11743d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return s32;
    }

    static synchronized void e() {
        Context context;
        try {
            S3 s32 = f11743d;
            if (s32 != null && (context = s32.f11744a) != null && s32.f11745b != null && s32.f11746c) {
                context.getContentResolver().unregisterContentObserver(f11743d.f11745b);
            }
            f11743d = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.P3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f11744a;
        if (context != null && !H3.b(context)) {
            try {
                return (String) P3.b(new O3() { // from class: com.google.android.gms.internal.measurement.R3
                    @Override // com.google.android.gms.internal.measurement.O3
                    public final /* synthetic */ Object a() {
                        return this.f11732a.f(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e6) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e6);
            }
        }
        return null;
    }

    final /* synthetic */ String f(String str) {
        return B3.a(((Context) C2.h.h(this.f11744a)).getContentResolver(), str, null);
    }

    private S3(Context context) {
        this.f11746c = false;
        this.f11744a = context;
        this.f11745b = new Q3(this, null);
    }
}
