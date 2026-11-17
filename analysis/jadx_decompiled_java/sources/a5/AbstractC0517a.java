package a5;

import T4.AbstractC0384i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0517a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: a5.a$a, reason: collision with other inner class name */
    private static final class C0136a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0136a f6562a = new C0136a();

        /* renamed from: b, reason: collision with root package name */
        public static final Method f6563b;

        /* renamed from: c, reason: collision with root package name */
        public static final Method f6564c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            m.c(methods);
            int length = methods.length;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                method = null;
                if (i7 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i7];
                if (m.b(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    m.e(parameterTypes, "getParameterTypes(...)");
                    if (m.b(AbstractC0384i.J(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i7++;
            }
            f6563b = method2;
            int length2 = methods.length;
            while (true) {
                if (i6 >= length2) {
                    break;
                }
                Method method3 = methods[i6];
                if (m.b(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i6++;
            }
            f6564c = method;
        }

        private C0136a() {
        }
    }

    public void a(Throwable cause, Throwable exception) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(cause, "cause");
        m.f(exception, "exception");
        Method method = C0136a.f6563b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }
}
