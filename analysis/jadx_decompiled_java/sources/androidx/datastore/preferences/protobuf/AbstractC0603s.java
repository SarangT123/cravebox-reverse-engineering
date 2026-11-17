package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0586a;
import androidx.datastore.preferences.protobuf.AbstractC0604t;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0603s extends AbstractC0586a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0603s> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected d0 unknownFields = d0.c();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.s$a */
    public static abstract class a extends AbstractC0586a.AbstractC0167a {

        /* renamed from: m, reason: collision with root package name */
        private final AbstractC0603s f8589m;

        /* renamed from: n, reason: collision with root package name */
        protected AbstractC0603s f8590n;

        protected a(AbstractC0603s abstractC0603s) {
            this.f8589m = abstractC0603s;
            if (abstractC0603s.B()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f8590n = q();
        }

        private static void p(Object obj, Object obj2) {
            S.a().d(obj).a(obj, obj2);
        }

        private AbstractC0603s q() {
            return this.f8589m.I();
        }

        public final AbstractC0603s j() {
            AbstractC0603s abstractC0603sD = D();
            if (abstractC0603sD.z()) {
                return abstractC0603sD;
            }
            throw AbstractC0586a.AbstractC0167a.h(abstractC0603sD);
        }

        @Override // androidx.datastore.preferences.protobuf.H.a
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public AbstractC0603s D() {
            if (!this.f8590n.B()) {
                return this.f8590n;
            }
            this.f8590n.C();
            return this.f8590n;
        }

        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarD = a().d();
            aVarD.f8590n = D();
            return aVarD;
        }

        protected final void m() {
            if (this.f8590n.B()) {
                return;
            }
            n();
        }

        protected void n() {
            AbstractC0603s abstractC0603sQ = q();
            p(abstractC0603sQ, this.f8590n);
            this.f8590n = abstractC0603sQ;
        }

        @Override // androidx.datastore.preferences.protobuf.I
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public AbstractC0603s a() {
            return this.f8589m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.s$b */
    protected static class b extends AbstractC0587b {

        /* renamed from: b, reason: collision with root package name */
        private final AbstractC0603s f8591b;

        public b(AbstractC0603s abstractC0603s) {
            this.f8591b = abstractC0603s;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.s$c */
    public static class c extends AbstractC0595j {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.s$d */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final boolean A(AbstractC0603s abstractC0603s, boolean z6) {
        byte bByteValue = ((Byte) abstractC0603s.p(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = S.a().d(abstractC0603s).d(abstractC0603s);
        if (z6) {
            abstractC0603s.q(d.SET_MEMOIZED_IS_INITIALIZED, zD ? abstractC0603s : null);
        }
        return zD;
    }

    protected static AbstractC0604t.b F(AbstractC0604t.b bVar) {
        int size = bVar.size();
        return bVar.k(size == 0 ? 10 : size * 2);
    }

    protected static Object H(H h6, String str, Object[] objArr) {
        return new U(h6, str, objArr);
    }

    protected static AbstractC0603s J(AbstractC0603s abstractC0603s, InputStream inputStream) {
        return j(K(abstractC0603s, AbstractC0592g.g(inputStream), C0597l.b()));
    }

    static AbstractC0603s K(AbstractC0603s abstractC0603s, AbstractC0592g abstractC0592g, C0597l c0597l) throws InvalidProtocolBufferException {
        AbstractC0603s abstractC0603sI = abstractC0603s.I();
        try {
            W wD = S.a().d(abstractC0603sI);
            wD.b(abstractC0603sI, C0593h.O(abstractC0592g), c0597l);
            wD.c(abstractC0603sI);
            return abstractC0603sI;
        } catch (InvalidProtocolBufferException e6) {
            e = e6;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.k(abstractC0603sI);
        } catch (UninitializedMessageException e7) {
            throw e7.a().k(abstractC0603sI);
        } catch (IOException e8) {
            if (e8.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e8.getCause());
            }
            throw new InvalidProtocolBufferException(e8).k(abstractC0603sI);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e9.getCause());
            }
            throw e9;
        }
    }

    protected static void L(Class cls, AbstractC0603s abstractC0603s) {
        abstractC0603s.E();
        defaultInstanceMap.put(cls, abstractC0603s);
    }

    private static AbstractC0603s j(AbstractC0603s abstractC0603s) throws InvalidProtocolBufferException {
        if (abstractC0603s == null || abstractC0603s.z()) {
            return abstractC0603s;
        }
        throw abstractC0603s.g().a().k(abstractC0603s);
    }

    private int n(W w6) {
        return w6 == null ? S.a().d(this).g(this) : w6.g(this);
    }

    protected static AbstractC0604t.b s() {
        return T.e();
    }

    static AbstractC0603s t(Class cls) throws ClassNotFoundException {
        AbstractC0603s abstractC0603s = defaultInstanceMap.get(cls);
        if (abstractC0603s == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC0603s = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (abstractC0603s != null) {
            return abstractC0603s;
        }
        AbstractC0603s abstractC0603sA = ((AbstractC0603s) f0.i(cls)).a();
        if (abstractC0603sA == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC0603sA);
        return abstractC0603sA;
    }

    static Object y(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    boolean B() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    protected void C() {
        S.a().d(this).c(this);
        E();
    }

    void E() {
        this.memoizedSerializedSize &= ViewDefaults.NUMBER_OF_LINES;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public final a d() {
        return (a) p(d.NEW_BUILDER);
    }

    AbstractC0603s I() {
        return (AbstractC0603s) p(d.NEW_MUTABLE_INSTANCE);
    }

    void M(int i6) {
        this.memoizedHashCode = i6;
    }

    void N(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & ViewDefaults.NUMBER_OF_LINES) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public int b() {
        return f(null);
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public void c(CodedOutputStream codedOutputStream) {
        S.a().d(this).e(this, C0594i.P(codedOutputStream));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return S.a().d(this).f(this, (AbstractC0603s) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0586a
    int f(W w6) {
        if (!B()) {
            if (w() != Integer.MAX_VALUE) {
                return w();
            }
            int iN = n(w6);
            N(iN);
            return iN;
        }
        int iN2 = n(w6);
        if (iN2 >= 0) {
            return iN2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iN2);
    }

    public int hashCode() {
        if (B()) {
            return m();
        }
        if (x()) {
            M(m());
        }
        return v();
    }

    Object i() {
        return p(d.BUILD_MESSAGE_INFO);
    }

    void k() {
        this.memoizedHashCode = 0;
    }

    void l() {
        N(ViewDefaults.NUMBER_OF_LINES);
    }

    int m() {
        return S.a().d(this).i(this);
    }

    protected final a o() {
        return (a) p(d.NEW_BUILDER);
    }

    protected Object p(d dVar) {
        return r(dVar, null, null);
    }

    protected Object q(d dVar, Object obj) {
        return r(dVar, obj, null);
    }

    protected abstract Object r(d dVar, Object obj, Object obj2);

    public String toString() {
        return J.f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.I
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final AbstractC0603s a() {
        return (AbstractC0603s) p(d.GET_DEFAULT_INSTANCE);
    }

    int v() {
        return this.memoizedHashCode;
    }

    int w() {
        return this.memoizedSerializedSize & ViewDefaults.NUMBER_OF_LINES;
    }

    boolean x() {
        return v() == 0;
    }

    public final boolean z() {
        return A(this, true);
    }
}
