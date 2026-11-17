package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewManagersPropertyCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ViewManagerPropertyUpdater {
    private static final String TAG = "ViewManagerPropertyUpdater";
    public static final ViewManagerPropertyUpdater INSTANCE = new ViewManagerPropertyUpdater();
    private static final Map<Class<?>, ViewManagerSetter<?, ?>> VIEW_MANAGER_SETTER_MAP = new HashMap();
    private static final Map<Class<?>, ShadowNodeSetter<?>> SHADOW_NODE_SETTER_MAP = new HashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class FallbackShadowNodeSetter implements ShadowNodeSetter<ReactShadowNode<?>> {
        private final Map<String, ViewManagersPropertyCache.PropSetter> propSetters;

        public FallbackShadowNodeSetter(Class shadowNodeClass) {
            kotlin.jvm.internal.m.f(shadowNodeClass, "shadowNodeClass");
            Map<String, ViewManagersPropertyCache.PropSetter> nativePropSettersForShadowNodeClass = ViewManagersPropertyCache.getNativePropSettersForShadowNodeClass(shadowNodeClass);
            kotlin.jvm.internal.m.e(nativePropSettersForShadowNodeClass, "getNativePropSettersForShadowNodeClass(...)");
            this.propSetters = nativePropSettersForShadowNodeClass;
        }

        @Override // com.facebook.react.uimanager.ViewManagerPropertyUpdater.Settable
        public void getProperties(Map<String, String> props) {
            kotlin.jvm.internal.m.f(props, "props");
            for (ViewManagersPropertyCache.PropSetter propSetter : this.propSetters.values()) {
                props.put(propSetter.getPropName(), propSetter.getPropType());
            }
        }

        @Override // com.facebook.react.uimanager.ViewManagerPropertyUpdater.ShadowNodeSetter
        public void setProperty(ReactShadowNode<?> node, String name, Object obj) {
            kotlin.jvm.internal.m.f(node, "node");
            kotlin.jvm.internal.m.f(name, "name");
            ViewManagersPropertyCache.PropSetter propSetter = this.propSetters.get(name);
            if (propSetter != null) {
                propSetter.updateShadowNodeProp(node, obj);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class FallbackViewManagerSetter<V extends View> implements ViewManagerSetter<ViewManager<V, ?>, V> {
        private final Map<String, ViewManagersPropertyCache.PropSetter> propSetters;

        public FallbackViewManagerSetter(Class<? extends ViewManager<V, ?>> viewManagerClass) {
            kotlin.jvm.internal.m.f(viewManagerClass, "viewManagerClass");
            Map<String, ViewManagersPropertyCache.PropSetter> nativePropSettersForViewManagerClass = ViewManagersPropertyCache.getNativePropSettersForViewManagerClass(viewManagerClass);
            kotlin.jvm.internal.m.e(nativePropSettersForViewManagerClass, "getNativePropSettersForViewManagerClass(...)");
            this.propSetters = nativePropSettersForViewManagerClass;
        }

        @Override // com.facebook.react.uimanager.ViewManagerPropertyUpdater.Settable
        public void getProperties(Map<String, String> props) {
            kotlin.jvm.internal.m.f(props, "props");
            for (ViewManagersPropertyCache.PropSetter propSetter : this.propSetters.values()) {
                props.put(propSetter.getPropName(), propSetter.getPropType());
            }
        }

        @Override // com.facebook.react.uimanager.ViewManagerPropertyUpdater.ViewManagerSetter
        public void setProperty(ViewManager<V, ?> manager, V view, String name, Object obj) {
            kotlin.jvm.internal.m.f(manager, "manager");
            kotlin.jvm.internal.m.f(view, "view");
            kotlin.jvm.internal.m.f(name, "name");
            ViewManagersPropertyCache.PropSetter propSetter = this.propSetters.get(name);
            if (propSetter != null) {
                propSetter.updateViewProp(manager, view, obj);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class GenericViewManagerDelegate<T extends View> implements ViewManagerDelegate<T> {
        private final ViewManager<T, ?> manager;
        private final ViewManagerSetter<ViewManager<T, ?>, T> setter;

        public GenericViewManagerDelegate(ViewManager<T, ?> manager) {
            kotlin.jvm.internal.m.f(manager, "manager");
            this.manager = manager;
            this.setter = ViewManagerPropertyUpdater.INSTANCE.findManagerSetter(manager.getClass());
        }

        @Override // com.facebook.react.uimanager.ViewManagerDelegate
        /* renamed from: receiveCommand, reason: merged with bridge method [inline-methods] */
        public void kotlinCompat$receiveCommand(T view, String commandName, ReadableArray args) {
            kotlin.jvm.internal.m.f(view, "view");
            kotlin.jvm.internal.m.f(commandName, "commandName");
            kotlin.jvm.internal.m.f(args, "args");
        }

        @Override // com.facebook.react.uimanager.ViewManagerDelegate
        /* renamed from: setProperty, reason: merged with bridge method [inline-methods] */
        public void kotlinCompat$setProperty(T view, String propName, Object obj) {
            kotlin.jvm.internal.m.f(view, "view");
            kotlin.jvm.internal.m.f(propName, "propName");
            this.setter.setProperty(this.manager, view, propName, obj);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface Settable {
        void getProperties(Map<String, String> map);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ShadowNodeSetter<T extends ReactShadowNode<?>> extends Settable {
        void setProperty(T t6, String str, Object obj);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ViewManagerSetter<T extends ViewManager<V, ?>, V extends View> extends Settable {
        void setProperty(T t6, V v6, String str, Object obj);
    }

    private ViewManagerPropertyUpdater() {
    }

    public static final void clear() {
        ViewManagersPropertyCache.clear();
        VIEW_MANAGER_SETTER_MAP.clear();
        SHADOW_NODE_SETTER_MAP.clear();
    }

    private final <T> T findGeneratedSetter(Class<?> cls) {
        String name = cls.getName();
        try {
            return (T) Class.forName(name + "$$PropsSetter").newInstance();
        } catch (ClassNotFoundException unused) {
            AbstractC1855a.I(TAG, "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <V extends View> ViewManagerSetter<ViewManager<V, ?>, V> findManagerSetter(Class<? extends ViewManager<V, ?>> cls) {
        Map<Class<?>, ViewManagerSetter<?, ?>> map = VIEW_MANAGER_SETTER_MAP;
        ViewManagerSetter<ViewManager<V, ?>, V> fallbackViewManagerSetter = (ViewManagerSetter) map.get(cls);
        if (fallbackViewManagerSetter == null) {
            fallbackViewManagerSetter = (ViewManagerSetter) findGeneratedSetter(cls);
            if (fallbackViewManagerSetter == null) {
                fallbackViewManagerSetter = new FallbackViewManagerSetter<>(cls);
            }
            map.put(cls, fallbackViewManagerSetter);
        }
        return fallbackViewManagerSetter;
    }

    private final <T extends ReactShadowNode<T>> ShadowNodeSetter<T> findNodeSetter(Class<? extends T> cls) {
        Map<Class<?>, ShadowNodeSetter<?>> map = SHADOW_NODE_SETTER_MAP;
        ShadowNodeSetter<T> fallbackShadowNodeSetter = (ShadowNodeSetter) map.get(cls);
        if (fallbackShadowNodeSetter == null) {
            fallbackShadowNodeSetter = (ShadowNodeSetter) findGeneratedSetter(cls);
            if (fallbackShadowNodeSetter == null) {
                kotlin.jvm.internal.m.d(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Nothing>");
                fallbackShadowNodeSetter = new FallbackShadowNodeSetter(cls);
            }
            map.put(cls, fallbackShadowNodeSetter);
        }
        return fallbackShadowNodeSetter;
    }

    public static final Map<String, String> getNativeProps(Class<? extends ViewManager> viewManagerTopClass, Class cls) {
        kotlin.jvm.internal.m.f(viewManagerTopClass, "viewManagerTopClass");
        HashMap map = new HashMap();
        ViewManagerPropertyUpdater viewManagerPropertyUpdater = INSTANCE;
        viewManagerPropertyUpdater.findManagerSetter(viewManagerTopClass).getProperties(map);
        if (cls != null) {
            viewManagerPropertyUpdater.findNodeSetter(cls).getProperties(map);
        }
        return map;
    }

    public static final <T extends ViewManagerDelegate<V>, V extends View> void updateProps(T delegate, V view, ReactStylesDiffMap props) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(props, "props");
        Iterator<Map.Entry<String, Object>> entryIterator = props.internal_backingMap().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            delegate.kotlinCompat$setProperty(view, next.getKey(), next.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <V extends View> void updateProps(ViewManager<V, ?> manager, V view, ReactStylesDiffMap props) {
        kotlin.jvm.internal.m.f(manager, "manager");
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(props, "props");
        ViewManagerSetter viewManagerSetterFindManagerSetter = INSTANCE.findManagerSetter(manager.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = props.internal_backingMap().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            viewManagerSetterFindManagerSetter.setProperty(manager, view, next.getKey(), next.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends ReactShadowNode<T>> void updateProps(T node, ReactStylesDiffMap props) {
        kotlin.jvm.internal.m.f(node, "node");
        kotlin.jvm.internal.m.f(props, "props");
        ShadowNodeSetter shadowNodeSetterFindNodeSetter = INSTANCE.findNodeSetter(node.getClass());
        Iterator<Map.Entry<String, Object>> entryIterator = props.internal_backingMap().getEntryIterator();
        while (entryIterator.hasNext()) {
            Map.Entry<String, Object> next = entryIterator.next();
            shadowNodeSetterFindNodeSetter.setProperty(node, next.getKey(), next.getValue());
        }
    }
}
