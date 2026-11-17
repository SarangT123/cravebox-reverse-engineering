package com.facebook.react.uimanager;

import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.yoga.YogaValue;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Deprecated(since = "This class is part of Legacy Architecture and will be removed in a future release")
/* loaded from: classes.dex */
public interface ReactShadowNode<T extends ReactShadowNode> {
    void addChildAt(T t6, int i6);

    void addNativeChildAt(T t6, int i6);

    void calculateLayout();

    void calculateLayout(float f6, float f7);

    Iterable<? extends ReactShadowNode> calculateLayoutOnChildren();

    void dirty();

    void dispatchUpdates(float f6, float f7, UIViewOperationQueue uIViewOperationQueue, NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer);

    boolean dispatchUpdatesWillChangeLayout(float f6, float f7);

    void dispose();

    T getChildAt(int i6);

    int getChildCount();

    float getFlex();

    Integer getHeightMeasureSpec();

    String getHierarchyInfo();

    com.facebook.yoga.h getLayoutDirection();

    float getLayoutHeight();

    T getLayoutParent();

    float getLayoutWidth();

    float getLayoutX();

    float getLayoutY();

    int getNativeChildCount();

    NativeKind getNativeKind();

    int getNativeOffsetForChild(T t6);

    T getNativeParent();

    float getPadding(int i6);

    T getParent();

    int getReactTag();

    int getRootTag();

    int getScreenHeight();

    int getScreenWidth();

    int getScreenX();

    int getScreenY();

    YogaValue getStyleHeight();

    YogaValue getStylePadding(int i6);

    YogaValue getStyleWidth();

    ThemedReactContext getThemedContext();

    int getTotalNativeChildren();

    String getViewClass();

    Integer getWidthMeasureSpec();

    boolean hasNewLayout();

    boolean hasUnseenUpdates();

    boolean hasUpdates();

    boolean hoistNativeChildren();

    int indexOf(T t6);

    int indexOfNativeChild(T t6);

    boolean isDescendantOf(T t6);

    boolean isDirty();

    boolean isLayoutOnly();

    boolean isMeasureDefined();

    boolean isVirtual();

    boolean isVirtualAnchor();

    boolean isYogaLeafNode();

    void markLayoutSeen();

    void markUpdateSeen();

    void markUpdated();

    void onAfterUpdateTransaction();

    void onBeforeLayout(NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer);

    void onCollectExtraUpdates(UIViewOperationQueue uIViewOperationQueue);

    void removeAllNativeChildren();

    void removeAndDisposeAllChildren();

    T removeChildAt(int i6);

    T removeNativeChildAt(int i6);

    void setAlignContent(com.facebook.yoga.a aVar);

    void setAlignItems(com.facebook.yoga.a aVar);

    void setAlignSelf(com.facebook.yoga.a aVar);

    void setBaselineFunction(com.facebook.yoga.b bVar);

    void setBorder(int i6, float f6);

    void setColumnGap(float f6);

    void setColumnGapPercent(float f6);

    void setDefaultPadding(int i6, float f6);

    void setDisplay(com.facebook.yoga.i iVar);

    void setFlex(float f6);

    void setFlexBasis(float f6);

    void setFlexBasisAuto();

    void setFlexBasisPercent(float f6);

    void setFlexDirection(com.facebook.yoga.l lVar);

    void setFlexGrow(float f6);

    void setFlexShrink(float f6);

    void setFlexWrap(com.facebook.yoga.x xVar);

    void setGap(float f6);

    void setGapPercent(float f6);

    void setIsLayoutOnly(boolean z6);

    void setJustifyContent(com.facebook.yoga.n nVar);

    void setLayoutDirection(com.facebook.yoga.h hVar);

    void setLayoutParent(T t6);

    void setLocalData(Object obj);

    void setMargin(int i6, float f6);

    void setMarginAuto(int i6);

    void setMarginPercent(int i6, float f6);

    void setMeasureFunction(com.facebook.yoga.o oVar);

    void setMeasureSpecs(int i6, int i7);

    void setOverflow(com.facebook.yoga.u uVar);

    void setPadding(int i6, float f6);

    void setPaddingPercent(int i6, float f6);

    void setPosition(int i6, float f6);

    void setPositionPercent(int i6, float f6);

    void setPositionType(com.facebook.yoga.v vVar);

    void setReactTag(int i6);

    void setRootTag(int i6);

    void setRowGap(float f6);

    void setRowGapPercent(float f6);

    void setShouldNotifyOnLayout(boolean z6);

    void setStyleAspectRatio(float f6);

    void setStyleHeight(float f6);

    void setStyleHeightAuto();

    void setStyleHeightPercent(float f6);

    void setStyleMaxHeight(float f6);

    void setStyleMaxHeightPercent(float f6);

    void setStyleMaxWidth(float f6);

    void setStyleMaxWidthPercent(float f6);

    void setStyleMinHeight(float f6);

    void setStyleMinHeightPercent(float f6);

    void setStyleMinWidth(float f6);

    void setStyleMinWidthPercent(float f6);

    void setStyleWidth(float f6);

    void setStyleWidthAuto();

    void setStyleWidthPercent(float f6);

    void setThemedContext(ThemedReactContext themedReactContext);

    void setViewClassName(String str);

    boolean shouldNotifyOnLayout();

    void updateProperties(ReactStylesDiffMap reactStylesDiffMap);
}
