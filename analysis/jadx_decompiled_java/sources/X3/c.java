package X3;

import R3.o;
import R3.p;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class c extends o {

    /* renamed from: b, reason: collision with root package name */
    static final p f5460b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final o f5461a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements p {
        a() {
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            a aVar2 = null;
            if (aVar.d() == Timestamp.class) {
                return new c(dVar.l(Date.class), aVar2);
            }
            return null;
        }
    }

    /* synthetic */ c(o oVar, a aVar) {
        this(oVar);
    }

    @Override // R3.o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Timestamp b(Z3.a aVar) {
        Date date = (Date) this.f5461a.b(aVar);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // R3.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(Z3.c cVar, Timestamp timestamp) {
        this.f5461a.d(cVar, timestamp);
    }

    private c(o oVar) {
        this.f5461a = oVar;
    }
}
