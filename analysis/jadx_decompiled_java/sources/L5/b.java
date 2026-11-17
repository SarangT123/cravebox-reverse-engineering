package L5;

import com.facebook.react.views.progressbar.ProgressBarContainerView;
import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {
    public static final String b(long j6) {
        String str;
        if (j6 <= -999500000) {
            str = ((j6 - 500000000) / 1000000000) + " s ";
        } else if (j6 <= -999500) {
            str = ((j6 - 500000) / 1000000) + " ms";
        } else if (j6 <= 0) {
            str = ((j6 - 500) / ProgressBarContainerView.MAX_PROGRESS) + " µs";
        } else if (j6 < 999500) {
            str = ((j6 + 500) / ProgressBarContainerView.MAX_PROGRESS) + " µs";
        } else if (j6 < 999500000) {
            str = ((j6 + 500000) / 1000000) + " ms";
        } else {
            str = ((j6 + 500000000) / 1000000000) + " s ";
        }
        D d6 = D.f16155a;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        m.e(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(a aVar, d dVar, String str) {
        Logger loggerA = e.f3142j.a();
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f());
        sb.append(' ');
        D d6 = D.f16155a;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        m.e(str2, "java.lang.String.format(format, *args)");
        sb.append(str2);
        sb.append(": ");
        sb.append(aVar.b());
        loggerA.fine(sb.toString());
    }
}
