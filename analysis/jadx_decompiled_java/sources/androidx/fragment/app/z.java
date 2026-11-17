package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.x;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class z implements Parcelable {
    public static final Parcelable.Creator<z> CREATOR = new a();

    /* renamed from: m, reason: collision with root package name */
    ArrayList f9081m;

    /* renamed from: n, reason: collision with root package name */
    ArrayList f9082n;

    /* renamed from: o, reason: collision with root package name */
    C0612b[] f9083o;

    /* renamed from: p, reason: collision with root package name */
    int f9084p;

    /* renamed from: q, reason: collision with root package name */
    String f9085q;

    /* renamed from: r, reason: collision with root package name */
    ArrayList f9086r;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f9087s;

    /* renamed from: t, reason: collision with root package name */
    ArrayList f9088t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public z createFromParcel(Parcel parcel) {
            return new z(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public z[] newArray(int i6) {
            return new z[i6];
        }
    }

    public z() {
        this.f9085q = null;
        this.f9086r = new ArrayList();
        this.f9087s = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f9081m);
        parcel.writeStringList(this.f9082n);
        parcel.writeTypedArray(this.f9083o, i6);
        parcel.writeInt(this.f9084p);
        parcel.writeString(this.f9085q);
        parcel.writeStringList(this.f9086r);
        parcel.writeTypedList(this.f9087s);
        parcel.writeTypedList(this.f9088t);
    }

    public z(Parcel parcel) {
        this.f9085q = null;
        this.f9086r = new ArrayList();
        this.f9087s = new ArrayList();
        this.f9081m = parcel.createStringArrayList();
        this.f9082n = parcel.createStringArrayList();
        this.f9083o = (C0612b[]) parcel.createTypedArray(C0612b.CREATOR);
        this.f9084p = parcel.readInt();
        this.f9085q = parcel.readString();
        this.f9086r = parcel.createStringArrayList();
        this.f9087s = parcel.createTypedArrayList(C0613c.CREATOR);
        this.f9088t = parcel.createTypedArrayList(x.k.CREATOR);
    }
}
