package com.facebook.react;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractActivityC0620j;
import androidx.fragment.app.Fragment;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactFragment extends Fragment implements PermissionAwareActivity {
    protected static final String ARG_COMPONENT_NAME = "arg_component_name";
    protected static final String ARG_DISABLE_HOST_LIFECYCLE_EVENTS = "arg_disable_host_lifecycle_events";
    protected static final String ARG_FABRIC_ENABLED = "arg_fabric_enabled";
    protected static final String ARG_LAUNCH_OPTIONS = "arg_launch_options";
    public static final Companion Companion = new Companion(null);
    private boolean disableHostLifecycleEvents;
    private PermissionListener permissionListener;
    protected ReactDelegate reactDelegate;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Builder {
        private String componentName;
        private boolean fabricEnabled;
        private Bundle launchOptions;

        public final ReactFragment build() {
            return ReactFragment.Companion.newInstance(this.componentName, this.launchOptions, this.fabricEnabled);
        }

        public final String getComponentName() {
            return this.componentName;
        }

        public final boolean getFabricEnabled() {
            return this.fabricEnabled;
        }

        public final Bundle getLaunchOptions() {
            return this.launchOptions;
        }

        /* renamed from: setComponentName, reason: collision with other method in class */
        public final void m1setComponentName(String str) {
            this.componentName = str;
        }

        /* renamed from: setFabricEnabled, reason: collision with other method in class */
        public final void m2setFabricEnabled(boolean z6) {
            this.fabricEnabled = z6;
        }

        /* renamed from: setLaunchOptions, reason: collision with other method in class */
        public final void m3setLaunchOptions(Bundle bundle) {
            this.launchOptions = bundle;
        }

        public final Builder setComponentName(String componentName) {
            kotlin.jvm.internal.m.f(componentName, "componentName");
            this.componentName = componentName;
            return this;
        }

        public final Builder setFabricEnabled(boolean z6) {
            this.fabricEnabled = z6;
            return this;
        }

        public final Builder setLaunchOptions(Bundle launchOptions) {
            kotlin.jvm.internal.m.f(launchOptions, "launchOptions");
            this.launchOptions = launchOptions;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ReactFragment newInstance(String str, Bundle bundle, boolean z6) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(ReactFragment.ARG_COMPONENT_NAME, str);
            bundle2.putBundle(ReactFragment.ARG_LAUNCH_OPTIONS, bundle);
            bundle2.putBoolean(ReactFragment.ARG_FABRIC_ENABLED, z6);
            ReactFragment reactFragment = new ReactFragment();
            reactFragment.setArguments(bundle2);
            return reactFragment;
        }

        private Companion() {
        }

        protected static /* synthetic */ void getARG_DISABLE_HOST_LIFECYCLE_EVENTS$annotations() {
        }
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public int checkPermission(String permission, int i6, int i7) {
        kotlin.jvm.internal.m.f(permission, "permission");
        AbstractActivityC0620j activity = getActivity();
        if (activity != null) {
            return activity.checkPermission(permission, i6, i7);
        }
        return 0;
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public int checkSelfPermission(String permission) {
        kotlin.jvm.internal.m.f(permission, "permission");
        AbstractActivityC0620j activity = getActivity();
        if (activity != null) {
            return activity.checkSelfPermission(permission);
        }
        return 0;
    }

    protected final ReactDelegate getReactDelegate() {
        ReactDelegate reactDelegate = this.reactDelegate;
        if (reactDelegate != null) {
            return reactDelegate;
        }
        kotlin.jvm.internal.m.t("reactDelegate");
        return null;
    }

    protected ReactHost getReactHost() {
        AbstractActivityC0620j activity = getActivity();
        ReactApplication reactApplication = (ReactApplication) (activity != null ? activity.getApplication() : null);
        if (reactApplication != null) {
            return reactApplication.getReactHost();
        }
        return null;
    }

    protected ReactNativeHost getReactNativeHost() {
        AbstractActivityC0620j activity = getActivity();
        ReactApplication reactApplication = (ReactApplication) (activity != null ? activity.getApplication() : null);
        if (reactApplication != null) {
            return reactApplication.getReactNativeHost();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        getReactDelegate().onActivityResult(i6, i7, intent, false);
    }

    public boolean onBackPressed() {
        return getReactDelegate().onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z6;
        String str;
        Bundle bundle2;
        ReactDelegate reactDelegate;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(ARG_COMPONENT_NAME);
            Bundle bundle3 = arguments.getBundle(ARG_LAUNCH_OPTIONS);
            z6 = arguments.getBoolean(ARG_FABRIC_ENABLED);
            this.disableHostLifecycleEvents = arguments.getBoolean(ARG_DISABLE_HOST_LIFECYCLE_EVENTS);
            str = string;
            bundle2 = bundle3;
        } else {
            z6 = false;
            str = null;
            bundle2 = null;
        }
        boolean z7 = z6;
        if (str == null) {
            throw new IllegalStateException("Cannot loadApp if component name is null");
        }
        if (ReactNativeNewArchitectureFeatureFlags.enableBridgelessArchitecture()) {
            AbstractActivityC0620j abstractActivityC0620jRequireActivity = requireActivity();
            kotlin.jvm.internal.m.e(abstractActivityC0620jRequireActivity, "requireActivity(...)");
            reactDelegate = new ReactDelegate(abstractActivityC0620jRequireActivity, getReactHost(), str, bundle2);
        } else {
            AbstractActivityC0620j abstractActivityC0620jRequireActivity2 = requireActivity();
            kotlin.jvm.internal.m.e(abstractActivityC0620jRequireActivity2, "requireActivity(...)");
            reactDelegate = new ReactDelegate(abstractActivityC0620jRequireActivity2, getReactNativeHost(), str, bundle2, z7);
        }
        setReactDelegate(reactDelegate);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.m.f(inflater, "inflater");
        getReactDelegate().loadApp();
        return getReactDelegate().getReactRootView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.disableHostLifecycleEvents) {
            getReactDelegate().unloadApp();
        } else {
            getReactDelegate().onHostDestroy();
        }
    }

    public boolean onKeyUp(int i6, KeyEvent event) {
        kotlin.jvm.internal.m.f(event, "event");
        return getReactDelegate().shouldShowDevMenuOrReload(i6, event);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.disableHostLifecycleEvents) {
            return;
        }
        getReactDelegate().onHostPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i6, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.m.f(permissions, "permissions");
        kotlin.jvm.internal.m.f(grantResults, "grantResults");
        super.onRequestPermissionsResult(i6, permissions, grantResults);
        PermissionListener permissionListener = this.permissionListener;
        if (permissionListener == null || !permissionListener.onRequestPermissionsResult(i6, permissions, grantResults)) {
            return;
        }
        this.permissionListener = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.disableHostLifecycleEvents) {
            return;
        }
        getReactDelegate().onHostResume();
    }

    @Override // com.facebook.react.modules.core.PermissionAwareActivity
    public void requestPermissions(String[] permissions, int i6, PermissionListener permissionListener) {
        kotlin.jvm.internal.m.f(permissions, "permissions");
        this.permissionListener = permissionListener;
        requestPermissions(permissions, i6);
    }

    protected final void setReactDelegate(ReactDelegate reactDelegate) {
        kotlin.jvm.internal.m.f(reactDelegate, "<set-?>");
        this.reactDelegate = reactDelegate;
    }

    protected static /* synthetic */ void getReactNativeHost$annotations() {
    }
}
