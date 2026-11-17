package U0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final a f4638c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final c f4639d = new c("UNKNOWN", null);

    /* renamed from: a, reason: collision with root package name */
    private final String f4640a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4641b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
        int a();

        c b(byte[] bArr, int i6);
    }

    public c(String name, String str) {
        m.f(name, "name");
        this.f4640a = name;
        this.f4641b = str;
    }

    public final String a() {
        return this.f4640a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return m.b(this.f4640a, cVar.f4640a) && m.b(this.f4641b, cVar.f4641b);
    }

    public int hashCode() {
        int iHashCode = this.f4640a.hashCode() * 31;
        String str = this.f4641b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f4640a;
    }
}
