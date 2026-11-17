package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0613c implements Parcelable {
    public static final Parcelable.Creator<C0613c> CREATOR = new a();

    /* renamed from: m, reason: collision with root package name */
    final List f8925m;

    /* renamed from: n, reason: collision with root package name */
    final List f8926n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.c$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0613c createFromParcel(Parcel parcel) {
            return new C0613c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0613c[] newArray(int i6) {
            return new C0613c[i6];
        }
    }

    C0613c(Parcel parcel) {
        this.f8925m = parcel.createStringArrayList();
        this.f8926n = parcel.createTypedArrayList(C0612b.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeStringList(this.f8925m);
        parcel.writeTypedList(this.f8926n);
    }
}
