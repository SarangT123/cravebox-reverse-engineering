package W;

import android.webkit.WebSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private final WebkitToCompatConverterBoundaryInterface f5038a;

    public w(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f5038a = webkitToCompatConverterBoundaryInterface;
    }

    public p a(WebSettings webSettings) {
        return new p((WebSettingsBoundaryInterface) Y5.a.a(WebSettingsBoundaryInterface.class, this.f5038a.convertSettings(webSettings)));
    }
}
