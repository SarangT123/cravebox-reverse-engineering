package b5;

import a5.AbstractC0517a;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0696a extends AbstractC0517a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: b5.a$a, reason: collision with other inner class name */
    private static final class C0193a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0193a f9519a = new C0193a();

        /* renamed from: b, reason: collision with root package name */
        public static final Integer f9520b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f9520b = num;
        }

        private C0193a() {
        }
    }

    private final boolean b(int i6) {
        Integer num = C0193a.f9520b;
        return num == null || num.intValue() >= i6;
    }

    @Override // a5.AbstractC0517a
    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(cause, "cause");
        m.f(exception, "exception");
        if (b(19)) {
            cause.addSuppressed(exception);
        } else {
            super.a(cause, exception);
        }
    }
}
