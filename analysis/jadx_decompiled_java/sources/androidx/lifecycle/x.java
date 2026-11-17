package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: f, reason: collision with root package name */
    public static final a f9198f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Class[] f9199g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    private final Map f9200a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f9201b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f9202c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f9203d;

    /* renamed from: e, reason: collision with root package name */
    private final a.c f9204e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new x();
                }
                HashMap map = new HashMap();
                for (String key : bundle2.keySet()) {
                    kotlin.jvm.internal.m.e(key, "key");
                    map.put(key, bundle2.get(key));
                }
                return new x(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = parcelableArrayList.get(i6);
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i6));
            }
            return new x(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : x.f9199g) {
                kotlin.jvm.internal.m.c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public x(Map initialState) {
        kotlin.jvm.internal.m.f(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f9200a = linkedHashMap;
        this.f9201b = new LinkedHashMap();
        this.f9202c = new LinkedHashMap();
        this.f9203d = new LinkedHashMap();
        this.f9204e = new a.c() { // from class: androidx.lifecycle.w
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return x.d(this.f9197a);
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(x this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        for (Map.Entry entry : T4.E.r(this$0.f9201b).entrySet()) {
            this$0.e((String) entry.getKey(), ((a.c) entry.getValue()).a());
        }
        Set<String> setKeySet = this$0.f9200a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f9200a.get(str));
        }
        return androidx.core.os.c.a(S4.o.a("keys", arrayList), S4.o.a("values", arrayList2));
    }

    public final a.c c() {
        return this.f9204e;
    }

    public final void e(String key, Object obj) {
        kotlin.jvm.internal.m.f(key, "key");
        if (!f9198f.b(obj)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            kotlin.jvm.internal.m.c(obj);
            sb.append(obj.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        Object obj2 = this.f9202c.get(key);
        p pVar = obj2 instanceof p ? (p) obj2 : null;
        if (pVar != null) {
            pVar.n(obj);
        } else {
            this.f9200a.put(key, obj);
        }
        r5.n nVar = (r5.n) this.f9203d.get(key);
        if (nVar == null) {
            return;
        }
        nVar.setValue(obj);
    }

    public x() {
        this.f9200a = new LinkedHashMap();
        this.f9201b = new LinkedHashMap();
        this.f9202c = new LinkedHashMap();
        this.f9203d = new LinkedHashMap();
        this.f9204e = new a.c() { // from class: androidx.lifecycle.w
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return x.d(this.f9197a);
            }
        };
    }
}
