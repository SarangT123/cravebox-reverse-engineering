package com.facebook.react.devsupport;

import H5.B;
import H5.InterfaceC0346e;
import H5.InterfaceC0347f;
import H5.z;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PackagerStatusCheck {
    private static final Companion Companion = new Companion(null);
    private static final int HTTP_CONNECT_TIMEOUT_MS = 5000;
    private static final String PACKAGER_OK_STATUS = "packager-status:running";
    private static final String PACKAGER_STATUS_URL_TEMPLATE = "http://%s/status";
    private final H5.z client;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String createPackagerStatusURL(String str) {
            kotlin.jvm.internal.D d6 = kotlin.jvm.internal.D.f16155a;
            String str2 = String.format(Locale.US, PackagerStatusCheck.PACKAGER_STATUS_URL_TEMPLATE, Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.m.e(str2, "format(...)");
            return str2;
        }

        private Companion() {
        }
    }

    public PackagerStatusCheck() {
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.client = aVar.e(5000L, timeUnit).M(0L, timeUnit).N(0L, timeUnit).b();
    }

    public final void run(String host, final PackagerStatusCallback callback) {
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(callback, "callback");
        this.client.a(new B.a().m(Companion.createPackagerStatusURL(host)).b()).i(new InterfaceC0347f() { // from class: com.facebook.react.devsupport.PackagerStatusCheck.run.1
            @Override // H5.InterfaceC0347f
            public void onFailure(InterfaceC0346e call, IOException e6) {
                kotlin.jvm.internal.m.f(call, "call");
                kotlin.jvm.internal.m.f(e6, "e");
                AbstractC1855a.I("ReactNative", "The packager does not seem to be running as we got an IOException requesting its status: " + e6.getMessage());
                callback.onPackagerStatusFetched(false);
            }

            @Override // H5.InterfaceC0347f
            public void onResponse(InterfaceC0346e call, H5.D response) throws IOException {
                kotlin.jvm.internal.m.f(call, "call");
                kotlin.jvm.internal.m.f(response, "response");
                if (!response.Z()) {
                    AbstractC1855a.m("ReactNative", "Got non-success http code from packager when requesting status: " + response.h());
                    callback.onPackagerStatusFetched(false);
                    return;
                }
                H5.E eF = response.f();
                if (eF == null) {
                    AbstractC1855a.m("ReactNative", "Got null body response from packager when requesting status");
                    callback.onPackagerStatusFetched(false);
                    return;
                }
                String strString = eF.string();
                if (kotlin.jvm.internal.m.b(PackagerStatusCheck.PACKAGER_OK_STATUS, strString)) {
                    callback.onPackagerStatusFetched(true);
                    return;
                }
                AbstractC1855a.m("ReactNative", "Got unexpected response from packager when requesting status: " + strString);
                callback.onPackagerStatusFetched(false);
            }
        });
    }

    public PackagerStatusCheck(H5.z client) {
        kotlin.jvm.internal.m.f(client, "client");
        this.client = client;
    }
}
