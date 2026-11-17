package A;

import S4.f;
import S4.l;
import S4.v;
import T4.AbstractC0390o;
import X4.e;
import android.content.Context;
import android.content.SharedPreferences;
import g5.InterfaceC1490a;
import g5.o;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import y.InterfaceC2070f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements InterfaceC2070f {

    /* renamed from: a, reason: collision with root package name */
    private final Function2 f0a;

    /* renamed from: b, reason: collision with root package name */
    private final o f1b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f2c;

    /* renamed from: d, reason: collision with root package name */
    private final String f3d;

    /* renamed from: e, reason: collision with root package name */
    private final Lazy f4e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f5f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: A.a$a, reason: collision with other inner class name */
    public static final class C0000a extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f6m;

        C0000a(e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final e create(Object obj, e eVar) {
            return new C0000a(eVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, e eVar) {
            return ((C0000a) create(obj, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f6m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(true);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends n implements InterfaceC1490a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f7n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f8o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str) {
            super(0);
            this.f7n = context;
            this.f8o = str;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.f7n.getSharedPreferences(this.f8o, 0);
            m.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f9a = new c();

        private c() {
        }

        public static final boolean a(Context context, String name) {
            m.f(context, "context");
            m.f(name, "name");
            return context.deleteSharedPreferences(name);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f10m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f11n;

        /* renamed from: p, reason: collision with root package name */
        int f13p;

        d(e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f11n = obj;
            this.f13p |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(null, this);
        }
    }

    private a(InterfaceC1490a interfaceC1490a, Set set, Function2 function2, o oVar, Context context, String str) {
        this.f0a = function2;
        this.f1b = oVar;
        this.f2c = context;
        this.f3d = str;
        this.f4e = f.b(interfaceC1490a);
        this.f5f = set == A.b.a() ? null : AbstractC0390o.i0(set);
    }

    private final void d(Context context, String str) {
        c.a(context, str);
    }

    private final SharedPreferences e() {
        return (SharedPreferences) this.f4e.getValue();
    }

    @Override // y.InterfaceC2070f
    public Object a(e eVar) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = e().edit();
        Set set = this.f5f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (e().getAll().isEmpty() && (context = this.f2c) != null && (str = this.f3d) != null) {
            d(context, str);
        }
        Set set2 = this.f5f;
        if (set2 != null) {
            set2.clear();
        }
        return v.f4429a;
    }

    @Override // y.InterfaceC2070f
    public Object b(Object obj, e eVar) {
        return this.f1b.c(new A.c(e(), this.f5f), obj, eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // y.InterfaceC2070f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.Object r5, X4.e r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof A.a.d
            if (r0 == 0) goto L13
            r0 = r6
            A.a$d r0 = (A.a.d) r0
            int r1 = r0.f13p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13p = r1
            goto L18
        L13:
            A.a$d r0 = new A.a$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f11n
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f13p
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f10m
            A.a r5 = (A.a) r5
            S4.l.b(r6)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            S4.l.b(r6)
            kotlin.jvm.functions.Function2 r6 = r4.f0a
            r0.f10m = r4
            r0.f13p = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r5 = r4
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r0 = 0
            if (r6 != 0) goto L54
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r0)
            return r5
        L54:
            java.util.Set r6 = r5.f5f
            if (r6 != 0) goto L6e
            android.content.SharedPreferences r5 = r5.e()
            java.util.Map r5 = r5.getAll()
            java.lang.String r6 = "sharedPrefs.all"
            kotlin.jvm.internal.m.e(r5, r6)
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L6c
            goto L91
        L6c:
            r3 = r0
            goto L91
        L6e:
            android.content.SharedPreferences r5 = r5.e()
            if (r6 == 0) goto L7b
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L7b
            goto L6c
        L7b:
            java.util.Iterator r6 = r6.iterator()
        L7f:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r5.contains(r1)
            if (r1 == 0) goto L7f
        L91:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: A.a.c(java.lang.Object, X4.e):java.lang.Object");
    }

    public /* synthetic */ a(Context context, String str, Set set, Function2 function2, o oVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i6 & 4) != 0 ? A.b.a() : set, (i6 & 8) != 0 ? new C0000a(null) : function2, oVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, String sharedPreferencesName, Set keysToMigrate, Function2 shouldRunMigration, o migrate) {
        this(new b(context, sharedPreferencesName), keysToMigrate, shouldRunMigration, migrate, context, sharedPreferencesName);
        m.f(context, "context");
        m.f(sharedPreferencesName, "sharedPreferencesName");
        m.f(keysToMigrate, "keysToMigrate");
        m.f(shouldRunMigration, "shouldRunMigration");
        m.f(migrate, "migrate");
    }
}
