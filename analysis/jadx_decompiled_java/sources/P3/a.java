package P3;

import java.security.Provider;
import java.security.SecureRandom;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Provider f3624a;

    /* renamed from: b, reason: collision with root package name */
    private SecureRandom f3625b;

    public a() {
        this(null, null);
    }

    public Provider a() {
        return this.f3624a;
    }

    public a(Provider provider, SecureRandom secureRandom) {
        this.f3624a = provider;
        this.f3625b = secureRandom;
    }
}
