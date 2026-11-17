package q;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import q.g;
import r.InterfaceC1854a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    static final m.e f16942a = new m.e(16);

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f16943b = h.a("fonts-androidx", 10, 10000);

    /* renamed from: c, reason: collision with root package name */
    static final Object f16944c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final m.g f16945d = new m.g();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Callable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f16946m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f16947n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ q.e f16948o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f16949p;

        a(String str, Context context, q.e eVar, int i6) {
            this.f16946m = str;
            this.f16947n = context;
            this.f16948o = eVar;
            this.f16949p = i6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return f.c(this.f16946m, this.f16947n, this.f16948o, this.f16949p);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements InterfaceC1854a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1813a f16950a;

        b(C1813a c1813a) {
            this.f16950a = c1813a;
        }

        @Override // r.InterfaceC1854a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f16950a.b(eVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements Callable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f16951m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f16952n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ q.e f16953o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f16954p;

        c(String str, Context context, q.e eVar, int i6) {
            this.f16951m = str;
            this.f16952n = context;
            this.f16953o = eVar;
            this.f16954p = i6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return f.c(this.f16951m, this.f16952n, this.f16953o, this.f16954p);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements InterfaceC1854a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16955a;

        d(String str) {
            this.f16955a = str;
        }

        @Override // r.InterfaceC1854a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (f.f16944c) {
                try {
                    m.g gVar = f.f16945d;
                    ArrayList arrayList = (ArrayList) gVar.get(this.f16955a);
                    if (arrayList == null) {
                        return;
                    }
                    gVar.remove(this.f16955a);
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        ((InterfaceC1854a) arrayList.get(i6)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(q.e eVar, int i6) {
        return eVar.d() + "-" + i6;
    }

    private static int b(g.a aVar) {
        int i6 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        g.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i6 = 0;
            for (g.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i6;
    }

    static e c(String str, Context context, q.e eVar, int i6) {
        m.e eVar2 = f16942a;
        Typeface typeface = (Typeface) eVar2.c(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            g.a aVarE = q.d.e(context, eVar, null);
            int iB = b(aVarE);
            if (iB != 0) {
                return new e(iB);
            }
            Typeface typefaceB = androidx.core.graphics.d.b(context, null, aVarE.b(), i6);
            if (typefaceB == null) {
                return new e(-3);
            }
            eVar2.d(str, typefaceB);
            return new e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    static Typeface d(Context context, q.e eVar, int i6, Executor executor, C1813a c1813a) {
        String strA = a(eVar, i6);
        Typeface typeface = (Typeface) f16942a.c(strA);
        if (typeface != null) {
            c1813a.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(c1813a);
        synchronized (f16944c) {
            try {
                m.g gVar = f16945d;
                ArrayList arrayList = (ArrayList) gVar.get(strA);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                gVar.put(strA, arrayList2);
                c cVar = new c(strA, context, eVar, i6);
                if (executor == null) {
                    executor = f16943b;
                }
                h.b(executor, cVar, new d(strA));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, q.e eVar, C1813a c1813a, int i6, int i7) {
        String strA = a(eVar, i6);
        Typeface typeface = (Typeface) f16942a.c(strA);
        if (typeface != null) {
            c1813a.b(new e(typeface));
            return typeface;
        }
        if (i7 == -1) {
            e eVarC = c(strA, context, eVar, i6);
            c1813a.b(eVarC);
            return eVarC.f16956a;
        }
        try {
            e eVar2 = (e) h.c(f16943b, new a(strA, context, eVar, i6), i7);
            c1813a.b(eVar2);
            return eVar2.f16956a;
        } catch (InterruptedException unused) {
            c1813a.b(new e(-3));
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e {

        /* renamed from: a, reason: collision with root package name */
        final Typeface f16956a;

        /* renamed from: b, reason: collision with root package name */
        final int f16957b;

        e(int i6) {
            this.f16956a = null;
            this.f16957b = i6;
        }

        boolean a() {
            return this.f16957b == 0;
        }

        e(Typeface typeface) {
            this.f16956a = typeface;
            this.f16957b = 0;
        }
    }
}
