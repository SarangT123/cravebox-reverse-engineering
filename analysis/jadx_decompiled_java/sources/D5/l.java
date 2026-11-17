package D5;

import C5.c;
import T4.E;
import j5.C1615a;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l extends a {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2163b f531a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2163b f532b;

    public /* synthetic */ l(InterfaceC2163b interfaceC2163b, InterfaceC2163b interfaceC2163b2, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2163b, interfaceC2163b2);
    }

    @Override // z5.InterfaceC2163b, z5.InterfaceC2164c, z5.InterfaceC2162a
    public abstract B5.d a();

    @Override // z5.InterfaceC2164c
    public void d(C5.f encoder, Object obj) {
        kotlin.jvm.internal.m.f(encoder, "encoder");
        int iJ = j(obj);
        B5.d dVarA = a();
        C5.d dVarP = encoder.p(dVarA, iJ);
        Iterator itI = i(obj);
        int i6 = 0;
        while (itI.hasNext()) {
            Map.Entry entry = (Map.Entry) itI.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i7 = i6 + 1;
            dVarP.d(a(), i6, r(), key);
            i6 += 2;
            dVarP.d(a(), i7, s(), value);
        }
        dVarP.a(dVarA);
    }

    public final InterfaceC2163b r() {
        return this.f531a;
    }

    public final InterfaceC2163b s() {
        return this.f532b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // D5.a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void l(C5.c decoder, Map builder, int i6, int i7) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        kotlin.jvm.internal.m.f(builder, "builder");
        if (i7 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        C1615a c1615aK = j5.d.k(j5.d.l(0, i7 * 2), 2);
        int iC = c1615aK.c();
        int iD = c1615aK.d();
        int iE = c1615aK.e();
        if ((iE <= 0 || iC > iD) && (iE >= 0 || iD > iC)) {
            return;
        }
        while (true) {
            m(decoder, i6 + iC, builder, false);
            if (iC == iD) {
                return;
            } else {
                iC += iE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // D5.a
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void m(C5.c decoder, int i6, Map builder, boolean z6) {
        int iD;
        kotlin.jvm.internal.m.f(decoder, "decoder");
        kotlin.jvm.internal.m.f(builder, "builder");
        Object objC = c.a.c(decoder, a(), i6, this.f531a, null, 8, null);
        if (z6) {
            iD = decoder.d(a());
            if (iD != i6 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i6 + ", returned index for value: " + iD).toString());
            }
        } else {
            iD = i6 + 1;
        }
        int i7 = iD;
        builder.put(objC, (!builder.containsKey(objC) || (this.f532b.a().e() instanceof B5.c)) ? c.a.c(decoder, a(), i7, this.f532b, null, 8, null) : decoder.i(a(), i7, this.f532b, E.h(builder, objC)));
    }

    private l(InterfaceC2163b interfaceC2163b, InterfaceC2163b interfaceC2163b2) {
        super(null);
        this.f531a = interfaceC2163b;
        this.f532b = interfaceC2163b2;
    }
}
