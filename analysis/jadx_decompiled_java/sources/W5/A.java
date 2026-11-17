package W5;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public static final A f5259a = new A();

    /* renamed from: b, reason: collision with root package name */
    private static final int f5260b = 65536;

    /* renamed from: c, reason: collision with root package name */
    private static final z f5261c = new z(new byte[0], 0, 0, false, false);

    /* renamed from: d, reason: collision with root package name */
    private static final int f5262d;

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicReference[] f5263e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f5262d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i6 = 0; i6 < iHighestOneBit; i6++) {
            atomicReferenceArr[i6] = new AtomicReference();
        }
        f5263e = atomicReferenceArr;
    }

    private A() {
    }

    private final AtomicReference a() {
        return f5263e[(int) (Thread.currentThread().getId() & (f5262d - 1))];
    }

    public static final void b(z segment) {
        kotlin.jvm.internal.m.f(segment, "segment");
        if (segment.f5345f != null || segment.f5346g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f5343d) {
            return;
        }
        AtomicReference atomicReferenceA = f5259a.a();
        z zVar = f5261c;
        z zVar2 = (z) atomicReferenceA.getAndSet(zVar);
        if (zVar2 == zVar) {
            return;
        }
        int i6 = zVar2 != null ? zVar2.f5342c : 0;
        if (i6 >= f5260b) {
            atomicReferenceA.set(zVar2);
            return;
        }
        segment.f5345f = zVar2;
        segment.f5341b = 0;
        segment.f5342c = i6 + 8192;
        atomicReferenceA.set(segment);
    }

    public static final z c() {
        AtomicReference atomicReferenceA = f5259a.a();
        z zVar = f5261c;
        z zVar2 = (z) atomicReferenceA.getAndSet(zVar);
        if (zVar2 == zVar) {
            return new z();
        }
        if (zVar2 == null) {
            atomicReferenceA.set(null);
            return new z();
        }
        atomicReferenceA.set(zVar2.f5345f);
        zVar2.f5345f = null;
        zVar2.f5342c = 0;
        return zVar2;
    }
}
