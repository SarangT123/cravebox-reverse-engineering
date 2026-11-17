package Q3;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final h f4125n = new h("sig");

    /* renamed from: o, reason: collision with root package name */
    public static final h f4126o = new h("enc");

    /* renamed from: m, reason: collision with root package name */
    private final String f4127m;

    public h(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The key use identifier must not be null");
        }
        this.f4127m = str;
    }

    public static h b(String str) throws ParseException {
        if (str == null) {
            return null;
        }
        h hVar = f4125n;
        if (str.equals(hVar.a())) {
            return hVar;
        }
        h hVar2 = f4126o;
        if (str.equals(hVar2.a())) {
            return hVar2;
        }
        if (str.trim().isEmpty()) {
            throw new ParseException("JWK use value must not be empty or blank", 0);
        }
        return new h(str);
    }

    public String a() {
        return this.f4127m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return Objects.equals(this.f4127m, ((h) obj).f4127m);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f4127m);
    }

    public String toString() {
        return a();
    }
}
