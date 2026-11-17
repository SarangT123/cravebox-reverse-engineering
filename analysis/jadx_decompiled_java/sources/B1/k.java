package B1;

import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.soloader.A;
import com.facebook.soloader.B;
import com.facebook.soloader.C0906c;
import com.facebook.soloader.D;
import com.facebook.soloader.F;
import com.facebook.soloader.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k implements h {
    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        if (!(unsatisfiedLinkError instanceof B) || (unsatisfiedLinkError instanceof A)) {
            return false;
        }
        String strA = ((B) unsatisfiedLinkError).a();
        StringBuilder sb = new StringBuilder();
        sb.append("Reunpacking NonApk UnpackingSoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(strA == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : ", retrying for specific library " + strA);
        p.b("SoLoader", sb.toString());
        for (D d6 : dArr) {
            if (d6 instanceof F) {
                F f6 = (F) d6;
                if (f6 instanceof C0906c) {
                    continue;
                } else {
                    try {
                        p.b("SoLoader", "Runpacking " + f6.c());
                        f6.e(2);
                    } catch (Exception e6) {
                        p.c("SoLoader", "Encountered an exception while reunpacking " + f6.c() + " for library " + strA + ": ", e6);
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
