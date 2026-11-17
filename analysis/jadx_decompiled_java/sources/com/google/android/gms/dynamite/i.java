package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i implements DynamiteModule.a {
    i() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0211a interfaceC0211a) {
        int iA;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iB = interfaceC0211a.b(context, str);
        bVar.f11428a = iB;
        int i6 = 1;
        int i7 = 0;
        if (iB != 0) {
            iA = interfaceC0211a.a(context, str, false);
            bVar.f11429b = iA;
        } else {
            iA = interfaceC0211a.a(context, str, true);
            bVar.f11429b = iA;
        }
        int i8 = bVar.f11428a;
        if (i8 == 0) {
            if (iA == 0) {
                i6 = 0;
            }
            bVar.f11430c = i6;
            return bVar;
        }
        i7 = i8;
        if (i7 >= iA) {
            i6 = -1;
        }
        bVar.f11430c = i6;
        return bVar;
    }
}
