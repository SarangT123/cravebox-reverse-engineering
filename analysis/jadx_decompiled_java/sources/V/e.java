package V;

import W.r;
import W.s;
import W.t;
import W.u;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.lang.reflect.InvocationTargetException;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final Uri f4838a = Uri.parse("*");

    /* renamed from: b, reason: collision with root package name */
    private static final Uri f4839b = Uri.parse(PointerEventHelper.POINTER_TYPE_UNKNOWN);

    /* renamed from: c, reason: collision with root package name */
    private static boolean f4840c = true;

    /* renamed from: d, reason: collision with root package name */
    private static final WeakHashMap f4841d = new WeakHashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a(WebView webView, b bVar, Uri uri, boolean z6, V.a aVar);
    }

    public static void a(WebView webView, String str, Set set, a aVar) {
        if (!r.f4981V.d()) {
            throw r.a();
        }
        f(webView).a(str, (String[]) set.toArray(new String[0]), aVar);
    }

    private static WebViewProviderBoundaryInterface b(WebView webView) {
        return d().createWebView(webView);
    }

    public static PackageInfo c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return W.c.a();
        }
        try {
            return e();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static u d() {
        return s.d();
    }

    private static PackageInfo e() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    private static t f(WebView webView) {
        if (!r.f5023s0.d() || !f4840c) {
            return new t(b(webView));
        }
        WeakHashMap weakHashMap = f4841d;
        t tVar = (t) weakHashMap.get(webView);
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(b(webView));
        weakHashMap.put(webView, tVar2);
        return tVar2;
    }

    public static boolean g() {
        if (r.f4978S.d()) {
            return d().getStatics().isMultiProcessEnabled();
        }
        throw r.a();
    }
}
