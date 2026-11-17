package u2;

import android.content.Context;
import android.content.Intent;
import c2.AbstractC0733p;
import com.google.android.gms.measurement.internal.C1252q2;
import com.google.android.gms.measurement.internal.X2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final m f17457a;

    public n(m mVar) {
        AbstractC0733p.l(mVar);
        this.f17457a = mVar;
    }

    public final void a(Context context, Intent intent) {
        X2 x2O = X2.O(context, null, null);
        C1252q2 c1252q2A = x2O.a();
        if (intent == null) {
            c1252q2A.r().a("Receiver called with null intent");
            return;
        }
        x2O.c();
        String action = intent.getAction();
        c1252q2A.w().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c1252q2A.r().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c1252q2A.w().a("Starting wakeful intent.");
            this.f17457a.a(context, className);
        }
    }
}
