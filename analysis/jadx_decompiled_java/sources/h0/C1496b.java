package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import f0.AbstractC1457a;
import f0.l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1496b extends e {
    @Override // h0.e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableMap b(com.bleplx.adapter.a aVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(StackTraceHelper.ID_KEY, aVar.e());
        writableMapCreateMap.putString("uuid", l.c(aVar.h()));
        writableMapCreateMap.putInt("serviceID", aVar.f());
        writableMapCreateMap.putString("serviceUUID", l.c(aVar.g()));
        writableMapCreateMap.putString("deviceID", aVar.c());
        writableMapCreateMap.putBoolean("isReadable", aVar.m());
        writableMapCreateMap.putBoolean("isWritableWithResponse", aVar.n());
        writableMapCreateMap.putBoolean("isWritableWithoutResponse", aVar.o());
        writableMapCreateMap.putBoolean("isNotifiable", aVar.k());
        writableMapCreateMap.putBoolean("isIndicatable", aVar.j());
        writableMapCreateMap.putBoolean("isNotifying", aVar.l());
        writableMapCreateMap.putString("value", aVar.i() != null ? AbstractC1457a.b(aVar.i()) : null);
        return writableMapCreateMap;
    }
}
