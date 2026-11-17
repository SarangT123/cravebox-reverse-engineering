package y5;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class ExecutorC2136a implements Executor {

    /* renamed from: m, reason: collision with root package name */
    public static final ExecutorC2136a f18175m = new ExecutorC2136a();

    private ExecutorC2136a() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
