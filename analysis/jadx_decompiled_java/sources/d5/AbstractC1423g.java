package d5;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.File;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1423g extends AbstractC1422f {
    public static String a(File file) {
        m.f(file, "<this>");
        String name = file.getName();
        m.e(name, "getName(...)");
        return AbstractC1715h.H0(name, '.', PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }
}
