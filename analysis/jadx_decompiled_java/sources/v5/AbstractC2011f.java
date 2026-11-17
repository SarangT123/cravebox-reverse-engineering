package v5;

import o5.AbstractC1772k0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2011f extends AbstractC1772k0 {

    /* renamed from: p, reason: collision with root package name */
    private final int f17616p;

    /* renamed from: q, reason: collision with root package name */
    private final int f17617q;

    /* renamed from: r, reason: collision with root package name */
    private final long f17618r;

    /* renamed from: s, reason: collision with root package name */
    private final String f17619s;

    /* renamed from: t, reason: collision with root package name */
    private ExecutorC2006a f17620t = A0();

    public AbstractC2011f(int i6, int i7, long j6, String str) {
        this.f17616p = i6;
        this.f17617q = i7;
        this.f17618r = j6;
        this.f17619s = str;
    }

    private final ExecutorC2006a A0() {
        return new ExecutorC2006a(this.f17616p, this.f17617q, this.f17618r, this.f17619s);
    }

    public final void B0(Runnable runnable, boolean z6, boolean z7) {
        this.f17620t.x(runnable, z6, z7);
    }

    @Override // o5.H
    public void w0(X4.i iVar, Runnable runnable) {
        ExecutorC2006a.y(this.f17620t, runnable, false, false, 6, null);
    }
}
