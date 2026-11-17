package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class R2 extends FutureTask implements Comparable {

    /* renamed from: m, reason: collision with root package name */
    private final long f12562m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f12563n;

    /* renamed from: o, reason: collision with root package name */
    private final String f12564o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ T2 f12565p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    R2(T2 t22, Runnable runnable, boolean z6, String str) {
        super(runnable, null);
        Objects.requireNonNull(t22);
        this.f12565p = t22;
        AbstractC0733p.l(str);
        long andIncrement = T2.f12600k.getAndIncrement();
        this.f12562m = andIncrement;
        this.f12564o = str;
        this.f12563n = z6;
        if (andIncrement == Long.MAX_VALUE) {
            t22.f12243a.a().o().a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        R2 r22 = (R2) obj;
        boolean z6 = r22.f12563n;
        boolean z7 = this.f12563n;
        if (z7 != z6) {
            return !z7 ? 1 : -1;
        }
        long j6 = this.f12562m;
        long j7 = r22.f12562m;
        if (j6 < j7) {
            return -1;
        }
        if (j6 > j7) {
            return 1;
        }
        this.f12565p.f12243a.a().p().b("Two tasks share the same index. index", Long.valueOf(j6));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable th) {
        this.f12565p.f12243a.a().o().b(this.f12564o, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    R2(T2 t22, Callable callable, boolean z6, String str) {
        super(callable);
        Objects.requireNonNull(t22);
        this.f12565p = t22;
        AbstractC0733p.l("Task exception on worker thread");
        long andIncrement = T2.f12600k.getAndIncrement();
        this.f12562m = andIncrement;
        this.f12564o = "Task exception on worker thread";
        this.f12563n = z6;
        if (andIncrement == Long.MAX_VALUE) {
            t22.f12243a.a().o().a("Tasks index overflow");
        }
    }
}
