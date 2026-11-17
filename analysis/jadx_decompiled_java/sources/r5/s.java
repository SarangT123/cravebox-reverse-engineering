package r5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import q5.EnumC1853a;
import s5.AbstractC1910a;
import s5.AbstractC1912c;
import s5.AbstractC1921l;
import s5.InterfaceC1919j;
import t5.C;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class s extends AbstractC1910a implements n, InterfaceC1872c, InterfaceC1919j {

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17167q = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: p, reason: collision with root package name */
    private int f17168p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17169m;

        /* renamed from: n, reason: collision with root package name */
        Object f17170n;

        /* renamed from: o, reason: collision with root package name */
        Object f17171o;

        /* renamed from: p, reason: collision with root package name */
        Object f17172p;

        /* renamed from: q, reason: collision with root package name */
        Object f17173q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f17174r;

        /* renamed from: t, reason: collision with root package name */
        int f17176t;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17174r = obj;
            this.f17176t |= androidx.customview.widget.a.INVALID_ID;
            return s.this.c(null, this);
        }
    }

    public s(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean m(Object obj, Object obj2) {
        int i6;
        AbstractC1912c[] abstractC1912cArrI;
        synchronized (this) {
            Object obj3 = f17167q.get(this);
            if (obj != null && !kotlin.jvm.internal.m.b(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.m.b(obj3, obj2)) {
                return true;
            }
            f17167q.set(this, obj2);
            int i7 = this.f17168p;
            if ((i7 & 1) != 0) {
                this.f17168p = i7 + 2;
                return true;
            }
            int i8 = i7 + 1;
            this.f17168p = i8;
            AbstractC1912c[] abstractC1912cArrI2 = i();
            S4.v vVar = S4.v.f4429a;
            while (true) {
                u[] uVarArr = (u[]) abstractC1912cArrI2;
                if (uVarArr != null) {
                    for (u uVar : uVarArr) {
                        if (uVar != null) {
                            uVar.g();
                        }
                    }
                }
                synchronized (this) {
                    i6 = this.f17168p;
                    if (i6 == i8) {
                        this.f17168p = i8 + 1;
                        return true;
                    }
                    abstractC1912cArrI = i();
                    S4.v vVar2 = S4.v.f4429a;
                }
                abstractC1912cArrI2 = abstractC1912cArrI;
                i8 = i6;
            }
        }
    }

    @Override // s5.InterfaceC1919j
    public InterfaceC1872c a(X4.i iVar, int i6, EnumC1853a enumC1853a) {
        return t.d(this, iVar, i6, enumC1853a);
    }

    @Override // r5.n
    public boolean b(Object obj, Object obj2) {
        if (obj == null) {
            obj = AbstractC1921l.f17300a;
        }
        if (obj2 == null) {
            obj2 = AbstractC1921l.f17300a;
        }
        return m(obj, obj2);
    }

    /* JADX WARN: Path cross not found for [B:29:0x008f, B:45:0x00c5], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:33:0x009e, B:35:0x00a4], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x00a4, B:33:0x009e], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x00a4, B:43:0x00bf], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:45:0x00c5, B:29:0x008f], limit reached: 48 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    @Override // r5.InterfaceC1872c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(r5.InterfaceC1873d r11, X4.e r12) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.s.c(r5.d, X4.e):java.lang.Object");
    }

    @Override // r5.InterfaceC1873d
    public Object f(Object obj, X4.e eVar) {
        setValue(obj);
        return S4.v.f4429a;
    }

    @Override // r5.n
    public Object getValue() {
        C c6 = AbstractC1921l.f17300a;
        Object obj = f17167q.get(this);
        if (obj == c6) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s5.AbstractC1910a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public u e() {
        return new u();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // s5.AbstractC1910a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public u[] g(int i6) {
        return new u[i6];
    }

    @Override // r5.n
    public void setValue(Object obj) {
        if (obj == null) {
            obj = AbstractC1921l.f17300a;
        }
        m(null, obj);
    }
}
