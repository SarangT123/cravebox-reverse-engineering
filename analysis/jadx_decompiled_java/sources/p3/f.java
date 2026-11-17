package p3;

import Q2.A;
import android.content.Context;
import android.util.Base64OutputStream;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p3.j;
import r3.InterfaceC1868b;
import y2.AbstractC2124j;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f implements i, j {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1868b f16872a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f16873b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1868b f16874c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f16875d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f16876e;

    private f(final Context context, final String str, Set set, InterfaceC1868b interfaceC1868b, Executor executor) {
        this(new Q2.t(new InterfaceC1868b() { // from class: p3.c
            @Override // r3.InterfaceC1868b
            public final Object get() {
                return f.d(context, str);
            }
        }), set, executor, interfaceC1868b, context);
    }

    public static /* synthetic */ String c(f fVar) {
        String string;
        synchronized (fVar) {
            try {
                v vVar = (v) fVar.f16872a.get();
                List listG = vVar.g();
                vVar.f();
                JSONArray jSONArray = new JSONArray();
                for (int i6 = 0; i6 < listG.size(); i6++) {
                    w wVar = (w) listG.get(i6);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", wVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) wVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    public static /* synthetic */ v d(Context context, String str) {
        return new v(context, str);
    }

    public static /* synthetic */ f e(A a6, Q2.d dVar) {
        return new f((Context) dVar.a(Context.class), ((com.google.firebase.f) dVar.a(com.google.firebase.f.class)).s(), dVar.d(g.class), dVar.c(z3.i.class), (Executor) dVar.e(a6));
    }

    public static /* synthetic */ Void f(f fVar) {
        synchronized (fVar) {
            ((v) fVar.f16872a.get()).o(System.currentTimeMillis(), ((z3.i) fVar.f16874c.get()).a());
        }
        return null;
    }

    public static Q2.c g() {
        final A a6 = A.a(H2.a.class, Executor.class);
        return Q2.c.f(f.class, i.class, j.class).b(Q2.q.l(Context.class)).b(Q2.q.l(com.google.firebase.f.class)).b(Q2.q.o(g.class)).b(Q2.q.n(z3.i.class)).b(Q2.q.k(a6)).f(new Q2.g() { // from class: p3.b
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return f.e(a6, dVar);
            }
        }).d();
    }

    @Override // p3.i
    public AbstractC2124j a() {
        return !androidx.core.os.m.a(this.f16873b) ? AbstractC2127m.e(PointerEventHelper.POINTER_TYPE_UNKNOWN) : AbstractC2127m.c(this.f16876e, new Callable() { // from class: p3.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.c(this.f16870m);
            }
        });
    }

    @Override // p3.j
    public synchronized j.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        v vVar = (v) this.f16872a.get();
        if (!vVar.m(jCurrentTimeMillis)) {
            return j.a.NONE;
        }
        vVar.k();
        return j.a.GLOBAL;
    }

    public AbstractC2124j h() {
        return this.f16875d.size() <= 0 ? AbstractC2127m.e(null) : !androidx.core.os.m.a(this.f16873b) ? AbstractC2127m.e(null) : AbstractC2127m.c(this.f16876e, new Callable() { // from class: p3.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return f.f(this.f16871m);
            }
        });
    }

    f(InterfaceC1868b interfaceC1868b, Set set, Executor executor, InterfaceC1868b interfaceC1868b2, Context context) {
        this.f16872a = interfaceC1868b;
        this.f16875d = set;
        this.f16876e = executor;
        this.f16874c = interfaceC1868b2;
        this.f16873b = context;
    }
}
