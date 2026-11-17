package X3;

import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a extends o {

    /* renamed from: b, reason: collision with root package name */
    static final p f5456b = new C0107a();

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f5457a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: X3.a$a, reason: collision with other inner class name */
    class C0107a implements p {
        C0107a() {
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            C0107a c0107a = null;
            if (aVar.d() == Date.class) {
                return new a(c0107a);
            }
            return null;
        }
    }

    /* synthetic */ a(C0107a c0107a) {
        this();
    }

    @Override // R3.o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Date b(Z3.a aVar) throws IOException {
        java.util.Date date;
        if (aVar.y0() == Z3.b.NULL) {
            aVar.n0();
            return null;
        }
        String strW0 = aVar.w0();
        try {
            synchronized (this) {
                date = this.f5457a.parse(strW0);
            }
            return new Date(date.getTime());
        } catch (ParseException e6) {
            throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as SQL Date; at path " + aVar.R(), e6);
        }
    }

    @Override // R3.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(Z3.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.W();
            return;
        }
        synchronized (this) {
            str = this.f5457a.format((java.util.Date) date);
        }
        cVar.A0(str);
    }

    private a() {
        this.f5457a = new SimpleDateFormat("MMM d, yyyy");
    }
}
