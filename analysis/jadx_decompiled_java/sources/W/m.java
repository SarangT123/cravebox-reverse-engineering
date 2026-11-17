package W;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m implements WebMessageBoundaryInterface {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f4956a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static V.c[] a(InvocationHandler[] invocationHandlerArr) {
        V.c[] cVarArr = new V.c[invocationHandlerArr.length];
        for (int i6 = 0; i6 < invocationHandlerArr.length; i6++) {
            cVarArr[i6] = new o(invocationHandlerArr[i6]);
        }
        return cVarArr;
    }

    public static V.b b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        V.c[] cVarArrA = a(webMessageBoundaryInterface.getPorts());
        if (!r.f4962C.d()) {
            return new V.b(webMessageBoundaryInterface.getData(), cVarArrA);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) Y5.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new V.b(webMessagePayloadBoundaryInterface.getAsString(), cVarArrA);
        }
        if (type != 1) {
            return null;
        }
        return new V.b(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), cVarArrA);
    }
}
