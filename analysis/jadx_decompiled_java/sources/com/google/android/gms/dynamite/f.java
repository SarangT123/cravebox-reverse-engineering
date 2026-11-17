package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f implements DynamiteModule.a {
    f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0211a interfaceC0211a) {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0211a.b(context, str);
        bVar.f11428a = iB;
        if (iB != 0) {
            bVar.f11430c = -1;
            return bVar;
        }
        int iA = interfaceC0211a.a(context, str, true);
        bVar.f11429b = iA;
        if (iA != 0) {
            bVar.f11430c = 1;
        }
        return bVar;
    }
}
