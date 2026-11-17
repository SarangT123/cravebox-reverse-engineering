package kotlin.jvm.internal;

import k5.InterfaceC1642b;
import k5.InterfaceC1645e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j extends AbstractC1649d implements i, InterfaceC1645e {
    private final int arity;
    private final int flags;

    public j(int i6, Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, (i7 & 1) == 1);
        this.arity = i6;
        this.flags = i7 >> 1;
    }

    @Override // kotlin.jvm.internal.AbstractC1649d
    protected InterfaceC1642b computeReflected() {
        return B.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return getName().equals(jVar.getName()) && getSignature().equals(jVar.getSignature()) && this.flags == jVar.flags && this.arity == jVar.arity && m.b(getBoundReceiver(), jVar.getBoundReceiver()) && m.b(getOwner(), jVar.getOwner());
        }
        if (obj instanceof InterfaceC1645e) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // k5.InterfaceC1645e
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // k5.InterfaceC1645e
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // k5.InterfaceC1645e
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // k5.InterfaceC1645e
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // k5.InterfaceC1645e
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC1642b interfaceC1642bCompute = compute();
        if (interfaceC1642bCompute != this) {
            return interfaceC1642bCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.AbstractC1649d
    public InterfaceC1645e getReflected() {
        return (InterfaceC1645e) super.getReflected();
    }
}
