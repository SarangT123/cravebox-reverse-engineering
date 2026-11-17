package w;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2014a implements Parcelable {

    /* renamed from: m, reason: collision with root package name */
    private final Parcelable f17637m;

    /* renamed from: n, reason: collision with root package name */
    public static final AbstractC2014a f17636n = new C0265a();
    public static final Parcelable.Creator<AbstractC2014a> CREATOR = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: w.a$a, reason: collision with other inner class name */
    static class C0265a extends AbstractC2014a {
        C0265a() {
            super((C0265a) null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: w.a$b */
    static class b implements Parcelable.ClassLoaderCreator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2014a createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2014a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return AbstractC2014a.f17636n;
            }
            throw new IllegalStateException("superState must be null");
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC2014a[] newArray(int i6) {
            return new AbstractC2014a[i6];
        }
    }

    /* synthetic */ AbstractC2014a(C0265a c0265a) {
        this();
    }

    public final Parcelable a() {
        return this.f17637m;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f17637m, i6);
    }

    private AbstractC2014a() {
        this.f17637m = null;
    }

    protected AbstractC2014a(Parcelable parcelable) {
        if (parcelable != null) {
            this.f17637m = parcelable == f17636n ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    protected AbstractC2014a(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f17637m = parcelable == null ? f17636n : parcelable;
    }
}
