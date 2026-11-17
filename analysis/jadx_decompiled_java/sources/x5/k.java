package x5;

import java.util.concurrent.atomic.AtomicReferenceArray;
import t5.z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class k extends z {

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f17772e;

    public k(long j6, k kVar, int i6) {
        super(j6, kVar, i6);
        this.f17772e = new AtomicReferenceArray(j.f17771f);
    }

    @Override // t5.z
    public int r() {
        return j.f17771f;
    }

    @Override // t5.z
    public void s(int i6, Throwable th, X4.i iVar) {
        v().set(i6, j.f17770e);
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f17428c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.f17772e;
    }
}
