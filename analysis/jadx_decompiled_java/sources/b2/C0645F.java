package b2;

import Z1.C0460b;
import android.util.Log;
import c2.AbstractC0720c;
import c2.InterfaceC0727j;
import com.google.android.gms.common.api.a;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0645F implements AbstractC0720c.InterfaceC0196c, InterfaceC0656Q {

    /* renamed from: a, reason: collision with root package name */
    private final a.f f9398a;

    /* renamed from: b, reason: collision with root package name */
    private final C0666b f9399b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0727j f9400c = null;

    /* renamed from: d, reason: collision with root package name */
    private Set f9401d = null;

    /* renamed from: e, reason: collision with root package name */
    private boolean f9402e = false;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ C0669e f9403f;

    public C0645F(C0669e c0669e, a.f fVar, C0666b c0666b) {
        this.f9403f = c0669e;
        this.f9398a = fVar;
        this.f9399b = c0666b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        InterfaceC0727j interfaceC0727j;
        if (!this.f9402e || (interfaceC0727j = this.f9400c) == null) {
            return;
        }
        this.f9398a.b(interfaceC0727j, this.f9401d);
    }

    @Override // c2.AbstractC0720c.InterfaceC0196c
    public final void a(C0460b c0460b) {
        this.f9403f.f9474n.post(new RunnableC0644E(this, c0460b));
    }

    @Override // b2.InterfaceC0656Q
    public final void b(InterfaceC0727j interfaceC0727j, Set set) {
        if (interfaceC0727j == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            d(new C0460b(4));
        } else {
            this.f9400c = interfaceC0727j;
            this.f9401d = set;
            i();
        }
    }

    @Override // b2.InterfaceC0656Q
    public final void c(int i6) {
        C0641B c0641b = (C0641B) this.f9403f.f9470j.get(this.f9399b);
        if (c0641b != null) {
            if (c0641b.f9389i) {
                c0641b.I(new C0460b(17));
            } else {
                c0641b.g(i6);
            }
        }
    }

    @Override // b2.InterfaceC0656Q
    public final void d(C0460b c0460b) {
        C0641B c0641b = (C0641B) this.f9403f.f9470j.get(this.f9399b);
        if (c0641b != null) {
            c0641b.I(c0460b);
        }
    }
}
