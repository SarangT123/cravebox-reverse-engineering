package X3;

import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends o {

    /* renamed from: b, reason: collision with root package name */
    static final p f5458b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final DateFormat f5459a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements p {
        a() {
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            a aVar2 = null;
            if (aVar.d() == Time.class) {
                return new b(aVar2);
            }
            return null;
        }
    }

    /* synthetic */ b(a aVar) {
        this();
    }

    @Override // R3.o
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Time b(Z3.a aVar) throws IOException {
        Time time;
        if (aVar.y0() == Z3.b.NULL) {
            aVar.n0();
            return null;
        }
        String strW0 = aVar.w0();
        try {
            synchronized (this) {
                time = new Time(this.f5459a.parse(strW0).getTime());
            }
            return time;
        } catch (ParseException e6) {
            throw new JsonSyntaxException("Failed parsing '" + strW0 + "' as SQL Time; at path " + aVar.R(), e6);
        }
    }

    @Override // R3.o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(Z3.c cVar, Time time) throws IOException {
        String str;
        if (time == null) {
            cVar.W();
            return;
        }
        synchronized (this) {
            str = this.f5459a.format((Date) time);
        }
        cVar.A0(str);
    }

    private b() {
        this.f5459a = new SimpleDateFormat("hh:mm:ss a");
    }
}
