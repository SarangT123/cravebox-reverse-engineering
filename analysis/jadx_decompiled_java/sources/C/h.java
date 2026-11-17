package C;

import B.f;
import B.g;
import B.h;
import C.f;
import S4.v;
import T4.AbstractC0390o;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.AbstractC0591f;
import androidx.datastore.preferences.protobuf.AbstractC0603s;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;
import y.InterfaceC2062D;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h implements InterfaceC2062D {

    /* renamed from: a, reason: collision with root package name */
    public static final h f217a = new h();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f218a;

        static {
            int[] iArr = new int[h.b.values().length];
            try {
                iArr[h.b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.b.INTEGER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.b.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[h.b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[h.b.STRING_SET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[h.b.BYTES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[h.b.VALUE_NOT_SET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f218a = iArr;
        }
    }

    private h() {
    }

    private final void d(String str, B.h hVar, c cVar) throws CorruptionException {
        h.b bVarG0 = hVar.g0();
        switch (bVarG0 == null ? -1 : a.f218a[bVarG0.ordinal()]) {
            case -1:
                throw new CorruptionException("Value case is null.", null, 2, null);
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                cVar.i(i.a(str), Boolean.valueOf(hVar.X()));
                return;
            case 2:
                cVar.i(i.d(str), Float.valueOf(hVar.b0()));
                return;
            case 3:
                cVar.i(i.c(str), Double.valueOf(hVar.a0()));
                return;
            case 4:
                cVar.i(i.e(str), Integer.valueOf(hVar.c0()));
                return;
            case 5:
                cVar.i(i.f(str), Long.valueOf(hVar.d0()));
                return;
            case 6:
                f.a aVarG = i.g(str);
                String strE0 = hVar.e0();
                m.e(strE0, "value.string");
                cVar.i(aVarG, strE0);
                return;
            case 7:
                f.a aVarH = i.h(str);
                List listT = hVar.f0().T();
                m.e(listT, "value.stringSet.stringsList");
                cVar.i(aVarH, AbstractC0390o.j0(listT));
                return;
            case 8:
                f.a aVarB = i.b(str);
                byte[] bArrW = hVar.Y().w();
                m.e(bArrW, "value.bytes.toByteArray()");
                cVar.i(aVarB, bArrW);
                return;
            case 9:
                throw new CorruptionException("Value not set.", null, 2, null);
        }
    }

    private final B.h f(Object obj) {
        if (obj instanceof Boolean) {
            AbstractC0603s abstractC0603sJ = B.h.h0().r(((Boolean) obj).booleanValue()).j();
            m.e(abstractC0603sJ, "newBuilder().setBoolean(value).build()");
            return (B.h) abstractC0603sJ;
        }
        if (obj instanceof Float) {
            AbstractC0603s abstractC0603sJ2 = B.h.h0().v(((Number) obj).floatValue()).j();
            m.e(abstractC0603sJ2, "newBuilder().setFloat(value).build()");
            return (B.h) abstractC0603sJ2;
        }
        if (obj instanceof Double) {
            AbstractC0603s abstractC0603sJ3 = B.h.h0().u(((Number) obj).doubleValue()).j();
            m.e(abstractC0603sJ3, "newBuilder().setDouble(value).build()");
            return (B.h) abstractC0603sJ3;
        }
        if (obj instanceof Integer) {
            AbstractC0603s abstractC0603sJ4 = B.h.h0().w(((Number) obj).intValue()).j();
            m.e(abstractC0603sJ4, "newBuilder().setInteger(value).build()");
            return (B.h) abstractC0603sJ4;
        }
        if (obj instanceof Long) {
            AbstractC0603s abstractC0603sJ5 = B.h.h0().z(((Number) obj).longValue()).j();
            m.e(abstractC0603sJ5, "newBuilder().setLong(value).build()");
            return (B.h) abstractC0603sJ5;
        }
        if (obj instanceof String) {
            AbstractC0603s abstractC0603sJ6 = B.h.h0().A((String) obj).j();
            m.e(abstractC0603sJ6, "newBuilder().setString(value).build()");
            return (B.h) abstractC0603sJ6;
        }
        if (obj instanceof Set) {
            h.a aVarH0 = B.h.h0();
            g.a aVarU = B.g.U();
            m.d(obj, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            AbstractC0603s abstractC0603sJ7 = aVarH0.B(aVarU.r((Set) obj)).j();
            m.e(abstractC0603sJ7, "newBuilder()\n           …                 .build()");
            return (B.h) abstractC0603sJ7;
        }
        if (obj instanceof byte[]) {
            AbstractC0603s abstractC0603sJ8 = B.h.h0().s(AbstractC0591f.i((byte[]) obj)).j();
            m.e(abstractC0603sJ8, "newBuilder().setBytes(By….copyFrom(value)).build()");
            return (B.h) abstractC0603sJ8;
        }
        throw new IllegalStateException("PreferencesSerializer does not support type: " + obj.getClass().getName());
    }

    @Override // y.InterfaceC2062D
    public Object c(InputStream inputStream, X4.e eVar) throws CorruptionException {
        B.f fVarA = B.d.f83a.a(inputStream);
        c cVarB = g.b(new f.b[0]);
        Map mapR = fVarA.R();
        m.e(mapR, "preferencesProto.preferencesMap");
        for (Map.Entry entry : mapR.entrySet()) {
            String name = (String) entry.getKey();
            B.h value = (B.h) entry.getValue();
            h hVar = f217a;
            m.e(name, "name");
            m.e(value, "value");
            hVar.d(name, value, cVarB);
        }
        return cVarB.d();
    }

    @Override // y.InterfaceC2062D
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public f b() {
        return g.a();
    }

    @Override // y.InterfaceC2062D
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Object a(f fVar, OutputStream outputStream, X4.e eVar) {
        Map mapA = fVar.a();
        f.a aVarU = B.f.U();
        for (Map.Entry entry : mapA.entrySet()) {
            aVarU.r(((f.a) entry.getKey()).a(), f(entry.getValue()));
        }
        ((B.f) aVarU.j()).h(outputStream);
        return v.f4429a;
    }
}
