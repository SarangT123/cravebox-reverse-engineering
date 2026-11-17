package com.facebook.react.modules.network;

import H5.m;
import H5.n;
import H5.t;
import H5.u;
import T4.AbstractC0390o;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactCookieJarContainer implements CookieJarContainer {
    private n cookieJar;

    @Override // com.facebook.react.modules.network.CookieJarContainer, H5.n
    public List<m> loadForRequest(u url) {
        kotlin.jvm.internal.m.f(url, "url");
        n nVar = this.cookieJar;
        if (nVar == null) {
            return AbstractC0390o.i();
        }
        List<m> listLoadForRequest = nVar.loadForRequest(url);
        ArrayList arrayList = new ArrayList();
        for (m mVar : listLoadForRequest) {
            try {
                new t.a().a(mVar.a(), mVar.b());
                arrayList.add(mVar);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer
    public void removeCookieJar() {
        this.cookieJar = null;
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer, H5.n
    public void saveFromResponse(u url, List<m> cookies) {
        kotlin.jvm.internal.m.f(url, "url");
        kotlin.jvm.internal.m.f(cookies, "cookies");
        n nVar = this.cookieJar;
        if (nVar != null) {
            nVar.saveFromResponse(url, cookies);
        }
    }

    @Override // com.facebook.react.modules.network.CookieJarContainer
    public void setCookieJar(n cookieJar) {
        kotlin.jvm.internal.m.f(cookieJar, "cookieJar");
        this.cookieJar = cookieJar;
    }
}
