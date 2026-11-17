package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import d0.d0;
import f0.AbstractC1457a;
import f0.l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c extends e {
    @Override // h0.e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableMap b(d0 d0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(StackTraceHelper.ID_KEY, d0Var.d());
        writableMapCreateMap.putString("uuid", l.c(d0Var.h()));
        writableMapCreateMap.putInt("characteristicID", d0Var.a());
        writableMapCreateMap.putString("characteristicUUID", l.c(d0Var.b()));
        writableMapCreateMap.putInt("serviceID", d0Var.f());
        writableMapCreateMap.putString("serviceUUID", l.c(d0Var.g()));
        writableMapCreateMap.putString("deviceID", d0Var.c());
        if (d0Var.i() == null) {
            d0Var.l();
        }
        writableMapCreateMap.putString("value", d0Var.i() != null ? AbstractC1457a.b(d0Var.i()) : null);
        return writableMapCreateMap;
    }
}
