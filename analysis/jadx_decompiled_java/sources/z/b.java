package z;

import X4.e;
import androidx.datastore.core.CorruptionException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import y.InterfaceC2068d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements InterfaceC2068d {

    /* renamed from: a, reason: collision with root package name */
    private final Function1 f18178a;

    public b(Function1 produceNewData) {
        m.f(produceNewData, "produceNewData");
        this.f18178a = produceNewData;
    }

    @Override // y.InterfaceC2068d
    public Object a(CorruptionException corruptionException, e eVar) {
        return this.f18178a.d(corruptionException);
    }
}
