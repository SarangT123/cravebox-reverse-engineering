package T3;

import androidx.appcompat.app.y;
import com.nimbusds.jose.shaded.gson.JsonIOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Map f4508a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f4509b;

    /* renamed from: c, reason: collision with root package name */
    private final List f4510c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements T3.i {
        a() {
        }

        @Override // T3.i
        public Object a() {
            return new TreeSet();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements T3.i {
        b() {
        }

        @Override // T3.i
        public Object a() {
            return new LinkedHashSet();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: T3.c$c, reason: collision with other inner class name */
    class C0092c implements T3.i {
        C0092c() {
        }

        @Override // T3.i
        public Object a() {
            return new ArrayDeque();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements T3.i {
        d() {
        }

        @Override // T3.i
        public Object a() {
            return new ArrayList();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e implements T3.i {
        e() {
        }

        @Override // T3.i
        public Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class f implements T3.i {
        f() {
        }

        @Override // T3.i
        public Object a() {
            return new ConcurrentHashMap();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class g implements T3.i {
        g() {
        }

        @Override // T3.i
        public Object a() {
            return new TreeMap();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class h implements T3.i {
        h() {
        }

        @Override // T3.i
        public Object a() {
            return new LinkedHashMap();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class i implements T3.i {
        i() {
        }

        @Override // T3.i
        public Object a() {
            return new T3.h();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class j implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f4511a;

        j(Class cls) {
            this.f4511a = cls;
        }

        @Override // T3.i
        public Object a() {
            try {
                return T3.n.f4572a.d(this.f4511a);
            } catch (Exception e6) {
                throw new RuntimeException("Unable to create instance of " + this.f4511a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e6);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class k implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4513a;

        k(String str) {
            this.f4513a = str;
        }

        @Override // T3.i
        public Object a() {
            throw new JsonIOException(this.f4513a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class l implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4515a;

        l(String str) {
            this.f4515a = str;
        }

        @Override // T3.i
        public Object a() {
            throw new JsonIOException(this.f4515a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class m implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4517a;

        m(String str) {
            this.f4517a = str;
        }

        @Override // T3.i
        public Object a() {
            throw new JsonIOException(this.f4517a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class n implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f4519a;

        n(Type type) {
            this.f4519a = type;
        }

        @Override // T3.i
        public Object a() {
            Type type = this.f4519a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f4519a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f4519a.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class o implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f4520a;

        o(Type type) {
            this.f4520a = type;
        }

        @Override // T3.i
        public Object a() {
            Type type = this.f4520a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumMap type: " + this.f4520a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return new EnumMap((Class) type2);
            }
            throw new JsonIOException("Invalid EnumMap type: " + this.f4520a.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class p implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4521a;

        p(String str) {
            this.f4521a = str;
        }

        @Override // T3.i
        public Object a() {
            throw new JsonIOException(this.f4521a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class q implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4522a;

        q(String str) {
            this.f4522a = str;
        }

        @Override // T3.i
        public Object a() {
            throw new JsonIOException(this.f4522a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class r implements T3.i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f4523a;

        r(Constructor constructor) {
            this.f4523a = constructor;
        }

        @Override // T3.i
        public Object a() {
            try {
                return this.f4523a.newInstance(null);
            } catch (IllegalAccessException e6) {
                throw W3.a.e(e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Failed to invoke constructor '" + W3.a.c(this.f4523a) + "' with no args", e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Failed to invoke constructor '" + W3.a.c(this.f4523a) + "' with no args", e8.getCause());
            }
        }
    }

    public c(Map map, boolean z6, List list) {
        this.f4508a = map;
        this.f4509b = z6;
        this.f4510c = list;
    }

    static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName();
    }

    private static T3.i c(Class cls, R3.l lVar) throws NoSuchMethodException, SecurityException {
        String strM;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            R3.l lVar2 = R3.l.ALLOW;
            if (lVar == lVar2 || (T3.l.a(declaredConstructor, null) && (lVar != R3.l.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (lVar != lVar2 || (strM = W3.a.m(declaredConstructor)) == null) ? new r(declaredConstructor) : new q(strM);
            }
            return new p("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static T3.i d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new a() : Set.class.isAssignableFrom(cls) ? new b() : Queue.class.isAssignableFrom(cls) ? new C0092c() : new d();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new e() : ConcurrentMap.class.isAssignableFrom(cls) ? new f() : SortedMap.class.isAssignableFrom(cls) ? new g() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(Y3.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).d())) ? new i() : new h();
        }
        return null;
    }

    private static T3.i e(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new n(type);
        }
        if (cls == EnumMap.class) {
            return new o(type);
        }
        return null;
    }

    private T3.i f(Class cls) {
        if (this.f4509b) {
            return new j(cls);
        }
        return new k("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public T3.i b(Y3.a aVar) throws NoSuchMethodException, SecurityException {
        Type typeE = aVar.e();
        Class clsD = aVar.d();
        y.a(this.f4508a.get(typeE));
        y.a(this.f4508a.get(clsD));
        T3.i iVarE = e(typeE, clsD);
        if (iVarE != null) {
            return iVarE;
        }
        R3.l lVarB = T3.l.b(this.f4510c, clsD);
        T3.i iVarC = c(clsD, lVarB);
        if (iVarC != null) {
            return iVarC;
        }
        T3.i iVarD = d(typeE, clsD);
        if (iVarD != null) {
            return iVarD;
        }
        String strA = a(clsD);
        if (strA != null) {
            return new l(strA);
        }
        if (lVarB == R3.l.ALLOW) {
            return f(clsD);
        }
        return new m("Unable to create instance of " + clsD + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f4508a.toString();
    }
}
