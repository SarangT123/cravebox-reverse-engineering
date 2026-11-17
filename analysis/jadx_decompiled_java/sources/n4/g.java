package n4;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* renamed from: m, reason: collision with root package name */
    private int f16695m;

    /* renamed from: n, reason: collision with root package name */
    private int f16696n;

    /* renamed from: o, reason: collision with root package name */
    private long f16697o;

    /* renamed from: p, reason: collision with root package name */
    private int f16698p;

    /* renamed from: q, reason: collision with root package name */
    private int f16699q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f16700r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f16701s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public g[] newArray(int i6) {
            return new g[i6];
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f16702a = 0;

        /* renamed from: b, reason: collision with root package name */
        private int f16703b = 1;

        /* renamed from: c, reason: collision with root package name */
        private long f16704c = 0;

        /* renamed from: d, reason: collision with root package name */
        private int f16705d = 1;

        /* renamed from: e, reason: collision with root package name */
        private int f16706e = 3;

        /* renamed from: f, reason: collision with root package name */
        private boolean f16707f = true;

        /* renamed from: g, reason: collision with root package name */
        private boolean f16708g = true;

        private static boolean b(int i6) {
            return i6 == 1 || i6 == 2 || i6 == 4 || i6 == 6;
        }

        public g a() {
            return new g(this.f16702a, this.f16703b, this.f16704c, this.f16705d, this.f16706e, this.f16707f, this.f16708g);
        }

        public b c(int i6) {
            if (b(i6)) {
                this.f16703b = i6;
                return this;
            }
            throw new IllegalArgumentException("invalid callback type - " + i6);
        }

        public b d(boolean z6) {
            this.f16707f = z6;
            return this;
        }

        public b e(int i6) {
            if (i6 >= -1 && i6 <= 2) {
                this.f16702a = i6;
                return this;
            }
            throw new IllegalArgumentException("invalid scan mode " + i6);
        }
    }

    g(int i6, int i7, long j6, int i8, int i9, boolean z6, boolean z7) {
        this.f16695m = i6;
        this.f16696n = i7;
        this.f16697o = j6;
        this.f16699q = i9;
        this.f16698p = i8;
        this.f16700r = z6;
        this.f16701s = z7;
    }

    public g a(int i6) {
        return new g(this.f16695m, i6, this.f16697o, this.f16698p, this.f16699q, this.f16700r, this.f16701s);
    }

    public int b() {
        return this.f16696n;
    }

    public boolean c() {
        return this.f16700r;
    }

    public int d() {
        return this.f16698p;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f16699q;
    }

    public long f() {
        return this.f16697o;
    }

    public int g() {
        return this.f16695m;
    }

    public boolean h() {
        return this.f16701s;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f16695m);
        parcel.writeInt(this.f16696n);
        parcel.writeLong(this.f16697o);
        parcel.writeInt(this.f16698p);
        parcel.writeInt(this.f16699q);
        parcel.writeInt(this.f16700r ? 1 : 0);
        parcel.writeInt(this.f16701s ? 1 : 0);
    }

    g(Parcel parcel) {
        this.f16695m = parcel.readInt();
        this.f16696n = parcel.readInt();
        this.f16697o = parcel.readLong();
        this.f16698p = parcel.readInt();
        this.f16699q = parcel.readInt();
        this.f16700r = parcel.readInt() != 0;
        this.f16701s = parcel.readInt() != 0;
    }
}
