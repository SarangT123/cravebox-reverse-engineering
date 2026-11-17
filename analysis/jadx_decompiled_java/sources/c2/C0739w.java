package c2;

import android.os.Bundle;
import com.google.android.gms.common.api.a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0739w implements a.d {

    /* renamed from: n, reason: collision with root package name */
    public static final C0739w f9725n = a().a();

    /* renamed from: m, reason: collision with root package name */
    private final String f9726m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.w$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f9727a;

        /* synthetic */ a(AbstractC0741y abstractC0741y) {
        }

        public C0739w a() {
            return new C0739w(this.f9727a, null);
        }

        public a b(String str) {
            this.f9727a = str;
            return this;
        }
    }

    /* synthetic */ C0739w(String str, AbstractC0742z abstractC0742z) {
        this.f9726m = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f9726m;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0739w) {
            return AbstractC0731n.a(this.f9726m, ((C0739w) obj).f9726m);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0731n.b(this.f9726m);
    }
}
