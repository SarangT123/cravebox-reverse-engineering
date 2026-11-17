package Z1;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import c2.AbstractC0733p;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class ServiceConnectionC0459a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    boolean f6021a = false;

    /* renamed from: b, reason: collision with root package name */
    private final BlockingQueue f6022b = new LinkedBlockingQueue();

    public IBinder a(long j6, TimeUnit timeUnit) throws TimeoutException {
        AbstractC0733p.k("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f6021a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f6021a = true;
        IBinder iBinder = (IBinder) this.f6022b.poll(j6, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f6022b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
