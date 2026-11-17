package l5;

import java.util.Iterator;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class h extends g {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements InterfaceC1677d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f16338a;

        public a(Iterator it) {
            this.f16338a = it;
        }

        @Override // l5.InterfaceC1677d
        public Iterator iterator() {
            return this.f16338a;
        }
    }

    public static InterfaceC1677d a(Iterator it) {
        m.f(it, "<this>");
        return b(new a(it));
    }

    public static final InterfaceC1677d b(InterfaceC1677d interfaceC1677d) {
        m.f(interfaceC1677d, "<this>");
        return interfaceC1677d instanceof C1674a ? interfaceC1677d : new C1674a(interfaceC1677d);
    }
}
