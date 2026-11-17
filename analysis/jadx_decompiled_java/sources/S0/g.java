package S0;

import android.icu.util.ULocale;
import android.text.TextUtils;
import com.facebook.hermes.intl.JSRangeErrorException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements b {

    /* renamed from: a, reason: collision with root package name */
    private ULocale f4357a;

    /* renamed from: b, reason: collision with root package name */
    private ULocale.Builder f4358b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4359c;

    private g(ULocale uLocale) {
        this.f4358b = null;
        this.f4359c = false;
        this.f4357a = uLocale;
    }

    public static b i() {
        return new g(ULocale.getDefault(ULocale.Category.FORMAT));
    }

    public static b j(String str) {
        return new g(str);
    }

    public static b k(ULocale uLocale) {
        return new g(uLocale);
    }

    private void l() throws JSRangeErrorException {
        if (this.f4359c) {
            try {
                this.f4357a = this.f4358b.build();
                this.f4359c = false;
            } catch (RuntimeException e6) {
                throw new JSRangeErrorException(e6.getMessage());
            }
        }
    }

    @Override // S0.b
    public String a() {
        return h().toLanguageTag();
    }

    @Override // S0.b
    public HashMap b() throws JSRangeErrorException {
        l();
        HashMap map = new HashMap();
        Iterator<String> keywords = this.f4357a.getKeywords();
        if (keywords != null) {
            while (keywords.hasNext()) {
                String next = keywords.next();
                map.put(i.b(next), this.f4357a.getKeywordValue(next));
            }
        }
        return map;
    }

    @Override // S0.b
    public ArrayList c(String str) throws JSRangeErrorException {
        l();
        String strA = i.a(str);
        ArrayList arrayList = new ArrayList();
        String keywordValue = this.f4357a.getKeywordValue(strA);
        if (keywordValue != null && !keywordValue.isEmpty()) {
            Collections.addAll(arrayList, keywordValue.split("-|_"));
        }
        return arrayList;
    }

    @Override // S0.b
    public b e() throws JSRangeErrorException {
        l();
        return new g(this.f4357a);
    }

    @Override // S0.b
    public String f() {
        return d().toLanguageTag();
    }

    @Override // S0.b
    public void g(String str, ArrayList arrayList) throws JSRangeErrorException {
        l();
        if (this.f4358b == null) {
            this.f4358b = new ULocale.Builder().setLocale(this.f4357a);
        }
        try {
            this.f4358b.setUnicodeLocaleKeyword(str, TextUtils.join("-", arrayList));
            this.f4359c = true;
        } catch (RuntimeException e6) {
            throw new JSRangeErrorException(e6.getMessage());
        }
    }

    @Override // S0.b
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public ULocale h() throws JSRangeErrorException {
        l();
        return this.f4357a;
    }

    @Override // S0.b
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public ULocale d() throws JSRangeErrorException {
        l();
        ULocale.Builder builder = new ULocale.Builder();
        builder.setLocale(this.f4357a);
        builder.clearExtensions();
        return builder.build();
    }

    private g(String str) throws JSRangeErrorException {
        this.f4357a = null;
        this.f4358b = null;
        this.f4359c = false;
        ULocale.Builder builder = new ULocale.Builder();
        this.f4358b = builder;
        try {
            builder.setLanguageTag(str);
            this.f4359c = true;
        } catch (RuntimeException e6) {
            throw new JSRangeErrorException(e6.getMessage());
        }
    }
}
