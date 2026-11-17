package Z1;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.k;
import androidx.fragment.app.AbstractActivityC0620j;
import b2.AbstractC0647H;
import b2.C0648I;
import b2.C0650K;
import b2.InterfaceC0672h;
import c2.AbstractC0706A;
import c2.AbstractC0733p;
import c2.AbstractDialogInterfaceOnClickListenerC0709D;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.common.api.GoogleApiActivity;
import i2.AbstractC1579b;
import y2.AbstractC2124j;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0468j extends C0469k {

    /* renamed from: c, reason: collision with root package name */
    private String f6039c;

    /* renamed from: e, reason: collision with root package name */
    private static final Object f6037e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private static final C0468j f6038f = new C0468j();

    /* renamed from: d, reason: collision with root package name */
    public static final int f6036d = C0469k.f6040a;

    public static C0468j n() {
        return f6038f;
    }

    @Override // Z1.C0469k
    public Intent b(Context context, int i6, String str) {
        return super.b(context, i6, str);
    }

    @Override // Z1.C0469k
    public PendingIntent c(Context context, int i6, int i7) {
        return super.c(context, i6, i7);
    }

    @Override // Z1.C0469k
    public final String e(int i6) {
        return super.e(i6);
    }

    @Override // Z1.C0469k
    public int g(Context context) {
        return super.g(context);
    }

    @Override // Z1.C0469k
    public int h(Context context, int i6) {
        return super.h(context, i6);
    }

    @Override // Z1.C0469k
    public final boolean j(int i6) {
        return super.j(i6);
    }

    public Dialog k(Activity activity, int i6, int i7) {
        return l(activity, i6, i7, null);
    }

    public Dialog l(Activity activity, int i6, int i7, DialogInterface.OnCancelListener onCancelListener) {
        return r(activity, i6, AbstractDialogInterfaceOnClickListenerC0709D.b(activity, b(activity, i6, "d"), i7), onCancelListener, null);
    }

    public PendingIntent m(Context context, C0460b c0460b) {
        return c0460b.l() ? c0460b.i() : c(context, c0460b.e(), 0);
    }

    public AbstractC2124j o(Activity activity) {
        int i6 = f6036d;
        AbstractC0733p.e("makeGooglePlayServicesAvailable must be called from the main thread");
        int iH = h(activity, i6);
        if (iH == 0) {
            return AbstractC2127m.e(null);
        }
        C0650K c0650kT = C0650K.t(activity);
        c0650kT.s(new C0460b(iH, null), 0);
        return c0650kT.u();
    }

    public boolean p(Activity activity, int i6, int i7, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogL = l(activity, i6, i7, onCancelListener);
        if (dialogL == null) {
            return false;
        }
        u(activity, dialogL, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void q(Context context, int i6) throws Resources.NotFoundException {
        v(context, i6, null, d(context, i6, 0, "n"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    final Dialog r(Context context, int i6, AbstractDialogInterfaceOnClickListenerC0709D abstractDialogInterfaceOnClickListenerC0709D, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i6 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(AbstractC0706A.c(context, i6));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strB = AbstractC0706A.b(context, i6);
        if (strB != null) {
            if (abstractDialogInterfaceOnClickListenerC0709D == null) {
                abstractDialogInterfaceOnClickListenerC0709D = onClickListener;
            }
            builder.setPositiveButton(strB, abstractDialogInterfaceOnClickListenerC0709D);
        }
        String strF = AbstractC0706A.f(context, i6);
        if (strF != null) {
            builder.setTitle(strF);
        }
        Log.w("GoogleApiAvailability", String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i6)), new IllegalArgumentException());
        return builder.create();
    }

    public final Dialog s(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(AbstractC0706A.c(activity, 18));
        builder.setPositiveButton(PointerEventHelper.POINTER_TYPE_UNKNOWN, (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        u(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final C0648I t(Context context, AbstractC0647H abstractC0647H) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        C0648I c0648i = new C0648I(abstractC0647H);
        o2.f.n(context, c0648i, intentFilter);
        c0648i.a(context);
        if (i(context, "com.google.android.gms")) {
            return c0648i;
        }
        abstractC0647H.a();
        c0648i.b();
        return null;
    }

    final void u(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof AbstractActivityC0620j) {
                C0476s.m(dialog, onCancelListener).show(((AbstractActivityC0620j) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        DialogFragmentC0461c.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    final void v(Context context, int i6, String str, PendingIntent pendingIntent) throws Resources.NotFoundException {
        int i7;
        String str2;
        Log.w("GoogleApiAvailability", String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i6), null), new IllegalArgumentException());
        if (i6 == 18) {
            w(context);
            return;
        }
        if (pendingIntent == null) {
            if (i6 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = AbstractC0706A.e(context, i6);
        String strD = AbstractC0706A.d(context, i6);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) AbstractC0733p.l(context.getSystemService("notification"));
        k.e eVarV = new k.e(context).p(true).e(true).j(strE).v(new k.c().h(strD));
        if (com.google.android.gms.common.util.i.c(context)) {
            AbstractC0733p.o(com.google.android.gms.common.util.l.b());
            eVarV.t(context.getApplicationInfo().icon).r(2);
            if (com.google.android.gms.common.util.i.d(context)) {
                eVarV.a(X1.a.f5425a, resources.getString(X1.b.f5440o), pendingIntent);
            } else {
                eVarV.h(pendingIntent);
            }
        } else {
            eVarV.t(R.drawable.stat_sys_warning).w(resources.getString(X1.b.f5433h)).z(System.currentTimeMillis()).h(pendingIntent).i(strD);
        }
        if (com.google.android.gms.common.util.l.e()) {
            AbstractC0733p.o(com.google.android.gms.common.util.l.e());
            synchronized (f6037e) {
                str2 = this.f6039c;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(X1.b.f5432g);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(AbstractC0467i.a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            eVarV.f(str2);
        }
        Notification notificationB = eVarV.b();
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            AbstractC0471m.f6044b.set(false);
            i7 = 10436;
        } else {
            i7 = 39789;
        }
        notificationManager.notify(i7, notificationB);
    }

    final void w(Context context) {
        new HandlerC0477t(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean x(Activity activity, InterfaceC0672h interfaceC0672h, int i6, int i7, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogR = r(activity, i6, AbstractDialogInterfaceOnClickListenerC0709D.c(interfaceC0672h, b(activity, i6, "d"), 2), onCancelListener, null);
        if (dialogR == null) {
            return false;
        }
        u(activity, dialogR, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final boolean y(Context context, C0460b c0460b, int i6) throws Resources.NotFoundException {
        PendingIntent pendingIntentM;
        if (AbstractC1579b.a(context) || (pendingIntentM = m(context, c0460b)) == null) {
            return false;
        }
        v(context, c0460b.e(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentM, i6, true), o2.g.f16737a | 134217728));
        return true;
    }
}
