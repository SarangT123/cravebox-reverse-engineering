package U3;

import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends o {

    /* renamed from: b, reason: collision with root package name */
    public static final p f4663b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f4664a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements p {
        a() {
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            if (aVar.d() == Date.class) {
                return new c();
            }
            return null;
        }
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.f4664a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (T3.e.d()) {
            arrayList.add(T3.j.c(2, 2));
        }
    }

    private Date e(Z3.a aVar) throws IOException {
        String strW0 = aVar.w0();
        synchronized (this.f4664a) {
            try {
                Iterator it = this.f4664a.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(strW0);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return V3.a.c(strW0, new ParsePosition(0));
                } catch (ParseException e6) {
                    throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as Date; at path " + aVar.R(), e6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // R3.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Date b(Z3.a aVar) throws IOException {
        if (aVar.y0() != Z3.b.NULL) {
            return e(aVar);
        }
        aVar.n0();
        return null;
    }

    @Override // R3.o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(Z3.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.W();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f4664a.get(0);
        synchronized (this.f4664a) {
            str = dateFormat.format(date);
        }
        cVar.A0(str);
    }
}
