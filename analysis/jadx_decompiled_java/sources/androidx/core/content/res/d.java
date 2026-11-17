package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.facebook.react.common.assets.ReactFontManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static int a(TypedArray typedArray, int i6) {
            return typedArray.getType(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final C0154d[] f7960a;

        public c(C0154d[] c0154dArr) {
            this.f7960a = c0154dArr;
        }

        public C0154d[] a() {
            return this.f7960a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.content.res.d$d, reason: collision with other inner class name */
    public static final class C0154d {

        /* renamed from: a, reason: collision with root package name */
        private final String f7961a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7962b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f7963c;

        /* renamed from: d, reason: collision with root package name */
        private final String f7964d;

        /* renamed from: e, reason: collision with root package name */
        private final int f7965e;

        /* renamed from: f, reason: collision with root package name */
        private final int f7966f;

        public C0154d(String str, int i6, boolean z6, String str2, int i7, int i8) {
            this.f7961a = str;
            this.f7962b = i6;
            this.f7963c = z6;
            this.f7964d = str2;
            this.f7965e = i7;
            this.f7966f = i8;
        }

        public String a() {
            return this.f7961a;
        }

        public int b() {
            return this.f7966f;
        }

        public int c() {
            return this.f7965e;
        }

        public String d() {
            return this.f7964d;
        }

        public int e() {
            return this.f7962b;
        }

        public boolean f() {
            return this.f7963c;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class e implements b {

        /* renamed from: a, reason: collision with root package name */
        private final q.e f7967a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7968b;

        /* renamed from: c, reason: collision with root package name */
        private final int f7969c;

        /* renamed from: d, reason: collision with root package name */
        private final String f7970d;

        public e(q.e eVar, int i6, int i7, String str) {
            this.f7967a = eVar;
            this.f7969c = i6;
            this.f7968b = i7;
            this.f7970d = str;
        }

        public int a() {
            return this.f7969c;
        }

        public q.e b() {
            return this.f7967a;
        }

        public String c() {
            return this.f7970d;
        }

        public int d() {
            return this.f7968b;
        }
    }

    private static int a(TypedArray typedArray, int i6) {
        return a.a(typedArray, i6);
    }

    public static b b(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return d(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List c(Resources resources, int i6) throws Resources.NotFoundException {
        if (i6 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i7 = 0; i7 < typedArrayObtainTypedArray.length(); i7++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i7, 0);
                    if (resourceId != 0) {
                        arrayList.add(h(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(h(resources.getStringArray(i6)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    private static b d(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return e(xmlPullParser, resources);
        }
        g(xmlPullParser);
        return null;
    }

    private static b e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), n.d.f16595h);
        String string = typedArrayObtainAttributes.getString(n.d.f16596i);
        String string2 = typedArrayObtainAttributes.getString(n.d.f16600m);
        String string3 = typedArrayObtainAttributes.getString(n.d.f16601n);
        int resourceId = typedArrayObtainAttributes.getResourceId(n.d.f16597j, 0);
        int integer = typedArrayObtainAttributes.getInteger(n.d.f16598k, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(n.d.f16599l, 500);
        String string4 = typedArrayObtainAttributes.getString(n.d.f16602o);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlPullParser.next() != 3) {
                g(xmlPullParser);
            }
            return new e(new q.e(string, string2, string3, c(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("font")) {
                    arrayList.add(f(xmlPullParser, resources));
                } else {
                    g(xmlPullParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new c((C0154d[]) arrayList.toArray(new C0154d[0]));
    }

    private static C0154d f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), n.d.f16603p);
        int i6 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(n.d.f16612y) ? n.d.f16612y : n.d.f16605r, ReactFontManager.TypefaceStyle.NORMAL);
        boolean z6 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(n.d.f16610w) ? n.d.f16610w : n.d.f16606s, 0);
        int i7 = typedArrayObtainAttributes.hasValue(n.d.f16613z) ? n.d.f16613z : n.d.f16607t;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(n.d.f16611x) ? n.d.f16611x : n.d.f16608u);
        int i8 = typedArrayObtainAttributes.getInt(i7, 0);
        int i9 = typedArrayObtainAttributes.hasValue(n.d.f16609v) ? n.d.f16609v : n.d.f16604q;
        int resourceId = typedArrayObtainAttributes.getResourceId(i9, 0);
        String string2 = typedArrayObtainAttributes.getString(i9);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            g(xmlPullParser);
        }
        return new C0154d(string2, i6, z6, string, i8, resourceId);
    }

    private static void g(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i6++;
            } else if (next == 3) {
                i6--;
            }
        }
    }

    private static List h(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
