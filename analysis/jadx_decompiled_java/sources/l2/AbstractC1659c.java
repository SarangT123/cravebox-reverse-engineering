package l2;

import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1659c {

    /* renamed from: a, reason: collision with root package name */
    private static final ClassLoader f16294a = AbstractC1659c.class.getClassLoader();

    public static void a(Parcel parcel, boolean z6) {
        parcel.writeInt(1);
    }

    public static boolean b(Parcel parcel) {
        return parcel.readInt() != 0;
    }
}
