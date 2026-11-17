package androidx.loader.app;

import android.os.Bundle;
import androidx.lifecycle.H;
import androidx.lifecycle.l;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.loader.app.a$a, reason: collision with other inner class name */
    public interface InterfaceC0184a {
        L.b a(int i6, Bundle bundle);

        void b(L.b bVar);

        void c(L.b bVar, Object obj);
    }

    public static a b(l lVar) {
        return new b(lVar, ((H) lVar).getViewModelStore());
    }

    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract L.b c(int i6, Bundle bundle, InterfaceC0184a interfaceC0184a);

    public abstract void d();
}
