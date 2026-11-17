package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class w {
    private static androidx.core.os.g a(androidx.core.os.g gVar, androidx.core.os.g gVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i6 = 0;
        while (i6 < gVar.f() + gVar2.f()) {
            Locale localeC = i6 < gVar.f() ? gVar.c(i6) : gVar2.c(i6 - gVar.f());
            if (localeC != null) {
                linkedHashSet.add(localeC);
            }
            i6++;
        }
        return androidx.core.os.g.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static androidx.core.os.g b(androidx.core.os.g gVar, androidx.core.os.g gVar2) {
        return (gVar == null || gVar.e()) ? androidx.core.os.g.d() : a(gVar, gVar2);
    }
}
