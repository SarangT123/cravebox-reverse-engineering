package b2;

import a2.c;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0681q implements c.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ BasePendingResult f9495a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0683s f9496b;

    C0681q(C0683s c0683s, BasePendingResult basePendingResult) {
        this.f9496b = c0683s;
        this.f9495a = basePendingResult;
    }

    @Override // a2.c.a
    public final void a(Status status) {
        this.f9496b.f9499a.remove(this.f9495a);
    }
}
