package Y1;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends AbstractC1375a {
    public static final Parcelable.Creator<a> CREATOR = new d();

    /* renamed from: m, reason: collision with root package name */
    final Intent f5531m;

    public a(Intent intent) {
        this.f5531m = intent;
    }

    public Intent d() {
        return this.f5531m;
    }

    public String e() {
        String stringExtra = this.f5531m.getStringExtra("google.message_id");
        return stringExtra == null ? this.f5531m.getStringExtra("message_id") : stringExtra;
    }

    final Integer f() {
        if (this.f5531m.hasExtra("google.product_id")) {
            return Integer.valueOf(this.f5531m.getIntExtra("google.product_id", 0));
        }
        return null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.p(parcel, 1, this.f5531m, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
