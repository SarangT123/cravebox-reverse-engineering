package B1;

import android.content.Context;
import com.facebook.soloader.D;
import com.facebook.soloader.p;
import com.facebook.soloader.v;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f117a;

    /* renamed from: b, reason: collision with root package name */
    private final a f118b;

    /* renamed from: c, reason: collision with root package name */
    private final int f119c;

    public g(Context context, a aVar) {
        this.f117a = context;
        this.f118b = aVar;
        this.f119c = aVar.c();
    }

    private boolean b() {
        String strC = c();
        return new File(strC).exists() && this.f118b.a(strC);
    }

    private String c() {
        return this.f117a.getApplicationInfo().sourceDir;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d(D[] dArr) {
        for (int i6 = 0; i6 < dArr.length; i6++) {
            Object[] objArr = dArr[i6];
            if (objArr instanceof v) {
                dArr[i6] = ((v) objArr).b(this.f117a);
            }
        }
    }

    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        if (b()) {
            d(dArr);
            return true;
        }
        if (this.f119c == this.f118b.c()) {
            return false;
        }
        p.g("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }
}
