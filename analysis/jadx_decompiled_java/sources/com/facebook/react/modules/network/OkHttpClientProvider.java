package com.facebook.react.modules.network;

import H5.C0344c;
import H5.z;
import android.content.Context;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OkHttpClientProvider {
    public static final OkHttpClientProvider INSTANCE = new OkHttpClientProvider();
    private static z client;
    private static OkHttpClientFactory factory;

    private OkHttpClientProvider() {
    }

    public static final z createClient() {
        z zVarCreateNewNetworkModuleClient;
        OkHttpClientFactory okHttpClientFactory = factory;
        return (okHttpClientFactory == null || (zVarCreateNewNetworkModuleClient = okHttpClientFactory.createNewNetworkModuleClient()) == null) ? createClientBuilder().b() : zVarCreateNewNetworkModuleClient;
    }

    public static final z.a createClientBuilder() {
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return aVar.e(0L, timeUnit).M(0L, timeUnit).N(0L, timeUnit).f(new ReactCookieJarContainer());
    }

    public static final z getOkHttpClient() {
        z zVar = client;
        if (zVar != null) {
            return zVar;
        }
        z zVarCreateClient = createClient();
        client = zVarCreateClient;
        return zVarCreateClient;
    }

    public static final void setOkHttpClientFactory(OkHttpClientFactory okHttpClientFactory) {
        factory = okHttpClientFactory;
    }

    public final z getClient$ReactAndroid_release() {
        return client;
    }

    public final OkHttpClientFactory getFactory$ReactAndroid_release() {
        return factory;
    }

    public final void setClient$ReactAndroid_release(z zVar) {
        client = zVar;
    }

    public final void setFactory$ReactAndroid_release(OkHttpClientFactory okHttpClientFactory) {
        factory = okHttpClientFactory;
    }

    public static final z createClient(Context context) {
        z zVarCreateNewNetworkModuleClient;
        m.f(context, "context");
        OkHttpClientFactory okHttpClientFactory = factory;
        return (okHttpClientFactory == null || (zVarCreateNewNetworkModuleClient = okHttpClientFactory.createNewNetworkModuleClient()) == null) ? createClientBuilder(context).b() : zVarCreateNewNetworkModuleClient;
    }

    public static final z.a createClientBuilder(Context context) {
        m.f(context, "context");
        return createClientBuilder(context, 10485760);
    }

    public static final z.a createClientBuilder(Context context, int i6) {
        m.f(context, "context");
        z.a aVarCreateClientBuilder = createClientBuilder();
        return i6 == 0 ? aVarCreateClientBuilder : aVarCreateClientBuilder.c(new C0344c(new File(context.getCacheDir(), "http-cache"), i6));
    }
}
