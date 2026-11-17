package G5;

import androidx.appcompat.app.y;
import java.util.List;
import java.util.Map;
import k5.InterfaceC1643c;
import kotlin.jvm.internal.m;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends b {

    /* renamed from: a, reason: collision with root package name */
    private final Map f1806a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f1807b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f1808c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f1809d;

    /* renamed from: e, reason: collision with root package name */
    private final Map f1810e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f1811f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Map class2ContextualFactory, Map polyBase2Serializers, Map polyBase2DefaultSerializerProvider, Map polyBase2NamedSerializers, Map polyBase2DefaultDeserializerProvider, boolean z6) {
        super(null);
        m.f(class2ContextualFactory, "class2ContextualFactory");
        m.f(polyBase2Serializers, "polyBase2Serializers");
        m.f(polyBase2DefaultSerializerProvider, "polyBase2DefaultSerializerProvider");
        m.f(polyBase2NamedSerializers, "polyBase2NamedSerializers");
        m.f(polyBase2DefaultDeserializerProvider, "polyBase2DefaultDeserializerProvider");
        this.f1806a = class2ContextualFactory;
        this.f1807b = polyBase2Serializers;
        this.f1808c = polyBase2DefaultSerializerProvider;
        this.f1809d = polyBase2NamedSerializers;
        this.f1810e = polyBase2DefaultDeserializerProvider;
        this.f1811f = z6;
    }

    @Override // G5.b
    public InterfaceC2163b a(InterfaceC1643c kClass, List typeArgumentsSerializers) {
        m.f(kClass, "kClass");
        m.f(typeArgumentsSerializers, "typeArgumentsSerializers");
        y.a(this.f1806a.get(kClass));
        return null;
    }
}
