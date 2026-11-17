package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u implements Iterable {

    /* renamed from: m, reason: collision with root package name */
    private final ArrayList f7934m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    private final Context f7935n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    private u(Context context) {
        this.f7935n = context;
    }

    public static u f(Context context) {
        return new u(context);
    }

    public u c(Intent intent) {
        this.f7934m.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u d(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = i.a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f7935n.getPackageManager());
            }
            e(component);
            c(supportParentActivityIntent);
        }
        return this;
    }

    public u e(ComponentName componentName) {
        int size = this.f7934m.size();
        try {
            Intent intentB = i.b(this.f7935n, componentName);
            while (intentB != null) {
                this.f7934m.add(size, intentB);
                intentB = i.b(this.f7935n, intentB.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e6) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e6);
        }
    }

    public void i() {
        l(null);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f7934m.iterator();
    }

    public void l(Bundle bundle) {
        if (this.f7934m.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f7934m.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.l(this.f7935n, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f7935n.startActivity(intent);
    }
}
