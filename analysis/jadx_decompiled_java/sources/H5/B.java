package H5;

import H5.t;
import T4.AbstractC0390o;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    private C0345d f2012a;

    /* renamed from: b, reason: collision with root package name */
    private final u f2013b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2014c;

    /* renamed from: d, reason: collision with root package name */
    private final t f2015d;

    /* renamed from: e, reason: collision with root package name */
    private final C f2016e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f2017f;

    public B(u url, String method, t headers, C c6, Map tags) {
        kotlin.jvm.internal.m.f(url, "url");
        kotlin.jvm.internal.m.f(method, "method");
        kotlin.jvm.internal.m.f(headers, "headers");
        kotlin.jvm.internal.m.f(tags, "tags");
        this.f2013b = url;
        this.f2014c = method;
        this.f2015d = headers;
        this.f2016e = c6;
        this.f2017f = tags;
    }

    public final C a() {
        return this.f2016e;
    }

    public final t b() {
        return this.f2015d;
    }

    public final String c() {
        return this.f2014c;
    }

    public final u d() {
        return this.f2013b;
    }

    public final C e() {
        return this.f2016e;
    }

    public final C0345d f() {
        C0345d c0345d = this.f2012a;
        if (c0345d != null) {
            return c0345d;
        }
        C0345d c0345dB = C0345d.f2124p.b(this.f2015d);
        this.f2012a = c0345dB;
        return c0345dB;
    }

    public final Map g() {
        return this.f2017f;
    }

    public final String h(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.f2015d.d(name);
    }

    public final t i() {
        return this.f2015d;
    }

    public final List j(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.f2015d.m(name);
    }

    public final boolean k() {
        return this.f2013b.i();
    }

    public final String l() {
        return this.f2014c;
    }

    public final a m() {
        return new a(this);
    }

    public final Object n() {
        return o(Object.class);
    }

    public final Object o(Class type) {
        kotlin.jvm.internal.m.f(type, "type");
        return type.cast(this.f2017f.get(type));
    }

    public final u p() {
        return this.f2013b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f2014c);
        sb.append(", url=");
        sb.append(this.f2013b);
        if (this.f2015d.size() != 0) {
            sb.append(", headers=[");
            int i6 = 0;
            for (Object obj : this.f2015d) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    AbstractC0390o.p();
                }
                S4.j jVar = (S4.j) obj;
                String str = (String) jVar.a();
                String str2 = (String) jVar.b();
                if (i6 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i6 = i7;
            }
            sb.append(']');
        }
        if (!this.f2017f.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f2017f);
        }
        sb.append('}');
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private u f2018a;

        /* renamed from: b, reason: collision with root package name */
        private String f2019b;

        /* renamed from: c, reason: collision with root package name */
        private t.a f2020c;

        /* renamed from: d, reason: collision with root package name */
        private C f2021d;

        /* renamed from: e, reason: collision with root package name */
        private Map f2022e;

        public a() {
            this.f2022e = new LinkedHashMap();
            this.f2019b = "GET";
            this.f2020c = new t.a();
        }

        public a a(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            this.f2020c.a(name, value);
            return this;
        }

        public B b() {
            u uVar = this.f2018a;
            if (uVar != null) {
                return new B(uVar, this.f2019b, this.f2020c.e(), this.f2021d, I5.c.S(this.f2022e));
            }
            throw new IllegalStateException("url == null");
        }

        public a c(C0345d cacheControl) {
            kotlin.jvm.internal.m.f(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? i("Cache-Control") : e("Cache-Control", string);
        }

        public a d() {
            return g("GET", null);
        }

        public a e(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            this.f2020c.i(name, value);
            return this;
        }

        public a f(t headers) {
            kotlin.jvm.internal.m.f(headers, "headers");
            this.f2020c = headers.i();
            return this;
        }

        public a g(String method, C c6) {
            kotlin.jvm.internal.m.f(method, "method");
            if (!(method.length() > 0)) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (c6 == null) {
                if (N5.f.e(method)) {
                    throw new IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!N5.f.b(method)) {
                throw new IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f2019b = method;
            this.f2021d = c6;
            return this;
        }

        public a h(C body) {
            kotlin.jvm.internal.m.f(body, "body");
            return g("POST", body);
        }

        public a i(String name) {
            kotlin.jvm.internal.m.f(name, "name");
            this.f2020c.h(name);
            return this;
        }

        public a j(Class type, Object obj) {
            kotlin.jvm.internal.m.f(type, "type");
            if (obj == null) {
                this.f2022e.remove(type);
                return this;
            }
            if (this.f2022e.isEmpty()) {
                this.f2022e = new LinkedHashMap();
            }
            Map map = this.f2022e;
            Object objCast = type.cast(obj);
            kotlin.jvm.internal.m.c(objCast);
            map.put(type, objCast);
            return this;
        }

        public a k(Object obj) {
            return j(Object.class, obj);
        }

        public a l(u url) {
            kotlin.jvm.internal.m.f(url, "url");
            this.f2018a = url;
            return this;
        }

        public a m(String url) {
            kotlin.jvm.internal.m.f(url, "url");
            if (AbstractC1715h.F(url, "ws:", true)) {
                StringBuilder sb = new StringBuilder();
                sb.append("http:");
                String strSubstring = url.substring(3);
                kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
                sb.append(strSubstring);
                url = sb.toString();
            } else if (AbstractC1715h.F(url, "wss:", true)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("https:");
                String strSubstring2 = url.substring(4);
                kotlin.jvm.internal.m.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                sb2.append(strSubstring2);
                url = sb2.toString();
            }
            return l(u.f2344l.d(url));
        }

        public a(B request) {
            Map mapT;
            kotlin.jvm.internal.m.f(request, "request");
            this.f2022e = new LinkedHashMap();
            this.f2018a = request.p();
            this.f2019b = request.l();
            this.f2021d = request.e();
            if (request.g().isEmpty()) {
                mapT = new LinkedHashMap();
            } else {
                mapT = T4.E.t(request.g());
            }
            this.f2022e = mapT;
            this.f2020c = request.i().i();
        }
    }
}
