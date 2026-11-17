package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0624n {

    /* renamed from: a, reason: collision with root package name */
    private final p f8996a;

    private C0624n(p pVar) {
        this.f8996a = pVar;
    }

    public static C0624n b(p pVar) {
        return new C0624n((p) r.f.g(pVar, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        p pVar = this.f8996a;
        pVar.f9002q.n(pVar, pVar, fragment);
    }

    public void c() {
        this.f8996a.f9002q.y();
    }

    public boolean d(MenuItem menuItem) {
        return this.f8996a.f9002q.B(menuItem);
    }

    public void e() {
        this.f8996a.f9002q.C();
    }

    public void f() {
        this.f8996a.f9002q.E();
    }

    public void g() {
        this.f8996a.f9002q.N();
    }

    public void h() {
        this.f8996a.f9002q.R();
    }

    public void i() {
        this.f8996a.f9002q.S();
    }

    public void j() {
        this.f8996a.f9002q.U();
    }

    public boolean k() {
        return this.f8996a.f9002q.b0(true);
    }

    public x l() {
        return this.f8996a.f9002q;
    }

    public void m() {
        this.f8996a.f9002q.T0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f8996a.f9002q.v0().onCreateView(view, str, context, attributeSet);
    }
}
