package T2;

import T4.AbstractC0390o;
import Z2.F;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f4498a = new j();

    private j() {
    }

    public static /* synthetic */ F.e.d.a.c c(j jVar, String str, int i6, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        if ((i8 & 8) != 0) {
            z6 = false;
        }
        return jVar.b(str, i6, i7, z6);
    }

    private final String f() {
        String processName;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 <= 33) {
            return (i6 < 28 || (processName = Application.getProcessName()) == null) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : processName;
        }
        String strMyProcessName = Process.myProcessName();
        m.c(strMyProcessName);
        return strMyProcessName;
    }

    public final F.e.d.a.c a(String processName, int i6, int i7) {
        m.f(processName, "processName");
        return c(this, processName, i6, i7, false, 8, null);
    }

    public final F.e.d.a.c b(String processName, int i6, int i7, boolean z6) {
        m.f(processName, "processName");
        F.e.d.a.c cVarA = F.e.d.a.c.a().e(processName).d(i6).c(i7).b(z6).a();
        m.e(cVarA, "build(...)");
        return cVarA;
    }

    public final List d(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listI;
        m.f(context, "context");
        int i6 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (listI = activityManager.getRunningAppProcesses()) == null) {
            listI = AbstractC0390o.i();
        }
        List listJ = AbstractC0390o.J(listI);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i6) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0390o.q(arrayList, 10));
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            arrayList2.add(F.e.d.a.c.a().e(runningAppProcessInfo.processName).d(runningAppProcessInfo.pid).c(runningAppProcessInfo.importance).b(m.b(runningAppProcessInfo.processName, str)).a());
        }
        return arrayList2;
    }

    public final F.e.d.a.c e(Context context) {
        Object next;
        m.f(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = d(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((F.e.d.a.c) next).c() == iMyPid) {
                break;
            }
        }
        F.e.d.a.c cVar = (F.e.d.a.c) next;
        return cVar == null ? c(this, f(), iMyPid, 0, false, 12, null) : cVar;
    }
}
