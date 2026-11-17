package com.google.firebase.iid;

import Y1.a;
import Y1.b;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.C1331n;
import com.google.firebase.messaging.L;
import java.util.concurrent.ExecutionException;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends b {
    private static Intent f(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // Y1.b
    protected int b(Context context, a aVar) {
        try {
            return ((Integer) AbstractC2127m.a(new C1331n(context).g(aVar.d()))).intValue();
        } catch (InterruptedException | ExecutionException e6) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e6);
            return 500;
        }
    }

    @Override // Y1.b
    protected void c(Context context, Bundle bundle) {
        Intent intentF = f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (L.E(intentF)) {
            L.v(intentF);
        }
    }
}
