package L5;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private d f3127a;

    /* renamed from: b, reason: collision with root package name */
    private long f3128b;

    /* renamed from: c, reason: collision with root package name */
    private final String f3129c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f3130d;

    public a(String name, boolean z6) {
        m.f(name, "name");
        this.f3129c = name;
        this.f3130d = z6;
        this.f3128b = -1L;
    }

    public final boolean a() {
        return this.f3130d;
    }

    public final String b() {
        return this.f3129c;
    }

    public final long c() {
        return this.f3128b;
    }

    public final d d() {
        return this.f3127a;
    }

    public final void e(d queue) {
        m.f(queue, "queue");
        d dVar = this.f3127a;
        if (dVar == queue) {
            return;
        }
        if (!(dVar == null)) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f3127a = queue;
    }

    public abstract long f();

    public final void g(long j6) {
        this.f3128b = j6;
    }

    public String toString() {
        return this.f3129c;
    }

    public /* synthetic */ a(String str, boolean z6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i6 & 2) != 0 ? true : z6);
    }
}
