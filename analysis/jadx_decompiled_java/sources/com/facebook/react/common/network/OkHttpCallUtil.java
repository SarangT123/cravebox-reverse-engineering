package com.facebook.react.common.network;

import H5.InterfaceC0346e;
import H5.p;
import H5.z;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OkHttpCallUtil {
    public static final OkHttpCallUtil INSTANCE = new OkHttpCallUtil();

    private OkHttpCallUtil() {
    }

    public static final void cancelTag(z client, Object tag) {
        m.f(client, "client");
        m.f(tag, "tag");
        p pVarD = client.d();
        for (InterfaceC0346e interfaceC0346e : pVarD.j()) {
            if (m.b(tag, interfaceC0346e.f().n())) {
                interfaceC0346e.cancel();
                return;
            }
        }
        for (InterfaceC0346e interfaceC0346e2 : pVarD.k()) {
            if (m.b(tag, interfaceC0346e2.f().n())) {
                interfaceC0346e2.cancel();
                return;
            }
        }
    }
}
