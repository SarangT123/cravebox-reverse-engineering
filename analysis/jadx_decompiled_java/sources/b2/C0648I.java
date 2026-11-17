package b2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0648I extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    Context f9405a;

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC0647H f9406b;

    public C0648I(AbstractC0647H abstractC0647H) {
        this.f9406b = abstractC0647H;
    }

    public final void a(Context context) {
        this.f9405a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f9405a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f9405a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f9406b.a();
            b();
        }
    }
}
