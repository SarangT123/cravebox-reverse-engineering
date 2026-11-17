package S5;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final f f4439a = new f();

    private f() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord record) {
        kotlin.jvm.internal.m.f(record, "record");
        e eVar = e.f4438c;
        String loggerName = record.getLoggerName();
        kotlin.jvm.internal.m.e(loggerName, "record.loggerName");
        int iB = g.b(record);
        String message = record.getMessage();
        kotlin.jvm.internal.m.e(message, "record.message");
        eVar.a(loggerName, iB, message, record.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
