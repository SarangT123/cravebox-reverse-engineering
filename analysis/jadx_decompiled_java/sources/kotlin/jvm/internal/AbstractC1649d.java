package kotlin.jvm.internal;

import f5.C1473b;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import k5.InterfaceC1642b;
import k5.InterfaceC1644d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: kotlin.jvm.internal.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1649d implements InterfaceC1642b, Serializable {
    public static final Object NO_RECEIVER = a.f16165m;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC1642b reflected;
    private final String signature;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: kotlin.jvm.internal.d$a */
    private static class a implements Serializable {

        /* renamed from: m, reason: collision with root package name */
        private static final a f16165m = new a();

        private a() {
        }
    }

    protected AbstractC1649d(Object obj, Class cls, String str, String str2, boolean z6) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z6;
    }

    @Override // k5.InterfaceC1642b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // k5.InterfaceC1642b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC1642b compute() {
        InterfaceC1642b interfaceC1642b = this.reflected;
        if (interfaceC1642b != null) {
            return interfaceC1642b;
        }
        InterfaceC1642b interfaceC1642bComputeReflected = computeReflected();
        this.reflected = interfaceC1642bComputeReflected;
        return interfaceC1642bComputeReflected;
    }

    protected abstract InterfaceC1642b computeReflected();

    @Override // k5.InterfaceC1641a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public InterfaceC1644d getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? B.c(cls) : B.b(cls);
    }

    @Override // k5.InterfaceC1642b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    protected InterfaceC1642b getReflected() {
        InterfaceC1642b interfaceC1642bCompute = compute();
        if (interfaceC1642bCompute != this) {
            return interfaceC1642bCompute;
        }
        throw new C1473b();
    }

    @Override // k5.InterfaceC1642b
    public k5.k getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // k5.InterfaceC1642b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // k5.InterfaceC1642b
    public k5.l getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // k5.InterfaceC1642b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // k5.InterfaceC1642b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // k5.InterfaceC1642b
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
