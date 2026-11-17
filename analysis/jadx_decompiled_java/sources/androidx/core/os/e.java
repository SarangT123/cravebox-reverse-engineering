package androidx.core.os;

import android.content.res.Configuration;
import android.os.LocaleList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }

        static void b(Configuration configuration, g gVar) {
            configuration.setLocales((LocaleList) gVar.h());
        }
    }

    public static g a(Configuration configuration) {
        return g.i(a.a(configuration));
    }
}
