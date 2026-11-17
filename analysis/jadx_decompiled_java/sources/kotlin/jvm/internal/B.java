package kotlin.jvm.internal;

import com.facebook.react.uimanager.events.PointerEventHelper;
import k5.InterfaceC1643c;
import k5.InterfaceC1644d;
import k5.InterfaceC1645e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    private static final C f16153a;

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC1643c[] f16154b;

    static {
        C c6 = null;
        try {
            c6 = (C) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c6 == null) {
            c6 = new C();
        }
        f16153a = c6;
        f16154b = new InterfaceC1643c[0];
    }

    public static InterfaceC1645e a(j jVar) {
        return f16153a.a(jVar);
    }

    public static InterfaceC1643c b(Class cls) {
        return f16153a.b(cls);
    }

    public static InterfaceC1644d c(Class cls) {
        return f16153a.c(cls, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public static k5.f d(o oVar) {
        return f16153a.d(oVar);
    }

    public static k5.g e(s sVar) {
        return f16153a.e(sVar);
    }

    public static k5.i f(u uVar) {
        return f16153a.f(uVar);
    }

    public static String g(i iVar) {
        return f16153a.g(iVar);
    }

    public static String h(n nVar) {
        return f16153a.h(nVar);
    }
}
