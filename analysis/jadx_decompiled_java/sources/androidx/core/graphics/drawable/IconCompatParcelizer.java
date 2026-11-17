package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.versionedparcelable.VersionedParcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f8008a = versionedParcel.p(iconCompat.f8008a, 1);
        iconCompat.f8010c = versionedParcel.j(iconCompat.f8010c, 2);
        iconCompat.f8011d = versionedParcel.r(iconCompat.f8011d, 3);
        iconCompat.f8012e = versionedParcel.p(iconCompat.f8012e, 4);
        iconCompat.f8013f = versionedParcel.p(iconCompat.f8013f, 5);
        iconCompat.f8014g = (ColorStateList) versionedParcel.r(iconCompat.f8014g, 6);
        iconCompat.f8016i = versionedParcel.t(iconCompat.f8016i, 7);
        iconCompat.f8017j = versionedParcel.t(iconCompat.f8017j, 8);
        iconCompat.j();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.x(true, true);
        iconCompat.k(versionedParcel.f());
        int i6 = iconCompat.f8008a;
        if (-1 != i6) {
            versionedParcel.F(i6, 1);
        }
        byte[] bArr = iconCompat.f8010c;
        if (bArr != null) {
            versionedParcel.B(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f8011d;
        if (parcelable != null) {
            versionedParcel.H(parcelable, 3);
        }
        int i7 = iconCompat.f8012e;
        if (i7 != 0) {
            versionedParcel.F(i7, 4);
        }
        int i8 = iconCompat.f8013f;
        if (i8 != 0) {
            versionedParcel.F(i8, 5);
        }
        ColorStateList colorStateList = iconCompat.f8014g;
        if (colorStateList != null) {
            versionedParcel.H(colorStateList, 6);
        }
        String str = iconCompat.f8016i;
        if (str != null) {
            versionedParcel.J(str, 7);
        }
        String str2 = iconCompat.f8017j;
        if (str2 != null) {
            versionedParcel.J(str2, 8);
        }
    }
}
