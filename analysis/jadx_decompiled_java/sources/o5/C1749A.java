package o5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1749A {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f16745b = AtomicIntegerFieldUpdater.newUpdater(C1749A.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f16746a;

    public C1749A(Throwable th, boolean z6) {
        this.f16746a = th;
        this._handled$volatile = z6 ? 1 : 0;
    }

    public final boolean a() {
        return f16745b.get(this) != 0;
    }

    public final boolean c() {
        return f16745b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return O.a(this) + '[' + this.f16746a + ']';
    }

    public /* synthetic */ C1749A(Throwable th, boolean z6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i6 & 2) != 0 ? false : z6);
    }
}
