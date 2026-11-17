package r0;

import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: r0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1856b implements InterfaceC1857c {

    /* renamed from: c, reason: collision with root package name */
    public static final C1856b f17081c = new C1856b();

    /* renamed from: a, reason: collision with root package name */
    private String f17082a = "unknown";

    /* renamed from: b, reason: collision with root package name */
    private int f17083b = 5;

    private C1856b() {
    }

    public static C1856b l() {
        return f17081c;
    }

    private static String m(String str, Throwable th) {
        return str + '\n' + n(th);
    }

    private static String n(Throwable th) {
        return th == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : Log.getStackTraceString(th);
    }

    private String o(String str) {
        if (this.f17082a == null) {
            return str;
        }
        return this.f17082a + ":" + str;
    }

    private void p(int i6, String str, String str2) {
        Log.println(i6, o(str), str2);
    }

    private void q(int i6, String str, String str2, Throwable th) {
        Log.println(i6, o(str), m(str2, th));
    }

    @Override // r0.InterfaceC1857c
    public void a(String str, String str2, Throwable th) {
        q(6, str, str2, th);
    }

    @Override // r0.InterfaceC1857c
    public void b(String str, String str2) {
        p(5, str, str2);
    }

    @Override // r0.InterfaceC1857c
    public void c(String str, String str2, Throwable th) {
        q(5, str, str2, th);
    }

    @Override // r0.InterfaceC1857c
    public void d(String str, String str2) {
        p(6, str, str2);
    }

    @Override // r0.InterfaceC1857c
    public void e(String str, String str2) {
        p(2, str, str2);
    }

    @Override // r0.InterfaceC1857c
    public void f(String str, String str2) {
        p(6, str, str2);
    }

    @Override // r0.InterfaceC1857c
    public void g(String str, String str2, Throwable th) {
        q(6, str, str2, th);
    }

    @Override // r0.InterfaceC1857c
    public void h(String str, String str2) {
        p(3, str, str2);
    }

    @Override // r0.InterfaceC1857c
    public void i(String str, String str2, Throwable th) {
        q(3, str, str2, th);
    }

    @Override // r0.InterfaceC1857c
    public boolean j(int i6) {
        return this.f17083b <= i6;
    }

    @Override // r0.InterfaceC1857c
    public void k(String str, String str2) {
        p(4, str, str2);
    }
}
