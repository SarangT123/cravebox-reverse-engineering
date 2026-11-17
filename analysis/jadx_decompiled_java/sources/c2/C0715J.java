package c2;

import a2.c;
import c2.AbstractC0732o;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.J, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0715J implements c.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a2.c f9560a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2125k f9561b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0732o.a f9562c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ InterfaceC0717L f9563d;

    C0715J(a2.c cVar, C2125k c2125k, AbstractC0732o.a aVar, InterfaceC0717L interfaceC0717L) {
        this.f9560a = cVar;
        this.f9561b = c2125k;
        this.f9562c = aVar;
        this.f9563d = interfaceC0717L;
    }

    @Override // a2.c.a
    public final void a(Status status) {
        if (!status.l()) {
            this.f9561b.b(AbstractC0719b.a(status));
        } else {
            this.f9561b.c(this.f9562c.a(this.f9560a.b(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
