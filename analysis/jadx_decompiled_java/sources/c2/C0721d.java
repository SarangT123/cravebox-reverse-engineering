package c2;

import android.accounts.Account;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import m.C1680b;
import v2.C1999a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0721d {

    /* renamed from: a, reason: collision with root package name */
    private final Account f9622a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f9623b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f9624c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f9625d;

    /* renamed from: e, reason: collision with root package name */
    private final int f9626e;

    /* renamed from: f, reason: collision with root package name */
    private final View f9627f;

    /* renamed from: g, reason: collision with root package name */
    private final String f9628g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9629h;

    /* renamed from: i, reason: collision with root package name */
    private final C1999a f9630i;

    /* renamed from: j, reason: collision with root package name */
    private Integer f9631j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private Account f9632a;

        /* renamed from: b, reason: collision with root package name */
        private C1680b f9633b;

        /* renamed from: c, reason: collision with root package name */
        private String f9634c;

        /* renamed from: d, reason: collision with root package name */
        private String f9635d;

        /* renamed from: e, reason: collision with root package name */
        private final C1999a f9636e = C1999a.f17561v;

        public C0721d a() {
            return new C0721d(this.f9632a, this.f9633b, null, 0, null, this.f9634c, this.f9635d, this.f9636e, false);
        }

        public a b(String str) {
            this.f9634c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f9633b == null) {
                this.f9633b = new C1680b();
            }
            this.f9633b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f9632a = account;
            return this;
        }

        public final a e(String str) {
            this.f9635d = str;
            return this;
        }
    }

    public C0721d(Account account, Set set, Map map, int i6, View view, String str, String str2, C1999a c1999a, boolean z6) {
        this.f9622a = account;
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f9623b = setUnmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f9625d = map;
        this.f9627f = view;
        this.f9626e = i6;
        this.f9628g = str;
        this.f9629h = str2;
        this.f9630i = c1999a == null ? C1999a.f17561v : c1999a;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.y.a(it.next());
            throw null;
        }
        this.f9624c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f9622a;
    }

    public String b() {
        Account account = this.f9622a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account c() {
        Account account = this.f9622a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set d() {
        return this.f9624c;
    }

    public Set e(com.google.android.gms.common.api.a aVar) {
        androidx.appcompat.app.y.a(this.f9625d.get(aVar));
        return this.f9623b;
    }

    public String f() {
        return this.f9628g;
    }

    public Set g() {
        return this.f9623b;
    }

    public final C1999a h() {
        return this.f9630i;
    }

    public final Integer i() {
        return this.f9631j;
    }

    public final String j() {
        return this.f9629h;
    }

    public final void k(Integer num) {
        this.f9631j = num;
    }
}
