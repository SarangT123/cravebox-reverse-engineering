package E3;

import T4.AbstractC0390o;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    public static final F f655a = new F();

    private F() {
    }

    private final String c() throws Throwable {
        String processName;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 > 33) {
            String strMyProcessName = Process.myProcessName();
            kotlin.jvm.internal.m.e(strMyProcessName, "myProcessName(...)");
            return strMyProcessName;
        }
        if (i6 >= 28 && (processName = Application.getProcessName()) != null) {
            return processName;
        }
        String strA = com.google.android.gms.common.util.o.a();
        return strA != null ? strA : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public final List a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> listI;
        kotlin.jvm.internal.m.f(context, "context");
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
            String processName = runningAppProcessInfo.processName;
            kotlin.jvm.internal.m.e(processName, "processName");
            arrayList2.add(new E(processName, runningAppProcessInfo.pid, runningAppProcessInfo.importance, kotlin.jvm.internal.m.b(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public final E b(Context context) {
        Object next;
        kotlin.jvm.internal.m.f(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = a(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((E) next).b() == iMyPid) {
                break;
            }
        }
        E e6 = (E) next;
        return e6 == null ? new E(c(), iMyPid, 0, false) : e6;
    }
}
