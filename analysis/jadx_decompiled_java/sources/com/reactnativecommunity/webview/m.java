package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m implements ActivityEventListener {

    /* renamed from: s, reason: collision with root package name */
    protected static final d f14302s = new d();

    /* renamed from: m, reason: collision with root package name */
    private final ReactApplicationContext f14303m;

    /* renamed from: n, reason: collision with root package name */
    private DownloadManager.Request f14304n;

    /* renamed from: o, reason: collision with root package name */
    private ValueCallback f14305o;

    /* renamed from: p, reason: collision with root package name */
    private ValueCallback f14306p;

    /* renamed from: q, reason: collision with root package name */
    private File f14307q;

    /* renamed from: r, reason: collision with root package name */
    private File f14308r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements PermissionListener {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f14309m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f14310n;

        a(String str, String str2) {
            this.f14309m = str;
            this.f14310n = str2;
        }

        @Override // com.facebook.react.modules.core.PermissionListener
        public boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
            if (i6 != 1) {
                return false;
            }
            if (iArr.length <= 0 || iArr[0] != 0) {
                Toast.makeText(m.this.f14303m, this.f14310n, 1).show();
            } else if (m.this.f14304n != null) {
                m.this.h(this.f14309m);
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14312a;

        static {
            int[] iArr = new int[c.values().length];
            f14312a = iArr;
            try {
                iArr[c.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14312a[c.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private enum c {
        DEFAULT("*/*"),
        IMAGE("image"),
        VIDEO("video");


        /* renamed from: m, reason: collision with root package name */
        private final String f14317m;

        c(String str) {
            this.f14317m = str;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static class d {

        /* renamed from: a, reason: collision with root package name */
        private double f14318a = 1.0d;

        /* renamed from: b, reason: collision with root package name */
        private final HashMap f14319b = new HashMap();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        protected enum a {
            UNDECIDED,
            SHOULD_OVERRIDE,
            DO_NOT_OVERRIDE
        }

        protected d() {
        }

        public synchronized AtomicReference a(Double d6) {
            return (AtomicReference) this.f14319b.get(d6);
        }

        public synchronized r.c b() {
            double d6;
            AtomicReference atomicReference;
            d6 = this.f14318a;
            this.f14318a = 1.0d + d6;
            atomicReference = new AtomicReference(a.UNDECIDED);
            this.f14319b.put(Double.valueOf(d6), atomicReference);
            return new r.c(Double.valueOf(d6), atomicReference);
        }

        public synchronized void c(Double d6) {
            this.f14319b.remove(d6);
        }
    }

    public m(ReactApplicationContext reactApplicationContext) {
        this.f14303m = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    private Boolean c(String str) {
        if (str.matches("\\.\\w+")) {
            str = m(str.replace(".", PointerEventHelper.POINTER_TYPE_UNKNOWN));
        }
        return Boolean.valueOf(str.isEmpty() || str.toLowerCase().contains(c.IMAGE.f14317m));
    }

    private Boolean d(String[] strArr) {
        String[] strArrI = i(strArr);
        return Boolean.valueOf(g(strArrI, c.DEFAULT.f14317m).booleanValue() || g(strArrI, c.IMAGE.f14317m).booleanValue());
    }

    private Boolean e(String str) {
        if (str.matches("\\.\\w+")) {
            str = m(str.replace(".", PointerEventHelper.POINTER_TYPE_UNKNOWN));
        }
        return Boolean.valueOf(str.isEmpty() || str.toLowerCase().contains(c.VIDEO.f14317m));
    }

    private Boolean f(String[] strArr) {
        String[] strArrI = i(strArr);
        return Boolean.valueOf(g(strArrI, c.DEFAULT.f14317m).booleanValue() || g(strArrI, c.VIDEO.f14317m).booleanValue());
    }

    private Boolean g(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private String[] i(String[] strArr) {
        if (w(strArr).booleanValue()) {
            return new String[]{c.DEFAULT.f14317m};
        }
        String[] strArr2 = new String[strArr.length];
        for (int i6 = 0; i6 < strArr.length; i6++) {
            String str = strArr[i6];
            if (str.matches("\\.\\w+")) {
                String strM = m(str.replace(".", PointerEventHelper.POINTER_TYPE_UNKNOWN));
                if (strM != null) {
                    strArr2[i6] = strM;
                } else {
                    strArr2[i6] = str;
                }
            } else {
                strArr2[i6] = str;
            }
        }
        return strArr2;
    }

    private Intent k(String str) {
        String strM = str.isEmpty() ? c.DEFAULT.f14317m : str;
        if (str.matches("\\.\\w+")) {
            strM = m(str.replace(".", PointerEventHelper.POINTER_TYPE_UNKNOWN));
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(strM);
        return intent;
    }

    private Intent l(String[] strArr, boolean z6) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(c.DEFAULT.f14317m);
        intent.putExtra("android.intent.extra.MIME_TYPES", i(strArr));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z6);
        return intent;
    }

    private String m(String str) {
        if (str != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        }
        return null;
    }

    private PermissionAwareActivity o() {
        ComponentCallbacks2 currentActivity = this.f14303m.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof PermissionAwareActivity) {
            return (PermissionAwareActivity) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    private PermissionListener s(String str, String str2) {
        return new a(str, str2);
    }

    private Boolean w(String[] strArr) {
        String str;
        boolean z6 = true;
        if (strArr.length != 0 && (strArr.length != 1 || (str = strArr[0]) == null || str.length() != 0)) {
            z6 = false;
        }
        return Boolean.valueOf(z6);
    }

    public boolean A(String[] strArr, boolean z6, ValueCallback valueCallback, boolean z7) {
        Intent intentR;
        this.f14306p = valueCallback;
        Activity currentActivity = this.f14303m.getCurrentActivity();
        ArrayList arrayList = new ArrayList();
        Intent intentP = null;
        if (!v()) {
            if (d(strArr).booleanValue() && (intentP = p()) != null) {
                arrayList.add(intentP);
            }
            if (f(strArr).booleanValue() && (intentR = r()) != null) {
                arrayList.add(intentR);
            }
        }
        Intent intent = new Intent("android.intent.action.CHOOSER");
        if (!z7) {
            intent.putExtra("android.intent.extra.INTENT", l(strArr, z6));
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            intentP = intent;
        }
        if (intentP == null) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Camera permission");
        } else if (intentP.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentP, 1);
        } else {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        }
        return true;
    }

    public void h(String str) {
        try {
            ((DownloadManager) this.f14303m.getSystemService("download")).enqueue(this.f14304n);
            Toast.makeText(this.f14303m, str, 1).show();
        } catch (IllegalArgumentException | SecurityException e6) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "Unsupported URI, aborting download", e6);
        }
    }

    public File j(c cVar) {
        String str;
        String str2;
        int i6 = b.f14312a[cVar.ordinal()];
        if (i6 == 1) {
            String str3 = Environment.DIRECTORY_PICTURES;
            str = "image-";
            str2 = ".jpg";
        } else if (i6 != 2) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } else {
            String str4 = Environment.DIRECTORY_MOVIES;
            str = "video-";
            str2 = ".mp4";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(String.valueOf(System.currentTimeMillis()));
        sb.append(str2);
        return File.createTempFile(str, str2, this.f14303m.getExternalFilesDir(null));
    }

    public Uri n(File file) {
        String packageName = this.f14303m.getPackageName();
        return androidx.core.content.b.h(this.f14303m, packageName + ".fileprovider", file);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i6, int i7, Intent intent) {
        if (this.f14306p == null && this.f14305o == null) {
            return;
        }
        File file = this.f14307q;
        boolean z6 = false;
        boolean z7 = file != null && file.length() > 0;
        File file2 = this.f14308r;
        if (file2 != null && file2.length() > 0) {
            z6 = true;
        }
        if (i6 != 1) {
            if (i6 == 3) {
                if (i7 != -1) {
                    this.f14305o.onReceiveValue(null);
                } else if (z7) {
                    this.f14305o.onReceiveValue(n(this.f14307q));
                } else if (z6) {
                    this.f14305o.onReceiveValue(n(this.f14308r));
                } else {
                    this.f14305o.onReceiveValue(intent.getData());
                }
            }
        } else if (i7 != -1) {
            ValueCallback valueCallback = this.f14306p;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } else if (z7) {
            this.f14306p.onReceiveValue(new Uri[]{n(this.f14307q)});
        } else if (z6) {
            this.f14306p.onReceiveValue(new Uri[]{n(this.f14308r)});
        } else {
            this.f14306p.onReceiveValue(q(intent, i7));
        }
        File file3 = this.f14307q;
        if (file3 != null && !z7) {
            file3.delete();
        }
        File file4 = this.f14308r;
        if (file4 != null && !z6) {
            file4.delete();
        }
        this.f14306p = null;
        this.f14305o = null;
        this.f14307q = null;
        this.f14308r = null;
    }

    public Intent p() {
        Intent intent;
        Throwable e6;
        Uri uriN;
        try {
            File fileJ = j(c.IMAGE);
            this.f14307q = fileJ;
            uriN = n(fileJ);
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
        } catch (IOException | IllegalArgumentException e7) {
            intent = null;
            e6 = e7;
        }
        try {
            intent.putExtra("output", uriN);
            return intent;
        } catch (IOException e8) {
            e6 = e8;
            Log.e("CREATE FILE", "Error occurred while creating the File", e6);
            e6.printStackTrace();
            return intent;
        } catch (IllegalArgumentException e9) {
            e6 = e9;
            Log.e("CREATE FILE", "Error occurred while creating the File", e6);
            e6.printStackTrace();
            return intent;
        }
    }

    public Uri[] q(Intent intent, int i6) {
        if (intent == null) {
            return null;
        }
        if (intent.getClipData() == null) {
            if (intent.getData() == null || i6 != -1) {
                return null;
            }
            return WebChromeClient.FileChooserParams.parseResult(i6, intent);
        }
        int itemCount = intent.getClipData().getItemCount();
        Uri[] uriArr = new Uri[itemCount];
        for (int i7 = 0; i7 < itemCount; i7++) {
            uriArr[i7] = intent.getClipData().getItemAt(i7).getUri();
        }
        return uriArr;
    }

    public Intent r() {
        Intent intent;
        Throwable e6;
        Uri uriN;
        try {
            File fileJ = j(c.VIDEO);
            this.f14308r = fileJ;
            uriN = n(fileJ);
            intent = new Intent("android.media.action.VIDEO_CAPTURE");
        } catch (IOException | IllegalArgumentException e7) {
            intent = null;
            e6 = e7;
        }
        try {
            intent.putExtra("output", uriN);
            return intent;
        } catch (IOException e8) {
            e6 = e8;
            Log.e("CREATE FILE", "Error occurred while creating the File", e6);
            e6.printStackTrace();
            return intent;
        } catch (IllegalArgumentException e9) {
            e6 = e9;
            Log.e("CREATE FILE", "Error occurred while creating the File", e6);
            e6.printStackTrace();
            return intent;
        }
    }

    public boolean t(String str, String str2) {
        Activity currentActivity = this.f14303m.getCurrentActivity();
        if (Build.VERSION.SDK_INT > 28) {
            return true;
        }
        boolean z6 = androidx.core.content.a.a(currentActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        if (!z6) {
            o().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1, s(str, str2));
        }
        return z6;
    }

    public boolean u() {
        return true;
    }

    protected boolean v() {
        Activity currentActivity = this.f14303m.getCurrentActivity();
        try {
            if (Arrays.asList(currentActivity.getPackageManager().getPackageInfo(currentActivity.getApplicationContext().getPackageName(), 4096).requestedPermissions).contains("android.permission.CAMERA")) {
                return androidx.core.content.a.a(currentActivity, "android.permission.CAMERA") != 0;
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public void x(DownloadManager.Request request) {
        this.f14304n = request;
    }

    public void y(boolean z6, double d6) {
        AtomicReference atomicReferenceA = f14302s.a(Double.valueOf(d6));
        if (atomicReferenceA != null) {
            synchronized (atomicReferenceA) {
                try {
                    atomicReferenceA.set(z6 ? d.a.DO_NOT_OVERRIDE : d.a.SHOULD_OVERRIDE);
                    atomicReferenceA.notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void z(String str, ValueCallback valueCallback) {
        Intent intentR;
        Intent intentP;
        this.f14305o = valueCallback;
        Activity currentActivity = this.f14303m.getCurrentActivity();
        Intent intentCreateChooser = Intent.createChooser(k(str), PointerEventHelper.POINTER_TYPE_UNKNOWN);
        ArrayList arrayList = new ArrayList();
        if (c(str).booleanValue() && (intentP = p()) != null) {
            arrayList.add(intentP);
        }
        if (e(str).booleanValue() && (intentR = r()) != null) {
            arrayList.add(intentR);
        }
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        if (intentCreateChooser.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentCreateChooser, 3);
        } else {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
