package E2;

import G2.a;
import android.text.TextUtils;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.abt.AbtException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f630g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};

    /* renamed from: h, reason: collision with root package name */
    static final DateFormat f631h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);

    /* renamed from: a, reason: collision with root package name */
    private final String f632a;

    /* renamed from: b, reason: collision with root package name */
    private final String f633b;

    /* renamed from: c, reason: collision with root package name */
    private final String f634c;

    /* renamed from: d, reason: collision with root package name */
    private final Date f635d;

    /* renamed from: e, reason: collision with root package name */
    private final long f636e;

    /* renamed from: f, reason: collision with root package name */
    private final long f637f;

    public a(String str, String str2, String str3, Date date, long j6, long j7) {
        this.f632a = str;
        this.f633b = str2;
        this.f634c = str3;
        this.f635d = date;
        this.f636e = j6;
        this.f637f = j7;
    }

    static a a(a.c cVar) {
        String str = cVar.f1382d;
        if (str == null) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        return new a(cVar.f1380b, String.valueOf(cVar.f1381c), str, new Date(cVar.f1391m), cVar.f1383e, cVar.f1388j);
    }

    static a b(Map map) throws AbtException, NumberFormatException, ParseException {
        g(map);
        try {
            return new a((String) map.get("experimentId"), (String) map.get("variantId"), map.containsKey("triggerEvent") ? (String) map.get("triggerEvent") : PointerEventHelper.POINTER_TYPE_UNKNOWN, f631h.parse((String) map.get("experimentStartTime")), Long.parseLong((String) map.get("triggerTimeoutMillis")), Long.parseLong((String) map.get("timeToLiveMillis")));
        } catch (NumberFormatException e6) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e6);
        } catch (ParseException e7) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e7);
        }
    }

    private static void g(Map map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : f630g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    String c() {
        return this.f632a;
    }

    long d() {
        return this.f635d.getTime();
    }

    String e() {
        return this.f633b;
    }

    a.c f(String str) {
        a.c cVar = new a.c();
        cVar.f1379a = str;
        cVar.f1391m = d();
        cVar.f1380b = this.f632a;
        cVar.f1381c = this.f633b;
        cVar.f1382d = TextUtils.isEmpty(this.f634c) ? null : this.f634c;
        cVar.f1383e = this.f636e;
        cVar.f1388j = this.f637f;
        return cVar;
    }
}
