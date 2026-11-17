package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import y2.InterfaceC2121g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class V {
    private static SharedPreferences b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    static boolean c(Context context) {
        return b(context).getBoolean("proxy_notification_initialized", false);
    }

    static boolean d(SharedPreferences sharedPreferences, boolean z6) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z6;
    }

    static void e(Context context, boolean z6) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z6);
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(final Context context, H h6, final boolean z6) {
        if (com.google.android.gms.common.util.l.g() && !d(b(context), z6)) {
            h6.k(z6).f(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2121g() { // from class: com.google.firebase.messaging.U
                @Override // y2.InterfaceC2121g
                public final void a(Object obj) {
                    V.g(context, z6);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(Context context, boolean z6) {
        SharedPreferences.Editor editorEdit = b(context).edit();
        editorEdit.putBoolean("proxy_retention", z6);
        editorEdit.apply();
    }
}
