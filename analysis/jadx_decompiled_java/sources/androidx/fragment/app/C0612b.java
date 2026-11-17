package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.F;
import androidx.lifecycle.AbstractC0631g;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0612b implements Parcelable {
    public static final Parcelable.Creator<C0612b> CREATOR = new a();

    /* renamed from: m, reason: collision with root package name */
    final int[] f8911m;

    /* renamed from: n, reason: collision with root package name */
    final ArrayList f8912n;

    /* renamed from: o, reason: collision with root package name */
    final int[] f8913o;

    /* renamed from: p, reason: collision with root package name */
    final int[] f8914p;

    /* renamed from: q, reason: collision with root package name */
    final int f8915q;

    /* renamed from: r, reason: collision with root package name */
    final String f8916r;

    /* renamed from: s, reason: collision with root package name */
    final int f8917s;

    /* renamed from: t, reason: collision with root package name */
    final int f8918t;

    /* renamed from: u, reason: collision with root package name */
    final CharSequence f8919u;

    /* renamed from: v, reason: collision with root package name */
    final int f8920v;

    /* renamed from: w, reason: collision with root package name */
    final CharSequence f8921w;

    /* renamed from: x, reason: collision with root package name */
    final ArrayList f8922x;

    /* renamed from: y, reason: collision with root package name */
    final ArrayList f8923y;

    /* renamed from: z, reason: collision with root package name */
    final boolean f8924z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.b$a */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0612b createFromParcel(Parcel parcel) {
            return new C0612b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0612b[] newArray(int i6) {
            return new C0612b[i6];
        }
    }

    C0612b(C0611a c0611a) {
        int size = c0611a.f8780c.size();
        this.f8911m = new int[size * 6];
        if (!c0611a.f8786i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f8912n = new ArrayList(size);
        this.f8913o = new int[size];
        this.f8914p = new int[size];
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            F.a aVar = (F.a) c0611a.f8780c.get(i7);
            int i8 = i6 + 1;
            this.f8911m[i6] = aVar.f8797a;
            ArrayList arrayList = this.f8912n;
            Fragment fragment = aVar.f8798b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f8911m;
            iArr[i8] = aVar.f8799c ? 1 : 0;
            iArr[i6 + 2] = aVar.f8800d;
            iArr[i6 + 3] = aVar.f8801e;
            int i9 = i6 + 5;
            iArr[i6 + 4] = aVar.f8802f;
            i6 += 6;
            iArr[i9] = aVar.f8803g;
            this.f8913o[i7] = aVar.f8804h.ordinal();
            this.f8914p[i7] = aVar.f8805i.ordinal();
        }
        this.f8915q = c0611a.f8785h;
        this.f8916r = c0611a.f8788k;
        this.f8917s = c0611a.f8909v;
        this.f8918t = c0611a.f8789l;
        this.f8919u = c0611a.f8790m;
        this.f8920v = c0611a.f8791n;
        this.f8921w = c0611a.f8792o;
        this.f8922x = c0611a.f8793p;
        this.f8923y = c0611a.f8794q;
        this.f8924z = c0611a.f8795r;
    }

    private void a(C0611a c0611a) {
        int i6 = 0;
        int i7 = 0;
        while (true) {
            boolean z6 = true;
            if (i6 >= this.f8911m.length) {
                c0611a.f8785h = this.f8915q;
                c0611a.f8788k = this.f8916r;
                c0611a.f8786i = true;
                c0611a.f8789l = this.f8918t;
                c0611a.f8790m = this.f8919u;
                c0611a.f8791n = this.f8920v;
                c0611a.f8792o = this.f8921w;
                c0611a.f8793p = this.f8922x;
                c0611a.f8794q = this.f8923y;
                c0611a.f8795r = this.f8924z;
                return;
            }
            F.a aVar = new F.a();
            int i8 = i6 + 1;
            aVar.f8797a = this.f8911m[i6];
            if (x.H0(2)) {
                Log.v("FragmentManager", "Instantiate " + c0611a + " op #" + i7 + " base fragment #" + this.f8911m[i8]);
            }
            aVar.f8804h = AbstractC0631g.b.values()[this.f8913o[i7]];
            aVar.f8805i = AbstractC0631g.b.values()[this.f8914p[i7]];
            int[] iArr = this.f8911m;
            int i9 = i6 + 2;
            if (iArr[i8] == 0) {
                z6 = false;
            }
            aVar.f8799c = z6;
            int i10 = iArr[i9];
            aVar.f8800d = i10;
            int i11 = iArr[i6 + 3];
            aVar.f8801e = i11;
            int i12 = i6 + 5;
            int i13 = iArr[i6 + 4];
            aVar.f8802f = i13;
            i6 += 6;
            int i14 = iArr[i12];
            aVar.f8803g = i14;
            c0611a.f8781d = i10;
            c0611a.f8782e = i11;
            c0611a.f8783f = i13;
            c0611a.f8784g = i14;
            c0611a.e(aVar);
            i7++;
        }
    }

    public C0611a b(x xVar) {
        C0611a c0611a = new C0611a(xVar);
        a(c0611a);
        c0611a.f8909v = this.f8917s;
        for (int i6 = 0; i6 < this.f8912n.size(); i6++) {
            String str = (String) this.f8912n.get(i6);
            if (str != null) {
                ((F.a) c0611a.f8780c.get(i6)).f8798b = xVar.f0(str);
            }
        }
        c0611a.n(1);
        return c0611a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeIntArray(this.f8911m);
        parcel.writeStringList(this.f8912n);
        parcel.writeIntArray(this.f8913o);
        parcel.writeIntArray(this.f8914p);
        parcel.writeInt(this.f8915q);
        parcel.writeString(this.f8916r);
        parcel.writeInt(this.f8917s);
        parcel.writeInt(this.f8918t);
        TextUtils.writeToParcel(this.f8919u, parcel, 0);
        parcel.writeInt(this.f8920v);
        TextUtils.writeToParcel(this.f8921w, parcel, 0);
        parcel.writeStringList(this.f8922x);
        parcel.writeStringList(this.f8923y);
        parcel.writeInt(this.f8924z ? 1 : 0);
    }

    C0612b(Parcel parcel) {
        this.f8911m = parcel.createIntArray();
        this.f8912n = parcel.createStringArrayList();
        this.f8913o = parcel.createIntArray();
        this.f8914p = parcel.createIntArray();
        this.f8915q = parcel.readInt();
        this.f8916r = parcel.readString();
        this.f8917s = parcel.readInt();
        this.f8918t = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f8919u = (CharSequence) creator.createFromParcel(parcel);
        this.f8920v = parcel.readInt();
        this.f8921w = (CharSequence) creator.createFromParcel(parcel);
        this.f8922x = parcel.createStringArrayList();
        this.f8923y = parcel.createStringArrayList();
        this.f8924z = parcel.readInt() != 0;
    }
}
