package W2;

import Z2.F;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import e3.InterfaceC1448j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class D {

    /* renamed from: g, reason: collision with root package name */
    private static final Map f5087g;

    /* renamed from: h, reason: collision with root package name */
    static final String f5088h;

    /* renamed from: a, reason: collision with root package name */
    private final Context f5089a;

    /* renamed from: b, reason: collision with root package name */
    private final M f5090b;

    /* renamed from: c, reason: collision with root package name */
    private final C0401b f5091c;

    /* renamed from: d, reason: collision with root package name */
    private final f3.d f5092d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1448j f5093e;

    /* renamed from: f, reason: collision with root package name */
    private final T2.j f5094f = T2.j.f4498a;

    static {
        HashMap map = new HashMap();
        f5087g = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        f5088h = String.format(Locale.US, "Crashlytics Android SDK/%s", "20.0.4");
    }

    public D(Context context, M m6, C0401b c0401b, f3.d dVar, InterfaceC1448j interfaceC1448j) {
        this.f5089a = context;
        this.f5090b = m6;
        this.f5091c = c0401b;
        this.f5092d = dVar;
        this.f5093e = interfaceC1448j;
    }

    private F.e.d.a.c A(F.a aVar) {
        return this.f5094f.a(aVar.e(), aVar.d(), aVar.c());
    }

    private F.a a(F.a aVar) {
        List listUnmodifiableList;
        if (!this.f5093e.b().f15297b.f15306c || this.f5091c.f5140c.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (C0406g c0406g : this.f5091c.f5140c) {
                arrayList.add(F.a.AbstractC0112a.a().d(c0406g.c()).b(c0406g.a()).c(c0406g.b()).a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return F.a.a().c(aVar.c()).e(aVar.e()).g(aVar.g()).i(aVar.i()).d(aVar.d()).f(aVar.f()).h(aVar.h()).j(aVar.j()).b(listUnmodifiableList).a();
    }

    private F.b b() {
        return Z2.F.b().l("20.0.4").h(this.f5091c.f5138a).i(this.f5090b.a().c()).g(this.f5090b.a().e()).f(this.f5090b.a().d()).d(this.f5091c.f5143f).e(this.f5091c.f5144g).k(4);
    }

    private static long f(long j6) {
        if (j6 > 0) {
            return j6;
        }
        return 0L;
    }

    private static int g() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) f5087g.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private F.e.d.a.b.AbstractC0116a h() {
        return F.e.d.a.b.AbstractC0116a.a().b(0L).d(0L).c(this.f5091c.f5142e).e(this.f5091c.f5139b).a();
    }

    private List i() {
        return Collections.singletonList(h());
    }

    private F.e.d.a j(int i6, F.a aVar) {
        return F.e.d.a.a().c(Boolean.valueOf(aVar.c() != 100)).d(A(aVar)).h(i6).f(o(aVar)).a();
    }

    private F.e.d.a k(int i6, f3.e eVar, Thread thread, int i7, int i8, boolean z6) {
        Boolean boolValueOf;
        F.e.d.a.c cVarE = this.f5094f.e(this.f5089a);
        if (cVarE.b() > 0) {
            boolValueOf = Boolean.valueOf(cVarE.b() != 100);
        } else {
            boolValueOf = null;
        }
        return F.e.d.a.a().c(boolValueOf).d(cVarE).b(this.f5094f.d(this.f5089a)).h(i6).f(p(eVar, thread, i7, i8, z6)).a();
    }

    private F.e.d.c l(int i6) {
        C0405f c0405fA = C0405f.a(this.f5089a);
        Float fB = c0405fA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = c0405fA.c();
        boolean zN = AbstractC0409j.n(this.f5089a);
        return F.e.d.c.a().b(dValueOf).c(iC).f(zN).e(i6).g(f(AbstractC0409j.b(this.f5089a) - AbstractC0409j.a(this.f5089a))).d(AbstractC0409j.c(Environment.getDataDirectory().getPath())).a();
    }

    private F.e.d.a.b.c m(f3.e eVar, int i6, int i7) {
        return n(eVar, i6, i7, 0);
    }

    private F.e.d.a.b.c n(f3.e eVar, int i6, int i7, int i8) {
        String str = eVar.f15374b;
        String str2 = eVar.f15373a;
        StackTraceElement[] stackTraceElementArr = eVar.f15375c;
        int i9 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        f3.e eVar2 = eVar.f15376d;
        if (i8 >= i7) {
            f3.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.f15376d;
                i9++;
            }
        }
        F.e.d.a.b.c.AbstractC0119a abstractC0119aD = F.e.d.a.b.c.a().f(str).e(str2).c(r(stackTraceElementArr, i6)).d(i9);
        if (eVar2 != null && i9 == 0) {
            abstractC0119aD.b(n(eVar2, i6, i7, i8 + 1));
        }
        return abstractC0119aD.a();
    }

    private F.e.d.a.b o(F.a aVar) {
        return F.e.d.a.b.a().b(aVar).e(w()).c(i()).a();
    }

    private F.e.d.a.b p(f3.e eVar, Thread thread, int i6, int i7, boolean z6) {
        return F.e.d.a.b.a().f(z(eVar, thread, i6, z6)).d(m(eVar, i6, i7)).e(w()).c(i()).a();
    }

    private F.e.d.a.b.AbstractC0122e.AbstractC0124b q(StackTraceElement stackTraceElement, F.e.d.a.b.AbstractC0122e.AbstractC0124b.AbstractC0125a abstractC0125a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC0125a.e(jMax).f(str).b(fileName).d(lineNumber).a();
    }

    private List r(StackTraceElement[] stackTraceElementArr, int i6) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(q(stackTraceElement, F.e.d.a.b.AbstractC0122e.AbstractC0124b.a().c(i6)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private F.e.a s() {
        return F.e.a.a().e(this.f5090b.f()).g(this.f5091c.f5143f).d(this.f5091c.f5144g).f(this.f5090b.a().c()).b(this.f5091c.f5145h.d()).c(this.f5091c.f5145h.e()).a();
    }

    private F.e t(String str, long j6) {
        return F.e.a().m(j6).j(str).h(f5088h).b(s()).l(v()).e(u()).i(3).a();
    }

    private F.e.c u() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iG = g();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jB = AbstractC0409j.b(this.f5089a);
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        boolean zX = AbstractC0409j.x();
        int iL = AbstractC0409j.l();
        return F.e.c.a().b(iG).f(Build.MODEL).c(iAvailableProcessors).h(jB).d(blockCount).i(zX).j(iL).e(Build.MANUFACTURER).g(Build.PRODUCT).a();
    }

    private F.e.AbstractC0129e v() {
        return F.e.AbstractC0129e.a().d(3).e(Build.VERSION.RELEASE).b(Build.VERSION.CODENAME).c(AbstractC0409j.y()).a();
    }

    private F.e.d.a.b.AbstractC0120d w() {
        return F.e.d.a.b.AbstractC0120d.a().d("0").c("0").b(0L).a();
    }

    private F.e.d.a.b.AbstractC0122e x(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return y(thread, stackTraceElementArr, 0);
    }

    private F.e.d.a.b.AbstractC0122e y(Thread thread, StackTraceElement[] stackTraceElementArr, int i6) {
        return F.e.d.a.b.AbstractC0122e.a().d(thread.getName()).c(i6).b(r(stackTraceElementArr, i6)).a();
    }

    private List z(f3.e eVar, Thread thread, int i6, boolean z6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(y(thread, eVar.f15375c, i6));
        if (z6) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(x(key, this.f5092d.a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public F.e.d c(F.a aVar) {
        int i6 = this.f5089a.getResources().getConfiguration().orientation;
        return F.e.d.a().g("anr").f(aVar.i()).b(j(i6, a(aVar))).c(l(i6)).a();
    }

    public F.e.d d(Throwable th, Thread thread, String str, long j6, int i6, int i7, boolean z6) {
        int i8 = this.f5089a.getResources().getConfiguration().orientation;
        return F.e.d.a().g(str).f(j6).b(k(i8, f3.e.a(th, this.f5092d), thread, i6, i7, z6)).c(l(i8)).a();
    }

    public Z2.F e(String str, long j6) {
        return b().m(t(str, j6)).a();
    }
}
