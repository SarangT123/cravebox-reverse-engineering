package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import d0.e0;
import i0.AbstractC1572a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends e {
    @Override // h0.e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableMap b(e0 e0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(StackTraceHelper.ID_KEY, e0Var.a());
        writableMapCreateMap.putString(StackTraceHelper.NAME_KEY, e0Var.c());
        if (e0Var.d() != null) {
            writableMapCreateMap.putInt("rssi", e0Var.d().intValue());
        } else {
            writableMapCreateMap.putNull("rssi");
        }
        if (e0Var.b() != null) {
            writableMapCreateMap.putInt("mtu", e0Var.b().intValue());
        } else {
            writableMapCreateMap.putNull("mtu");
        }
        if (e0Var.f() != null) {
            writableMapCreateMap.putArray("serviceUUIDs", AbstractC1572a.a(e0Var.g()));
        } else {
            writableMapCreateMap.putNull("serviceUUIDs");
        }
        writableMapCreateMap.putNull("manufacturerData");
        writableMapCreateMap.putNull("serviceData");
        writableMapCreateMap.putNull("localName");
        writableMapCreateMap.putNull("txPowerLevel");
        writableMapCreateMap.putNull("solicitedServiceUUIDs");
        writableMapCreateMap.putNull("isConnectable");
        writableMapCreateMap.putNull("overflowServiceUUIDs");
        return writableMapCreateMap;
    }
}
