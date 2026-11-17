package l5;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1674a implements InterfaceC1677d {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f16333a;

    public C1674a(InterfaceC1677d sequence) {
        m.f(sequence, "sequence");
        this.f16333a = new AtomicReference(sequence);
    }

    @Override // l5.InterfaceC1677d
    public Iterator iterator() {
        InterfaceC1677d interfaceC1677d = (InterfaceC1677d) this.f16333a.getAndSet(null);
        if (interfaceC1677d != null) {
            return interfaceC1677d.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
