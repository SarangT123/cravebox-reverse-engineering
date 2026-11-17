package com.facebook.react.modules.toast;

import S4.o;
import T4.E;
import android.widget.Toast;
import com.facebook.fbreact.specs.NativeToastAndroidSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.module.annotations.ReactModule;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = "ToastAndroid")
/* loaded from: classes.dex */
public final class ToastModule extends NativeToastAndroidSpec {
    public static final Companion Companion = new Companion(null);
    private static final String DURATION_LONG_KEY = "LONG";
    private static final String DURATION_SHORT_KEY = "SHORT";
    private static final String GRAVITY_BOTTOM_KEY = "BOTTOM";
    private static final String GRAVITY_CENTER = "CENTER";
    private static final String GRAVITY_TOP_KEY = "TOP";
    public static final String NAME = "ToastAndroid";

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToastModule(ReactApplicationContext reactContext) {
        super(reactContext);
        m.f(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(ToastModule toastModule, String str, int i6) {
        Toast.makeText(toastModule.getReactApplicationContext(), str, i6).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWithGravity$lambda$1(ToastModule toastModule, String str, int i6, int i7) {
        Toast toastMakeText = Toast.makeText(toastModule.getReactApplicationContext(), str, i6);
        toastMakeText.setGravity(i7, 0, 0);
        toastMakeText.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWithGravityAndOffset$lambda$2(ToastModule toastModule, String str, int i6, int i7, int i8, int i9) {
        Toast toastMakeText = Toast.makeText(toastModule.getReactApplicationContext(), str, i6);
        toastMakeText.setGravity(i7, i8, i9);
        toastMakeText.show();
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    protected Map<String, Object> getTypedExportedConstants() {
        return E.k(o.a(DURATION_SHORT_KEY, 0), o.a(DURATION_LONG_KEY, 1), o.a(GRAVITY_TOP_KEY, 49), o.a(GRAVITY_BOTTOM_KEY, 81), o.a(GRAVITY_CENTER, 17));
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void show(final String str, double d6) {
        final int i6 = (int) d6;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.toast.c
            @Override // java.lang.Runnable
            public final void run() {
                ToastModule.show$lambda$0(this.f10824m, str, i6);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void showWithGravity(final String str, double d6, double d7) {
        final int i6 = (int) d6;
        final int i7 = (int) d7;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.toast.b
            @Override // java.lang.Runnable
            public final void run() {
                ToastModule.showWithGravity$lambda$1(this.f10820m, str, i6, i7);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void showWithGravityAndOffset(final String str, double d6, double d7, double d8, double d9) {
        final int i6 = (int) d6;
        final int i7 = (int) d7;
        final int i8 = (int) d8;
        final int i9 = (int) d9;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.toast.a
            @Override // java.lang.Runnable
            public final void run() {
                ToastModule.showWithGravityAndOffset$lambda$2(this.f10814m, str, i6, i7, i8, i9);
            }
        });
    }
}
