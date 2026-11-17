package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.facebook.react.uimanager.events.PointerEventHelper;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class a extends VersionedParcel {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f9369d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f9370e;

    /* renamed from: f, reason: collision with root package name */
    private final int f9371f;

    /* renamed from: g, reason: collision with root package name */
    private final int f9372g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9373h;

    /* renamed from: i, reason: collision with root package name */
    private int f9374i;

    /* renamed from: j, reason: collision with root package name */
    private int f9375j;

    /* renamed from: k, reason: collision with root package name */
    private int f9376k;

    a(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), PointerEventHelper.POINTER_TYPE_UNKNOWN, new C1679a(), new C1679a(), new C1679a());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f9370e.writeInt(-1);
        } else {
            this.f9370e.writeInt(bArr.length);
            this.f9370e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f9370e, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void E(int i6) {
        this.f9370e.writeInt(i6);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void G(Parcelable parcelable) {
        this.f9370e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void I(String str) {
        this.f9370e.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void a() {
        int i6 = this.f9374i;
        if (i6 >= 0) {
            int i7 = this.f9369d.get(i6);
            int iDataPosition = this.f9370e.dataPosition();
            this.f9370e.setDataPosition(i7);
            this.f9370e.writeInt(iDataPosition - i7);
            this.f9370e.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel b() {
        Parcel parcel = this.f9370e;
        int iDataPosition = parcel.dataPosition();
        int i6 = this.f9375j;
        if (i6 == this.f9371f) {
            i6 = this.f9372g;
        }
        return new a(parcel, iDataPosition, i6, this.f9373h + "  ", this.f9366a, this.f9367b, this.f9368c);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean g() {
        return this.f9370e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] i() {
        int i6 = this.f9370e.readInt();
        if (i6 < 0) {
            return null;
        }
        byte[] bArr = new byte[i6];
        this.f9370e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f9370e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean m(int i6) {
        while (this.f9375j < this.f9372g) {
            int i7 = this.f9376k;
            if (i7 == i6) {
                return true;
            }
            if (String.valueOf(i7).compareTo(String.valueOf(i6)) > 0) {
                return false;
            }
            this.f9370e.setDataPosition(this.f9375j);
            int i8 = this.f9370e.readInt();
            this.f9376k = this.f9370e.readInt();
            this.f9375j += i8;
        }
        return this.f9376k == i6;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int o() {
        return this.f9370e.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Parcelable q() {
        return this.f9370e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String s() {
        return this.f9370e.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void w(int i6) {
        a();
        this.f9374i = i6;
        this.f9369d.put(i6, this.f9370e.dataPosition());
        E(0);
        E(i6);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void y(boolean z6) {
        this.f9370e.writeInt(z6 ? 1 : 0);
    }

    private a(Parcel parcel, int i6, int i7, String str, C1679a c1679a, C1679a c1679a2, C1679a c1679a3) {
        super(c1679a, c1679a2, c1679a3);
        this.f9369d = new SparseIntArray();
        this.f9374i = -1;
        this.f9376k = -1;
        this.f9370e = parcel;
        this.f9371f = i6;
        this.f9372g = i7;
        this.f9375j = i6;
        this.f9373h = str;
    }
}
