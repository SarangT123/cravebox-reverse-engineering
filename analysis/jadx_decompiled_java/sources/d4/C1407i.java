package d4;

import android.content.ContentResolver;
import android.content.Context;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1407i implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15163a;

    public C1407i(Z.a aVar) {
        this.f15163a = aVar;
    }

    public static C1407i a(Z.a aVar) {
        return new C1407i(aVar);
    }

    public static ContentResolver c(Context context) {
        return (ContentResolver) Y.e.d(InterfaceC1399a.c.h(context));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentResolver get() {
        return c((Context) this.f15163a.get());
    }
}
