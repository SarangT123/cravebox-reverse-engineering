package L;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.text.format.DateUtils;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a extends b {

    /* renamed from: i, reason: collision with root package name */
    private Executor f2919i;

    /* renamed from: j, reason: collision with root package name */
    private volatile RunnableC0064a f2920j;

    /* renamed from: k, reason: collision with root package name */
    private volatile RunnableC0064a f2921k;

    /* renamed from: l, reason: collision with root package name */
    private long f2922l;

    /* renamed from: m, reason: collision with root package name */
    private long f2923m;

    /* renamed from: n, reason: collision with root package name */
    private Handler f2924n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: L.a$a, reason: collision with other inner class name */
    final class RunnableC0064a extends c implements Runnable {

        /* renamed from: r, reason: collision with root package name */
        boolean f2925r;

        RunnableC0064a() {
        }

        @Override // L.c
        protected Object b() {
            try {
                return a.this.E();
            } catch (OperationCanceledException e6) {
                if (f()) {
                    return null;
                }
                throw e6;
            }
        }

        @Override // L.c
        protected void g(Object obj) {
            a.this.y(this, obj);
        }

        @Override // L.c
        protected void h(Object obj) {
            a.this.z(this, obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2925r = false;
            a.this.A();
        }
    }

    public a(Context context) {
        super(context);
        this.f2923m = -10000L;
    }

    void A() {
        if (this.f2921k != null || this.f2920j == null) {
            return;
        }
        if (this.f2920j.f2925r) {
            this.f2920j.f2925r = false;
            this.f2924n.removeCallbacks(this.f2920j);
        }
        if (this.f2922l > 0 && SystemClock.uptimeMillis() < this.f2923m + this.f2922l) {
            this.f2920j.f2925r = true;
            this.f2924n.postAtTime(this.f2920j, this.f2923m + this.f2922l);
        } else {
            if (this.f2919i == null) {
                this.f2919i = B();
            }
            this.f2920j.c(this.f2919i);
        }
    }

    protected Executor B() {
        return AsyncTask.THREAD_POOL_EXECUTOR;
    }

    public abstract Object C();

    protected Object E() {
        return C();
    }

    @Override // L.b
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.f2920j != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f2920j);
            printWriter.print(" waiting=");
            printWriter.println(this.f2920j.f2925r);
        }
        if (this.f2921k != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f2921k);
            printWriter.print(" waiting=");
            printWriter.println(this.f2921k.f2925r);
        }
        if (this.f2922l != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            printWriter.print(DateUtils.formatElapsedTime(timeUnit.toSeconds(this.f2922l)));
            printWriter.print(" mLastLoadCompleteTime=");
            if (this.f2923m == -10000) {
                str2 = "--";
            } else {
                str2 = "-" + DateUtils.formatElapsedTime(timeUnit.toSeconds(SystemClock.uptimeMillis() - this.f2923m));
            }
            printWriter.print(str2);
            printWriter.println();
        }
    }

    @Override // L.b
    protected boolean l() {
        if (this.f2920j == null) {
            return false;
        }
        if (!j()) {
            m();
        }
        if (this.f2921k != null) {
            if (this.f2920j.f2925r) {
                this.f2920j.f2925r = false;
                this.f2924n.removeCallbacks(this.f2920j);
            }
            this.f2920j = null;
            return false;
        }
        if (this.f2920j.f2925r) {
            this.f2920j.f2925r = false;
            this.f2924n.removeCallbacks(this.f2920j);
            this.f2920j = null;
            return false;
        }
        boolean zA = this.f2920j.a(false);
        if (zA) {
            this.f2921k = this.f2920j;
            x();
        }
        this.f2920j = null;
        return zA;
    }

    @Override // L.b
    protected void n() {
        super.n();
        b();
        this.f2920j = new RunnableC0064a();
        A();
    }

    void y(RunnableC0064a runnableC0064a, Object obj) {
        D(obj);
        if (this.f2921k == runnableC0064a) {
            t();
            this.f2923m = SystemClock.uptimeMillis();
            this.f2921k = null;
            e();
            A();
        }
    }

    void z(RunnableC0064a runnableC0064a, Object obj) {
        if (this.f2920j != runnableC0064a) {
            y(runnableC0064a, obj);
            return;
        }
        if (i()) {
            D(obj);
            return;
        }
        c();
        this.f2923m = SystemClock.uptimeMillis();
        this.f2920j = null;
        f(obj);
    }

    public void x() {
    }

    public void D(Object obj) {
    }
}
