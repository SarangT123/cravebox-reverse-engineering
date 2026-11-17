package G1;

import G1.d;
import android.util.Base64;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class p {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class a {
        public abstract p a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(E1.f fVar);
    }

    public static a a() {
        return new d.b().d(E1.f.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract E1.f d();

    public boolean e() {
        return c() != null;
    }

    public p f(E1.f fVar) {
        return a().b(b()).d(fVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : Base64.encodeToString(c(), 2));
    }
}
