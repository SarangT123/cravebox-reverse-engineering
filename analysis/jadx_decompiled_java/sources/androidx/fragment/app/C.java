package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.AbstractC0631g;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class C implements Parcelable {
    public static final Parcelable.Creator<C> CREATOR = new a();

    /* renamed from: m, reason: collision with root package name */
    final String f8753m;

    /* renamed from: n, reason: collision with root package name */
    final String f8754n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f8755o;

    /* renamed from: p, reason: collision with root package name */
    final int f8756p;

    /* renamed from: q, reason: collision with root package name */
    final int f8757q;

    /* renamed from: r, reason: collision with root package name */
    final String f8758r;

    /* renamed from: s, reason: collision with root package name */
    final boolean f8759s;

    /* renamed from: t, reason: collision with root package name */
    final boolean f8760t;

    /* renamed from: u, reason: collision with root package name */
    final boolean f8761u;

    /* renamed from: v, reason: collision with root package name */
    final Bundle f8762v;

    /* renamed from: w, reason: collision with root package name */
    final boolean f8763w;

    /* renamed from: x, reason: collision with root package name */
    final int f8764x;

    /* renamed from: y, reason: collision with root package name */
    Bundle f8765y;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C createFromParcel(Parcel parcel) {
            return new C(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C[] newArray(int i6) {
            return new C[i6];
        }
    }

    C(Fragment fragment) {
        this.f8753m = fragment.getClass().getName();
        this.f8754n = fragment.mWho;
        this.f8755o = fragment.mFromLayout;
        this.f8756p = fragment.mFragmentId;
        this.f8757q = fragment.mContainerId;
        this.f8758r = fragment.mTag;
        this.f8759s = fragment.mRetainInstance;
        this.f8760t = fragment.mRemoving;
        this.f8761u = fragment.mDetached;
        this.f8762v = fragment.mArguments;
        this.f8763w = fragment.mHidden;
        this.f8764x = fragment.mMaxState.ordinal();
    }

    Fragment a(o oVar, ClassLoader classLoader) {
        Fragment fragmentA = oVar.a(classLoader, this.f8753m);
        Bundle bundle = this.f8762v;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentA.setArguments(this.f8762v);
        fragmentA.mWho = this.f8754n;
        fragmentA.mFromLayout = this.f8755o;
        fragmentA.mRestored = true;
        fragmentA.mFragmentId = this.f8756p;
        fragmentA.mContainerId = this.f8757q;
        fragmentA.mTag = this.f8758r;
        fragmentA.mRetainInstance = this.f8759s;
        fragmentA.mRemoving = this.f8760t;
        fragmentA.mDetached = this.f8761u;
        fragmentA.mHidden = this.f8763w;
        fragmentA.mMaxState = AbstractC0631g.b.values()[this.f8764x];
        Bundle bundle2 = this.f8765y;
        if (bundle2 != null) {
            fragmentA.mSavedFragmentState = bundle2;
            return fragmentA;
        }
        fragmentA.mSavedFragmentState = new Bundle();
        return fragmentA;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb.append("FragmentState{");
        sb.append(this.f8753m);
        sb.append(" (");
        sb.append(this.f8754n);
        sb.append(")}:");
        if (this.f8755o) {
            sb.append(" fromLayout");
        }
        if (this.f8757q != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f8757q));
        }
        String str = this.f8758r;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f8758r);
        }
        if (this.f8759s) {
            sb.append(" retainInstance");
        }
        if (this.f8760t) {
            sb.append(" removing");
        }
        if (this.f8761u) {
            sb.append(" detached");
        }
        if (this.f8763w) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeString(this.f8753m);
        parcel.writeString(this.f8754n);
        parcel.writeInt(this.f8755o ? 1 : 0);
        parcel.writeInt(this.f8756p);
        parcel.writeInt(this.f8757q);
        parcel.writeString(this.f8758r);
        parcel.writeInt(this.f8759s ? 1 : 0);
        parcel.writeInt(this.f8760t ? 1 : 0);
        parcel.writeInt(this.f8761u ? 1 : 0);
        parcel.writeBundle(this.f8762v);
        parcel.writeInt(this.f8763w ? 1 : 0);
        parcel.writeBundle(this.f8765y);
        parcel.writeInt(this.f8764x);
    }

    C(Parcel parcel) {
        this.f8753m = parcel.readString();
        this.f8754n = parcel.readString();
        this.f8755o = parcel.readInt() != 0;
        this.f8756p = parcel.readInt();
        this.f8757q = parcel.readInt();
        this.f8758r = parcel.readString();
        this.f8759s = parcel.readInt() != 0;
        this.f8760t = parcel.readInt() != 0;
        this.f8761u = parcel.readInt() != 0;
        this.f8762v = parcel.readBundle();
        this.f8763w = parcel.readInt() != 0;
        this.f8765y = parcel.readBundle();
        this.f8764x = parcel.readInt();
    }
}
