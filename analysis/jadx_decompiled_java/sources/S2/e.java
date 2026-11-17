package S2;

import G2.a;
import android.os.Bundle;
import com.facebook.react.devsupport.StackTraceHelper;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e implements a.b {

    /* renamed from: a, reason: collision with root package name */
    private U2.b f4399a;

    /* renamed from: b, reason: collision with root package name */
    private U2.b f4400b;

    e() {
    }

    private static void b(U2.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.b(str, bundle);
    }

    private void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f4399a : this.f4400b, str, bundle);
    }

    @Override // G2.a.b
    public void a(int i6, Bundle bundle) {
        String string;
        T2.g.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i6), bundle));
        if (bundle == null || (string = bundle.getString(StackTraceHelper.NAME_KEY)) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(U2.b bVar) {
        this.f4400b = bVar;
    }

    public void e(U2.b bVar) {
        this.f4399a = bVar;
    }
}
