package W2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0405f {

    /* renamed from: a, reason: collision with root package name */
    private final Float f5157a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5158b;

    private C0405f(Float f6, boolean z6) {
        this.f5158b = z6;
        this.f5157a = f6;
    }

    public static C0405f a(Context context) {
        boolean zE = false;
        Float fD = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zE = e(intentRegisterReceiver);
                fD = d(intentRegisterReceiver);
            }
        } catch (IllegalStateException e6) {
            T2.g.f().e("An error occurred getting battery state.", e6);
        }
        return new C0405f(fD, zE);
    }

    private static Float d(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    private static boolean e(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    public Float b() {
        return this.f5157a;
    }

    public int c() {
        Float f6;
        if (!this.f5158b || (f6 = this.f5157a) == null) {
            return 1;
        }
        return ((double) f6.floatValue()) < 0.99d ? 2 : 3;
    }
}
