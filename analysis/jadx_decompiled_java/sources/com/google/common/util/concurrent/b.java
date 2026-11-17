package com.google.common.util.concurrent;

import C2.h;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b extends c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final Future f13504m;

        /* renamed from: n, reason: collision with root package name */
        final com.google.common.util.concurrent.a f13505n;

        a(Future future, com.google.common.util.concurrent.a aVar) {
            this.f13504m = future;
            this.f13505n = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13505n.a(b.b(this.f13504m));
            } catch (Error e6) {
                e = e6;
                this.f13505n.b(e);
            } catch (RuntimeException e7) {
                e = e7;
                this.f13505n.b(e);
            } catch (ExecutionException e8) {
                this.f13505n.b(e8.getCause());
            }
        }

        public String toString() {
            return C2.d.a(this).c(this.f13505n).toString();
        }
    }

    public static void a(d dVar, com.google.common.util.concurrent.a aVar, Executor executor) {
        h.h(aVar);
        dVar.e(new a(dVar, aVar), executor);
    }

    public static Object b(Future future) {
        h.o(future.isDone(), "Future was expected to be done: %s", future);
        return e.a(future);
    }
}
