package L;

import android.content.Context;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private int f2927a;

    /* renamed from: b, reason: collision with root package name */
    private a f2928b;

    /* renamed from: c, reason: collision with root package name */
    private Context f2929c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2930d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f2931e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f2932f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2933g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2934h = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a(b bVar, Object obj);
    }

    public b(Context context) {
        this.f2929c = context.getApplicationContext();
    }

    public void a() {
        this.f2931e = true;
        k();
    }

    public boolean b() {
        return l();
    }

    public void c() {
        this.f2934h = false;
    }

    public String d(Object obj) {
        StringBuilder sb = new StringBuilder(64);
        if (obj == null) {
            sb.append("null");
        } else {
            Class<?> cls = obj.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}");
        }
        return sb.toString();
    }

    public void f(Object obj) {
        a aVar = this.f2928b;
        if (aVar != null) {
            aVar.a(this, obj);
        }
    }

    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f2927a);
        printWriter.print(" mListener=");
        printWriter.println(this.f2928b);
        if (this.f2930d || this.f2933g || this.f2934h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f2930d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f2933g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f2934h);
        }
        if (this.f2931e || this.f2932f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f2931e);
            printWriter.print(" mReset=");
            printWriter.println(this.f2932f);
        }
    }

    public void h() {
        n();
    }

    public boolean i() {
        return this.f2931e;
    }

    public boolean j() {
        return this.f2930d;
    }

    protected abstract boolean l();

    public void m() {
        if (this.f2930d) {
            h();
        } else {
            this.f2933g = true;
        }
    }

    protected abstract void p();

    public void r(int i6, a aVar) {
        if (this.f2928b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f2928b = aVar;
        this.f2927a = i6;
    }

    public void s() {
        o();
        this.f2932f = true;
        this.f2930d = false;
        this.f2931e = false;
        this.f2933g = false;
        this.f2934h = false;
    }

    public void t() {
        if (this.f2934h) {
            m();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=");
        sb.append(this.f2927a);
        sb.append("}");
        return sb.toString();
    }

    public final void u() {
        this.f2930d = true;
        this.f2932f = false;
        this.f2931e = false;
        p();
    }

    public void v() {
        this.f2930d = false;
        q();
    }

    public void w(a aVar) {
        a aVar2 = this.f2928b;
        if (aVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (aVar2 != aVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f2928b = null;
    }

    public void e() {
    }

    protected void k() {
    }

    protected void n() {
    }

    protected void o() {
    }

    protected void q() {
    }
}
