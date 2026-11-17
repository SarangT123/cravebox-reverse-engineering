package f2;

import android.util.Log;
import c2.C0726i;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1466a {

    /* renamed from: a, reason: collision with root package name */
    private final String f15364a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15365b;

    /* renamed from: c, reason: collision with root package name */
    private final C0726i f15366c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15367d;

    public C1466a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.f15365b = string;
        this.f15364a = str;
        this.f15366c = new C0726i(str);
        int i6 = 2;
        while (i6 <= 7 && !Log.isLoggable(this.f15364a, i6)) {
            i6++;
        }
        this.f15367d = i6;
    }

    public void a(String str, Object... objArr) {
        if (d(3)) {
            Log.d(this.f15364a, c(str, objArr));
        }
    }

    public void b(String str, Object... objArr) {
        Log.e(this.f15364a, c(str, objArr));
    }

    protected String c(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f15365b.concat(str);
    }

    public boolean d(int i6) {
        return this.f15367d <= i6;
    }
}
