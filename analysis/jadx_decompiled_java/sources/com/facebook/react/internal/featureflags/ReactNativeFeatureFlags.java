package com.facebook.react.internal.featureflags;

import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import g5.InterfaceC1490a;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactNativeFeatureFlags {
    public static final ReactNativeFeatureFlags INSTANCE = new ReactNativeFeatureFlags();
    private static ReactNativeFeatureFlagsAccessor accessor;
    private static InterfaceC1490a accessorProvider;

    static {
        InterfaceC1490a interfaceC1490a = new InterfaceC1490a() { // from class: s1.a
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return ReactNativeFeatureFlags.accessorProvider$lambda$0();
            }
        };
        accessorProvider = interfaceC1490a;
        accessor = (ReactNativeFeatureFlagsAccessor) interfaceC1490a.invoke();
    }

    private ReactNativeFeatureFlags() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReactNativeFeatureFlagsCxxAccessor accessorProvider$lambda$0() {
        return new ReactNativeFeatureFlagsCxxAccessor();
    }

    public static final boolean cdpInteractionMetricsEnabled() {
        return accessor.cdpInteractionMetricsEnabled();
    }

    public static final boolean commonTestFlag() {
        return accessor.commonTestFlag();
    }

    public static final boolean cxxNativeAnimatedEnabled() {
        return accessor.cxxNativeAnimatedEnabled();
    }

    public static final boolean cxxNativeAnimatedRemoveJsSync() {
        return accessor.cxxNativeAnimatedRemoveJsSync();
    }

    public static final String dangerouslyForceOverride(ReactNativeFeatureFlagsProvider provider) {
        m.f(provider, "provider");
        ReactNativeFeatureFlagsAccessor reactNativeFeatureFlagsAccessor = (ReactNativeFeatureFlagsAccessor) accessorProvider.invoke();
        String strDangerouslyForceOverride = reactNativeFeatureFlagsAccessor.dangerouslyForceOverride(provider);
        accessor = reactNativeFeatureFlagsAccessor;
        return strDangerouslyForceOverride;
    }

    public static final void dangerouslyReset() {
        accessor.dangerouslyReset();
        accessor = (ReactNativeFeatureFlagsAccessor) accessorProvider.invoke();
    }

    public static final boolean disableEarlyViewCommandExecution() {
        return accessor.disableEarlyViewCommandExecution();
    }

    public static final boolean disableFabricCommitInCXXAnimated() {
        return accessor.disableFabricCommitInCXXAnimated();
    }

    public static final boolean disableMountItemReorderingAndroid() {
        return accessor.disableMountItemReorderingAndroid();
    }

    public static final boolean disableOldAndroidAttachmentMetricsWorkarounds() {
        return accessor.disableOldAndroidAttachmentMetricsWorkarounds();
    }

    public static final boolean disableTextLayoutManagerCacheAndroid() {
        return accessor.disableTextLayoutManagerCacheAndroid();
    }

    public static final boolean enableAccessibilityOrder() {
        return accessor.enableAccessibilityOrder();
    }

    public static final boolean enableAccumulatedUpdatesInRawPropsAndroid() {
        return accessor.enableAccumulatedUpdatesInRawPropsAndroid();
    }

    public static final boolean enableAndroidLinearText() {
        return accessor.enableAndroidLinearText();
    }

    public static final boolean enableAndroidTextMeasurementOptimizations() {
        return accessor.enableAndroidTextMeasurementOptimizations();
    }

    public static final boolean enableBridgelessArchitecture() {
        return accessor.enableBridgelessArchitecture();
    }

    public static final boolean enableCppPropsIteratorSetter() {
        return accessor.enableCppPropsIteratorSetter();
    }

    public static final boolean enableCustomFocusSearchOnClippedElementsAndroid() {
        return accessor.enableCustomFocusSearchOnClippedElementsAndroid();
    }

    public static final boolean enableDestroyShadowTreeRevisionAsync() {
        return accessor.enableDestroyShadowTreeRevisionAsync();
    }

    public static final boolean enableDoubleMeasurementFixAndroid() {
        return accessor.enableDoubleMeasurementFixAndroid();
    }

    public static final boolean enableEagerMainQueueModulesOnIOS() {
        return accessor.enableEagerMainQueueModulesOnIOS();
    }

    public static final boolean enableEagerRootViewAttachment() {
        return accessor.enableEagerRootViewAttachment();
    }

    public static final boolean enableFabricLogs() {
        return accessor.enableFabricLogs();
    }

    public static final boolean enableFabricRenderer() {
        return accessor.enableFabricRenderer();
    }

    public static final boolean enableFontScaleChangesUpdatingLayout() {
        return accessor.enableFontScaleChangesUpdatingLayout();
    }

    public static final boolean enableIOSTextBaselineOffsetPerLine() {
        return accessor.enableIOSTextBaselineOffsetPerLine();
    }

    public static final boolean enableIOSViewClipToPaddingBox() {
        return accessor.enableIOSViewClipToPaddingBox();
    }

    public static final boolean enableImagePrefetchingAndroid() {
        return accessor.enableImagePrefetchingAndroid();
    }

    public static final boolean enableImagePrefetchingOnUiThreadAndroid() {
        return accessor.enableImagePrefetchingOnUiThreadAndroid();
    }

    public static final boolean enableImmediateUpdateModeForContentOffsetChanges() {
        return accessor.enableImmediateUpdateModeForContentOffsetChanges();
    }

    public static final boolean enableImperativeFocus() {
        return accessor.enableImperativeFocus();
    }

    public static final boolean enableInteropViewManagerClassLookUpOptimizationIOS() {
        return accessor.enableInteropViewManagerClassLookUpOptimizationIOS();
    }

    public static final boolean enableIntersectionObserverByDefault() {
        return accessor.enableIntersectionObserverByDefault();
    }

    public static final boolean enableKeyEvents() {
        return accessor.enableKeyEvents();
    }

    public static final boolean enableLayoutAnimationsOnAndroid() {
        return accessor.enableLayoutAnimationsOnAndroid();
    }

    public static final boolean enableLayoutAnimationsOnIOS() {
        return accessor.enableLayoutAnimationsOnIOS();
    }

    public static final boolean enableMainQueueCoordinatorOnIOS() {
        return accessor.enableMainQueueCoordinatorOnIOS();
    }

    public static final boolean enableModuleArgumentNSNullConversionIOS() {
        return accessor.enableModuleArgumentNSNullConversionIOS();
    }

    public static final boolean enableNativeCSSParsing() {
        return accessor.enableNativeCSSParsing();
    }

    public static final boolean enableNetworkEventReporting() {
        return accessor.enableNetworkEventReporting();
    }

    public static final boolean enablePreparedTextLayout() {
        return accessor.enablePreparedTextLayout();
    }

    public static final boolean enablePropsUpdateReconciliationAndroid() {
        return accessor.enablePropsUpdateReconciliationAndroid();
    }

    public static final boolean enableResourceTimingAPI() {
        return accessor.enableResourceTimingAPI();
    }

    public static final boolean enableSwiftUIBasedFilters() {
        return accessor.enableSwiftUIBasedFilters();
    }

    public static final boolean enableViewCulling() {
        return accessor.enableViewCulling();
    }

    public static final boolean enableViewRecycling() {
        return accessor.enableViewRecycling();
    }

    public static final boolean enableViewRecyclingForImage() {
        return accessor.enableViewRecyclingForImage();
    }

    public static final boolean enableViewRecyclingForScrollView() {
        return accessor.enableViewRecyclingForScrollView();
    }

    public static final boolean enableViewRecyclingForText() {
        return accessor.enableViewRecyclingForText();
    }

    public static final boolean enableViewRecyclingForView() {
        return accessor.enableViewRecyclingForView();
    }

    public static final boolean enableVirtualViewClippingWithoutScrollViewClipping() {
        return accessor.enableVirtualViewClippingWithoutScrollViewClipping();
    }

    public static final boolean enableVirtualViewContainerStateExperimental() {
        return accessor.enableVirtualViewContainerStateExperimental();
    }

    public static final boolean enableVirtualViewDebugFeatures() {
        return accessor.enableVirtualViewDebugFeatures();
    }

    public static final boolean enableVirtualViewRenderState() {
        return accessor.enableVirtualViewRenderState();
    }

    public static final boolean enableVirtualViewWindowFocusDetection() {
        return accessor.enableVirtualViewWindowFocusDetection();
    }

    public static final boolean enableWebPerformanceAPIsByDefault() {
        return accessor.enableWebPerformanceAPIsByDefault();
    }

    public static final boolean fixMappingOfEventPrioritiesBetweenFabricAndReact() {
        return accessor.fixMappingOfEventPrioritiesBetweenFabricAndReact();
    }

    public static final boolean fuseboxAssertSingleHostState() {
        return accessor.fuseboxAssertSingleHostState();
    }

    public static final boolean fuseboxEnabledRelease() {
        return accessor.fuseboxEnabledRelease();
    }

    public static final boolean fuseboxNetworkInspectionEnabled() {
        return accessor.fuseboxNetworkInspectionEnabled();
    }

    public static final boolean hideOffscreenVirtualViewsOnIOS() {
        return accessor.hideOffscreenVirtualViewsOnIOS();
    }

    public static final void override(ReactNativeFeatureFlagsProvider provider) {
        m.f(provider, "provider");
        accessor.override(provider);
    }

    public static final boolean overrideBySynchronousMountPropsAtMountingAndroid() {
        return accessor.overrideBySynchronousMountPropsAtMountingAndroid();
    }

    public static final boolean perfIssuesEnabled() {
        return accessor.perfIssuesEnabled();
    }

    public static final boolean perfMonitorV2Enabled() {
        return accessor.perfMonitorV2Enabled();
    }

    public static final double preparedTextCacheSize() {
        return accessor.preparedTextCacheSize();
    }

    public static final boolean preventShadowTreeCommitExhaustion() {
        return accessor.preventShadowTreeCommitExhaustion();
    }

    public static final boolean shouldPressibilityUseW3CPointerEventsForHover() {
        return accessor.shouldPressibilityUseW3CPointerEventsForHover();
    }

    public static final boolean shouldTriggerResponderTransferOnScrollAndroid() {
        return accessor.shouldTriggerResponderTransferOnScrollAndroid();
    }

    public static final boolean skipActivityIdentityAssertionOnHostPause() {
        return accessor.skipActivityIdentityAssertionOnHostPause();
    }

    public static final boolean sweepActiveTouchOnChildNativeGesturesAndroid() {
        return accessor.sweepActiveTouchOnChildNativeGesturesAndroid();
    }

    public static final boolean traceTurboModulePromiseRejectionsOnAndroid() {
        return accessor.traceTurboModulePromiseRejectionsOnAndroid();
    }

    public static final boolean updateRuntimeShadowNodeReferencesOnCommit() {
        return accessor.updateRuntimeShadowNodeReferencesOnCommit();
    }

    public static final boolean useAlwaysAvailableJSErrorHandling() {
        return accessor.useAlwaysAvailableJSErrorHandling();
    }

    public static final boolean useFabricInterop() {
        return accessor.useFabricInterop();
    }

    public static final boolean useNativeEqualsInNativeReadableArrayAndroid() {
        return accessor.useNativeEqualsInNativeReadableArrayAndroid();
    }

    public static final boolean useNativeTransformHelperAndroid() {
        return accessor.useNativeTransformHelperAndroid();
    }

    public static final boolean useNativeViewConfigsInBridgelessMode() {
        return accessor.useNativeViewConfigsInBridgelessMode();
    }

    public static final boolean useOptimizedEventBatchingOnAndroid() {
        return accessor.useOptimizedEventBatchingOnAndroid();
    }

    public static final boolean useRawPropsJsiValue() {
        return accessor.useRawPropsJsiValue();
    }

    public static final boolean useShadowNodeStateOnClone() {
        return accessor.useShadowNodeStateOnClone();
    }

    public static final boolean useSharedAnimatedBackend() {
        return accessor.useSharedAnimatedBackend();
    }

    public static final boolean useTraitHiddenOnAndroid() {
        return accessor.useTraitHiddenOnAndroid();
    }

    public static final boolean useTurboModuleInterop() {
        return accessor.useTurboModuleInterop();
    }

    public static final boolean useTurboModules() {
        return accessor.useTurboModules();
    }

    public static final double viewCullingOutsetRatio() {
        return accessor.viewCullingOutsetRatio();
    }

    public static final double virtualViewHysteresisRatio() {
        return accessor.virtualViewHysteresisRatio();
    }

    public static final double virtualViewPrerenderRatio() {
        return accessor.virtualViewPrerenderRatio();
    }

    public final void setAccessorProvider$ReactAndroid_release(InterfaceC1490a newAccessorProvider) {
        m.f(newAccessorProvider, "newAccessorProvider");
        accessorProvider = newAccessorProvider;
        accessor = (ReactNativeFeatureFlagsAccessor) newAccessorProvider.invoke();
    }
}
