package c2;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l0 implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ m0 f9689a;

    /* synthetic */ l0(m0 m0Var, byte[] bArr) {
        Objects.requireNonNull(m0Var);
        this.f9689a = m0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 == 0) {
            m0 m0Var = this.f9689a;
            synchronized (m0Var.f()) {
                try {
                    j0 j0Var = (j0) message.obj;
                    k0 k0Var = (k0) m0Var.f().get(j0Var);
                    if (k0Var != null && k0Var.g()) {
                        if (k0Var.d()) {
                            k0Var.a("GmsClientSupervisor");
                        }
                        m0Var.f().remove(j0Var);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i6 != 1) {
            return false;
        }
        m0 m0Var2 = this.f9689a;
        synchronized (m0Var2.f()) {
            try {
                j0 j0Var2 = (j0) message.obj;
                k0 k0Var2 = (k0) m0Var2.f().get(j0Var2);
                if (k0Var2 != null && k0Var2.e() == 3) {
                    String strValueOf = String.valueOf(j0Var2);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentNameI = k0Var2.i();
                    if (componentNameI == null) {
                        componentNameI = j0Var2.c();
                    }
                    if (componentNameI == null) {
                        String strB = j0Var2.b();
                        AbstractC0733p.l(strB);
                        componentNameI = new ComponentName(strB, "unknown");
                    }
                    k0Var2.onServiceDisconnected(componentNameI);
                }
            } finally {
            }
        }
        return true;
    }
}
