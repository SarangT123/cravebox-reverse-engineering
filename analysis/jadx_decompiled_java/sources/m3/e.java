package m3;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import k3.C1626b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e implements k3.d, k3.f {

    /* renamed from: a, reason: collision with root package name */
    private e f16410a = null;

    /* renamed from: b, reason: collision with root package name */
    private boolean f16411b = true;

    /* renamed from: c, reason: collision with root package name */
    private final JsonWriter f16412c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f16413d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f16414e;

    /* renamed from: f, reason: collision with root package name */
    private final k3.c f16415f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f16416g;

    e(Writer writer, Map map, Map map2, k3.c cVar, boolean z6) {
        this.f16412c = new JsonWriter(writer);
        this.f16413d = map;
        this.f16414e = map2;
        this.f16415f = cVar;
        this.f16416g = z6;
    }

    private boolean t(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    private e w(String str, Object obj) throws IOException {
        y();
        this.f16412c.name(str);
        if (obj != null) {
            return k(obj, false);
        }
        this.f16412c.nullValue();
        return this;
    }

    private e x(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        y();
        this.f16412c.name(str);
        return k(obj, false);
    }

    private void y() throws IOException {
        if (!this.f16411b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        e eVar = this.f16410a;
        if (eVar != null) {
            eVar.y();
            this.f16410a.f16411b = false;
            this.f16410a = null;
            this.f16412c.endObject();
        }
    }

    @Override // k3.d
    public k3.d a(C1626b c1626b, double d6) {
        return m(c1626b.b(), d6);
    }

    @Override // k3.d
    public k3.d b(C1626b c1626b, long j6) {
        return o(c1626b.b(), j6);
    }

    @Override // k3.d
    public k3.d c(C1626b c1626b, int i6) {
        return n(c1626b.b(), i6);
    }

    @Override // k3.d
    public k3.d f(C1626b c1626b, Object obj) {
        return p(c1626b.b(), obj);
    }

    @Override // k3.d
    public k3.d g(C1626b c1626b, boolean z6) {
        return q(c1626b.b(), z6);
    }

    public e h(double d6) throws IOException {
        y();
        this.f16412c.value(d6);
        return this;
    }

    public e i(int i6) throws IOException {
        y();
        this.f16412c.value(i6);
        return this;
    }

    public e j(long j6) throws IOException {
        y();
        this.f16412c.value(j6);
        return this;
    }

    e k(Object obj, boolean z6) {
        if (z6 && t(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f16412c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f16412c.value((Number) obj);
            return this;
        }
        int i6 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f16412c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    k(it.next(), false);
                }
                this.f16412c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f16412c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        p((String) key, entry.getValue());
                    } catch (ClassCastException e6) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e6);
                    }
                }
                this.f16412c.endObject();
                return this;
            }
            k3.c cVar = (k3.c) this.f16413d.get(obj.getClass());
            if (cVar != null) {
                return v(cVar, obj, z6);
            }
            k3.e eVar = (k3.e) this.f16414e.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return v(this.f16415f, obj, z6);
            }
            if (obj instanceof f) {
                i(((f) obj).c());
                return this;
            }
            d(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return s((byte[]) obj);
        }
        this.f16412c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i6 < length) {
                this.f16412c.value(r6[i6]);
                i6++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i6 < length2) {
                j(jArr[i6]);
                i6++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i6 < length3) {
                this.f16412c.value(dArr[i6]);
                i6++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i6 < length4) {
                this.f16412c.value(zArr[i6]);
                i6++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                k(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                k(obj2, false);
            }
        }
        this.f16412c.endArray();
        return this;
    }

    @Override // k3.f
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public e d(String str) throws IOException {
        y();
        this.f16412c.value(str);
        return this;
    }

    public e m(String str, double d6) throws IOException {
        y();
        this.f16412c.name(str);
        return h(d6);
    }

    public e n(String str, int i6) throws IOException {
        y();
        this.f16412c.name(str);
        return i(i6);
    }

    public e o(String str, long j6) throws IOException {
        y();
        this.f16412c.name(str);
        return j(j6);
    }

    public e p(String str, Object obj) {
        return this.f16416g ? x(str, obj) : w(str, obj);
    }

    public e q(String str, boolean z6) throws IOException {
        y();
        this.f16412c.name(str);
        return e(z6);
    }

    @Override // k3.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public e e(boolean z6) throws IOException {
        y();
        this.f16412c.value(z6);
        return this;
    }

    public e s(byte[] bArr) throws IOException {
        y();
        if (bArr == null) {
            this.f16412c.nullValue();
            return this;
        }
        this.f16412c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    void u() {
        y();
        this.f16412c.flush();
    }

    e v(k3.c cVar, Object obj, boolean z6) throws IOException {
        if (!z6) {
            this.f16412c.beginObject();
        }
        cVar.a(obj, this);
        if (!z6) {
            this.f16412c.endObject();
        }
        return this;
    }
}
