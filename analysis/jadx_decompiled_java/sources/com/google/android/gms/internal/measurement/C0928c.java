package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0928c {

    /* renamed from: a, reason: collision with root package name */
    private C0919b f11862a;

    /* renamed from: b, reason: collision with root package name */
    private C0919b f11863b;

    /* renamed from: c, reason: collision with root package name */
    private final List f11864c;

    public C0928c() {
        this.f11862a = new C0919b(PointerEventHelper.POINTER_TYPE_UNKNOWN, 0L, null);
        this.f11863b = new C0919b(PointerEventHelper.POINTER_TYPE_UNKNOWN, 0L, null);
        this.f11864c = new ArrayList();
    }

    public final C0919b a() {
        return this.f11862a;
    }

    public final void b(C0919b c0919b) {
        this.f11862a = c0919b;
        this.f11863b = c0919b.clone();
        this.f11864c.clear();
    }

    public final C0919b c() {
        return this.f11863b;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C0928c c0928c = new C0928c(this.f11862a.clone());
        Iterator it = this.f11864c.iterator();
        while (it.hasNext()) {
            c0928c.f11864c.add(((C0919b) it.next()).clone());
        }
        return c0928c;
    }

    public final void d(C0919b c0919b) {
        this.f11863b = c0919b;
    }

    public final void e(String str, long j6, Map map) {
        HashMap map2 = new HashMap();
        for (String str2 : map.keySet()) {
            map2.put(str2, C0919b.h(str2, this.f11862a.e(str2), map.get(str2)));
        }
        this.f11864c.add(new C0919b(str, j6, map2));
    }

    public final List f() {
        return this.f11864c;
    }

    public C0928c(C0919b c0919b) {
        this.f11862a = c0919b;
        this.f11863b = c0919b.clone();
        this.f11864c = new ArrayList();
    }
}
