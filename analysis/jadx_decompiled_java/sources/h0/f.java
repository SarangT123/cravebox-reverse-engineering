package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import d0.C1349a;
import d0.j0;
import f0.AbstractC1457a;
import f0.l;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f extends e {
    @Override // h0.e
    public /* bridge */ /* synthetic */ WritableArray a(Object obj) {
        return super.a(obj);
    }

    @Override // h0.e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableMap b(j0 j0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(StackTraceHelper.ID_KEY, j0Var.b());
        writableMapCreateMap.putString(StackTraceHelper.NAME_KEY, j0Var.c());
        writableMapCreateMap.putInt("rssi", j0Var.e());
        writableMapCreateMap.putInt("mtu", j0Var.d());
        writableMapCreateMap.putBoolean("isConnectable", j0Var.f());
        C1349a c1349aA = j0Var.a();
        writableMapCreateMap.putString("manufacturerData", c1349aA.b() != null ? AbstractC1457a.b(c1349aA.b()) : null);
        if (c1349aA.d() != null) {
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            for (Map.Entry entry : c1349aA.d().entrySet()) {
                writableMapCreateMap2.putString(l.c((UUID) entry.getKey()), AbstractC1457a.b((byte[]) entry.getValue()));
            }
            writableMapCreateMap.putMap("serviceData", writableMapCreateMap2);
        } else {
            writableMapCreateMap.putNull("serviceData");
        }
        if (c1349aA.e() != null) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            Iterator it = c1349aA.e().iterator();
            while (it.hasNext()) {
                writableArrayCreateArray.pushString(l.c((UUID) it.next()));
            }
            writableMapCreateMap.putArray("serviceUUIDs", writableArrayCreateArray);
        } else {
            writableMapCreateMap.putNull("serviceUUIDs");
        }
        if (c1349aA.a() != null) {
            writableMapCreateMap.putString("localName", c1349aA.a());
        } else {
            writableMapCreateMap.putNull("localName");
        }
        if (c1349aA.g() != null) {
            writableMapCreateMap.putInt("txPowerLevel", c1349aA.g().intValue());
        } else {
            writableMapCreateMap.putNull("txPowerLevel");
        }
        if (c1349aA.f() != null) {
            WritableArray writableArrayCreateArray2 = Arguments.createArray();
            Iterator it2 = c1349aA.f().iterator();
            while (it2.hasNext()) {
                writableArrayCreateArray2.pushString(l.c((UUID) it2.next()));
            }
            writableMapCreateMap.putArray("solicitedServiceUUIDs", writableArrayCreateArray2);
        } else {
            writableMapCreateMap.putNull("solicitedServiceUUIDs");
        }
        if (c1349aA.c() != null) {
            writableMapCreateMap.putString("rawScanRecord", AbstractC1457a.b(c1349aA.c()));
        } else {
            writableMapCreateMap.putNull("rawScanRecord");
        }
        writableMapCreateMap.putNull("overflowServiceUUIDs");
        return writableMapCreateMap;
    }
}
