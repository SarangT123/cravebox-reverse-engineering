package com.google.firebase.sessions;

import E1.j;
import E3.C0301l;
import Q2.A;
import Q2.q;
import T4.AbstractC0390o;
import X4.i;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.google.firebase.sessions.b;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import o5.H;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import y.x;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final a Companion = new a(null);

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final A appContext;
    private static final A backgroundDispatcher;
    private static final A blockingDispatcher;
    private static final A firebaseApp;
    private static final A firebaseInstallationsApi;
    private static final A firebaseSessionsComponent;
    private static final A transportFactory;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        A aB = A.b(Context.class);
        m.e(aB, "unqualified(...)");
        appContext = aB;
        A aB2 = A.b(com.google.firebase.f.class);
        m.e(aB2, "unqualified(...)");
        firebaseApp = aB2;
        A aB3 = A.b(InterfaceC1894e.class);
        m.e(aB3, "unqualified(...)");
        firebaseInstallationsApi = aB3;
        A a6 = A.a(H2.a.class, H.class);
        m.e(a6, "qualified(...)");
        backgroundDispatcher = a6;
        A a7 = A.a(H2.b.class, H.class);
        m.e(a7, "qualified(...)");
        blockingDispatcher = a7;
        A aB4 = A.b(j.class);
        m.e(aB4, "unqualified(...)");
        transportFactory = aB4;
        A aB5 = A.b(b.class);
        m.e(aB5, "unqualified(...)");
        firebaseSessionsComponent = aB5;
        try {
            x.f18076a.getClass();
        } catch (NoClassDefFoundError unused) {
            Log.w("FirebaseSessions", "Your app is experiencing a known issue in the Android Gradle plugin, see https://issuetracker.google.com/328687152\n\nIt affects Java-only apps using AGP version 8.3.2 and under. To avoid the issue, either:\n\n1. Upgrade Android Gradle plugin to 8.4.0+\n   Follow the guide at https://developer.android.com/build/agp-upgrade-assistant\n\n2. Or, add the Kotlin plugin to your app\n   Follow the guide at https://developer.android.com/kotlin/add-kotlin\n\n3. Or, do the technical workaround described in https://issuetracker.google.com/issues/328687152#comment3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0301l getComponents$lambda$0(Q2.d dVar) {
        return ((b) dVar.e(firebaseSessionsComponent)).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b getComponents$lambda$1(Q2.d dVar) {
        b.a aVarA = com.google.firebase.sessions.a.a();
        Object objE = dVar.e(appContext);
        m.e(objE, "get(...)");
        b.a aVarF = aVarA.f((Context) objE);
        Object objE2 = dVar.e(backgroundDispatcher);
        m.e(objE2, "get(...)");
        b.a aVarE = aVarF.e((i) objE2);
        Object objE3 = dVar.e(blockingDispatcher);
        m.e(objE3, "get(...)");
        b.a aVarA2 = aVarE.a((i) objE3);
        Object objE4 = dVar.e(firebaseApp);
        m.e(objE4, "get(...)");
        b.a aVarB = aVarA2.b((com.google.firebase.f) objE4);
        Object objE5 = dVar.e(firebaseInstallationsApi);
        m.e(objE5, "get(...)");
        b.a aVarC = aVarB.c((InterfaceC1894e) objE5);
        InterfaceC1868b interfaceC1868bF = dVar.f(transportFactory);
        m.e(interfaceC1868bF, "getProvider(...)");
        return aVarC.d(interfaceC1868bF).build();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Q2.c> getComponents() {
        return AbstractC0390o.k(Q2.c.e(C0301l.class).h(LIBRARY_NAME).b(q.k(firebaseSessionsComponent)).f(new Q2.g() { // from class: E3.s
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(dVar);
            }
        }).e().d(), Q2.c.e(b.class).h("fire-sessions-component").b(q.k(appContext)).b(q.k(backgroundDispatcher)).b(q.k(blockingDispatcher)).b(q.k(firebaseApp)).b(q.k(firebaseInstallationsApi)).b(q.m(transportFactory)).f(new Q2.g() { // from class: E3.t
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "3.0.4"));
    }
}
