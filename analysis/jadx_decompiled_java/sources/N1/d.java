package N1;

import O1.InterfaceC0354d;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d implements x {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3367a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0354d f3368b;

    /* renamed from: c, reason: collision with root package name */
    private final f f3369c;

    public d(Context context, InterfaceC0354d interfaceC0354d, f fVar) {
        this.f3367a = context;
        this.f3368b = interfaceC0354d;
        this.f3369c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i6, int i7) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i8 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i6) {
                if (i8 >= i7) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // N1.x
    public void a(G1.p pVar, int i6) {
        b(pVar, i6, false);
    }

    @Override // N1.x
    public void b(G1.p pVar, int i6, boolean z6) {
        ComponentName componentName = new ComponentName(this.f3367a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f3367a.getSystemService("jobscheduler");
        int iC = c(pVar);
        if (!z6 && d(jobScheduler, iC, i6)) {
            K1.a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long jX = this.f3368b.X(pVar);
        JobInfo.Builder builderC = this.f3369c.c(new JobInfo.Builder(iC, componentName), pVar.d(), jX, i6);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i6);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", R1.a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        K1.a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(iC), Long.valueOf(this.f3369c.g(pVar.d(), jX, i6)), Long.valueOf(jX), Integer.valueOf(i6));
        jobScheduler.schedule(builderC.build());
    }

    int c(G1.p pVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f3367a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(R1.a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
