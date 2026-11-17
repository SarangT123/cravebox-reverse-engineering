package E1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f625a;

    private c(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f625a = str;
    }

    public static c b(String str) {
        return new c(str);
    }

    public String a() {
        return this.f625a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return this.f625a.equals(((c) obj).f625a);
        }
        return false;
    }

    public int hashCode() {
        return this.f625a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f625a + "\"}";
    }
}
