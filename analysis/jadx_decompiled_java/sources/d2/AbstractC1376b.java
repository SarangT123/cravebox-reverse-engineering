package d2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1376b {
    public static int a(Parcel parcel) {
        return v(parcel, 20293);
    }

    public static void b(Parcel parcel, int i6) {
        w(parcel, i6);
    }

    public static void c(Parcel parcel, int i6, boolean z6) {
        u(parcel, i6, 4);
        parcel.writeInt(z6 ? 1 : 0);
    }

    public static void d(Parcel parcel, int i6, Boolean bool, boolean z6) {
        if (bool != null) {
            u(parcel, i6, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z6) {
            u(parcel, i6, 0);
        }
    }

    public static void e(Parcel parcel, int i6, Bundle bundle, boolean z6) {
        if (bundle == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcel.writeBundle(bundle);
            w(parcel, iV);
        }
    }

    public static void f(Parcel parcel, int i6, byte[] bArr, boolean z6) {
        if (bArr == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcel.writeByteArray(bArr);
            w(parcel, iV);
        }
    }

    public static void g(Parcel parcel, int i6, Double d6, boolean z6) {
        if (d6 != null) {
            u(parcel, i6, 8);
            parcel.writeDouble(d6.doubleValue());
        } else if (z6) {
            u(parcel, i6, 0);
        }
    }

    public static void h(Parcel parcel, int i6, Float f6, boolean z6) {
        if (f6 != null) {
            u(parcel, i6, 4);
            parcel.writeFloat(f6.floatValue());
        } else if (z6) {
            u(parcel, i6, 0);
        }
    }

    public static void i(Parcel parcel, int i6, IBinder iBinder, boolean z6) {
        if (iBinder == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcel.writeStrongBinder(iBinder);
            w(parcel, iV);
        }
    }

    public static void j(Parcel parcel, int i6, int i7) {
        u(parcel, i6, 4);
        parcel.writeInt(i7);
    }

    public static void k(Parcel parcel, int i6, int[] iArr, boolean z6) {
        if (iArr == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcel.writeIntArray(iArr);
            w(parcel, iV);
        }
    }

    public static void l(Parcel parcel, int i6, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                u(parcel, i6, 0);
                return;
            }
            return;
        }
        int iV = v(parcel, i6);
        int size = list.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            parcel.writeInt(((Integer) list.get(i7)).intValue());
        }
        w(parcel, iV);
    }

    public static void m(Parcel parcel, int i6, Integer num, boolean z6) {
        if (num != null) {
            u(parcel, i6, 4);
            parcel.writeInt(num.intValue());
        } else if (z6) {
            u(parcel, i6, 0);
        }
    }

    public static void n(Parcel parcel, int i6, long j6) {
        u(parcel, i6, 8);
        parcel.writeLong(j6);
    }

    public static void o(Parcel parcel, int i6, Long l6, boolean z6) {
        if (l6 != null) {
            u(parcel, i6, 8);
            parcel.writeLong(l6.longValue());
        } else if (z6) {
            u(parcel, i6, 0);
        }
    }

    public static void p(Parcel parcel, int i6, Parcelable parcelable, int i7, boolean z6) {
        if (parcelable == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcelable.writeToParcel(parcel, i7);
            w(parcel, iV);
        }
    }

    public static void q(Parcel parcel, int i6, String str, boolean z6) {
        if (str == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcel.writeString(str);
            w(parcel, iV);
        }
    }

    public static void r(Parcel parcel, int i6, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                u(parcel, i6, 0);
            }
        } else {
            int iV = v(parcel, i6);
            parcel.writeStringList(list);
            w(parcel, iV);
        }
    }

    public static void s(Parcel parcel, int i6, Parcelable[] parcelableArr, int i7, boolean z6) {
        if (parcelableArr == null) {
            if (z6) {
                u(parcel, i6, 0);
                return;
            }
            return;
        }
        int iV = v(parcel, i6);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, parcelable, i7);
            }
        }
        w(parcel, iV);
    }

    public static void t(Parcel parcel, int i6, List list, boolean z6) {
        if (list == null) {
            if (z6) {
                u(parcel, i6, 0);
                return;
            }
            return;
        }
        int iV = v(parcel, i6);
        int size = list.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            Parcelable parcelable = (Parcelable) list.get(i7);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                x(parcel, parcelable, 0);
            }
        }
        w(parcel, iV);
    }

    private static void u(Parcel parcel, int i6, int i7) {
        parcel.writeInt(i6 | (i7 << 16));
    }

    private static int v(Parcel parcel, int i6) {
        parcel.writeInt(i6 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void w(Parcel parcel, int i6) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i6 - 4);
        parcel.writeInt(iDataPosition - i6);
        parcel.setDataPosition(iDataPosition);
    }

    private static void x(Parcel parcel, Parcelable parcelable, int i6) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i6);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
