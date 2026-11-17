package x5;

import t5.C;
import t5.F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static final int f17766a = F.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* renamed from: b, reason: collision with root package name */
    private static final C f17767b = new C("PERMIT");

    /* renamed from: c, reason: collision with root package name */
    private static final C f17768c = new C("TAKEN");

    /* renamed from: d, reason: collision with root package name */
    private static final C f17769d = new C("BROKEN");

    /* renamed from: e, reason: collision with root package name */
    private static final C f17770e = new C("CANCELLED");

    /* renamed from: f, reason: collision with root package name */
    private static final int f17771f = F.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final k h(long j6, k kVar) {
        return new k(j6, kVar, 0);
    }
}
