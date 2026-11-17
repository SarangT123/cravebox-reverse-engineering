package X4;

import X4.i;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements i, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final i f5471m;

    /* renamed from: n, reason: collision with root package name */
    private final i.b f5472n;

    public d(i left, i.b element) {
        m.f(left, "left");
        m.f(element, "element");
        this.f5471m = left;
        this.f5472n = element;
    }

    private final boolean b(i.b bVar) {
        return m.b(f(bVar.getKey()), bVar);
    }

    private final boolean c(d dVar) {
        while (b(dVar.f5472n)) {
            i iVar = dVar.f5471m;
            if (!(iVar instanceof d)) {
                m.d(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return b((i.b) iVar);
            }
            dVar = (d) iVar;
        }
        return false;
    }

    private final int d() {
        int i6 = 2;
        d dVar = this;
        while (true) {
            i iVar = dVar.f5471m;
            dVar = iVar instanceof d ? (d) iVar : null;
            if (dVar == null) {
                return i6;
            }
            i6++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String acc, i.b element) {
        m.f(acc, "acc");
        m.f(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    @Override // X4.i
    public i Z(i iVar) {
        return i.a.b(this, iVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.d() == d() && dVar.c(this);
    }

    @Override // X4.i
    public i.b f(i.c key) {
        m.f(key, "key");
        d dVar = this;
        while (true) {
            i.b bVarF = dVar.f5472n.f(key);
            if (bVarF != null) {
                return bVarF;
            }
            i iVar = dVar.f5471m;
            if (!(iVar instanceof d)) {
                return iVar.f(key);
            }
            dVar = (d) iVar;
        }
    }

    @Override // X4.i
    public i g0(i.c key) {
        m.f(key, "key");
        if (this.f5472n.f(key) != null) {
            return this.f5471m;
        }
        i iVarG0 = this.f5471m.g0(key);
        return iVarG0 == this.f5471m ? this : iVarG0 == j.f5475m ? this.f5472n : new d(iVarG0, this.f5472n);
    }

    public int hashCode() {
        return this.f5471m.hashCode() + this.f5472n.hashCode();
    }

    @Override // X4.i
    public Object j0(Object obj, Function2 operation) {
        m.f(operation, "operation");
        return operation.invoke(this.f5471m.j0(obj, operation), this.f5472n);
    }

    public String toString() {
        return '[' + ((String) j0(PointerEventHelper.POINTER_TYPE_UNKNOWN, new Function2() { // from class: X4.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return d.e((String) obj, (i.b) obj2);
            }
        })) + ']';
    }
}
