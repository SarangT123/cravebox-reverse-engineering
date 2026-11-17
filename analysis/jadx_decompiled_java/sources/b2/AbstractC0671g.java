package b2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import c2.AbstractC0733p;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0671g {

    /* renamed from: m, reason: collision with root package name */
    protected final InterfaceC0672h f9482m;

    protected AbstractC0671g(InterfaceC0672h interfaceC0672h) {
        this.f9482m = interfaceC0672h;
    }

    public static InterfaceC0672h c(Activity activity) {
        return d(new C0670f(activity));
    }

    protected static InterfaceC0672h d(C0670f c0670f) {
        if (c0670f.a()) {
            return h0.k(c0670f.d());
        }
        if (c0670f.b()) {
            return e0.d(c0670f.c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public Activity b() {
        Activity activityC = this.f9482m.c();
        AbstractC0733p.l(activityC);
        return activityC;
    }

    public abstract void e(int i6, int i7, Intent intent);

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
