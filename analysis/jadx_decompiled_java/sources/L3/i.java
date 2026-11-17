package L3;

import a4.AbstractC0514f;
import a4.C0511c;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.nimbusds.jose.JOSEException;
import java.text.ParseException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i extends d {

    /* renamed from: o, reason: collision with root package name */
    private final h f3093o;

    /* renamed from: p, reason: collision with root package name */
    private final String f3094p;

    /* renamed from: q, reason: collision with root package name */
    private C0511c f3095q;

    /* renamed from: r, reason: collision with root package name */
    private final AtomicReference f3096r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        UNSIGNED,
        SIGNED,
        VERIFIED
    }

    public i(C0511c c0511c, C0511c c0511c2, C0511c c0511c3) {
        this(c0511c, new k(c0511c2), c0511c3);
    }

    private String f() {
        if (this.f3093o.i()) {
            return h().d().toString() + '.' + b().c().toString();
        }
        return h().d().toString() + '.' + b().toString();
    }

    private void g() {
        if (this.f3096r.get() != a.SIGNED && this.f3096r.get() != a.VERIFIED) {
            throw new IllegalStateException("The JWS object must be in a signed or verified state");
        }
    }

    public h h() {
        return this.f3093o;
    }

    public C0511c i() {
        return this.f3095q;
    }

    public byte[] j() {
        return this.f3094p.getBytes(AbstractC0514f.f6560a);
    }

    public String k() {
        return l(false);
    }

    public String l(boolean z6) {
        g();
        if (!z6) {
            return this.f3094p + '.' + this.f3095q.toString();
        }
        return this.f3093o.d().toString() + ".." + this.f3095q.toString();
    }

    public synchronized boolean m(j jVar) {
        boolean zA;
        g();
        try {
            zA = jVar.a(h(), j(), i());
            if (zA) {
                this.f3096r.set(a.VERIFIED);
            }
        } catch (JOSEException e6) {
            throw e6;
        } catch (Exception e7) {
            throw new JOSEException(e7.getMessage(), e7);
        }
        return zA;
    }

    public i(C0511c c0511c, k kVar, C0511c c0511c2) throws ParseException {
        AtomicReference atomicReference = new AtomicReference();
        this.f3096r = atomicReference;
        if (c0511c == null) {
            throw new IllegalArgumentException("The first part must not be null");
        }
        try {
            this.f3093o = h.j(c0511c);
            if (kVar == null) {
                throw new IllegalArgumentException("The payload (second part) must not be null");
            }
            d(kVar);
            this.f3094p = f();
            if (c0511c2 == null) {
                throw new IllegalArgumentException("The third part must not be null");
            }
            if (c0511c2.toString().trim().isEmpty()) {
                throw new ParseException("The signature must not be empty", 0);
            }
            this.f3095q = c0511c2;
            atomicReference.set(a.SIGNED);
            if (h().i()) {
                c(c0511c, kVar.c(), c0511c2);
            } else {
                c(c0511c, new C0511c(PointerEventHelper.POINTER_TYPE_UNKNOWN), c0511c2);
            }
        } catch (ParseException e6) {
            throw new ParseException("Invalid JWS header: " + e6.getMessage(), 0);
        }
    }
}
