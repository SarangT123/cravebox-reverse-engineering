package kotlin.jvm.internal;

import T4.AbstractC0390o;
import f5.AbstractC1472a;
import g5.InterfaceC1490a;
import g5.InterfaceC1491b;
import g5.InterfaceC1492c;
import g5.InterfaceC1493d;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k5.InterfaceC1643c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f implements InterfaceC1643c, InterfaceC1650e {

    /* renamed from: n, reason: collision with root package name */
    public static final a f16166n = new a(null);

    /* renamed from: o, reason: collision with root package name */
    private static final Map f16167o;

    /* renamed from: p, reason: collision with root package name */
    private static final HashMap f16168p;

    /* renamed from: q, reason: collision with root package name */
    private static final HashMap f16169q;

    /* renamed from: r, reason: collision with root package name */
    private static final HashMap f16170r;

    /* renamed from: s, reason: collision with root package name */
    private static final Map f16171s;

    /* renamed from: m, reason: collision with root package name */
    private final Class f16172m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Class jClass) {
            String str;
            m.f(jClass, "jClass");
            String str2 = null;
            if (jClass.isAnonymousClass()) {
                return null;
            }
            if (!jClass.isLocalClass()) {
                if (!jClass.isArray()) {
                    String str3 = (String) f.f16171s.get(jClass.getName());
                    return str3 == null ? jClass.getSimpleName() : str3;
                }
                Class<?> componentType = jClass.getComponentType();
                if (componentType.isPrimitive() && (str = (String) f.f16171s.get(componentType.getName())) != null) {
                    str2 = str + "Array";
                }
                return str2 == null ? "Array" : str2;
            }
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                m.c(simpleName);
                String strG0 = AbstractC1715h.G0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
                if (strG0 != null) {
                    return strG0;
                }
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                m.c(simpleName);
                return AbstractC1715h.F0(simpleName, '$', null, 2, null);
            }
            m.c(simpleName);
            return AbstractC1715h.G0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        private a() {
        }
    }

    static {
        List listK = AbstractC0390o.k(InterfaceC1490a.class, Function1.class, Function2.class, g5.o.class, g5.p.class, g5.q.class, g5.r.class, g5.s.class, g5.t.class, g5.u.class, InterfaceC1491b.class, InterfaceC1492c.class, InterfaceC1493d.class, g5.e.class, g5.f.class, g5.g.class, g5.h.class, g5.i.class, g5.j.class, g5.k.class, g5.l.class, g5.m.class, g5.n.class);
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(listK, 10));
        int i6 = 0;
        for (Object obj : listK) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC0390o.p();
            }
            arrayList.add(S4.o.a((Class) obj, Integer.valueOf(i6)));
            i6 = i7;
        }
        f16167o = T4.E.p(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f16168p = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f16169q = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        m.e(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            m.c(str);
            sb.append(AbstractC1715h.I0(str, '.', null, 2, null));
            sb.append("CompanionObject");
            S4.j jVarA = S4.o.a(sb.toString(), str + ".Companion");
            map3.put(jVarA.c(), jVarA.d());
        }
        for (Map.Entry entry : f16167o.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f16170r = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(T4.E.d(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            m.c(str2);
            linkedHashMap.put(key, AbstractC1715h.I0(str2, '.', null, 2, null));
        }
        f16171s = linkedHashMap;
    }

    public f(Class jClass) {
        m.f(jClass, "jClass");
        this.f16172m = jClass;
    }

    @Override // k5.InterfaceC1643c
    public String b() {
        return f16166n.a(c());
    }

    @Override // kotlin.jvm.internal.InterfaceC1650e
    public Class c() {
        return this.f16172m;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && m.b(AbstractC1472a.b(this), AbstractC1472a.b((InterfaceC1643c) obj));
    }

    public int hashCode() {
        return AbstractC1472a.b(this).hashCode();
    }

    public String toString() {
        return c() + " (Kotlin reflection is not available)";
    }
}
