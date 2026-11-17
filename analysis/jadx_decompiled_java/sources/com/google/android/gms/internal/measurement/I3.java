package com.google.android.gms.internal.measurement;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I3 extends AbstractC0933c4 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f11517a;

    /* renamed from: b, reason: collision with root package name */
    private final C2.k f11518b;

    I3(Context context, C2.k kVar) {
        this.f11517a = context;
        this.f11518b = kVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0933c4
    final Context a() {
        return this.f11517a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0933c4
    final C2.k b() {
        return this.f11518b;
    }

    public final boolean equals(Object obj) {
        C2.k kVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0933c4) {
            AbstractC0933c4 abstractC0933c4 = (AbstractC0933c4) obj;
            if (this.f11517a.equals(abstractC0933c4.a()) && ((kVar = this.f11518b) != null ? kVar.equals(abstractC0933c4.b()) : abstractC0933c4.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f11517a.hashCode() ^ 1000003;
        C2.k kVar = this.f11518b;
        return (iHashCode * 1000003) ^ (kVar == null ? 0 : kVar.hashCode());
    }

    public final String toString() {
        String string = this.f11517a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f11518b);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb.append("FlagsContext{context=");
        sb.append(string);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
