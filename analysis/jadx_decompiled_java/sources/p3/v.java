package p3;

import C.f;
import android.content.Context;
import android.os.Build;
import com.facebook.react.uimanager.events.PointerEventHelper;
import h3.AbstractC1522d;
import h3.C1521c;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import u2.L;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class v {

    /* renamed from: b, reason: collision with root package name */
    private static final f.a f16891b = C.i.f("fire-global");

    /* renamed from: c, reason: collision with root package name */
    private static final f.a f16892c = C.i.f("fire-count");

    /* renamed from: d, reason: collision with root package name */
    private static final f.a f16893d = C.i.g("last-used-date");

    /* renamed from: a, reason: collision with root package name */
    private final C1521c f16894a;

    public v(Context context, String str) {
        this.f16894a = new C1521c(context, "FirebaseHeartBeat" + str);
    }

    public static /* synthetic */ S4.v a(long j6, C.c cVar) {
        cVar.i(f16891b, Long.valueOf(j6));
        return null;
    }

    public static /* synthetic */ S4.v b(v vVar, String str, String str2, f.a aVar, C.c cVar) {
        vVar.getClass();
        f.a aVar2 = f16893d;
        if (((String) AbstractC1522d.a(cVar, aVar2, PointerEventHelper.POINTER_TYPE_UNKNOWN)).equals(str)) {
            f.a aVarI = vVar.i(cVar, str);
            if (aVarI == null || aVarI.a().equals(str2)) {
                return null;
            }
            vVar.q(cVar, aVar, str);
            return null;
        }
        f.a aVar3 = f16892c;
        long jLongValue = ((Long) AbstractC1522d.a(cVar, aVar3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = vVar.e(cVar);
        }
        HashSet hashSet = new HashSet((Collection) AbstractC1522d.a(cVar, aVar, new HashSet()));
        hashSet.add(str);
        cVar.i(aVar, hashSet);
        cVar.i(aVar3, Long.valueOf(jLongValue + 1));
        cVar.i(aVar2, str);
        return null;
    }

    public static /* synthetic */ S4.v c(v vVar, C.c cVar) {
        vVar.getClass();
        long j6 = 0;
        for (Map.Entry entry : cVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                f.a aVar = (f.a) entry.getKey();
                Set set = (Set) entry.getValue();
                String strH = vVar.h(System.currentTimeMillis());
                if (set.contains(strH)) {
                    cVar.i(aVar, L.a(new Object[]{strH}));
                    j6++;
                } else {
                    cVar.h(aVar);
                }
            }
        }
        if (j6 == 0) {
            cVar.h(f16892c);
            return null;
        }
        cVar.i(f16892c, Long.valueOf(j6));
        return null;
    }

    public static /* synthetic */ S4.v d(v vVar, String str, C.c cVar) {
        vVar.getClass();
        cVar.i(f16893d, str);
        vVar.l(cVar, str);
        return null;
    }

    private synchronized long e(C.c cVar) {
        long j6;
        try {
            long jLongValue = ((Long) AbstractC1522d.a(cVar, f16892c, 0L)).longValue();
            String strA = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            Set hashSet = new HashSet();
            String str = null;
            for (Map.Entry entry : cVar.a().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str2 : set) {
                        if (str == null || str.compareTo(str2) > 0) {
                            strA = ((f.a) entry.getKey()).a();
                            hashSet = set;
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str);
            cVar.i(C.i.h(strA), hashSet2);
            j6 = jLongValue - 1;
            cVar.i(f16892c, Long.valueOf(j6));
        } catch (Throwable th) {
            throw th;
        }
        return j6;
    }

    private synchronized String h(long j6) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j6).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j6));
    }

    private synchronized f.a i(C.c cVar, String str) {
        for (Map.Entry entry : cVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return C.i.h(((f.a) entry.getKey()).a());
                    }
                }
            }
        }
        return null;
    }

    private synchronized void l(C.c cVar, String str) {
        try {
            f.a aVarI = i(cVar, str);
            if (aVarI == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) AbstractC1522d.a(cVar, aVarI, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                cVar.h(aVarI);
            } else {
                cVar.i(aVarI, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void q(C.c cVar, f.a aVar, String str) {
        l(cVar, str);
        HashSet hashSet = new HashSet((Collection) AbstractC1522d.a(cVar, aVar, new HashSet()));
        hashSet.add(str);
        cVar.i(aVar, hashSet);
    }

    synchronized void f() {
        this.f16894a.g(new Function1() { // from class: p3.t
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return v.c(this.f16888m, (C.c) obj);
            }
        });
    }

    synchronized List g() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String strH = h(System.currentTimeMillis());
            for (Map.Entry entry : this.f16894a.h().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(strH);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(w.a(((f.a) entry.getKey()).a(), new ArrayList(hashSet)));
                    }
                }
            }
            p(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    synchronized boolean j(long j6, long j7) {
        return h(j6).equals(h(j7));
    }

    synchronized void k() {
        final String strH = h(System.currentTimeMillis());
        this.f16894a.g(new Function1() { // from class: p3.u
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return v.d(this.f16889m, strH, (C.c) obj);
            }
        });
    }

    synchronized boolean m(long j6) {
        return n(f16891b, j6);
    }

    synchronized boolean n(f.a aVar, long j6) {
        if (j(((Long) this.f16894a.j(aVar, -1L)).longValue(), j6)) {
            return false;
        }
        this.f16894a.k(aVar, Long.valueOf(j6));
        return true;
    }

    synchronized void o(long j6, final String str) {
        final String strH = h(j6);
        final f.a aVarH = C.i.h(str);
        this.f16894a.g(new Function1() { // from class: p3.s
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return v.b(this.f16884m, strH, str, aVarH, (C.c) obj);
            }
        });
    }

    synchronized void p(final long j6) {
        this.f16894a.g(new Function1() { // from class: p3.r
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return v.a(j6, (C.c) obj);
            }
        });
    }
}
