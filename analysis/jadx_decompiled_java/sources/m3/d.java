package m3;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import k3.InterfaceC1625a;
import l3.InterfaceC1666a;
import l3.InterfaceC1667b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements InterfaceC1667b {

    /* renamed from: e, reason: collision with root package name */
    private static final k3.c f16400e = new k3.c() { // from class: m3.a
        @Override // k3.c
        public final void a(Object obj, Object obj2) {
            d.c(obj, (k3.d) obj2);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private static final k3.e f16401f = new k3.e() { // from class: m3.b
        @Override // k3.e
        public final void a(Object obj, Object obj2) {
            ((k3.f) obj2).d((String) obj);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final k3.e f16402g = new k3.e() { // from class: m3.c
        @Override // k3.e
        public final void a(Object obj, Object obj2) {
            ((k3.f) obj2).e(((Boolean) obj).booleanValue());
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private static final b f16403h = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Map f16404a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f16405b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private k3.c f16406c = f16400e;

    /* renamed from: d, reason: collision with root package name */
    private boolean f16407d = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC1625a {
        a() {
        }

        @Override // k3.InterfaceC1625a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f16404a, d.this.f16405b, d.this.f16406c, d.this.f16407d);
            eVar.k(obj, false);
            eVar.u();
        }

        @Override // k3.InterfaceC1625a
        public String b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b implements k3.e {

        /* renamed from: a, reason: collision with root package name */
        private static final DateFormat f16409a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f16409a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // k3.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, k3.f fVar) {
            fVar.d(f16409a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        m(String.class, f16401f);
        m(Boolean.class, f16402g);
        m(Date.class, f16403h);
    }

    public static /* synthetic */ void c(Object obj, k3.d dVar) {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public InterfaceC1625a i() {
        return new a();
    }

    public d j(InterfaceC1666a interfaceC1666a) {
        interfaceC1666a.a(this);
        return this;
    }

    public d k(boolean z6) {
        this.f16407d = z6;
        return this;
    }

    @Override // l3.InterfaceC1667b
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public d a(Class cls, k3.c cVar) {
        this.f16404a.put(cls, cVar);
        this.f16405b.remove(cls);
        return this;
    }

    public d m(Class cls, k3.e eVar) {
        this.f16405b.put(cls, eVar);
        this.f16404a.remove(cls);
        return this;
    }
}
