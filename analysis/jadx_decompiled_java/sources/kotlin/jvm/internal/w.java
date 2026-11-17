package kotlin.jvm.internal;

import k5.InterfaceC1642b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class w extends AbstractC1649d implements k5.j {

    /* renamed from: m, reason: collision with root package name */
    private final boolean f16177m;

    public w(Object obj, Class cls, String str, String str2, int i6) {
        super(obj, cls, str, str2, (i6 & 1) == 1);
        this.f16177m = (i6 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.AbstractC1649d
    public InterfaceC1642b compute() {
        return this.f16177m ? this : super.compute();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC1649d
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public k5.j getReflected() {
        if (this.f16177m) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (k5.j) super.getReflected();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            return getOwner().equals(wVar.getOwner()) && getName().equals(wVar.getName()) && getSignature().equals(wVar.getSignature()) && m.b(getBoundReceiver(), wVar.getBoundReceiver());
        }
        if (obj instanceof k5.j) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        InterfaceC1642b interfaceC1642bCompute = compute();
        if (interfaceC1642bCompute != this) {
            return interfaceC1642bCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
