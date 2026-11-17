package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements Parcelable {

    /* renamed from: m, reason: collision with root package name */
    private final IntentSender f6649m;

    /* renamed from: n, reason: collision with root package name */
    private final Intent f6650n;

    /* renamed from: o, reason: collision with root package name */
    private final int f6651o;

    /* renamed from: p, reason: collision with root package name */
    private final int f6652p;

    /* renamed from: q, reason: collision with root package name */
    public static final c f6648q = new c(null);
    public static final Parcelable.Creator<e> CREATOR = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final IntentSender f6653a;

        /* renamed from: b, reason: collision with root package name */
        private Intent f6654b;

        /* renamed from: c, reason: collision with root package name */
        private int f6655c;

        /* renamed from: d, reason: collision with root package name */
        private int f6656d;

        public a(IntentSender intentSender) {
            m.f(intentSender, "intentSender");
            this.f6653a = intentSender;
        }

        public final e a() {
            return new e(this.f6653a, this.f6654b, this.f6655c, this.f6656d);
        }

        public final a b(Intent intent) {
            this.f6654b = intent;
            return this;
        }

        public final a c(int i6, int i7) {
            this.f6656d = i6;
            this.f6655c = i7;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e createFromParcel(Parcel inParcel) {
            m.f(inParcel, "inParcel");
            return new e(inParcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public e[] newArray(int i6) {
            return new e[i6];
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public e(IntentSender intentSender, Intent intent, int i6, int i7) {
        m.f(intentSender, "intentSender");
        this.f6649m = intentSender;
        this.f6650n = intent;
        this.f6651o = i6;
        this.f6652p = i7;
    }

    public final Intent a() {
        return this.f6650n;
    }

    public final int b() {
        return this.f6651o;
    }

    public final int c() {
        return this.f6652p;
    }

    public final IntentSender d() {
        return this.f6649m;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i6) {
        m.f(dest, "dest");
        dest.writeParcelable(this.f6649m, i6);
        dest.writeParcelable(this.f6650n, i6);
        dest.writeInt(this.f6651o);
        dest.writeInt(this.f6652p);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Parcel parcel) {
        m.f(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
        m.c(parcelable);
        this((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
    }
}
