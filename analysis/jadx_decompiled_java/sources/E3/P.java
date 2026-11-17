package E3;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Locale;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    private final Z f698a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f699b;

    public P(Z timeProvider, b0 uuidGenerator) {
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(uuidGenerator, "uuidGenerator");
        this.f698a = timeProvider;
        this.f699b = uuidGenerator;
    }

    private final String b() {
        String string = this.f699b.next().toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        String lowerCase = AbstractC1715h.D(string, "-", PointerEventHelper.POINTER_TYPE_UNKNOWN, false, 4, null).toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final J a(J j6) {
        String strA;
        String strB = b();
        if (j6 == null || (strA = j6.a()) == null) {
            strA = strB;
        }
        return new J(strB, strA, j6 != null ? j6.c() + 1 : 0, this.f698a.a().b());
    }
}
