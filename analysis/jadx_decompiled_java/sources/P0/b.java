package P0;

import Q0.b;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import java.util.Map;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3608a = new b();

    private b() {
    }

    public static final b.a a(Map componentAttribution, Map shortcutAttribution, Map map, Map map2, Rect rect, String str, PointF pointF, Map map3, Object obj, boolean z6, Uri uri) {
        m.f(componentAttribution, "componentAttribution");
        m.f(shortcutAttribution, "shortcutAttribution");
        b.a aVar = new b.a();
        if (rect != null) {
            aVar.f3882h = rect.width();
            aVar.f3883i = rect.height();
        }
        aVar.f3884j = str;
        if (pointF != null) {
            aVar.f3885k = Float.valueOf(pointF.x);
            aVar.f3886l = Float.valueOf(pointF.y);
        }
        aVar.f3880f = obj;
        aVar.f3887m = z6;
        aVar.f3881g = uri;
        aVar.f3877c = map;
        aVar.f3878d = map3;
        aVar.f3876b = shortcutAttribution;
        aVar.f3875a = componentAttribution;
        aVar.f3879e = map2;
        return aVar;
    }
}
