package io.invertase.firebase.appcheck;

import android.util.Log;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import r3.InterfaceC1868b;
import y2.AbstractC2124j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements I2.a {

    /* renamed from: a, reason: collision with root package name */
    I2.a f15802a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC1868b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f15803a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: io.invertase.firebase.appcheck.g$a$a, reason: collision with other inner class name */
        class C0232a implements J2.c {
            C0232a() {
            }

            @Override // J2.c
            public String a() {
                return a.this.f15803a;
            }
        }

        a(String str) {
            this.f15803a = str;
        }

        @Override // r3.InterfaceC1868b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public J2.c get() {
            return new C0232a();
        }
    }

    @Override // I2.a
    public AbstractC2124j a() {
        Log.d("RNFBAppCheck", "Provider::getToken - delegating to native provider");
        return this.f15802a.a();
    }

    public void b(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("Provider::configure with appName/providerName/debugToken: ");
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append("/");
        sb.append(str3 != null ? "(not shown)" : "null");
        Log.d("RNFBAppCheck", sb.toString());
        try {
            com.google.firebase.f fVarP = com.google.firebase.f.p(str);
            if ("debug".equals(str2)) {
                if (str3 != null) {
                    ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
                    this.f15802a = new K2.e(fVarP, new a(str3), executorServiceNewCachedThreadPool, executorServiceNewCachedThreadPool, executorServiceNewCachedThreadPool);
                } else {
                    this.f15802a = J2.a.b().a(fVarP);
                }
            }
            if ("playIntegrity".equals(str2)) {
                this.f15802a = O2.b.b().a(fVarP);
            }
        } catch (Exception e6) {
            throw new RuntimeException(e6.getMessage());
        }
    }
}
