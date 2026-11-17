package c2;

import Z1.C0468j;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import b2.InterfaceC0668d;
import b2.InterfaceC0675k;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0724g extends AbstractC0720c implements a.f {

    /* renamed from: F, reason: collision with root package name */
    private final C0721d f9666F;

    /* renamed from: G, reason: collision with root package name */
    private final Set f9667G;

    /* renamed from: H, reason: collision with root package name */
    private final Account f9668H;

    protected AbstractC0724g(Context context, Looper looper, int i6, C0721d c0721d, c.a aVar, c.b bVar) {
        this(context, looper, i6, c0721d, (InterfaceC0668d) aVar, (InterfaceC0675k) bVar);
    }

    private final Set l0(Set set) {
        Set setK0 = k0(set);
        Iterator it = setK0.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setK0;
    }

    @Override // c2.AbstractC0720c
    protected final Set C() {
        return this.f9667G;
    }

    @Override // com.google.android.gms.common.api.a.f
    public Set c() {
        return o() ? this.f9667G : Collections.EMPTY_SET;
    }

    protected final C0721d j0() {
        return this.f9666F;
    }

    @Override // c2.AbstractC0720c
    public final Account u() {
        return this.f9668H;
    }

    @Override // c2.AbstractC0720c
    protected Executor w() {
        return null;
    }

    protected AbstractC0724g(Context context, Looper looper, int i6, C0721d c0721d, InterfaceC0668d interfaceC0668d, InterfaceC0675k interfaceC0675k) {
        this(context, looper, AbstractC0725h.a(context), C0468j.n(), i6, c0721d, (InterfaceC0668d) AbstractC0733p.l(interfaceC0668d), (InterfaceC0675k) AbstractC0733p.l(interfaceC0675k));
    }

    protected AbstractC0724g(Context context, Looper looper, AbstractC0725h abstractC0725h, C0468j c0468j, int i6, C0721d c0721d, InterfaceC0668d interfaceC0668d, InterfaceC0675k interfaceC0675k) {
        super(context, looper, abstractC0725h, c0468j, i6, interfaceC0668d == null ? null : new C0710E(interfaceC0668d), interfaceC0675k != null ? new C0711F(interfaceC0675k) : null, c0721d.j());
        this.f9666F = c0721d;
        this.f9668H = c0721d.a();
        this.f9667G = l0(c0721d.d());
    }

    protected Set k0(Set set) {
        return set;
    }
}
