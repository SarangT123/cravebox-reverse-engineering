package n1;

import android.graphics.drawable.Drawable;
import d1.InterfaceC1374a;
import e1.InterfaceC1429d;
import e1.InterfaceC1431f;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1721a implements InterfaceC1374a {
    @Override // d1.InterfaceC1374a
    public Drawable a(InterfaceC1429d image) {
        m.f(image, "image");
        InterfaceC1431f interfaceC1431f = image instanceof InterfaceC1431f ? (InterfaceC1431f) image : null;
        if (interfaceC1431f != null) {
            return interfaceC1431f.G();
        }
        return null;
    }

    @Override // d1.InterfaceC1374a
    public boolean b(InterfaceC1429d image) {
        m.f(image, "image");
        return image instanceof InterfaceC1431f;
    }
}
