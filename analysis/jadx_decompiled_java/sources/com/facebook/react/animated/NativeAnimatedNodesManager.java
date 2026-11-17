package com.facebook.react.animated;

import android.util.SparseArray;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcherListener;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class NativeAnimatedNodesManager implements EventDispatcherListener {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "NativeAnimatedNodesManager";
    private int animatedGraphBFSColor;
    private boolean eventListenerInitializedForFabric;
    private boolean eventListenerInitializedForNonFabric;
    private final ReactApplicationContext reactApplicationContext;
    private boolean warnedAboutGraphTraversal;
    private final SparseArray<AnimatedNode> animatedNodes = new SparseArray<>();
    private final SparseArray<AnimationDriver> activeAnimations = new SparseArray<>();
    private final SparseArray<AnimatedNode> updatedNodes = new SparseArray<>();
    private final List<EventAnimationDriver> eventDrivers = new ArrayList();
    private final List<AnimatedNode> runUpdateNodeList = new LinkedList();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NativeAnimatedNodesManager(ReactApplicationContext reactApplicationContext) {
        this.reactApplicationContext = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvent(Event<?> event) {
        if (this.eventDrivers.isEmpty()) {
            return;
        }
        Event.EventAnimationDriverMatchSpec eventAnimationDriverMatchSpec = event.getEventAnimationDriverMatchSpec();
        boolean z6 = false;
        for (EventAnimationDriver eventAnimationDriver : this.eventDrivers) {
            if (eventAnimationDriverMatchSpec != null && eventAnimationDriverMatchSpec.match(eventAnimationDriver.viewTag, eventAnimationDriver.eventName)) {
                stopAnimationsForNode(eventAnimationDriver.valueNode);
                event.dispatchModern(eventAnimationDriver);
                this.runUpdateNodeList.add(eventAnimationDriver.valueNode);
                z6 = true;
            }
        }
        if (z6) {
            updateNodes(this.runUpdateNodeList);
            this.runUpdateNodeList.clear();
        }
    }

    private final String normalizeEventName(String str) {
        if (!AbstractC1715h.H(str, ViewProps.ON, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(2);
        m.e(strSubstring, "substring(...)");
        return ViewProps.TOP + strSubstring;
    }

    private final void stopAnimationsForNode(AnimatedNode animatedNode) {
        ReactApplicationContext reactApplicationContext;
        WritableArray writableArrayCreateArray = null;
        int i6 = 0;
        while (i6 < this.activeAnimations.size()) {
            AnimationDriver animationDriverValueAt = this.activeAnimations.valueAt(i6);
            if (m.b(animatedNode, animationDriverValueAt.animatedValue)) {
                ValueAnimatedNode valueAnimatedNode = animationDriverValueAt.animatedValue;
                if (valueAnimatedNode == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (animationDriverValueAt.endCallback != null) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                    readableMapBuilder.put("finished", false);
                    readableMapBuilder.put("value", valueAnimatedNode.nodeValue);
                    readableMapBuilder.put("offset", valueAnimatedNode.offset);
                    Callback callback = animationDriverValueAt.endCallback;
                    if (callback != null) {
                        callback.invoke(writableMapCreateMap);
                    }
                } else if (this.reactApplicationContext != null) {
                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                    ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                    readableMapBuilder2.put("animationId", animationDriverValueAt.id);
                    readableMapBuilder2.put("finished", false);
                    readableMapBuilder2.put("value", valueAnimatedNode.nodeValue);
                    readableMapBuilder2.put("offset", valueAnimatedNode.offset);
                    if (writableArrayCreateArray == null) {
                        writableArrayCreateArray = Arguments.createArray();
                    }
                    writableArrayCreateArray.pushMap(writableMapCreateMap2);
                }
                this.activeAnimations.removeAt(i6);
                i6--;
            }
            i6++;
        }
        if (writableArrayCreateArray == null || (reactApplicationContext = this.reactApplicationContext) == null) {
            return;
        }
        reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
    }

    private final void updateNodes(List<? extends AnimatedNode> list) {
        List<AnimatedNode> list2;
        List<AnimatedNode> list3;
        int i6 = this.animatedGraphBFSColor;
        int i7 = i6 + 1;
        this.animatedGraphBFSColor = i7;
        if (i7 == 0) {
            this.animatedGraphBFSColor = i6 + 2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i8 = 0;
        for (AnimatedNode animatedNode : list) {
            int i9 = animatedNode.BFSColor;
            int i10 = this.animatedGraphBFSColor;
            if (i9 != i10) {
                animatedNode.BFSColor = i10;
                i8++;
                arrayDeque.add(animatedNode);
            }
        }
        while (!arrayDeque.isEmpty()) {
            AnimatedNode animatedNode2 = (AnimatedNode) arrayDeque.poll();
            if (animatedNode2 != null && (list3 = animatedNode2.children) != null) {
                for (AnimatedNode animatedNode3 : list3) {
                    animatedNode3.activeIncomingNodes++;
                    int i11 = animatedNode3.BFSColor;
                    int i12 = this.animatedGraphBFSColor;
                    if (i11 != i12) {
                        animatedNode3.BFSColor = i12;
                        i8++;
                        arrayDeque.add(animatedNode3);
                    }
                }
            }
        }
        int i13 = this.animatedGraphBFSColor;
        int i14 = i13 + 1;
        this.animatedGraphBFSColor = i14;
        if (i14 == 0) {
            this.animatedGraphBFSColor = i13 + 2;
        }
        int i15 = 0;
        for (AnimatedNode animatedNode4 : list) {
            if (animatedNode4.activeIncomingNodes == 0) {
                int i16 = animatedNode4.BFSColor;
                int i17 = this.animatedGraphBFSColor;
                if (i16 != i17) {
                    animatedNode4.BFSColor = i17;
                    i15++;
                    arrayDeque.add(animatedNode4);
                }
            }
        }
        int i18 = 0;
        while (!arrayDeque.isEmpty()) {
            AnimatedNode animatedNode5 = (AnimatedNode) arrayDeque.poll();
            if (animatedNode5 != null) {
                try {
                    animatedNode5.update$ReactAndroid_release();
                } catch (JSApplicationCausedNativeException e6) {
                    AbstractC1855a.n(TAG, "Native animation workaround, frame lost as result of race condition", e6);
                }
            }
            if (animatedNode5 instanceof PropsAnimatedNode) {
                ((PropsAnimatedNode) animatedNode5).updateView();
            }
            if (animatedNode5 instanceof ValueAnimatedNode) {
                ((ValueAnimatedNode) animatedNode5).onValueUpdate();
            }
            if (animatedNode5 != null && (list2 = animatedNode5.children) != null) {
                for (AnimatedNode animatedNode6 : list2) {
                    int i19 = animatedNode6.activeIncomingNodes - 1;
                    animatedNode6.activeIncomingNodes = i19;
                    int i20 = animatedNode6.BFSColor;
                    int i21 = this.animatedGraphBFSColor;
                    if (i20 != i21 && i19 == 0) {
                        animatedNode6.BFSColor = i21;
                        i15++;
                        arrayDeque.add(animatedNode6);
                    } else if (i20 == i21) {
                        i18++;
                    }
                }
            }
        }
        if (i8 == i15) {
            this.warnedAboutGraphTraversal = false;
            return;
        }
        if (this.warnedAboutGraphTraversal) {
            return;
        }
        this.warnedAboutGraphTraversal = true;
        AbstractC1855a.m(TAG, "Detected animation cycle or disconnected graph. ");
        Iterator<? extends AnimatedNode> it = list.iterator();
        while (it.hasNext()) {
            AbstractC1855a.m(TAG, it.next().prettyPrintWithChildren$ReactAndroid_release());
        }
        IllegalStateException illegalStateException = new IllegalStateException("Looks like animated nodes graph has " + (i18 > 0 ? "cycles (" + i18 + ")" : "disconnected regions") + ", there are " + i8 + " but toposort visited only " + i15);
        boolean z6 = this.eventListenerInitializedForFabric;
        if (z6 && i18 == 0) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException(illegalStateException));
        } else {
            if (!z6) {
                throw illegalStateException;
            }
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException(illegalStateException));
        }
    }

    public final void addAnimatedEventToView(int i6, String eventHandlerName, ReadableMap eventMapping) {
        m.f(eventHandlerName, "eventHandlerName");
        m.f(eventMapping, "eventMapping");
        int i7 = eventMapping.getInt("animatedValueTag");
        AnimatedNode animatedNode = this.animatedNodes.get(i7);
        if (animatedNode == null) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node with tag [" + i7 + "] does not exist");
        }
        if (!(animatedNode instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("addAnimatedEventToView: Animated node on view [" + i6 + "] connected to event handler (" + eventHandlerName + ") should be of type " + ValueAnimatedNode.class.getName());
        }
        ReadableArray array = eventMapping.getArray("nativeEventPath");
        if (array == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ArrayList arrayList = new ArrayList(array.size());
        int size = array.size();
        for (int i8 = 0; i8 < size; i8++) {
            String string = array.getString(i8);
            if (string == null) {
                throw new IllegalStateException("Required value was null.");
            }
            arrayList.add(string);
        }
        String strNormalizeEventName = normalizeEventName(eventHandlerName);
        this.eventDrivers.add(new EventAnimationDriver(strNormalizeEventName, i6, arrayList, (ValueAnimatedNode) animatedNode));
        if (m.b(strNormalizeEventName, "topScroll")) {
            addAnimatedEventToView(i6, "topScrollEnded", eventMapping);
        }
    }

    public final void connectAnimatedNodeToView(int i6, int i7) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node with tag [" + i6 + "] does not exist");
        }
        if (!(animatedNode instanceof PropsAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodeToView: Animated node connected to view [" + i7 + "] should be of type " + PropsAnimatedNode.class.getName());
        }
        ReactApplicationContext reactApplicationContext = this.reactApplicationContext;
        if (reactApplicationContext == null) {
            throw new IllegalStateException(("connectAnimatedNodeToView: Animated node could not be connected, no ReactApplicationContext: " + i7).toString());
        }
        UIManager uIManagerForReactTag = UIManagerHelper.getUIManagerForReactTag(reactApplicationContext, i7);
        if (uIManagerForReactTag != null) {
            ((PropsAnimatedNode) animatedNode).connectToView(i7, uIManagerForReactTag);
            this.updatedNodes.put(i6, animatedNode);
        } else {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("connectAnimatedNodeToView: Animated node could not be connected to UIManager - uiManager disappeared for tag: " + i7));
        }
    }

    public final void connectAnimatedNodes(int i6, int i7) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == null) {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (parent) [" + i6 + "] does not exist");
        }
        AnimatedNode animatedNode2 = this.animatedNodes.get(i7);
        if (animatedNode2 != null) {
            animatedNode.addChild$ReactAndroid_release(animatedNode2);
            this.updatedNodes.put(i7, animatedNode2);
        } else {
            throw new JSApplicationIllegalArgumentException("connectAnimatedNodes: Animated node with tag (child) [" + i7 + "] does not exist");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void createAnimatedNode(int i6, ReadableMap config) {
        AnimatedNode subtractionAnimatedNode;
        m.f(config, "config");
        if (this.animatedNodes.get(i6) != null) {
            throw new JSApplicationIllegalArgumentException("createAnimatedNode: Animated node [" + i6 + "] already exists");
        }
        String string = config.getString("type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1774341004:
                    if (string.equals("subtraction")) {
                        subtractionAnimatedNode = new SubtractionAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case -1226589444:
                    if (string.equals("addition")) {
                        subtractionAnimatedNode = new AdditionAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case -1023368385:
                    if (string.equals("object")) {
                        subtractionAnimatedNode = new ObjectAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 94842723:
                    if (string.equals(ViewProps.COLOR)) {
                        ReactApplicationContext reactApplicationContext = this.reactApplicationContext;
                        if (reactApplicationContext == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        subtractionAnimatedNode = new ColorAnimatedNode(config, this, reactApplicationContext);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 106940784:
                    if (string.equals("props")) {
                        subtractionAnimatedNode = new PropsAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 109780401:
                    if (string.equals("style")) {
                        subtractionAnimatedNode = new StyleAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 111972721:
                    if (string.equals("value")) {
                        subtractionAnimatedNode = new ValueAnimatedNode(config);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 364720301:
                    if (string.equals("division")) {
                        subtractionAnimatedNode = new DivisionAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 559331748:
                    if (string.equals("interpolation")) {
                        subtractionAnimatedNode = new InterpolationAnimatedNode(config);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 668845958:
                    if (string.equals("multiplication")) {
                        subtractionAnimatedNode = new MultiplicationAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 1052666732:
                    if (string.equals(ViewProps.TRANSFORM)) {
                        subtractionAnimatedNode = new TransformAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 1227434359:
                    if (string.equals("modulus")) {
                        subtractionAnimatedNode = new ModulusAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 1270488759:
                    if (string.equals("tracking")) {
                        subtractionAnimatedNode = new TrackingAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
                case 1300649942:
                    if (string.equals("diffclamp")) {
                        subtractionAnimatedNode = new DiffClampAnimatedNode(config, this);
                        subtractionAnimatedNode.tag = i6;
                        this.animatedNodes.put(i6, subtractionAnimatedNode);
                        this.updatedNodes.put(i6, subtractionAnimatedNode);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException("Unsupported node type: " + string);
    }

    public final void disconnectAnimatedNodeFromView(int i6, int i7) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node with tag [" + i6 + "] does not exist");
        }
        if (animatedNode instanceof PropsAnimatedNode) {
            ((PropsAnimatedNode) animatedNode).disconnectFromView(i7);
            return;
        }
        throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodeFromView: Animated node connected to view [" + i7 + "] should be of type " + PropsAnimatedNode.class.getName());
    }

    public final void disconnectAnimatedNodes(int i6, int i7) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == null) {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (parent) [" + i6 + "] does not exist");
        }
        AnimatedNode animatedNode2 = this.animatedNodes.get(i7);
        if (animatedNode2 != null) {
            animatedNode.removeChild$ReactAndroid_release(animatedNode2);
            this.updatedNodes.put(i7, animatedNode2);
        } else {
            throw new JSApplicationIllegalArgumentException("disconnectAnimatedNodes: Animated node with tag (child) [" + i7 + "] does not exist");
        }
    }

    public final void dropAnimatedNode(int i6) {
        this.animatedNodes.remove(i6);
        this.updatedNodes.remove(i6);
    }

    public final void extractAnimatedNodeOffset(int i6) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode != null && (animatedNode instanceof ValueAnimatedNode)) {
            ((ValueAnimatedNode) animatedNode).extractOffset();
            return;
        }
        throw new JSApplicationIllegalArgumentException("extractAnimatedNodeOffset: Animated node [" + i6 + "] does not exist, or is not a 'value' node");
    }

    public final void flattenAnimatedNodeOffset(int i6) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode != null && (animatedNode instanceof ValueAnimatedNode)) {
            ((ValueAnimatedNode) animatedNode).flattenOffset();
            return;
        }
        throw new JSApplicationIllegalArgumentException("flattenAnimatedNodeOffset: Animated node [" + i6 + "] does not exist, or is not a 'value' node");
    }

    public final AnimatedNode getNodeById(int i6) {
        return this.animatedNodes.get(i6);
    }

    public final Set<Integer> getTagsOfConnectedNodes$ReactAndroid_release(int i6, String eventName) {
        int i7;
        m.f(eventName, "eventName");
        HashSet hashSet = new HashSet();
        for (EventAnimationDriver eventAnimationDriver : this.eventDrivers) {
            if (m.b(eventName, eventAnimationDriver.eventName) && i6 == (i7 = eventAnimationDriver.viewTag)) {
                hashSet.add(Integer.valueOf(i7));
                List<AnimatedNode> list = eventAnimationDriver.valueNode.children;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        hashSet.add(Integer.valueOf(((AnimatedNode) it.next()).tag));
                    }
                }
            }
        }
        return hashSet;
    }

    public final void getValue(int i6, Callback callback) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == null || !(animatedNode instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("getValue: Animated node with tag [" + i6 + "] does not exist or is not a 'value' node");
        }
        double value = ((ValueAnimatedNode) animatedNode).getValue();
        if (callback != null) {
            callback.invoke(Double.valueOf(value));
            return;
        }
        if (this.reactApplicationContext == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i6);
        readableMapBuilder.put("value", value);
        this.reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleGetValue", writableMapCreateMap);
    }

    public final boolean hasActiveAnimations() {
        return this.activeAnimations.size() > 0 || this.updatedNodes.size() > 0;
    }

    public final void initializeEventListenerForUIManagerType(int i6) {
        if (i6 == 2 ? this.eventListenerInitializedForFabric : this.eventListenerInitializedForNonFabric) {
            return;
        }
        ReactApplicationContext reactApplicationContext = this.reactApplicationContext;
        if (reactApplicationContext == null) {
            throw new IllegalStateException("Required value was null.");
        }
        UIManager uIManager = UIManagerHelper.getUIManager(reactApplicationContext, i6);
        if (uIManager != null) {
            uIManager.getEventDispatcher().addListener(this);
            if (i6 == 2) {
                this.eventListenerInitializedForFabric = true;
            } else {
                this.eventListenerInitializedForNonFabric = true;
            }
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcherListener
    public void onEventDispatch(final Event<?> event) {
        m.f(event, "event");
        if (UiThreadUtil.isOnUiThread()) {
            handleEvent(event);
        } else {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.animated.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f10658m.handleEvent(event);
                }
            });
        }
    }

    public final void removeAnimatedEventFromView(int i6, String eventHandlerName, int i7) {
        Object next;
        m.f(eventHandlerName, "eventHandlerName");
        String strNormalizeEventName = normalizeEventName(eventHandlerName);
        Iterator<T> it = this.eventDrivers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EventAnimationDriver eventAnimationDriver = (EventAnimationDriver) next;
            if (m.b(strNormalizeEventName, eventAnimationDriver.eventName) && i6 == eventAnimationDriver.viewTag && i7 == eventAnimationDriver.valueNode.tag) {
                break;
            }
        }
        EventAnimationDriver eventAnimationDriver2 = (EventAnimationDriver) next;
        if (eventAnimationDriver2 != null) {
            this.eventDrivers.remove(eventAnimationDriver2);
        }
        if (m.b(strNormalizeEventName, "topScroll")) {
            removeAnimatedEventFromView(i6, "topScrollEnded", i7);
        }
    }

    public final void restoreDefaultValues(int i6) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == null) {
            return;
        }
        if (animatedNode instanceof PropsAnimatedNode) {
            ((PropsAnimatedNode) animatedNode).restoreDefaultValues();
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node connected to view [?] should be of type " + PropsAnimatedNode.class.getName());
    }

    public final void runUpdates(long j6) {
        ReactApplicationContext reactApplicationContext;
        UiThreadUtil.assertOnUiThread();
        int size = this.updatedNodes.size();
        for (int i6 = 0; i6 < size; i6++) {
            AnimatedNode animatedNodeValueAt = this.updatedNodes.valueAt(i6);
            List<AnimatedNode> list = this.runUpdateNodeList;
            m.c(animatedNodeValueAt);
            list.add(animatedNodeValueAt);
        }
        this.updatedNodes.clear();
        int size2 = this.activeAnimations.size();
        boolean z6 = false;
        for (int i7 = 0; i7 < size2; i7++) {
            AnimationDriver animationDriverValueAt = this.activeAnimations.valueAt(i7);
            animationDriverValueAt.runAnimationStep(j6);
            ValueAnimatedNode valueAnimatedNode = animationDriverValueAt.animatedValue;
            if (valueAnimatedNode != null) {
                this.runUpdateNodeList.add(valueAnimatedNode);
            }
            if (animationDriverValueAt.hasFinished) {
                z6 = true;
            }
        }
        updateNodes(this.runUpdateNodeList);
        this.runUpdateNodeList.clear();
        if (z6) {
            WritableArray writableArrayCreateArray = null;
            for (int size3 = this.activeAnimations.size() - 1; -1 < size3; size3--) {
                AnimationDriver animationDriverValueAt2 = this.activeAnimations.valueAt(size3);
                if (animationDriverValueAt2.hasFinished) {
                    ValueAnimatedNode valueAnimatedNode2 = animationDriverValueAt2.animatedValue;
                    if (valueAnimatedNode2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    if (animationDriverValueAt2.endCallback != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
                        readableMapBuilder.put("finished", true);
                        readableMapBuilder.put("value", valueAnimatedNode2.nodeValue);
                        readableMapBuilder.put("offset", valueAnimatedNode2.offset);
                        Callback callback = animationDriverValueAt2.endCallback;
                        if (callback != null) {
                            callback.invoke(writableMapCreateMap);
                        }
                    } else if (this.reactApplicationContext != null) {
                        WritableMap writableMapCreateMap2 = Arguments.createMap();
                        ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(writableMapCreateMap2);
                        readableMapBuilder2.put("animationId", animationDriverValueAt2.id);
                        readableMapBuilder2.put("finished", true);
                        readableMapBuilder2.put("value", valueAnimatedNode2.nodeValue);
                        readableMapBuilder2.put("offset", valueAnimatedNode2.offset);
                        if (writableArrayCreateArray == null) {
                            writableArrayCreateArray = Arguments.createArray();
                        }
                        writableArrayCreateArray.pushMap(writableMapCreateMap2);
                    }
                    this.activeAnimations.removeAt(size3);
                }
            }
            if (writableArrayCreateArray == null || (reactApplicationContext = this.reactApplicationContext) == null) {
                return;
            }
            reactApplicationContext.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", writableArrayCreateArray);
        }
    }

    public final void setAnimatedNodeOffset(int i6, double d6) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode != null && (animatedNode instanceof ValueAnimatedNode)) {
            ((ValueAnimatedNode) animatedNode).offset = d6;
            this.updatedNodes.put(i6, animatedNode);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeOffset: Animated node [" + i6 + "] does not exist, or is not a 'value' node");
        }
    }

    public final void setAnimatedNodeValue(int i6, double d6) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode != null && (animatedNode instanceof ValueAnimatedNode)) {
            stopAnimationsForNode(animatedNode);
            ((ValueAnimatedNode) animatedNode).nodeValue = d6;
            this.updatedNodes.put(i6, animatedNode);
        } else {
            throw new JSApplicationIllegalArgumentException("setAnimatedNodeValue: Animated node [" + i6 + "] does not exist, or is not a 'value' node");
        }
    }

    public final void startAnimatingNode(int i6, int i7, ReadableMap animationConfig, Callback callback) {
        AnimationDriver frameBasedAnimationDriver;
        m.f(animationConfig, "animationConfig");
        AnimatedNode animatedNode = this.animatedNodes.get(i7);
        if (animatedNode == null) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i7 + "] does not exist");
        }
        if (!(animatedNode instanceof ValueAnimatedNode)) {
            throw new JSApplicationIllegalArgumentException("startAnimatingNode: Animated node [" + i7 + "] should be of type " + ValueAnimatedNode.class.getName());
        }
        AnimationDriver animationDriver = this.activeAnimations.get(i6);
        if (animationDriver != null) {
            animationDriver.resetConfig(animationConfig);
            return;
        }
        String string = animationConfig.getString("type");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1266514778) {
                if (iHashCode != -895679987) {
                    if (iHashCode == 95459258 && string.equals("decay")) {
                        frameBasedAnimationDriver = new DecayAnimation(animationConfig);
                        frameBasedAnimationDriver.id = i6;
                        frameBasedAnimationDriver.endCallback = callback;
                        frameBasedAnimationDriver.animatedValue = (ValueAnimatedNode) animatedNode;
                        this.activeAnimations.put(i6, frameBasedAnimationDriver);
                        return;
                    }
                } else if (string.equals("spring")) {
                    frameBasedAnimationDriver = new SpringAnimation(animationConfig);
                    frameBasedAnimationDriver.id = i6;
                    frameBasedAnimationDriver.endCallback = callback;
                    frameBasedAnimationDriver.animatedValue = (ValueAnimatedNode) animatedNode;
                    this.activeAnimations.put(i6, frameBasedAnimationDriver);
                    return;
                }
            } else if (string.equals("frames")) {
                frameBasedAnimationDriver = new FrameBasedAnimationDriver(animationConfig);
                frameBasedAnimationDriver.id = i6;
                frameBasedAnimationDriver.endCallback = callback;
                frameBasedAnimationDriver.animatedValue = (ValueAnimatedNode) animatedNode;
                this.activeAnimations.put(i6, frameBasedAnimationDriver);
                return;
            }
        }
        throw new JSApplicationIllegalArgumentException("startAnimatingNode: Unsupported animation type [" + i7 + "]: " + string);
    }

    public final void startListeningToAnimatedNodeValue(int i6, AnimatedNodeValueListener animatedNodeValueListener) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode != null && (animatedNode instanceof ValueAnimatedNode)) {
            ((ValueAnimatedNode) animatedNode).setValueListener(animatedNodeValueListener);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i6 + "] does not exist, or is not a 'value' node");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        if (r3 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        r12 = r11.reactApplicationContext;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00aa, code lost:
    
        if (r12 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        r12.emitDeviceEvent("onNativeAnimatedModuleAnimationFinished", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stopAnimation(int r12) {
        /*
            r11 = this;
            android.util.SparseArray<com.facebook.react.animated.AnimationDriver> r0 = r11.activeAnimations
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L8:
            r3 = 0
            if (r2 >= r0) goto La6
            android.util.SparseArray<com.facebook.react.animated.AnimationDriver> r4 = r11.activeAnimations
            java.lang.Object r4 = r4.valueAt(r2)
            com.facebook.react.animated.AnimationDriver r4 = (com.facebook.react.animated.AnimationDriver) r4
            int r5 = r4.id
            if (r5 != r12) goto La2
            com.facebook.react.bridge.Callback r12 = r4.endCallback
            java.lang.String r0 = "offset"
            java.lang.String r5 = "value"
            java.lang.String r6 = "finished"
            java.lang.String r7 = "Required value was null."
            if (r12 == 0) goto L5f
            com.facebook.react.bridge.WritableMap r12 = com.facebook.react.bridge.Arguments.createMap()
            com.facebook.react.bridge.ReadableMapBuilder r8 = new com.facebook.react.bridge.ReadableMapBuilder
            r8.<init>(r12)
            r8.put(r6, r1)
            com.facebook.react.animated.ValueAnimatedNode r1 = r4.animatedValue
            if (r1 == 0) goto L59
            double r9 = r1.nodeValue
            r8.put(r5, r9)
            com.facebook.react.animated.ValueAnimatedNode r1 = r4.animatedValue
            if (r1 == 0) goto L53
            double r5 = r1.offset
            r8.put(r0, r5)
            com.facebook.react.bridge.Callback r0 = r4.endCallback
            if (r0 == 0) goto L4d
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            r0.invoke(r12)
            goto L9c
        L4d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r7)
            throw r12
        L53:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r7)
            throw r12
        L59:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r7)
            throw r12
        L5f:
            com.facebook.react.bridge.ReactApplicationContext r12 = r11.reactApplicationContext
            if (r12 == 0) goto L9c
            com.facebook.react.bridge.WritableMap r12 = com.facebook.react.bridge.Arguments.createMap()
            com.facebook.react.bridge.ReadableMapBuilder r3 = new com.facebook.react.bridge.ReadableMapBuilder
            r3.<init>(r12)
            java.lang.String r8 = "animationId"
            int r9 = r4.id
            r3.put(r8, r9)
            r3.put(r6, r1)
            com.facebook.react.animated.ValueAnimatedNode r1 = r4.animatedValue
            if (r1 == 0) goto L96
            double r8 = r1.nodeValue
            r3.put(r5, r8)
            com.facebook.react.animated.ValueAnimatedNode r1 = r4.animatedValue
            if (r1 == 0) goto L90
            double r4 = r1.offset
            r3.put(r0, r4)
            com.facebook.react.bridge.WritableArray r3 = com.facebook.react.bridge.Arguments.createArray()
            r3.pushMap(r12)
            goto L9c
        L90:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r7)
            throw r12
        L96:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r7)
            throw r12
        L9c:
            android.util.SparseArray<com.facebook.react.animated.AnimationDriver> r12 = r11.activeAnimations
            r12.removeAt(r2)
            goto La6
        La2:
            int r2 = r2 + 1
            goto L8
        La6:
            if (r3 == 0) goto Lb1
            com.facebook.react.bridge.ReactApplicationContext r12 = r11.reactApplicationContext
            if (r12 == 0) goto Lb1
            java.lang.String r0 = "onNativeAnimatedModuleAnimationFinished"
            r12.emitDeviceEvent(r0, r3)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.animated.NativeAnimatedNodesManager.stopAnimation(int):void");
    }

    public final void stopListeningToAnimatedNodeValue(int i6) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode != null && (animatedNode instanceof ValueAnimatedNode)) {
            ((ValueAnimatedNode) animatedNode).setValueListener(null);
            return;
        }
        throw new JSApplicationIllegalArgumentException("startListeningToAnimatedNodeValue: Animated node [" + i6 + "] does not exist, or is not a 'value' node");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateAnimatedNodeConfig(int i6, ReadableMap readableMap) {
        AnimatedNode animatedNode = this.animatedNodes.get(i6);
        if (animatedNode == 0) {
            throw new JSApplicationIllegalArgumentException("updateAnimatedNode: Animated node [" + i6 + "] does not exist");
        }
        if (animatedNode instanceof AnimatedNodeWithUpdateableConfig) {
            stopAnimationsForNode(animatedNode);
            ((AnimatedNodeWithUpdateableConfig) animatedNode).onUpdateConfig(readableMap);
            this.updatedNodes.put(i6, animatedNode);
        }
    }
}
