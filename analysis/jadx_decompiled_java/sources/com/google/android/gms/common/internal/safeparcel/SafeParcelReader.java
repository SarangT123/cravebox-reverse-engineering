package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class SafeParcelReader {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            int iDataPosition = parcel.dataPosition();
            int iDataSize = parcel.dataSize();
            int length = String.valueOf(str).length();
            StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(iDataPosition).length() + 6 + String.valueOf(iDataSize).length());
            sb.append(str);
            sb.append(" Parcel: pos=");
            sb.append(iDataPosition);
            sb.append(" size=");
            sb.append(iDataSize);
            super(sb.toString());
        }
    }

    public static Bundle a(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iV);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iV);
        return bArrCreateByteArray;
    }

    public static int[] c(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iV);
        return iArrCreateIntArray;
    }

    public static ArrayList d(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = parcel.readInt();
        for (int i8 = 0; i8 < i7; i8++) {
            arrayList.add(Integer.valueOf(parcel.readInt()));
        }
        parcel.setDataPosition(iDataPosition + iV);
        return arrayList;
    }

    public static Parcelable e(Parcel parcel, int i6, Parcelable.Creator creator) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iV);
        return parcelable;
    }

    public static String f(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iV);
        return string;
    }

    public static ArrayList g(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateStringArrayList;
    }

    public static Object[] h(Parcel parcel, int i6, Parcelable.Creator creator) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return objArrCreateTypedArray;
    }

    public static ArrayList i(Parcel parcel, int i6, Parcelable.Creator creator) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iV);
        return arrayListCreateTypedArrayList;
    }

    public static void j(Parcel parcel, int i6) {
        if (parcel.dataPosition() == i6) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i6);
        throw new ParseException(sb.toString(), parcel);
    }

    public static int k(int i6) {
        return (char) i6;
    }

    public static boolean l(Parcel parcel, int i6) {
        y(parcel, i6, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean m(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        if (iV == 0) {
            return null;
        }
        z(parcel, i6, iV, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static Double n(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        if (iV == 0) {
            return null;
        }
        z(parcel, i6, iV, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static Float o(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        if (iV == 0) {
            return null;
        }
        z(parcel, i6, iV, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int p(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder q(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        int iDataPosition = parcel.dataPosition();
        if (iV == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iV);
        return strongBinder;
    }

    public static int r(Parcel parcel, int i6) {
        y(parcel, i6, 4);
        return parcel.readInt();
    }

    public static Integer s(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        if (iV == 0) {
            return null;
        }
        z(parcel, i6, iV, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long t(Parcel parcel, int i6) {
        y(parcel, i6, 8);
        return parcel.readLong();
    }

    public static Long u(Parcel parcel, int i6) {
        int iV = v(parcel, i6);
        if (iV == 0) {
            return null;
        }
        z(parcel, i6, iV, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static int v(Parcel parcel, int i6) {
        return (i6 & (-65536)) != -65536 ? (char) (i6 >> 16) : parcel.readInt();
    }

    public static void w(Parcel parcel, int i6) {
        parcel.setDataPosition(parcel.dataPosition() + v(parcel, i6));
    }

    public static int x(Parcel parcel) {
        int iP = p(parcel);
        int iV = v(parcel, iP);
        int iK = k(iP);
        int iDataPosition = parcel.dataPosition();
        if (iK != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iP))), parcel);
        }
        int i6 = iV + iDataPosition;
        if (i6 >= iDataPosition && i6 <= parcel.dataSize()) {
            return i6;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i6).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i6);
        throw new ParseException(sb.toString(), parcel);
    }

    private static void y(Parcel parcel, int i6, int i7) {
        int iV = v(parcel, i6);
        if (iV == i7) {
            return;
        }
        String hexString = Integer.toHexString(iV);
        int length = String.valueOf(i7).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(iV).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i7);
        sb.append(" got ");
        sb.append(iV);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }

    private static void z(Parcel parcel, int i6, int i7, int i8) {
        if (i7 == i8) {
            return;
        }
        String hexString = Integer.toHexString(i7);
        int length = String.valueOf(i8).length();
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i7).length() + 4 + String.valueOf(hexString).length() + 1);
        sb.append("Expected size ");
        sb.append(i8);
        sb.append(" got ");
        sb.append(i7);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new ParseException(sb.toString(), parcel);
    }
}
