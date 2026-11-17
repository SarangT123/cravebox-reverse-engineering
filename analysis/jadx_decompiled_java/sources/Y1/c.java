package Y1;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p2.AbstractC1799a;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2117c;
import y2.InterfaceC2119e;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c {

    /* renamed from: h, reason: collision with root package name */
    private static int f5534h;

    /* renamed from: i, reason: collision with root package name */
    private static PendingIntent f5535i;

    /* renamed from: j, reason: collision with root package name */
    private static final Executor f5536j = new Executor() { // from class: Y1.t
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private static final Pattern f5537k = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)");

    /* renamed from: b, reason: collision with root package name */
    private final Context f5539b;

    /* renamed from: c, reason: collision with root package name */
    private final r f5540c;

    /* renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f5541d;

    /* renamed from: f, reason: collision with root package name */
    private Messenger f5543f;

    /* renamed from: g, reason: collision with root package name */
    private l f5544g;

    /* renamed from: a, reason: collision with root package name */
    private final m.g f5538a = new m.g();

    /* renamed from: e, reason: collision with root package name */
    private final Messenger f5542e = new Messenger(new i(this, Looper.getMainLooper()));

    public c(Context context) {
        this.f5539b = context;
        this.f5540c = new r(context);
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        scheduledThreadPoolExecutor.setKeepAliveTime(60L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f5541d = scheduledThreadPoolExecutor;
    }

    static /* synthetic */ AbstractC2124j e(Bundle bundle) {
        return m(bundle) ? AbstractC2127m.e(null) : AbstractC2127m.e(bundle);
    }

    static /* bridge */ /* synthetic */ void g(c cVar, Message message) {
        if (message != null) {
            Object obj = message.obj;
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                intent.setExtrasClassLoader(new k());
                if (intent.hasExtra("google.messenger")) {
                    Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                    if (parcelableExtra instanceof l) {
                        cVar.f5544g = (l) parcelableExtra;
                    }
                    if (parcelableExtra instanceof Messenger) {
                        cVar.f5543f = (Messenger) parcelableExtra;
                    }
                }
                Intent intent2 = (Intent) message.obj;
                String action = intent2.getAction();
                if (!Objects.equals(action, "com.google.android.c2dm.intent.REGISTRATION")) {
                    if (Log.isLoggable("Rpc", 3)) {
                        Log.d("Rpc", "Unexpected response action: ".concat(String.valueOf(action)));
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("registration_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("unregistered");
                }
                if (stringExtra != null) {
                    Matcher matcher = f5537k.matcher(stringExtra);
                    if (!matcher.matches()) {
                        if (Log.isLoggable("Rpc", 3)) {
                            Log.d("Rpc", "Unexpected response string: ".concat(stringExtra));
                            return;
                        }
                        return;
                    }
                    String strGroup = matcher.group(1);
                    String strGroup2 = matcher.group(2);
                    if (strGroup != null) {
                        Bundle extras = intent2.getExtras();
                        extras.putString("registration_id", strGroup2);
                        cVar.l(strGroup, extras);
                        return;
                    }
                    return;
                }
                String stringExtra2 = intent2.getStringExtra("error");
                if (stringExtra2 == null) {
                    Log.w("Rpc", "Unexpected response, no error or registration id ".concat(String.valueOf(intent2.getExtras())));
                    return;
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Received InstanceID error ".concat(stringExtra2));
                }
                if (!stringExtra2.startsWith("|")) {
                    synchronized (cVar.f5538a) {
                        for (int i6 = 0; i6 < cVar.f5538a.size(); i6++) {
                            try {
                                cVar.l((String) cVar.f5538a.i(i6), intent2.getExtras());
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    return;
                }
                String[] strArrSplit = stringExtra2.split("\\|");
                if (strArrSplit.length <= 2 || !Objects.equals(strArrSplit[1], "ID")) {
                    Log.w("Rpc", "Unexpected structured response ".concat(stringExtra2));
                    return;
                }
                String str = strArrSplit[2];
                String strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                cVar.l(str, intent2.putExtra("error", strSubstring).getExtras());
                return;
            }
        }
        Log.w("Rpc", "Dropping invalid message");
    }

    private final AbstractC2124j i(Bundle bundle) throws RemoteException {
        final String strJ = j();
        final C2125k c2125k = new C2125k();
        synchronized (this.f5538a) {
            this.f5538a.put(strJ, c2125k);
        }
        Intent intent = new Intent();
        intent.setPackage("com.google.android.gms");
        if (this.f5540c.b() == 2) {
            intent.setAction("com.google.iid.TOKEN_REQUEST");
        } else {
            intent.setAction("com.google.android.c2dm.intent.REGISTER");
        }
        intent.putExtras(bundle);
        k(this.f5539b, intent);
        intent.putExtra("kid", "|ID|" + strJ + "|");
        if (Log.isLoggable("Rpc", 3)) {
            Log.d("Rpc", "Sending ".concat(String.valueOf(intent.getExtras())));
        }
        intent.putExtra("google.messenger", this.f5542e);
        if (this.f5543f != null || this.f5544g != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                Messenger messenger = this.f5543f;
                if (messenger != null) {
                    messenger.send(messageObtain);
                } else {
                    this.f5544g.b(messageObtain);
                }
            } catch (RemoteException unused) {
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Messenger failed, fallback to startService");
                }
            }
        } else if (this.f5540c.b() == 2) {
            this.f5539b.sendBroadcast(intent);
        } else {
            this.f5539b.startService(intent);
        }
        final ScheduledFuture<?> scheduledFutureSchedule = this.f5541d.schedule(new Runnable() { // from class: Y1.g
            @Override // java.lang.Runnable
            public final void run() {
                if (c2125k.d(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                }
            }
        }, 30L, TimeUnit.SECONDS);
        c2125k.a().b(f5536j, new InterfaceC2119e() { // from class: Y1.h
            @Override // y2.InterfaceC2119e
            public final void a(AbstractC2124j abstractC2124j) {
                this.f5548a.h(strJ, scheduledFutureSchedule, abstractC2124j);
            }
        });
        return c2125k.a();
    }

    private static synchronized String j() {
        int i6;
        i6 = f5534h;
        f5534h = i6 + 1;
        return Integer.toString(i6);
    }

    private static synchronized void k(Context context, Intent intent) {
        try {
            if (f5535i == null) {
                Intent intent2 = new Intent();
                intent2.setPackage("com.google.example.invalidpackage");
                f5535i = PendingIntent.getBroadcast(context, 0, intent2, AbstractC1799a.f16861a);
            }
            intent.putExtra("app", f5535i);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void l(String str, Bundle bundle) {
        synchronized (this.f5538a) {
            try {
                C2125k c2125k = (C2125k) this.f5538a.remove(str);
                if (c2125k != null) {
                    c2125k.c(bundle);
                    return;
                }
                Log.w("Rpc", "Missing callback for " + str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean m(Bundle bundle) {
        return bundle != null && bundle.containsKey("google.messenger");
    }

    public AbstractC2124j a() {
        return this.f5540c.a() >= 241100000 ? com.google.android.gms.cloudmessaging.l.b(this.f5539b).d(5, Bundle.EMPTY).g(f5536j, new InterfaceC2117c() { // from class: Y1.f
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                Intent intent = (Intent) ((Bundle) abstractC2124j.j()).getParcelable("notification_data");
                if (intent != null) {
                    return new a(intent);
                }
                return null;
            }
        }) : AbstractC2127m.d(new IOException("SERVICE_NOT_AVAILABLE"));
    }

    public AbstractC2124j b(a aVar) {
        if (this.f5540c.a() < 233700000) {
            return AbstractC2127m.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putString("google.message_id", aVar.e());
        Integer numF = aVar.f();
        if (numF != null) {
            bundle.putInt("google.product_id", numF.intValue());
        }
        return com.google.android.gms.cloudmessaging.l.b(this.f5539b).c(3, bundle);
    }

    public AbstractC2124j c(final Bundle bundle) {
        return this.f5540c.a() < 12000000 ? this.f5540c.b() != 0 ? i(bundle).h(f5536j, new InterfaceC2117c() { // from class: Y1.u
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return this.f5568a.f(bundle, abstractC2124j);
            }
        }) : AbstractC2127m.d(new IOException("MISSING_INSTANCEID_SERVICE")) : com.google.android.gms.cloudmessaging.l.b(this.f5539b).d(1, bundle).g(f5536j, new InterfaceC2117c() { // from class: Y1.e
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) throws IOException {
                if (abstractC2124j.n()) {
                    return (Bundle) abstractC2124j.j();
                }
                if (Log.isLoggable("Rpc", 3)) {
                    Log.d("Rpc", "Error making request: ".concat(String.valueOf(abstractC2124j.i())));
                }
                throw new IOException("SERVICE_NOT_AVAILABLE", abstractC2124j.i());
            }
        });
    }

    public AbstractC2124j d(boolean z6) {
        if (this.f5540c.a() < 241100000) {
            return AbstractC2127m.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_retention", z6);
        return com.google.android.gms.cloudmessaging.l.b(this.f5539b).c(4, bundle);
    }

    final /* synthetic */ AbstractC2124j f(Bundle bundle, AbstractC2124j abstractC2124j) {
        return (abstractC2124j.n() && m((Bundle) abstractC2124j.j())) ? i(bundle).o(f5536j, new InterfaceC2123i() { // from class: Y1.s
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return c.e((Bundle) obj);
            }
        }) : abstractC2124j;
    }

    final /* synthetic */ void h(String str, ScheduledFuture scheduledFuture, AbstractC2124j abstractC2124j) {
        synchronized (this.f5538a) {
            this.f5538a.remove(str);
        }
        scheduledFuture.cancel(false);
    }
}
