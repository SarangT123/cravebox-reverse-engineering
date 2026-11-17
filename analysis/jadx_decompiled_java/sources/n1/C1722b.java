package n1;

import T4.AbstractC0390o;
import Y0.d;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.res.f;
import c1.InterfaceC0704b;
import e1.C1434i;
import e1.C1435j;
import e1.InterfaceC1429d;
import e1.o;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import r0.AbstractC1855a;
import y0.AbstractC2084e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1722b implements InterfaceC0704b {

    /* renamed from: c, reason: collision with root package name */
    public static final a f16615c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Resources f16616a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f16617b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: n1.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1722b(Resources resources) {
        m.f(resources, "resources");
        this.f16616a = resources;
        this.f16617b = new ConcurrentHashMap();
    }

    private final int b(String str) {
        Map map = this.f16617b;
        Object objValueOf = map.get(str);
        if (objValueOf == null) {
            Uri uri = Uri.parse(str);
            m.e(uri, "parse(...)");
            objValueOf = Integer.valueOf(c(uri));
            map.put(str, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    private final int c(Uri uri) {
        Integer numM;
        if (!AbstractC2084e.n(uri) && !AbstractC2084e.p(uri)) {
            throw new IllegalStateException(("Unsupported uri " + uri).toString());
        }
        List<String> pathSegments = uri.getPathSegments();
        m.e(pathSegments, "getPathSegments(...)");
        String str = (String) AbstractC0390o.V(pathSegments);
        if (str != null && (numM = AbstractC1715h.m(str)) != null) {
            return numM.intValue();
        }
        throw new IllegalStateException(("Unable to read resource ID from " + uri.getPath()).toString());
    }

    @Override // c1.InterfaceC0704b
    public InterfaceC1429d a(C1435j encodedImage, int i6, o qualityInfo, d options) {
        m.f(encodedImage, "encodedImage");
        m.f(qualityInfo, "qualityInfo");
        m.f(options, "options");
        try {
            String strW = encodedImage.W();
            if (strW == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            Drawable drawableE = f.e(this.f16616a, b(strW), null);
            if (drawableE != null) {
                return new C1434i(drawableE);
            }
            return null;
        } catch (Throwable th) {
            AbstractC1855a.n("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }
}
