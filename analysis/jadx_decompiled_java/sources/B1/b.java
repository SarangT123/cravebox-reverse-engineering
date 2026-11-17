package B1;

import android.content.Context;
import com.facebook.soloader.D;
import com.facebook.soloader.NoBaseApkException;
import com.facebook.soloader.p;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b implements h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f109a;

    /* renamed from: b, reason: collision with root package name */
    private final a f110b;

    public b(Context context, a aVar) {
        this.f109a = context;
        this.f110b = aVar;
    }

    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        String str = this.f109a.getApplicationInfo().sourceDir;
        if (new File(str).exists()) {
            p.g("soloader.recovery.CheckBaseApkExists", "Base apk exists: " + str);
            return false;
        }
        StringBuilder sb = new StringBuilder("Base apk does not exist: ");
        sb.append(str);
        sb.append(". ");
        this.f110b.b(sb);
        throw new NoBaseApkException(sb.toString(), unsatisfiedLinkError);
    }
}
