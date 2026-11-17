package B1;

import com.facebook.soloader.B;
import com.facebook.soloader.C0906c;
import com.facebook.soloader.D;
import com.facebook.soloader.F;
import com.facebook.soloader.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements h {
    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        if (!(unsatisfiedLinkError instanceof B)) {
            return false;
        }
        p.b("SoLoader", "Checking /data/data missing libraries.");
        boolean z6 = false;
        for (D d6 : dArr) {
            if ((d6 instanceof F) && !(d6 instanceof C0906c)) {
                F f6 = (F) d6;
                try {
                    F.c[] cVarArrO = f6.o();
                    int length = cVarArrO.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            F.c cVar = cVarArrO[i6];
                            if (f6.f(cVar.f11034m) == null) {
                                p.b("SoLoader", "Missing " + cVar.f11034m + " from " + f6.c() + ", will force prepare.");
                                f6.e(2);
                                z6 = true;
                                break;
                            }
                            i6++;
                        }
                    }
                } catch (Exception e6) {
                    p.c("SoLoader", "Encountered an exception while recovering from /data/data failure ", e6);
                    return false;
                }
            }
        }
        if (z6) {
            p.b("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        p.b("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }
}
