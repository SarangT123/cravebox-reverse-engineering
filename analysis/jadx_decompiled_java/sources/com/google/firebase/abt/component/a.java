package com.google.firebase.abt.component;

import E2.b;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Map f13513a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Context f13514b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1868b f13515c;

    protected a(Context context, InterfaceC1868b interfaceC1868b) {
        this.f13514b = context;
        this.f13515c = interfaceC1868b;
    }

    protected b a(String str) {
        return new b(this.f13514b, this.f13515c, str);
    }

    public synchronized b b(String str) {
        try {
            if (!this.f13513a.containsKey(str)) {
                this.f13513a.put(str, a(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (b) this.f13513a.get(str);
    }
}
