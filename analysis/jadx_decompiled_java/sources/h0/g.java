package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import d0.k0;
import f0.l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g extends e {
    @Override // h0.e
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableMap b(k0 k0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(StackTraceHelper.ID_KEY, k0Var.d());
        writableMapCreateMap.putString("uuid", l.c(k0Var.e()));
        writableMapCreateMap.putString("deviceID", k0Var.c());
        writableMapCreateMap.putBoolean("isPrimary", k0Var.f());
        return writableMapCreateMap;
    }
}
