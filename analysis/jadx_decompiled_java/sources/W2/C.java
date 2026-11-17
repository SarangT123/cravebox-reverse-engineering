package W2;

import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class C {

    /* renamed from: a, reason: collision with root package name */
    private final String f5085a;

    /* renamed from: b, reason: collision with root package name */
    private final c3.g f5086b;

    public C(String str, c3.g gVar) {
        this.f5085a = str;
        this.f5086b = gVar;
    }

    private File b() {
        return this.f5086b.g(this.f5085a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e6) {
            T2.g.f().e("Error creating marker: " + this.f5085a, e6);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
