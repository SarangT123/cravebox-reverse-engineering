package n4;

import android.bluetooth.BluetoothAdapter;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import f4.q;
import i4.AbstractC1587b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import k4.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements Parcelable, r {

    /* renamed from: m, reason: collision with root package name */
    private final String f16665m;

    /* renamed from: n, reason: collision with root package name */
    private final String f16666n;

    /* renamed from: o, reason: collision with root package name */
    private final ParcelUuid f16667o;

    /* renamed from: p, reason: collision with root package name */
    private final ParcelUuid f16668p;

    /* renamed from: q, reason: collision with root package name */
    private final ParcelUuid f16669q;

    /* renamed from: r, reason: collision with root package name */
    private final ParcelUuid f16670r;

    /* renamed from: s, reason: collision with root package name */
    private final ParcelUuid f16671s;

    /* renamed from: t, reason: collision with root package name */
    private final byte[] f16672t;

    /* renamed from: u, reason: collision with root package name */
    private final byte[] f16673u;

    /* renamed from: v, reason: collision with root package name */
    private final int f16674v;

    /* renamed from: w, reason: collision with root package name */
    private final byte[] f16675w;

    /* renamed from: x, reason: collision with root package name */
    private final byte[] f16676x;

    /* renamed from: y, reason: collision with root package name */
    private static final d f16664y = new b().a();
    public static final Parcelable.Creator<d> CREATOR = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            b bVar = new b();
            if (parcel.readInt() == 1) {
                bVar.c(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                bVar.b(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                bVar.j(parcelUuid);
                if (parcel.readInt() == 1) {
                    bVar.k(parcelUuid, (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                bVar.h(parcelUuid2);
                if (parcel.readInt() == 1) {
                    bVar.i(parcelUuid2, (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid3 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                if (parcel.readInt() == 1) {
                    byte[] bArr = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr);
                    if (parcel.readInt() == 0) {
                        bVar.f(parcelUuid3, bArr);
                    } else {
                        byte[] bArr2 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr2);
                        bVar.g(parcelUuid3, bArr, bArr2);
                    }
                }
            }
            int i6 = parcel.readInt();
            if (parcel.readInt() == 1) {
                byte[] bArr3 = new byte[parcel.readInt()];
                parcel.readByteArray(bArr3);
                if (parcel.readInt() == 0) {
                    bVar.d(i6, bArr3);
                } else {
                    byte[] bArr4 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr4);
                    bVar.e(i6, bArr3, bArr4);
                }
            }
            return bVar.a();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i6) {
            return new d[i6];
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f16677a;

        /* renamed from: b, reason: collision with root package name */
        private String f16678b;

        /* renamed from: c, reason: collision with root package name */
        private ParcelUuid f16679c;

        /* renamed from: d, reason: collision with root package name */
        private ParcelUuid f16680d;

        /* renamed from: e, reason: collision with root package name */
        private ParcelUuid f16681e;

        /* renamed from: f, reason: collision with root package name */
        private ParcelUuid f16682f;

        /* renamed from: g, reason: collision with root package name */
        private ParcelUuid f16683g;

        /* renamed from: h, reason: collision with root package name */
        private byte[] f16684h;

        /* renamed from: i, reason: collision with root package name */
        private byte[] f16685i;

        /* renamed from: j, reason: collision with root package name */
        private int f16686j = -1;

        /* renamed from: k, reason: collision with root package name */
        private byte[] f16687k;

        /* renamed from: l, reason: collision with root package name */
        private byte[] f16688l;

        public d a() {
            return new d(this.f16677a, this.f16678b, this.f16679c, this.f16680d, this.f16681e, this.f16682f, this.f16683g, this.f16684h, this.f16685i, this.f16686j, this.f16687k, this.f16688l);
        }

        public b b(String str) {
            if (str == null || BluetoothAdapter.checkBluetoothAddress(str)) {
                this.f16678b = str;
                return this;
            }
            throw new IllegalArgumentException("invalid device address " + str);
        }

        public b c(String str) {
            this.f16677a = str;
            return this;
        }

        public b d(int i6, byte[] bArr) {
            if (bArr != null && i6 < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            this.f16686j = i6;
            this.f16687k = bArr;
            this.f16688l = null;
            return this;
        }

        public b e(int i6, byte[] bArr, byte[] bArr2) {
            if (bArr != null && i6 < 0) {
                throw new IllegalArgumentException("invalid manufacture id");
            }
            byte[] bArr3 = this.f16688l;
            if (bArr3 != null) {
                byte[] bArr4 = this.f16687k;
                if (bArr4 == null) {
                    throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
                }
                if (bArr4.length != bArr3.length) {
                    throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
                }
            }
            this.f16686j = i6;
            this.f16687k = bArr;
            this.f16688l = bArr2;
            return this;
        }

        public b f(ParcelUuid parcelUuid, byte[] bArr) {
            if (parcelUuid == null) {
                throw new IllegalArgumentException("serviceDataUuid is null");
            }
            this.f16683g = parcelUuid;
            this.f16684h = bArr;
            this.f16685i = null;
            return this;
        }

        public b g(ParcelUuid parcelUuid, byte[] bArr, byte[] bArr2) {
            if (parcelUuid == null) {
                throw new IllegalArgumentException("serviceDataUuid is null");
            }
            byte[] bArr3 = this.f16685i;
            if (bArr3 != null) {
                byte[] bArr4 = this.f16684h;
                if (bArr4 == null) {
                    throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
                }
                if (bArr4.length != bArr3.length) {
                    throw new IllegalArgumentException("size mismatch for service data and service data mask");
                }
            }
            this.f16683g = parcelUuid;
            this.f16684h = bArr;
            this.f16685i = bArr2;
            return this;
        }

        public b h(ParcelUuid parcelUuid) {
            this.f16681e = parcelUuid;
            this.f16682f = null;
            return this;
        }

        public b i(ParcelUuid parcelUuid, ParcelUuid parcelUuid2) {
            if (parcelUuid2 != null && parcelUuid == null) {
                throw new IllegalArgumentException("SolicitationUuid is null while SolicitationUuidMask is not null!");
            }
            this.f16681e = parcelUuid;
            this.f16682f = parcelUuid2;
            return this;
        }

        public b j(ParcelUuid parcelUuid) {
            this.f16679c = parcelUuid;
            this.f16680d = null;
            return this;
        }

        public b k(ParcelUuid parcelUuid, ParcelUuid parcelUuid2) {
            if (this.f16680d != null && this.f16679c == null) {
                throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
            }
            this.f16679c = parcelUuid;
            this.f16680d = parcelUuid2;
            return this;
        }
    }

    d(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, ParcelUuid parcelUuid4, ParcelUuid parcelUuid5, byte[] bArr, byte[] bArr2, int i6, byte[] bArr3, byte[] bArr4) {
        this.f16665m = str;
        this.f16667o = parcelUuid;
        this.f16668p = parcelUuid2;
        this.f16669q = parcelUuid3;
        this.f16670r = parcelUuid4;
        this.f16666n = str2;
        this.f16671s = parcelUuid5;
        this.f16672t = bArr;
        this.f16673u = bArr2;
        this.f16674v = i6;
        this.f16675w = bArr3;
        this.f16676x = bArr4;
    }

    private static boolean c(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2) {
            return (bArr == null || bArr2 == null || !Arrays.equals(bArr, bArr2)) ? false : true;
        }
        return true;
    }

    private static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    private static boolean o(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr3 == null || bArr3.length < bArr.length) {
            return false;
        }
        if (bArr2 == null) {
            for (int i6 = 0; i6 < bArr.length; i6++) {
                if (bArr3[i6] != bArr[i6]) {
                    return false;
                }
            }
            return true;
        }
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte b6 = bArr2[i7];
            if ((bArr3[i7] & b6) != (b6 & bArr[i7])) {
                return false;
            }
        }
        return true;
    }

    private static boolean p(ParcelUuid parcelUuid, ParcelUuid parcelUuid2, List list) {
        if (parcelUuid == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (q(parcelUuid.getUuid(), parcelUuid2 == null ? null : parcelUuid2.getUuid(), ((ParcelUuid) it.next()).getUuid())) {
                return true;
            }
        }
        return false;
    }

    private static boolean q(UUID uuid, UUID uuid2, UUID uuid3) {
        if (uuid2 == null) {
            return uuid.equals(uuid3);
        }
        if ((uuid.getLeastSignificantBits() & uuid2.getLeastSignificantBits()) != (uuid3.getLeastSignificantBits() & uuid2.getLeastSignificantBits())) {
            return false;
        }
        return (uuid.getMostSignificantBits() & uuid2.getMostSignificantBits()) == (uuid2.getMostSignificantBits() & uuid3.getMostSignificantBits());
    }

    private static boolean r(ParcelUuid parcelUuid, ParcelUuid parcelUuid2, List list) {
        if (parcelUuid == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (q(parcelUuid.getUuid(), parcelUuid2 == null ? null : parcelUuid2.getUuid(), ((ParcelUuid) it.next()).getUuid())) {
                return true;
            }
        }
        return false;
    }

    @Override // k4.r
    public boolean a(q qVar) {
        if (qVar == null) {
            return false;
        }
        String strB = qVar.b();
        String str = this.f16666n;
        if (str != null && !str.equals(strB)) {
            return false;
        }
        e eVarC = qVar.c();
        String str2 = this.f16665m;
        if (str2 != null && !str2.equals(qVar.a()) && (eVarC == null || !this.f16665m.equals(eVarC.a()))) {
            return false;
        }
        if (eVarC == null) {
            return this.f16667o == null && this.f16675w == null && this.f16672t == null;
        }
        ParcelUuid parcelUuid = this.f16667o;
        if (parcelUuid != null && !r(parcelUuid, this.f16668p, eVarC.e())) {
            return false;
        }
        ParcelUuid parcelUuid2 = this.f16669q;
        if (parcelUuid2 != null && !p(parcelUuid2, this.f16670r, eVarC.d())) {
            return false;
        }
        ParcelUuid parcelUuid3 = this.f16671s;
        if (parcelUuid3 != null && !o(this.f16672t, this.f16673u, eVarC.f(parcelUuid3))) {
            return false;
        }
        int i6 = this.f16674v;
        return i6 < 0 || o(this.f16675w, this.f16676x, eVarC.c(i6));
    }

    @Override // k4.r
    public boolean b() {
        return equals(f16664y);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return this.f16666n;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            d dVar = (d) obj;
            if (d(this.f16665m, dVar.f16665m) && d(this.f16666n, dVar.f16666n) && this.f16674v == dVar.f16674v && c(this.f16675w, dVar.f16675w) && c(this.f16676x, dVar.f16676x) && d(this.f16671s, dVar.f16671s) && c(this.f16672t, dVar.f16672t) && c(this.f16673u, dVar.f16673u) && d(this.f16667o, dVar.f16667o) && d(this.f16668p, dVar.f16668p) && d(this.f16669q, dVar.f16669q) && d(this.f16670r, dVar.f16670r)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.f16665m;
    }

    public byte[] g() {
        return this.f16675w;
    }

    public byte[] h() {
        return this.f16676x;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f16665m, this.f16666n, Integer.valueOf(this.f16674v), Integer.valueOf(Arrays.hashCode(this.f16675w)), Integer.valueOf(Arrays.hashCode(this.f16676x)), this.f16671s, Integer.valueOf(Arrays.hashCode(this.f16672t)), Integer.valueOf(Arrays.hashCode(this.f16673u)), this.f16667o, this.f16668p, this.f16669q, this.f16670r});
    }

    public int i() {
        return this.f16674v;
    }

    public byte[] j() {
        return this.f16672t;
    }

    public byte[] k() {
        return this.f16673u;
    }

    public ParcelUuid l() {
        return this.f16671s;
    }

    public ParcelUuid m() {
        return this.f16667o;
    }

    public ParcelUuid n() {
        return this.f16668p;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BluetoothLeScanFilter [mDeviceName=");
        sb.append(this.f16665m);
        sb.append(", ");
        sb.append(AbstractC1587b.d(this.f16666n));
        sb.append(", mUuid=");
        ParcelUuid parcelUuid = this.f16667o;
        sb.append(parcelUuid == null ? null : AbstractC1587b.g(parcelUuid.getUuid()));
        sb.append(", mUuidMask=");
        ParcelUuid parcelUuid2 = this.f16668p;
        sb.append(parcelUuid2 == null ? null : AbstractC1587b.g(parcelUuid2.getUuid()));
        sb.append(", mSolicitedUuid=");
        ParcelUuid parcelUuid3 = this.f16669q;
        sb.append(parcelUuid3 == null ? null : AbstractC1587b.g(parcelUuid3.getUuid()));
        sb.append(", mSolicitedUuidMask=");
        ParcelUuid parcelUuid4 = this.f16670r;
        sb.append(parcelUuid4 == null ? null : AbstractC1587b.g(parcelUuid4.getUuid()));
        sb.append(", mServiceDataUuid=");
        ParcelUuid parcelUuid5 = this.f16671s;
        sb.append(parcelUuid5 != null ? AbstractC1587b.g(parcelUuid5.getUuid()) : null);
        sb.append(", mServiceData=");
        sb.append(Arrays.toString(this.f16672t));
        sb.append(", mServiceDataMask=");
        sb.append(Arrays.toString(this.f16673u));
        sb.append(", mManufacturerId=");
        sb.append(this.f16674v);
        sb.append(", mManufacturerData=");
        sb.append(Arrays.toString(this.f16675w));
        sb.append(", mManufacturerDataMask=");
        sb.append(Arrays.toString(this.f16676x));
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f16665m == null ? 0 : 1);
        String str = this.f16665m;
        if (str != null) {
            parcel.writeString(str);
        }
        parcel.writeInt(this.f16666n == null ? 0 : 1);
        String str2 = this.f16666n;
        if (str2 != null) {
            parcel.writeString(str2);
        }
        parcel.writeInt(this.f16667o == null ? 0 : 1);
        ParcelUuid parcelUuid = this.f16667o;
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i6);
            parcel.writeInt(this.f16668p == null ? 0 : 1);
            ParcelUuid parcelUuid2 = this.f16668p;
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i6);
            }
        }
        parcel.writeInt(this.f16669q == null ? 0 : 1);
        ParcelUuid parcelUuid3 = this.f16669q;
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i6);
            parcel.writeInt(this.f16670r == null ? 0 : 1);
            ParcelUuid parcelUuid4 = this.f16670r;
            if (parcelUuid4 != null) {
                parcel.writeParcelable(parcelUuid4, i6);
            }
        }
        parcel.writeInt(this.f16671s == null ? 0 : 1);
        ParcelUuid parcelUuid5 = this.f16671s;
        if (parcelUuid5 != null) {
            parcel.writeParcelable(parcelUuid5, i6);
            parcel.writeInt(this.f16672t == null ? 0 : 1);
            byte[] bArr = this.f16672t;
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(this.f16672t);
                parcel.writeInt(this.f16673u == null ? 0 : 1);
                byte[] bArr2 = this.f16673u;
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(this.f16673u);
                }
            }
        }
        parcel.writeInt(this.f16674v);
        parcel.writeInt(this.f16675w == null ? 0 : 1);
        byte[] bArr3 = this.f16675w;
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(this.f16675w);
            parcel.writeInt(this.f16676x == null ? 0 : 1);
            byte[] bArr4 = this.f16676x;
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(this.f16676x);
            }
        }
    }
}
