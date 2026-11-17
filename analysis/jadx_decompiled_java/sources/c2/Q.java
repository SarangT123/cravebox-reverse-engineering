package c2;

import Z1.C0460b;
import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class Q extends a0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f9573d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f9574e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ AbstractC0720c f9575f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected Q(AbstractC0720c abstractC0720c, int i6, Bundle bundle) {
        super(abstractC0720c, Boolean.TRUE);
        Objects.requireNonNull(abstractC0720c);
        this.f9575f = abstractC0720c;
        this.f9573d = i6;
        this.f9574e = bundle;
    }

    @Override // c2.a0
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        int i6 = this.f9573d;
        if (i6 != 0) {
            this.f9575f.W(1, null);
            Bundle bundle = this.f9574e;
            f(new C0460b(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (e()) {
                return;
            }
            this.f9575f.W(1, null);
            f(new C0460b(8, null));
        }
    }

    protected abstract boolean e();

    protected abstract void f(C0460b c0460b);
}
