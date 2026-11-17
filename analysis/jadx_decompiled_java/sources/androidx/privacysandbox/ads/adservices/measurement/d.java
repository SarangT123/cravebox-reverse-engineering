package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends l {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        MeasurementManager measurementManager = MeasurementManager.get(context);
        kotlin.jvm.internal.m.e(measurementManager, "get(context)");
        super(measurementManager);
    }
}
