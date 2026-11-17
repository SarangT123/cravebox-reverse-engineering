package X0;

import android.app.ActivityManager;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.TimeUnit;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o implements InterfaceC1828n {

    /* renamed from: b, reason: collision with root package name */
    private static final long f5396b = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: a, reason: collision with root package name */
    private final ActivityManager f5397a;

    public o(ActivityManager activityManager) {
        this.f5397a = activityManager;
    }

    private int b() {
        int iMin = Math.min(this.f5397a.getMemoryClass() * 1048576, ViewDefaults.NUMBER_OF_LINES);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        return iMin / 4;
    }

    @Override // q0.InterfaceC1828n
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public y get() {
        return new y(b(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, f5396b);
    }
}
