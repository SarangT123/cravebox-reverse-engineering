package W2;

import android.content.Context;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class O {

    /* renamed from: a, reason: collision with root package name */
    private String f5135a;

    O() {
    }

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : installerPackageName;
    }

    synchronized String a(Context context) {
        try {
            if (this.f5135a == null) {
                this.f5135a = b(context);
            }
        } finally {
        }
        return PointerEventHelper.POINTER_TYPE_UNKNOWN.equals(this.f5135a) ? null : this.f5135a;
    }
}
