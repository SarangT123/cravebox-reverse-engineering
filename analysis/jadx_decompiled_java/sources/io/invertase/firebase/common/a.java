package io.invertase.firebase.common;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s4.C1903i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f15807e = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final String f15808a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15809b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15810c;

    /* renamed from: d, reason: collision with root package name */
    private final RejectedExecutionHandler f15811d = new RejectedExecutionHandler() { // from class: s4.n
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            this.f17275a.h(runnable, threadPoolExecutor);
        }
    };

    a(String str) {
        this.f15808a = str;
        C1903i c1903iH = C1903i.h();
        this.f15809b = c1903iH.e("android_task_executor_maximum_pool_size", 1);
        this.f15810c = c1903iH.e("android_task_executor_keep_alive_seconds", 3);
    }

    private ExecutorService e(boolean z6) {
        if (z6) {
            return Executors.newSingleThreadExecutor();
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, this.f15809b, this.f15810c, TimeUnit.SECONDS, new SynchronousQueue());
        threadPoolExecutor.setRejectedExecutionHandler(this.f15811d);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated() || threadPoolExecutor.isTerminating()) {
            return;
        }
        f().execute(runnable);
    }

    public ExecutorService b() {
        return c(this.f15809b <= 1, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public ExecutorService c(boolean z6, String str) {
        String strD = d(z6, str);
        Map map = f15807e;
        synchronized (map) {
            try {
                ExecutorService executorService = (ExecutorService) map.get(strD);
                if (executorService != null) {
                    return executorService;
                }
                ExecutorService executorServiceE = e(z6);
                map.put(strD, executorServiceE);
                return executorServiceE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String d(boolean z6, String str) {
        if (z6) {
            return this.f15808a + "TransactionalExecutor" + str;
        }
        return this.f15808a + "Executor" + str;
    }

    public ExecutorService f() {
        return c(true, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public ExecutorService g(String str) {
        if (this.f15809b == 0) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        return c(true, str);
    }

    public void i(String str) {
        Map map = f15807e;
        synchronized (map) {
            try {
                ExecutorService executorService = (ExecutorService) map.get(str);
                if (executorService != null) {
                    executorService.shutdownNow();
                    map.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j() {
        Map map = f15807e;
        synchronized (map) {
            try {
                ArrayList arrayList = new ArrayList(map.keySet());
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    String str = (String) obj;
                    if (str.startsWith(this.f15808a)) {
                        i(str);
                    } else {
                        f15807e.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
