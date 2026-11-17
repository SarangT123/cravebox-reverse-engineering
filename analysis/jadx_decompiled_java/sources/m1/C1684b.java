package m1;

import android.graphics.Bitmap;
import kotlin.jvm.internal.m;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1684b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1684b f16396a = new C1684b();

    private C1684b() {
    }

    public static final boolean a(InterfaceC1683a interfaceC1683a, AbstractC1951a abstractC1951a) {
        if (interfaceC1683a == null || abstractC1951a == null) {
            return false;
        }
        Object objV = abstractC1951a.V();
        m.e(objV, "get(...)");
        Bitmap bitmap = (Bitmap) objV;
        if (interfaceC1683a.a()) {
            bitmap.setHasAlpha(true);
        }
        interfaceC1683a.b(bitmap);
        return true;
    }
}
