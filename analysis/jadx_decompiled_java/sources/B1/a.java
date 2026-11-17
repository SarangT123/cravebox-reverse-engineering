package B1;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.facebook.soloader.p;
import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f107a;

    /* renamed from: b, reason: collision with root package name */
    private int f108b;

    public a(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException();
        }
        this.f107a = new String[i6];
        this.f108b = 0;
    }

    public synchronized boolean a(String str) {
        for (String str2 : this.f107a) {
            if (str.equals(str2)) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder("Recording new base apk path: ");
        sb.append(str);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        b(sb);
        p.g("SoLoader", sb.toString());
        String[] strArr = this.f107a;
        int i6 = this.f108b;
        strArr[i6 % strArr.length] = str;
        this.f108b = i6 + 1;
        return true;
    }

    public synchronized void b(StringBuilder sb) {
        try {
            sb.append("Previously recorded ");
            sb.append(this.f108b);
            sb.append(" base apk paths.");
            if (this.f108b > 0) {
                sb.append(" Most recent ones:");
            }
            int i6 = 0;
            while (true) {
                String[] strArr = this.f107a;
                if (i6 < strArr.length) {
                    int i7 = (this.f108b - i6) - 1;
                    if (i7 >= 0) {
                        String str = strArr[i7 % strArr.length];
                        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                        sb.append(str);
                        sb.append(" (");
                        sb.append(new File(str).exists() ? "exists" : "does not exist");
                        sb.append(")");
                    }
                    i6++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int c() {
        return this.f108b;
    }
}
