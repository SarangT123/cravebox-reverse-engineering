package T3;

import androidx.appcompat.app.y;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f4566a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends b {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Method f4567b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Method method) {
                super();
                this.f4567b = method;
            }

            @Override // T3.l.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f4567b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e6) {
                    throw new RuntimeException("Failed invoking canAccess", e6);
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: T3.l$b$b, reason: collision with other inner class name */
        class C0093b extends b {
            C0093b() {
                super();
            }

            @Override // T3.l.b
            public boolean a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (e.d()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C0093b();
            }
            f4566a = aVar;
        }

        private b() {
        }

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);
    }

    public static boolean a(AccessibleObject accessibleObject, Object obj) {
        return b.f4566a.a(accessibleObject, obj);
    }

    public static R3.l b(List list, Class cls) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return R3.l.ALLOW;
        }
        y.a(it.next());
        throw null;
    }
}
