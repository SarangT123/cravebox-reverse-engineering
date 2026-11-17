package W5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o extends F {

    /* renamed from: f, reason: collision with root package name */
    private F f5313f;

    public o(F delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f5313f = delegate;
    }

    @Override // W5.F
    public F a() {
        return this.f5313f.a();
    }

    @Override // W5.F
    public F b() {
        return this.f5313f.b();
    }

    @Override // W5.F
    public long c() {
        return this.f5313f.c();
    }

    @Override // W5.F
    public F d(long j6) {
        return this.f5313f.d(j6);
    }

    @Override // W5.F
    public boolean e() {
        return this.f5313f.e();
    }

    @Override // W5.F
    public void f() throws InterruptedIOException {
        this.f5313f.f();
    }

    @Override // W5.F
    public F g(long j6, TimeUnit unit) {
        kotlin.jvm.internal.m.f(unit, "unit");
        return this.f5313f.g(j6, unit);
    }

    @Override // W5.F
    public long h() {
        return this.f5313f.h();
    }

    public final F i() {
        return this.f5313f;
    }

    public final o j(F delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f5313f = delegate;
        return this;
    }
}
