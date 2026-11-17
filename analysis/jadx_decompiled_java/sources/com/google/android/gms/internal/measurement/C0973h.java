package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0973h implements InterfaceC1048q {

    /* renamed from: m, reason: collision with root package name */
    private final InterfaceC1048q f11920m;

    /* renamed from: n, reason: collision with root package name */
    private final String f11921n;

    public C0973h(String str) {
        this.f11920m = InterfaceC1048q.f12131b;
        this.f11921n = str;
    }

    public final InterfaceC1048q a() {
        return this.f11920m;
    }

    public final String b() {
        return this.f11921n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        throw new IllegalStateException("Control is not a boolean");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0973h)) {
            return false;
        }
        C0973h c0973h = (C0973h) obj;
        return this.f11921n.equals(c0973h.f11921n) && this.f11920m.equals(c0973h.f11920m);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        return (this.f11921n.hashCode() * 31) + this.f11920m.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        return new C0973h(this.f11921n, this.f11920m.m());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C0973h(String str, InterfaceC1048q interfaceC1048q) {
        this.f11920m = interfaceC1048q;
        this.f11921n = str;
    }
}
