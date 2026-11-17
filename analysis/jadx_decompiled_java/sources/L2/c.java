package L2;

import c2.AbstractC0733p;
import com.google.firebase.FirebaseException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends I2.d {

    /* renamed from: a, reason: collision with root package name */
    private final String f2958a;

    /* renamed from: b, reason: collision with root package name */
    private final FirebaseException f2959b;

    private c(String str, FirebaseException firebaseException) {
        AbstractC0733p.f(str);
        this.f2958a = str;
        this.f2959b = firebaseException;
    }

    public static c a(I2.c cVar) {
        AbstractC0733p.l(cVar);
        return new c(cVar.b(), null);
    }
}
