package com.google.android.gms.cloudmessaging;

import Y1.q;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import c2.AbstractC0733p;
import g2.C1482b;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import p2.HandlerC1804f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g implements ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    h f11315c;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ l f11318f;

    /* renamed from: a, reason: collision with root package name */
    int f11313a = 0;

    /* renamed from: b, reason: collision with root package name */
    final Messenger f11314b = new Messenger(new HandlerC1804f(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.gms.cloudmessaging.e
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i6 = message.arg1;
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Received response to request: " + i6);
            }
            g gVar = this.f11310a;
            synchronized (gVar) {
                try {
                    j jVar = (j) gVar.f11317e.get(i6);
                    if (jVar == null) {
                        Log.w("MessengerIpcClient", "Received response for unknown request: " + i6);
                        return true;
                    }
                    gVar.f11317e.remove(i6);
                    gVar.f();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        jVar.c(new zzt(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    jVar.a(data);
                    return true;
                } finally {
                }
            }
        }
    }));

    /* renamed from: d, reason: collision with root package name */
    final Queue f11316d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    final SparseArray f11317e = new SparseArray();

    /* synthetic */ g(l lVar, q qVar) {
        this.f11318f = lVar;
    }

    final synchronized void a(int i6, String str) {
        b(i6, str, null);
    }

    final synchronized void b(int i6, String str, Throwable th) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i7 = this.f11313a;
            if (i7 == 0) {
                throw new IllegalStateException();
            }
            if (i7 != 1 && i7 != 2) {
                if (i7 != 3) {
                    return;
                }
                this.f11313a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f11313a = 4;
            C1482b.b().c(this.f11318f.f11326a, this);
            zzt zztVar = new zzt(i6, str, th);
            Iterator it = this.f11316d.iterator();
            while (it.hasNext()) {
                ((j) it.next()).c(zztVar);
            }
            this.f11316d.clear();
            for (int i8 = 0; i8 < this.f11317e.size(); i8++) {
                ((j) this.f11317e.valueAt(i8)).c(zztVar);
            }
            this.f11317e.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void c() {
        this.f11318f.f11327b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.b
            @Override // java.lang.Runnable
            public final void run() {
                final j jVar;
                while (true) {
                    final g gVar = this.f11307m;
                    synchronized (gVar) {
                        try {
                            if (gVar.f11313a != 2) {
                                return;
                            }
                            if (gVar.f11316d.isEmpty()) {
                                gVar.f();
                                return;
                            } else {
                                jVar = (j) gVar.f11316d.poll();
                                gVar.f11317e.put(jVar.f11321a, jVar);
                                gVar.f11318f.f11327b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        gVar.e(jVar.f11321a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } finally {
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(jVar)));
                    }
                    l lVar = gVar.f11318f;
                    Messenger messenger = gVar.f11314b;
                    int i6 = jVar.f11323c;
                    Context context = lVar.f11326a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i6;
                    messageObtain.arg1 = jVar.f11321a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", jVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", jVar.f11324d);
                    messageObtain.setData(bundle);
                    try {
                        gVar.f11315c.a(messageObtain);
                    } catch (RemoteException e6) {
                        gVar.a(2, e6.getMessage());
                    }
                }
            }
        });
    }

    final synchronized void d() {
        if (this.f11313a == 1) {
            a(1, "Timed out while binding");
        }
    }

    final synchronized void e(int i6) {
        j jVar = (j) this.f11317e.get(i6);
        if (jVar != null) {
            Log.w("MessengerIpcClient", "Timing out request: " + i6);
            this.f11317e.remove(i6);
            jVar.c(new zzt(3, "Timed out waiting for response", null));
            f();
        }
    }

    final synchronized void f() {
        try {
            if (this.f11313a == 2 && this.f11316d.isEmpty() && this.f11317e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f11313a = 3;
                C1482b.b().c(this.f11318f.f11326a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized boolean g(j jVar) {
        int i6 = this.f11313a;
        if (i6 != 0) {
            if (i6 == 1) {
                this.f11316d.add(jVar);
                return true;
            }
            if (i6 != 2) {
                return false;
            }
            this.f11316d.add(jVar);
            c();
            return true;
        }
        this.f11316d.add(jVar);
        AbstractC0733p.o(this.f11313a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f11313a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (C1482b.b().a(this.f11318f.f11326a, intent, this, 1)) {
                this.f11318f.f11327b.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f11308m.d();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                a(0, "Unable to bind to service");
            }
        } catch (SecurityException e6) {
            b(0, "Unable to bind to service", e6);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f11318f.f11327b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.a
            @Override // java.lang.Runnable
            public final void run() {
                g gVar = this.f11305m;
                IBinder iBinder2 = iBinder;
                synchronized (gVar) {
                    if (iBinder2 == null) {
                        gVar.a(0, "Null service connection");
                        return;
                    }
                    try {
                        gVar.f11315c = new h(iBinder2);
                        gVar.f11313a = 2;
                        gVar.c();
                    } catch (RemoteException e6) {
                        gVar.a(0, e6.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f11318f.f11327b.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f11309m.a(2, "Service disconnected");
            }
        });
    }
}
