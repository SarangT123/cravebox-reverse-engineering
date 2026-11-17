package L3;

import com.facebook.react.uimanager.ViewProps;
import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a implements Serializable {

    /* renamed from: o, reason: collision with root package name */
    public static final a f3017o = new a(ViewProps.NONE, l.REQUIRED);

    /* renamed from: m, reason: collision with root package name */
    private final String f3018m;

    /* renamed from: n, reason: collision with root package name */
    private final l f3019n;

    public a(String str, l lVar) {
        if (str == null) {
            throw new IllegalArgumentException("The algorithm name must not be null");
        }
        this.f3018m = str;
        this.f3019n = lVar;
    }

    public static a b(String str) {
        if (str == null) {
            return null;
        }
        return new a(str);
    }

    public final String a() {
        return this.f3018m;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && toString().equals(obj.toString());
    }

    public final int hashCode() {
        return this.f3018m.hashCode();
    }

    public final String toString() {
        return this.f3018m;
    }

    public a(String str) {
        this(str, null);
    }
}
