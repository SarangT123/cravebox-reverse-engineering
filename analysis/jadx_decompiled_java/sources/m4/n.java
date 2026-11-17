package m4;

import android.content.Context;
import android.os.Process;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final Context f16465a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f16466b = new HashSet();

    n(Context context) {
        this.f16465a = context;
    }

    private boolean b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("permission is null");
        }
        if (this.f16466b.contains(str)) {
            return true;
        }
        boolean z6 = this.f16465a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        if (z6) {
            this.f16466b.add(str);
        }
        return z6;
    }

    boolean a(String[] strArr) {
        for (String str : strArr) {
            if (b(str)) {
                return true;
            }
        }
        return false;
    }
}
