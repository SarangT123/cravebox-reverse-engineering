package X0;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.TimeUnit;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class q implements InterfaceC1828n {

    /* renamed from: a, reason: collision with root package name */
    private static final long f5400a = TimeUnit.MINUTES.toMillis(5);

    private int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            return 1048576;
        }
        return iMin < 33554432 ? 2097152 : 4194304;
    }

    @Override // q0.InterfaceC1828n
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public y get() {
        int iB = b();
        return new y(iB, ViewDefaults.NUMBER_OF_LINES, iB, ViewDefaults.NUMBER_OF_LINES, iB / 8, f5400a);
    }
}
