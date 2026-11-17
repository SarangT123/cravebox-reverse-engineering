package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface W {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a(InputStream inputStream, int i6);

        void b(Throwable th);

        void c();
    }

    B createFetchState(InterfaceC0791n interfaceC0791n, d0 d0Var);

    void fetch(B b6, a aVar);

    Map getExtraMap(B b6, int i6);

    void onFetchCompletion(B b6, int i6);

    boolean shouldPropagate(B b6);
}
