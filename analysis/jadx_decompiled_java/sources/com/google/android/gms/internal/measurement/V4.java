package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.ViewDefaults;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class V4 extends AbstractC1029n4 {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected P5 zzc = P5.a();

    protected static InterfaceC0925b5 A() {
        return C5.d();
    }

    protected static InterfaceC0925b5 B(InterfaceC0925b5 interfaceC0925b5) {
        int size = interfaceC0925b5.size();
        return interfaceC0925b5.s(size + size);
    }

    private static final boolean C(V4 v42, boolean z6) {
        byte bByteValue = ((Byte) v42.D(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zE = B5.a().b(v42.getClass()).e(v42);
        if (z6) {
            v42.D(2, true != zE ? null : v42, null);
        }
        return zE;
    }

    private final int h(E5 e52) {
        return B5.a().b(getClass()).b(this);
    }

    static V4 r(Class cls) throws ClassNotFoundException {
        Map map = zzd;
        V4 v42 = (V4) map.get(cls);
        if (v42 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                v42 = (V4) map.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (v42 != null) {
            return v42;
        }
        V4 v43 = (V4) ((V4) V5.h(cls)).D(6, null, null);
        if (v43 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, v43);
        return v43;
    }

    protected static void s(Class cls, V4 v42) {
        v42.k();
        zzd.put(cls, v42);
    }

    protected static Object t(InterfaceC1077t5 interfaceC1077t5, String str, Object[] objArr) {
        return new D5(interfaceC1077t5, str, objArr);
    }

    static Object u(Method method, Object obj, Object... objArr) {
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

    protected static Z4 v() {
        return W4.d();
    }

    protected static InterfaceC0916a5 w() {
        return C0979h5.d();
    }

    protected static InterfaceC0916a5 z(InterfaceC0916a5 interfaceC0916a5) {
        int size = interfaceC0916a5.size();
        return interfaceC0916a5.s(size + size);
    }

    protected abstract Object D(int i6, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1077t5
    public final int a() {
        if (j()) {
            int iH = h(null);
            if (iH >= 0) {
                return iH;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iH).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iH);
            throw new IllegalStateException(sb.toString());
        }
        int i6 = this.zzb & ViewDefaults.NUMBER_OF_LINES;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int iH2 = h(null);
        if (iH2 >= 0) {
            this.zzb = (this.zzb & androidx.customview.widget.a.INVALID_ID) | iH2;
            return iH2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iH2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iH2);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1077t5
    public final /* synthetic */ InterfaceC1069s5 b() {
        return (T4) D(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1077t5
    public final void c(F4 f42) {
        B5.a().b(getClass()).h(this, G4.L(f42));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1085u5
    public final /* synthetic */ InterfaceC1077t5 d() {
        return (V4) D(6, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return B5.a().b(getClass()).i(this, (V4) obj);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1029n4
    final int f(E5 e52) {
        if (j()) {
            int iB = e52.b(this);
            if (iB >= 0) {
                return iB;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iB).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iB);
            throw new IllegalStateException(sb.toString());
        }
        int i6 = this.zzb & ViewDefaults.NUMBER_OF_LINES;
        if (i6 != Integer.MAX_VALUE) {
            return i6;
        }
        int iB2 = e52.b(this);
        if (iB2 >= 0) {
            this.zzb = (this.zzb & androidx.customview.widget.a.INVALID_ID) | iB2;
            return iB2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iB2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iB2);
        throw new IllegalStateException(sb2.toString());
    }

    public final int hashCode() {
        if (j()) {
            return m();
        }
        int i6 = this.zza;
        if (i6 != 0) {
            return i6;
        }
        int iM = m();
        this.zza = iM;
        return iM;
    }

    public final boolean i() {
        return C(this, true);
    }

    final boolean j() {
        return (this.zzb & androidx.customview.widget.a.INVALID_ID) != 0;
    }

    final void k() {
        this.zzb &= ViewDefaults.NUMBER_OF_LINES;
    }

    final V4 l() {
        return (V4) D(4, null, null);
    }

    final int m() {
        return B5.a().b(getClass()).d(this);
    }

    protected final void n() {
        B5.a().b(getClass()).f(this);
        k();
    }

    protected final T4 o() {
        return (T4) D(5, null, null);
    }

    public final T4 p() {
        T4 t42 = (T4) D(5, null, null);
        t42.q(this);
        return t42;
    }

    final void q(int i6) {
        this.zzb = (this.zzb & androidx.customview.widget.a.INVALID_ID) | ViewDefaults.NUMBER_OF_LINES;
    }

    public final String toString() {
        return AbstractC1093v5.a(this, super.toString());
    }
}
