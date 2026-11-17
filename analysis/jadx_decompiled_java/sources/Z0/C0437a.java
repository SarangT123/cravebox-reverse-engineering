package Z0;

import android.util.Log;
import b1.InterfaceC0638a;
import com.facebook.common.references.SharedReference;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.Closeable;
import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0437a {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC1951a.c f5741a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z0.a$a, reason: collision with other inner class name */
    class C0111a implements AbstractC1951a.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0638a f5742a;

        C0111a(InterfaceC0638a interfaceC0638a) {
            this.f5742a = interfaceC0638a;
        }

        @Override // u0.AbstractC1951a.c
        public void a(SharedReference sharedReference, Throwable th) {
            this.f5742a.b(sharedReference, th);
            Object objF = sharedReference.f();
            AbstractC1855a.K("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(sharedReference)), objF != null ? objF.getClass().getName() : "<value is null>", C0437a.d(th));
        }

        @Override // u0.AbstractC1951a.c
        public boolean b() {
            return this.f5742a.a();
        }
    }

    public C0437a(InterfaceC0638a interfaceC0638a) {
        this.f5741a = new C0111a(interfaceC0638a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(Throwable th) {
        return th == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : Log.getStackTraceString(th);
    }

    public AbstractC1951a b(Closeable closeable) {
        return AbstractC1951a.g0(closeable, this.f5741a);
    }

    public AbstractC1951a c(Object obj, u0.g gVar) {
        return AbstractC1951a.i0(obj, gVar, this.f5741a);
    }
}
