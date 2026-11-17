package b2;

import Z1.C0462d;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0662X extends AbstractC0649J {

    /* renamed from: b, reason: collision with root package name */
    private final AbstractC0680p f9434b;

    /* renamed from: c, reason: collision with root package name */
    private final C2125k f9435c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0678n f9436d;

    public C0662X(int i6, AbstractC0680p abstractC0680p, C2125k c2125k, InterfaceC0678n interfaceC0678n) {
        super(i6);
        this.f9435c = c2125k;
        this.f9434b = abstractC0680p;
        this.f9436d = interfaceC0678n;
        if (i6 == 2 && abstractC0680p.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // b2.AbstractC0664Z
    public final void a(Status status) {
        this.f9435c.d(this.f9436d.a(status));
    }

    @Override // b2.AbstractC0664Z
    public final void b(Exception exc) {
        this.f9435c.d(exc);
    }

    @Override // b2.AbstractC0664Z
    public final void c(C0641B c0641b) throws DeadObjectException {
        try {
            this.f9434b.b(c0641b.v(), this.f9435c);
        } catch (DeadObjectException e6) {
            throw e6;
        } catch (RemoteException e7) {
            a(AbstractC0664Z.e(e7));
        } catch (RuntimeException e8) {
            this.f9435c.d(e8);
        }
    }

    @Override // b2.AbstractC0664Z
    public final void d(C0683s c0683s, boolean z6) {
        c0683s.d(this.f9435c, z6);
    }

    @Override // b2.AbstractC0649J
    public final boolean f(C0641B c0641b) {
        return this.f9434b.c();
    }

    @Override // b2.AbstractC0649J
    public final C0462d[] g(C0641B c0641b) {
        return this.f9434b.e();
    }
}
