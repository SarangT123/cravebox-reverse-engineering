package e3;

import W2.AbstractC0409j;
import W2.G;
import W2.H;
import W2.I;
import W2.M;
import W2.h0;
import android.content.Context;
import android.content.SharedPreferences;
import b3.C0692b;
import com.facebook.react.uimanager.events.PointerEventHelper;
import e3.C1445g;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1445g implements InterfaceC1448j {

    /* renamed from: a, reason: collision with root package name */
    private final Context f15314a;

    /* renamed from: b, reason: collision with root package name */
    private final C1449k f15315b;

    /* renamed from: c, reason: collision with root package name */
    private final C1446h f15316c;

    /* renamed from: d, reason: collision with root package name */
    private final G f15317d;

    /* renamed from: e, reason: collision with root package name */
    private final C1439a f15318e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC1450l f15319f;

    /* renamed from: g, reason: collision with root package name */
    private final H f15320g;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicReference f15321h;

    /* renamed from: i, reason: collision with root package name */
    private final AtomicReference f15322i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: e3.g$a */
    class a implements InterfaceC2123i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ X2.i f15323a;

        a(X2.i iVar) {
            this.f15323a = iVar;
        }

        @Override // y2.InterfaceC2123i
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public AbstractC2124j a(Void r52) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.f15323a.f5455d.c().submit(new Callable() { // from class: e3.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1445g.a aVar = this.f15313m;
                    return C1445g.this.f15319f.a(C1445g.this.f15315b, true);
                }
            }).get();
            if (jSONObject != null) {
                C1442d c1442dB = C1445g.this.f15316c.b(jSONObject);
                C1445g.this.f15318e.c(c1442dB.f15298c, jSONObject);
                C1445g.this.q(jSONObject, "Loaded settings: ");
                C1445g c1445g = C1445g.this;
                c1445g.r(c1445g.f15315b.f15331f);
                C1445g.this.f15321h.set(c1442dB);
                ((C2125k) C1445g.this.f15322i.get()).e(c1442dB);
            }
            return AbstractC2127m.e(null);
        }
    }

    C1445g(Context context, C1449k c1449k, G g6, C1446h c1446h, C1439a c1439a, InterfaceC1450l interfaceC1450l, H h6) {
        AtomicReference atomicReference = new AtomicReference();
        this.f15321h = atomicReference;
        this.f15322i = new AtomicReference(new C2125k());
        this.f15314a = context;
        this.f15315b = c1449k;
        this.f15317d = g6;
        this.f15316c = c1446h;
        this.f15318e = c1439a;
        this.f15319f = interfaceC1450l;
        this.f15320g = h6;
        atomicReference.set(C1440b.b(g6));
    }

    public static C1445g l(Context context, String str, M m6, C0692b c0692b, String str2, String str3, c3.g gVar, H h6) {
        String strG = m6.g();
        h0 h0Var = new h0();
        return new C1445g(context, new C1449k(str, m6.h(), m6.i(), m6.j(), m6, AbstractC0409j.h(AbstractC0409j.m(context), str, str3, str2), str3, str2, I.i(strG).j()), h0Var, new C1446h(h0Var), new C1439a(gVar), new C1441c(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), c0692b), h6);
    }

    private C1442d m(EnumC1443e enumC1443e) throws Throwable {
        C1442d c1442d = null;
        try {
            if (!EnumC1443e.SKIP_CACHE_LOOKUP.equals(enumC1443e)) {
                JSONObject jSONObjectB = this.f15318e.b();
                if (jSONObjectB != null) {
                    C1442d c1442dB = this.f15316c.b(jSONObjectB);
                    if (c1442dB == null) {
                        T2.g.f().e("Failed to parse cached settings data.", null);
                        return null;
                    }
                    q(jSONObjectB, "Loaded cached settings: ");
                    long jA = this.f15317d.a();
                    if (!EnumC1443e.IGNORE_CACHE_EXPIRATION.equals(enumC1443e) && c1442dB.a(jA)) {
                        T2.g.f().i("Cached settings have expired.");
                        return null;
                    }
                    try {
                        T2.g.f().i("Returning cached settings.");
                        return c1442dB;
                    } catch (Exception e6) {
                        e = e6;
                        c1442d = c1442dB;
                        T2.g.f().e("Failed to get cached settings", e);
                        return c1442d;
                    }
                }
                T2.g.f().b("No cached settings data found.");
            }
            return null;
        } catch (Exception e7) {
            e = e7;
        }
    }

    private String n() {
        return AbstractC0409j.q(this.f15314a).getString("existing_instance_identifier", PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(JSONObject jSONObject, String str) {
        T2.g.f().b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(String str) {
        SharedPreferences.Editor editorEdit = AbstractC0409j.q(this.f15314a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // e3.InterfaceC1448j
    public AbstractC2124j a() {
        return ((C2125k) this.f15322i.get()).a();
    }

    @Override // e3.InterfaceC1448j
    public C1442d b() {
        return (C1442d) this.f15321h.get();
    }

    boolean k() {
        return !n().equals(this.f15315b.f15331f);
    }

    public AbstractC2124j o(X2.i iVar) {
        return p(EnumC1443e.USE_CACHE, iVar);
    }

    public AbstractC2124j p(EnumC1443e enumC1443e, X2.i iVar) throws Throwable {
        C1442d c1442dM;
        if (!k() && (c1442dM = m(enumC1443e)) != null) {
            this.f15321h.set(c1442dM);
            ((C2125k) this.f15322i.get()).e(c1442dM);
            return AbstractC2127m.e(null);
        }
        C1442d c1442dM2 = m(EnumC1443e.IGNORE_CACHE_EXPIRATION);
        if (c1442dM2 != null) {
            this.f15321h.set(c1442dM2);
            ((C2125k) this.f15322i.get()).e(c1442dM2);
        }
        return this.f15320g.k().o(iVar.f5452a, new a(iVar));
    }
}
