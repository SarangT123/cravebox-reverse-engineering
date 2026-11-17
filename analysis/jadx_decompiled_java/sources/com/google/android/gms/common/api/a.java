package com.google.android.gms.common.api;

import Z1.C0462d;
import android.content.Context;
import android.os.Looper;
import b2.InterfaceC0668d;
import b2.InterfaceC0675k;
import c2.AbstractC0720c;
import c2.AbstractC0733p;
import c2.C0721d;
import c2.InterfaceC0727j;
import com.google.android.gms.common.api.c;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0209a f11350a;

    /* renamed from: b, reason: collision with root package name */
    private final g f11351b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11352c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0209a extends e {
        public f a(Context context, Looper looper, C0721d c0721d, Object obj, InterfaceC0668d interfaceC0668d, InterfaceC0675k interfaceC0675k) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        public f b(Context context, Looper looper, C0721d c0721d, Object obj, c.a aVar, c.b bVar) {
            return a(context, looper, c0721d, obj, aVar, bVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface d {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class e {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface f extends b {
        void a(AbstractC0720c.e eVar);

        void b(InterfaceC0727j interfaceC0727j, Set set);

        Set c();

        void d(String str);

        boolean e();

        String f();

        void g();

        boolean h();

        boolean j();

        void k(AbstractC0720c.InterfaceC0196c interfaceC0196c);

        int l();

        C0462d[] m();

        String n();

        boolean o();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class g extends c {
    }

    public a(String str, AbstractC0209a abstractC0209a, g gVar) {
        AbstractC0733p.m(abstractC0209a, "Cannot construct an Api with a null ClientBuilder");
        AbstractC0733p.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f11352c = str;
        this.f11350a = abstractC0209a;
        this.f11351b = gVar;
    }

    public final AbstractC0209a a() {
        return this.f11350a;
    }

    public final c b() {
        return this.f11351b;
    }

    public final String c() {
        return this.f11352c;
    }
}
