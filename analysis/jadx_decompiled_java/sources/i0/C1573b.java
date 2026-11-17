package i0;

import com.facebook.react.bridge.Promise;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1573b {

    /* renamed from: a, reason: collision with root package name */
    private Promise f15763a;

    /* renamed from: b, reason: collision with root package name */
    private AtomicBoolean f15764b = new AtomicBoolean();

    public C1573b(Promise promise) {
        this.f15763a = promise;
    }

    public void a(String str, String str2) {
        if (this.f15764b.compareAndSet(false, true)) {
            if (str == null) {
                str = "UNKNOWN_ERROR";
            }
            if (str2 == null) {
                str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            this.f15763a.reject(str, str2);
        }
    }

    public void b(Object obj) {
        if (this.f15764b.compareAndSet(false, true)) {
            this.f15763a.resolve(obj);
        }
    }
}
