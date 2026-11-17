package d4;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1388G {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.G$a */
    public enum a {
        BLUETOOTH_NOT_AVAILABLE,
        LOCATION_PERMISSION_NOT_GRANTED,
        BLUETOOTH_NOT_ENABLED,
        LOCATION_SERVICES_NOT_ENABLED,
        READY
    }

    public static AbstractC1388G a(Context context) {
        return AbstractC1382A.a().a(context.getApplicationContext()).build().a();
    }

    public abstract InterfaceC1397P b(String str);

    public abstract u4.l c(n4.g gVar, n4.d... dVarArr);
}
