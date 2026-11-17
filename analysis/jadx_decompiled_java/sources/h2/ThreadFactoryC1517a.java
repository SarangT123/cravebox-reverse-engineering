package h2;

import c2.AbstractC0733p;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class ThreadFactoryC1517a implements ThreadFactory {

    /* renamed from: m, reason: collision with root package name */
    private final String f15512m;

    /* renamed from: n, reason: collision with root package name */
    private final ThreadFactory f15513n = Executors.defaultThreadFactory();

    public ThreadFactoryC1517a(String str) {
        AbstractC0733p.m(str, "Name must not be null");
        this.f15512m = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f15513n.newThread(new RunnableC1518b(runnable, 0));
        threadNewThread.setName(this.f15512m);
        return threadNewThread;
    }
}
