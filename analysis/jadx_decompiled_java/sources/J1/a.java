package J1;

import G1.m;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    private static final a f2597e = new C0057a().b();

    /* renamed from: a, reason: collision with root package name */
    private final f f2598a;

    /* renamed from: b, reason: collision with root package name */
    private final List f2599b;

    /* renamed from: c, reason: collision with root package name */
    private final b f2600c;

    /* renamed from: d, reason: collision with root package name */
    private final String f2601d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: J1.a$a, reason: collision with other inner class name */
    public static final class C0057a {

        /* renamed from: a, reason: collision with root package name */
        private f f2602a = null;

        /* renamed from: b, reason: collision with root package name */
        private List f2603b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private b f2604c = null;

        /* renamed from: d, reason: collision with root package name */
        private String f2605d = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        C0057a() {
        }

        public C0057a a(d dVar) {
            this.f2603b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f2602a, Collections.unmodifiableList(this.f2603b), this.f2604c, this.f2605d);
        }

        public C0057a c(String str) {
            this.f2605d = str;
            return this;
        }

        public C0057a d(b bVar) {
            this.f2604c = bVar;
            return this;
        }

        public C0057a e(f fVar) {
            this.f2602a = fVar;
            return this;
        }
    }

    a(f fVar, List list, b bVar, String str) {
        this.f2598a = fVar;
        this.f2599b = list;
        this.f2600c = bVar;
        this.f2601d = str;
    }

    public static C0057a e() {
        return new C0057a();
    }

    public String a() {
        return this.f2601d;
    }

    public b b() {
        return this.f2600c;
    }

    public List c() {
        return this.f2599b;
    }

    public f d() {
        return this.f2598a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
