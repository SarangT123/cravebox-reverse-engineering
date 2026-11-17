package u2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.O;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1968e extends O implements InterfaceC1970g {
    C1968e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // u2.InterfaceC1970g
    public final void X(List list) {
        Parcel parcelG = g();
        parcelG.writeTypedList(list);
        e0(2, parcelG);
    }
}
