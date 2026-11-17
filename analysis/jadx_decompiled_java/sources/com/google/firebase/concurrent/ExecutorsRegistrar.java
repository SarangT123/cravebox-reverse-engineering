package com.google.firebase.concurrent;

import Q2.A;
import Q2.t;
import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a, reason: collision with root package name */
    static final t f13539a = new t(new InterfaceC1868b() { // from class: R2.b
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });

    /* renamed from: b, reason: collision with root package name */
    static final t f13540b = new t(new InterfaceC1868b() { // from class: R2.c
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });

    /* renamed from: c, reason: collision with root package name */
    static final t f13541c = new t(new InterfaceC1868b() { // from class: R2.d
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });

    /* renamed from: d, reason: collision with root package name */
    static final t f13542d = new t(new InterfaceC1868b() { // from class: R2.e
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.j("Firebase Scheduler", 0));
        }
    });

    public static /* synthetic */ ScheduledExecutorService a(Q2.d dVar) {
        return (ScheduledExecutorService) f13540b.get();
    }

    public static /* synthetic */ ScheduledExecutorService e(Q2.d dVar) {
        return (ScheduledExecutorService) f13541c.get();
    }

    public static /* synthetic */ ScheduledExecutorService g(Q2.d dVar) {
        return (ScheduledExecutorService) f13539a.get();
    }

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i6 = Build.VERSION.SDK_INT;
        builderDetectNetwork.detectResourceMismatches();
        if (i6 >= 26) {
            builderDetectNetwork.detectUnbufferedIo();
        }
        return builderDetectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i6) {
        return new b(str, i6, null);
    }

    private static ThreadFactory k(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i6, threadPolicy);
    }

    private static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new o(executorService, (ScheduledExecutorService) f13542d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(Q2.c.d(A.a(H2.a.class, ScheduledExecutorService.class), A.a(H2.a.class, ExecutorService.class), A.a(H2.a.class, Executor.class)).f(new Q2.g() { // from class: R2.f
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return ExecutorsRegistrar.g(dVar);
            }
        }).d(), Q2.c.d(A.a(H2.b.class, ScheduledExecutorService.class), A.a(H2.b.class, ExecutorService.class), A.a(H2.b.class, Executor.class)).f(new Q2.g() { // from class: R2.g
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return ExecutorsRegistrar.e(dVar);
            }
        }).d(), Q2.c.d(A.a(H2.c.class, ScheduledExecutorService.class), A.a(H2.c.class, ExecutorService.class), A.a(H2.c.class, Executor.class)).f(new Q2.g() { // from class: R2.h
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return ExecutorsRegistrar.a(dVar);
            }
        }).d(), Q2.c.c(A.a(H2.d.class, Executor.class)).f(new Q2.g() { // from class: R2.i
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return l.INSTANCE;
            }
        }).d());
    }
}
