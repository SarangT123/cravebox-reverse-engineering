package B2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u extends AbstractC0282a implements w {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B2.w
    public final void u(Bundle bundle, y yVar) {
        Parcel parcelA = a();
        q.c(parcelA, bundle);
        parcelA.writeStrongBinder(yVar);
        g(2, parcelA);
    }
}
