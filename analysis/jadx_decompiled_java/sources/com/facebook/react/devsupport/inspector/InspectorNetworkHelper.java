package com.facebook.react.devsupport.inspector;

import H5.B;
import H5.D;
import H5.E;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import H5.t;
import H5.z;
import S4.v;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import d5.AbstractC1418b;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import m5.C1711d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class InspectorNetworkHelper {
    public static final InspectorNetworkHelper INSTANCE = new InspectorNetworkHelper();
    private static z client;

    private InspectorNetworkHelper() {
    }

    public static final void loadNetworkResource(String url, final InspectorNetworkRequestListener listener) {
        m.f(url, "url");
        m.f(listener, "listener");
        if (client == null) {
            z.a aVar = new z.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            client = aVar.e(10L, timeUnit).N(10L, timeUnit).M(0L, TimeUnit.MINUTES).b();
        }
        try {
            B b6 = new B.a().m(url).b();
            z zVar = client;
            if (zVar == null) {
                m.t("client");
                zVar = null;
            }
            zVar.a(b6).i(new InterfaceC0347f() { // from class: com.facebook.react.devsupport.inspector.InspectorNetworkHelper.loadNetworkResource.1
                @Override // H5.InterfaceC0347f
                public void onFailure(InterfaceC0346e call, IOException e6) {
                    m.f(call, "call");
                    m.f(e6, "e");
                    if (call.t()) {
                        return;
                    }
                    listener.onError(e6.getMessage());
                }

                @Override // H5.InterfaceC0347f
                public void onResponse(InterfaceC0346e call, D response) {
                    m.f(call, "call");
                    m.f(response, "response");
                    t tVarI = response.i();
                    HashMap map = new HashMap();
                    for (String str : tVarI.f()) {
                        map.put(str, tVarI.d(str));
                    }
                    listener.onHeaders(response.h(), map);
                    try {
                        E eF = response.f();
                        InspectorNetworkRequestListener inspectorNetworkRequestListener = listener;
                        if (eF != null) {
                            try {
                                InputStream inputStreamByteStream = eF.byteStream();
                                byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
                                while (true) {
                                    try {
                                        int i6 = inputStreamByteStream.read(bArr);
                                        if (i6 == -1) {
                                            break;
                                        } else {
                                            inspectorNetworkRequestListener.onData(new String(bArr, 0, i6, C1711d.f16504b));
                                        }
                                    } finally {
                                    }
                                }
                                v vVar = v.f4429a;
                                AbstractC1418b.a(inputStreamByteStream, null);
                            } finally {
                            }
                        }
                        inspectorNetworkRequestListener.onCompletion();
                        v vVar2 = v.f4429a;
                        AbstractC1418b.a(eF, null);
                    } catch (IOException e6) {
                        listener.onError(e6.getMessage());
                    }
                }
            });
        } catch (IllegalArgumentException unused) {
            listener.onError("Not a valid URL: " + url);
        }
    }
}
