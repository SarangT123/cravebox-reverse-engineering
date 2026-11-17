package androidx.fragment.app;

import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.Writer;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class K extends Writer {

    /* renamed from: m, reason: collision with root package name */
    private final String f8876m;

    /* renamed from: n, reason: collision with root package name */
    private StringBuilder f8877n = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    K(String str) {
        this.f8876m = str;
    }

    private void f() {
        if (this.f8877n.length() > 0) {
            Log.d(this.f8876m, this.f8877n.toString());
            StringBuilder sb = this.f8877n;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        f();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c6 = cArr[i6 + i8];
            if (c6 == '\n') {
                f();
            } else {
                this.f8877n.append(c6);
            }
        }
    }
}
