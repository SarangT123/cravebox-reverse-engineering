package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class p extends AbstractC0622l {

    /* renamed from: m, reason: collision with root package name */
    private final Activity f8998m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f8999n;

    /* renamed from: o, reason: collision with root package name */
    private final Handler f9000o;

    /* renamed from: p, reason: collision with root package name */
    private final int f9001p;

    /* renamed from: q, reason: collision with root package name */
    final x f9002q;

    p(AbstractActivityC0620j abstractActivityC0620j) {
        this(abstractActivityC0620j, abstractActivityC0620j, new Handler(), 0);
    }

    Activity e() {
        return this.f8998m;
    }

    Context f() {
        return this.f8999n;
    }

    public Handler g() {
        return this.f9000o;
    }

    public abstract void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object i();

    public abstract LayoutInflater j();

    public abstract boolean l(String str);

    public void m(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        if (i6 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.a.m(this.f8999n, intent, bundle);
    }

    public void n(Fragment fragment, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) throws IntentSender.SendIntentException {
        if (i6 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        androidx.core.app.b.x(this.f8998m, intentSender, i6, intent, i7, i8, i9, bundle);
    }

    public abstract void o();

    p(Activity activity, Context context, Handler handler, int i6) {
        this.f9002q = new y();
        this.f8998m = activity;
        this.f8999n = (Context) r.f.g(context, "context == null");
        this.f9000o = (Handler) r.f.g(handler, "handler == null");
        this.f9001p = i6;
    }

    public void k(Fragment fragment, String[] strArr, int i6) {
    }
}
