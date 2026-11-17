package com.facebook.react.modules.network;

import H5.n;
import H5.u;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface CookieJarContainer extends n {
    @Override // H5.n
    /* synthetic */ List loadForRequest(u uVar);

    void removeCookieJar();

    @Override // H5.n
    /* synthetic */ void saveFromResponse(u uVar, List list);

    void setCookieJar(n nVar);
}
