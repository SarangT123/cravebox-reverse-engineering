package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S1 {

    /* renamed from: a, reason: collision with root package name */
    public final S1 f11739a;

    /* renamed from: b, reason: collision with root package name */
    final C1111y f11740b;

    /* renamed from: c, reason: collision with root package name */
    final Map f11741c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    final Map f11742d = new HashMap();

    public S1(S1 s12, C1111y c1111y) {
        this.f11739a = s12;
        this.f11740b = c1111y;
    }

    public final InterfaceC1048q a(InterfaceC1048q interfaceC1048q) {
        return this.f11740b.b(this, interfaceC1048q);
    }

    public final InterfaceC1048q b(C0955f c0955f) {
        InterfaceC1048q interfaceC1048qB = InterfaceC1048q.f12131b;
        Iterator itV = c0955f.v();
        while (itV.hasNext()) {
            interfaceC1048qB = this.f11740b.b(this, c0955f.y(((Integer) itV.next()).intValue()));
            if (interfaceC1048qB instanceof C0973h) {
                break;
            }
        }
        return interfaceC1048qB;
    }

    public final S1 c() {
        return new S1(this, this.f11740b);
    }

    public final boolean d(String str) {
        if (this.f11741c.containsKey(str)) {
            return true;
        }
        S1 s12 = this.f11739a;
        if (s12 != null) {
            return s12.d(str);
        }
        return false;
    }

    public final void e(String str, InterfaceC1048q interfaceC1048q) {
        S1 s12;
        Map map = this.f11741c;
        if (!map.containsKey(str) && (s12 = this.f11739a) != null && s12.d(str)) {
            s12.e(str, interfaceC1048q);
        } else {
            if (this.f11742d.containsKey(str)) {
                return;
            }
            if (interfaceC1048q == null) {
                map.remove(str);
            } else {
                map.put(str, interfaceC1048q);
            }
        }
    }

    public final void f(String str, InterfaceC1048q interfaceC1048q) {
        if (this.f11742d.containsKey(str)) {
            return;
        }
        if (interfaceC1048q == null) {
            this.f11741c.remove(str);
        } else {
            this.f11741c.put(str, interfaceC1048q);
        }
    }

    public final void g(String str, InterfaceC1048q interfaceC1048q) {
        f(str, interfaceC1048q);
        this.f11742d.put(str, Boolean.TRUE);
    }

    public final InterfaceC1048q h(String str) {
        Map map = this.f11741c;
        if (map.containsKey(str)) {
            return (InterfaceC1048q) map.get(str);
        }
        S1 s12 = this.f11739a;
        if (s12 != null) {
            return s12.h(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }
}
