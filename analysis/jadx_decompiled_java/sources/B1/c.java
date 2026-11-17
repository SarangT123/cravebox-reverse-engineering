package B1;

import android.content.Context;
import com.facebook.soloader.B;
import com.facebook.soloader.C0906c;
import com.facebook.soloader.C0909f;
import com.facebook.soloader.D;
import com.facebook.soloader.F;
import com.facebook.soloader.p;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f111a;

    public c(Context context) {
        this.f111a = context;
    }

    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        if (!(unsatisfiedLinkError instanceof B)) {
            return false;
        }
        p.b("SoLoader", "Checking /data/app missing libraries.");
        File file = new File(this.f111a.getApplicationInfo().nativeLibraryDir);
        if (!file.exists()) {
            p.b("SoLoader", "Native library directory " + file + " does not exist, exiting /data/app recovery.");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int length = dArr.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            D d6 = dArr[i6];
            if (d6 instanceof C0906c) {
                C0906c c0906c = (C0906c) d6;
                try {
                    for (F.c cVar : c0906c.o()) {
                        if (!new File(file, cVar.f11034m).exists()) {
                            arrayList.add(cVar.f11034m);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        p.b("SoLoader", "No libraries missing from " + file);
                        return false;
                    }
                    p.b("SoLoader", "Missing libraries from " + file + ": " + arrayList.toString() + ", will run prepare on tbe backup so source");
                    c0906c.e(0);
                } catch (Exception e6) {
                    p.c("SoLoader", "Encountered an exception while recovering from /data/app failure ", e6);
                    return false;
                }
            } else {
                i6++;
            }
        }
        for (D d7 : dArr) {
            if ((d7 instanceof C0909f) && !(d7 instanceof C0906c)) {
                ((C0909f) d7).h();
            }
        }
        p.b("SoLoader", "Successfully recovered from /data/app disk failure.");
        return true;
    }
}
