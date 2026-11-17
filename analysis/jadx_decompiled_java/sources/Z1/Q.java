package Z1;

import android.content.Context;
import j2.BinderC1597b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Q {

    /* renamed from: a, reason: collision with root package name */
    private final String f6012a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f6013b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f6014c;

    /* synthetic */ Q(String str, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, byte[] bArr) {
        this.f6012a = str;
        this.f6013b = z6;
        this.f6014c = z9;
    }

    final boolean a() {
        return this.f6014c;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.os.IBinder, j2.a] */
    final J b(Context context) {
        return new J(this.f6012a, this.f6013b, false, BinderC1597b.e0(context), false, true, false);
    }
}
