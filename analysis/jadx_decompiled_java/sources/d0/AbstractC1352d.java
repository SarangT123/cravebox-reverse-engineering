package d0;

import android.content.Context;
import com.bleplx.adapter.BleModule;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1352d {

    /* renamed from: a, reason: collision with root package name */
    private static InterfaceC1351c f14858a = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d0.d$a */
    class a implements InterfaceC1351c {
        a() {
        }

        @Override // d0.InterfaceC1351c
        public InterfaceC1350b a(Context context) {
            return new BleModule(context);
        }
    }

    public static InterfaceC1350b a(Context context) {
        return f14858a.a(context);
    }
}
