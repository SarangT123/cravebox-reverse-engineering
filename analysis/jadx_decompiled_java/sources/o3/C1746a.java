package o3;

import Q2.z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1746a {

    /* renamed from: a, reason: collision with root package name */
    private final Class f16739a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f16740b;

    public C1746a(Class cls, Object obj) {
        this.f16739a = (Class) z.b(cls);
        this.f16740b = z.b(obj);
    }

    public Object a() {
        return this.f16740b;
    }

    public Class b() {
        return this.f16739a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f16739a, this.f16740b);
    }
}
