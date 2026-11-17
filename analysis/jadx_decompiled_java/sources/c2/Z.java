package c2;

import Z1.C0460b;
import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import q2.HandlerC1845p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Z extends HandlerC1845p {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0720c f9582b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(AbstractC0720c abstractC0720c, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC0720c);
        this.f9582b = abstractC0720c;
    }

    private static final void a(Message message) {
        a0 a0Var = (a0) message.obj;
        if (a0Var != null) {
            a0Var.c();
        }
    }

    private static final boolean b(Message message) {
        int i6 = message.what;
        return i6 == 2 || i6 == 1 || i6 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC0720c abstractC0720c = this.f9582b;
        if (abstractC0720c.f9592C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i6 = message.what;
        if ((i6 == 1 || i6 == 7 || ((i6 == 4 && !abstractC0720c.t()) || message.what == 5)) && !abstractC0720c.e()) {
            a(message);
            return;
        }
        int i7 = message.what;
        if (i7 == 4) {
            abstractC0720c.g0(new C0460b(message.arg2));
            if (abstractC0720c.Z() && !abstractC0720c.h0()) {
                abstractC0720c.W(3, null);
                return;
            }
            C0460b c0460bF0 = abstractC0720c.f0() != null ? abstractC0720c.f0() : new C0460b(8);
            abstractC0720c.f9608p.a(c0460bF0);
            abstractC0720c.L(c0460bF0);
            return;
        }
        if (i7 == 5) {
            C0460b c0460bF02 = abstractC0720c.f0() != null ? abstractC0720c.f0() : new C0460b(8);
            abstractC0720c.f9608p.a(c0460bF02);
            abstractC0720c.L(c0460bF02);
            return;
        }
        if (i7 == 3) {
            Object obj = message.obj;
            C0460b c0460b = new C0460b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC0720c.f9608p.a(c0460b);
            abstractC0720c.L(c0460b);
            return;
        }
        if (i7 == 6) {
            abstractC0720c.W(5, null);
            if (abstractC0720c.d0() != null) {
                abstractC0720c.d0().g(message.arg2);
            }
            abstractC0720c.M(message.arg2);
            abstractC0720c.X(5, 1, null);
            return;
        }
        if (i7 == 2 && !abstractC0720c.h()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((a0) message.obj).b();
            return;
        }
        int i8 = message.what;
        StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i8);
        Log.wtf("GmsClient", sb.toString(), new Exception());
    }
}
