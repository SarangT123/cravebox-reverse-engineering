package X0;

import q0.AbstractC1825k;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface n extends x, t0.c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Object f5390a;

        /* renamed from: b, reason: collision with root package name */
        public final AbstractC1951a f5391b;

        /* renamed from: c, reason: collision with root package name */
        public int f5392c = 0;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5393d = false;

        /* renamed from: e, reason: collision with root package name */
        public int f5394e = 0;

        /* renamed from: f, reason: collision with root package name */
        public int f5395f;

        private a(Object obj, AbstractC1951a abstractC1951a, b bVar, int i6) {
            this.f5390a = AbstractC1825k.g(obj);
            this.f5391b = (AbstractC1951a) AbstractC1825k.g(AbstractC1951a.R(abstractC1951a));
            this.f5395f = i6;
        }

        public static a a(Object obj, AbstractC1951a abstractC1951a, int i6, b bVar) {
            return new a(obj, abstractC1951a, bVar, i6);
        }

        public static a b(Object obj, AbstractC1951a abstractC1951a, b bVar) {
            return a(obj, abstractC1951a, -1, bVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
    }
}
