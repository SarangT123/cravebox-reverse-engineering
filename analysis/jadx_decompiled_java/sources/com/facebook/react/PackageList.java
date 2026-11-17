package com.facebook.react;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import c0.C0701b;
import com.facebook.react.shell.MainPackageConfig;
import com.facebook.react.shell.MainReactPackage;
import com.microsoft.codepush.react.CodePush;
import java.util.ArrayList;
import java.util.Arrays;
import q4.AbstractC1852a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class PackageList {
    private Application application;
    private MainPackageConfig mConfig;
    private ReactNativeHost reactNativeHost;

    public PackageList(ReactNativeHost reactNativeHost) {
        this(reactNativeHost, (MainPackageConfig) null);
    }

    private Application getApplication() {
        ReactNativeHost reactNativeHost = this.reactNativeHost;
        return reactNativeHost == null ? this.application : reactNativeHost.getApplication();
    }

    private Context getApplicationContext() {
        return getApplication().getApplicationContext();
    }

    private ReactNativeHost getReactNativeHost() {
        return this.reactNativeHost;
    }

    private Resources getResources() {
        return getApplication().getResources();
    }

    public ArrayList<ReactPackage> getPackages() {
        return new ArrayList<>(Arrays.asList(new MainReactPackage(this.mConfig), new io.invertase.firebase.app.b(), new io.invertase.firebase.appcheck.f(), new io.invertase.firebase.crashlytics.c(), new io.invertase.firebase.messaging.t(), new io.invertase.firebase.config.j(), CodePush.getInstance(getResources().getString(AbstractC1852a.f17008a), getApplicationContext(), false), new C0701b(), new com.learnium.RNDeviceInfo.b(), new com.th3rdwave.safeareacontext.e(), new com.reactnativecommunity.webview.o()));
    }

    public PackageList(Application application) {
        this(application, (MainPackageConfig) null);
    }

    public PackageList(ReactNativeHost reactNativeHost, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = reactNativeHost;
        this.mConfig = mainPackageConfig;
    }

    public PackageList(Application application, MainPackageConfig mainPackageConfig) {
        this.reactNativeHost = null;
        this.application = application;
        this.mConfig = mainPackageConfig;
    }
}
