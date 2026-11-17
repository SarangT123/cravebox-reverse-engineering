package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a implements DynamiteModule.a {
    a() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0211a interfaceC0211a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0211a.b(context, str);
        bVar.f11428a = iB;
        bVar.f11430c = iB != 0 ? -1 : 0;
        return bVar;
    }
}
