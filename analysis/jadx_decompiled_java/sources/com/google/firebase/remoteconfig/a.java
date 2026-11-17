package com.google.firebase.remoteconfig;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final Map f13938a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.remoteconfig.a$a, reason: collision with other inner class name */
    public static class C0215a {

        /* renamed from: a, reason: collision with root package name */
        private Map f13939a = new HashMap();

        public a b() {
            return new a(this);
        }

        public C0215a c(String str, double d6) {
            this.f13939a.put(str, Double.toString(d6));
            return this;
        }

        public C0215a d(String str, long j6) {
            this.f13939a.put(str, Long.toString(j6));
            return this;
        }

        public C0215a e(String str, String str2) {
            this.f13939a.put(str, str2);
            return this;
        }
    }

    a(C0215a c0215a) {
        this.f13938a = c0215a.f13939a;
    }
}
