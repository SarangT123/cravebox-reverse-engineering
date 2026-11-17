package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.VersionedParcel;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(VersionedParcel versionedParcel) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f7818a = (IconCompat) versionedParcel.v(remoteActionCompat.f7818a, 1);
        remoteActionCompat.f7819b = versionedParcel.l(remoteActionCompat.f7819b, 2);
        remoteActionCompat.f7820c = versionedParcel.l(remoteActionCompat.f7820c, 3);
        remoteActionCompat.f7821d = (PendingIntent) versionedParcel.r(remoteActionCompat.f7821d, 4);
        remoteActionCompat.f7822e = versionedParcel.h(remoteActionCompat.f7822e, 5);
        remoteActionCompat.f7823f = versionedParcel.h(remoteActionCompat.f7823f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, VersionedParcel versionedParcel) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        versionedParcel.x(false, false);
        versionedParcel.M(remoteActionCompat.f7818a, 1);
        versionedParcel.D(remoteActionCompat.f7819b, 2);
        versionedParcel.D(remoteActionCompat.f7820c, 3);
        versionedParcel.H(remoteActionCompat.f7821d, 4);
        versionedParcel.z(remoteActionCompat.f7822e, 5);
        versionedParcel.z(remoteActionCompat.f7823f, 6);
    }
}
