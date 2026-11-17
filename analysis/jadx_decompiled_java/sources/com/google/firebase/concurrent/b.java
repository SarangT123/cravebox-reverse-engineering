package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class b implements ThreadFactory {

    /* renamed from: q, reason: collision with root package name */
    private static final ThreadFactory f13545q = Executors.defaultThreadFactory();

    /* renamed from: m, reason: collision with root package name */
    private final AtomicLong f13546m = new AtomicLong();

    /* renamed from: n, reason: collision with root package name */
    private final String f13547n;

    /* renamed from: o, reason: collision with root package name */
    private final int f13548o;

    /* renamed from: p, reason: collision with root package name */
    private final StrictMode.ThreadPolicy f13549p;

    b(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        this.f13547n = str;
        this.f13548o = i6;
        this.f13549p = threadPolicy;
    }

    public static /* synthetic */ void a(b bVar, Runnable runnable) throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(bVar.f13548o);
        StrictMode.ThreadPolicy threadPolicy = bVar.f13549p;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f13545q.newThread(new Runnable() { // from class: com.google.firebase.concurrent.a
            @Override // java.lang.Runnable
            public final void run() throws SecurityException, IllegalArgumentException {
                b.a(this.f13543m, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f13547n, Long.valueOf(this.f13546m.getAndIncrement())));
        return threadNewThread;
    }
}
