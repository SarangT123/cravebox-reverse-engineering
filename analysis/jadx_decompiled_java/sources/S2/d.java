package S2;

import G2.a;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1867a f4395a;

    /* renamed from: b, reason: collision with root package name */
    private volatile U2.a f4396b;

    /* renamed from: c, reason: collision with root package name */
    private volatile V2.b f4397c;

    /* renamed from: d, reason: collision with root package name */
    private final List f4398d;

    public d(InterfaceC1867a interfaceC1867a) {
        this(interfaceC1867a, new V2.c(), new U2.f());
    }

    public static /* synthetic */ void a(d dVar, InterfaceC1868b interfaceC1868b) {
        dVar.getClass();
        T2.g.f().b("AnalyticsConnector now available.");
        G2.a aVar = (G2.a) interfaceC1868b.get();
        U2.e eVar = new U2.e(aVar);
        e eVar2 = new e();
        if (g(aVar, eVar2) == null) {
            T2.g.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        T2.g.f().b("Registered Firebase Analytics listener.");
        U2.d dVar2 = new U2.d();
        U2.c cVar = new U2.c(eVar, 500, TimeUnit.MILLISECONDS);
        synchronized (dVar) {
            try {
                Iterator it = dVar.f4398d.iterator();
                while (it.hasNext()) {
                    dVar2.a((V2.a) it.next());
                }
                eVar2.d(dVar2);
                eVar2.e(cVar);
                dVar.f4397c = dVar2;
                dVar.f4396b = cVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void c(d dVar, V2.a aVar) {
        synchronized (dVar) {
            try {
                if (dVar.f4397c instanceof V2.c) {
                    dVar.f4398d.add(aVar);
                }
                dVar.f4397c.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void f() {
        this.f4395a.a(new InterfaceC1867a.InterfaceC0255a() { // from class: S2.c
            @Override // r3.InterfaceC1867a.InterfaceC0255a
            public final void a(InterfaceC1868b interfaceC1868b) {
                d.a(this.f4394a, interfaceC1868b);
            }
        });
    }

    private static a.InterfaceC0030a g(G2.a aVar, e eVar) {
        a.InterfaceC0030a interfaceC0030aB = aVar.b("clx", eVar);
        if (interfaceC0030aB != null) {
            return interfaceC0030aB;
        }
        T2.g.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
        a.InterfaceC0030a interfaceC0030aB2 = aVar.b("crash", eVar);
        if (interfaceC0030aB2 != null) {
            T2.g.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
        }
        return interfaceC0030aB2;
    }

    public U2.a d() {
        return new U2.a() { // from class: S2.b
            @Override // U2.a
            public final void a(String str, Bundle bundle) {
                this.f4393a.f4396b.a(str, bundle);
            }
        };
    }

    public V2.b e() {
        return new V2.b() { // from class: S2.a
            @Override // V2.b
            public final void a(V2.a aVar) {
                d.c(this.f4392a, aVar);
            }
        };
    }

    public d(InterfaceC1867a interfaceC1867a, V2.b bVar, U2.a aVar) {
        this.f4395a = interfaceC1867a;
        this.f4397c = bVar;
        this.f4398d = new ArrayList();
        this.f4396b = aVar;
        f();
    }
}
