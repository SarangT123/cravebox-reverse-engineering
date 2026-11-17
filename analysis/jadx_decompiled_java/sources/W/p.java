package W;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final WebSettingsBoundaryInterface f4959a;

    public p(WebSettingsBoundaryInterface webSettingsBoundaryInterface) {
        this.f4959a = webSettingsBoundaryInterface;
    }

    public void a(int i6) {
        this.f4959a.setForceDark(i6);
    }

    public void b(int i6) {
        this.f4959a.setForceDarkBehavior(i6);
    }

    public void c(boolean z6) {
        this.f4959a.setPaymentRequestEnabled(z6);
    }
}
