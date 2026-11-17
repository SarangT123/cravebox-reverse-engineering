package kotlin.coroutines.jvm.internal;

import com.facebook.react.devsupport.StackTraceHelper;
import java.lang.reflect.Method;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f16146a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final a f16147b = new a(null, null, null);

    /* renamed from: c, reason: collision with root package name */
    private static a f16148c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Method f16149a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f16150b;

        /* renamed from: c, reason: collision with root package name */
        public final Method f16151c;

        public a(Method method, Method method2, Method method3) {
            this.f16149a = method;
            this.f16150b = method2;
            this.f16151c = method3;
        }
    }

    private i() {
    }

    private final a a(kotlin.coroutines.jvm.internal.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(StackTraceHelper.NAME_KEY, null));
            f16148c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f16147b;
            f16148c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.coroutines.jvm.internal.a continuation) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        m.f(continuation, "continuation");
        a aVarA = f16148c;
        if (aVarA == null) {
            aVarA = a(continuation);
        }
        if (aVarA != f16147b && (method = aVarA.f16149a) != null && (objInvoke = method.invoke(continuation.getClass(), null)) != null && (method2 = aVarA.f16150b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarA.f16151c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
