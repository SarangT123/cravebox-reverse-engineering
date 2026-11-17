package U3;

import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d extends o {

    /* renamed from: a, reason: collision with root package name */
    private final b f4665a;

    /* renamed from: b, reason: collision with root package name */
    private final List f4666b;

    private Date e(Z3.a aVar) throws IOException {
        String strW0 = aVar.w0();
        synchronized (this.f4666b) {
            try {
                Iterator it = this.f4666b.iterator();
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
        if (aVar.y0() == Z3.b.NULL) {
            aVar.n0();
            return null;
        }
        return this.f4665a.d(e(aVar));
    }

    @Override // R3.o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(Z3.c cVar, Date date) throws IOException {
        String str;
        if (date == null) {
            cVar.W();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f4666b.get(0);
        synchronized (this.f4666b) {
            str = dateFormat.format(date);
        }
        cVar.A0(str);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f4666b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    private d(b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f4666b = arrayList;
        Objects.requireNonNull(bVar);
        this.f4665a = bVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    private d(b bVar, int i6, int i7) {
        ArrayList arrayList = new ArrayList();
        this.f4666b = arrayList;
        Objects.requireNonNull(bVar);
        this.f4665a = bVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i6, i7, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i6, i7));
        }
        if (T3.e.d()) {
            arrayList.add(T3.j.c(i6, i7));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class b {

        /* renamed from: b, reason: collision with root package name */
        public static final b f4667b = new a(Date.class);

        /* renamed from: a, reason: collision with root package name */
        private final Class f4668a;

        protected b(Class cls) {
            this.f4668a = cls;
        }

        private p c(d dVar) {
            return m.a(this.f4668a, dVar);
        }

        public final p a(int i6, int i7) {
            return c(new d(this, i6, i7));
        }

        public final p b(String str) {
            return c(new d(this, str));
        }

        protected abstract Date d(Date date);

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends b {
            a(Class cls) {
                super(cls);
            }

            @Override // U3.d.b
            protected Date d(Date date) {
                return date;
            }
        }
    }
}
