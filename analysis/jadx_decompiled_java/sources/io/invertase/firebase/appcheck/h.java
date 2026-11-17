package io.invertase.firebase.appcheck;

import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h implements I2.b {

    /* renamed from: a, reason: collision with root package name */
    public HashMap f15806a = new HashMap();

    @Override // I2.b
    public I2.a a(com.google.firebase.f fVar) {
        String strQ = fVar.q();
        Log.d("RNFBAppCheck", "ProviderFactory::create - fetching provider for app " + strQ);
        g gVar = (g) this.f15806a.get(strQ);
        if (gVar != null) {
            return gVar;
        }
        Log.d("RNFBAppCheck", "ProviderFactory::create - provider not configured for this app.");
        throw new RuntimeException("ReactNativeFirebaseAppCheckProvider not configured for app " + strQ);
    }

    public void b(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("ProviderFactory::configure - appName/providerName/debugToken: ");
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append(str3 != null ? "/(not shown)" : "/null");
        Log.d("RNFBAppCheck", sb.toString());
        g gVar = (g) this.f15806a.get(str);
        if (gVar == null) {
            gVar = new g();
            this.f15806a.put(str, gVar);
        }
        gVar.b(str, str2, str3);
    }
}
