package Y2;

import T4.E;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f5582a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5583b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f5584c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String sessionId, long j6) {
        this(sessionId, j6, null, 4, null);
        kotlin.jvm.internal.m.f(sessionId, "sessionId");
    }

    public final Map a() {
        return this.f5584c;
    }

    public final String b() {
        return this.f5582a;
    }

    public final long c() {
        return this.f5583b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.m.b(this.f5582a, cVar.f5582a) && this.f5583b == cVar.f5583b && kotlin.jvm.internal.m.b(this.f5584c, cVar.f5584c);
    }

    public int hashCode() {
        return (((this.f5582a.hashCode() * 31) + Long.hashCode(this.f5583b)) * 31) + this.f5584c.hashCode();
    }

    public String toString() {
        return "EventMetadata(sessionId=" + this.f5582a + ", timestamp=" + this.f5583b + ", additionalCustomKeys=" + this.f5584c + ')';
    }

    public c(String sessionId, long j6, Map additionalCustomKeys) {
        kotlin.jvm.internal.m.f(sessionId, "sessionId");
        kotlin.jvm.internal.m.f(additionalCustomKeys, "additionalCustomKeys");
        this.f5582a = sessionId;
        this.f5583b = j6;
        this.f5584c = additionalCustomKeys;
    }

    public /* synthetic */ c(String str, long j6, Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j6, (i6 & 4) != 0 ? E.g() : map);
    }
}
