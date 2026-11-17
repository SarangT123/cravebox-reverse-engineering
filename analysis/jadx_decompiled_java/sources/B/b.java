package B;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.m;
import x.AbstractC2035a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {
    public static final File a(Context context, String name) {
        m.f(context, "<this>");
        m.f(name, "name");
        return AbstractC2035a.a(context, name + ".preferences_pb");
    }
}
