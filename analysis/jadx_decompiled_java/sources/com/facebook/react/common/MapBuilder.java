package com.facebook.react.common;

import S4.o;
import T4.E;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MapBuilder {
    public static final MapBuilder INSTANCE = new MapBuilder();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Builder<K, V> {
        private final Map<K, V> map = MapBuilder.newHashMap();
        private boolean underConstruction = true;

        public final Map<K, V> build() {
            if (!this.underConstruction) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.underConstruction = false;
            return this.map;
        }

        public final Builder<K, V> put(K k6, V v6) {
            if (!this.underConstruction) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.map.put(k6, v6);
            return this;
        }
    }

    private MapBuilder() {
    }

    public static final <K, V> Builder<K, V> builder() {
        return new Builder<>();
    }

    public static final <K, V> HashMap<K, V> newHashMap() {
        return new HashMap<>();
    }

    public static final <K, V> Map<K, V> of() {
        return newHashMap();
    }

    public static final <K, V> Map<K, V> of(K k6, V v6) {
        return E.i(o.a(k6, v6));
    }

    public static final <K, V> Map<K, V> of(K k6, V v6, K k7, V v7) {
        return E.i(o.a(k6, v6), o.a(k7, v7));
    }

    public static final <K, V> Map<K, V> of(K k6, V v6, K k7, V v7, K k8, V v8) {
        return E.i(o.a(k6, v6), o.a(k7, v7), o.a(k8, v8));
    }

    public static final <K, V> Map<K, V> of(K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9) {
        return E.i(o.a(k6, v6), o.a(k7, v7), o.a(k8, v8), o.a(k9, v9));
    }

    public static final <K, V> Map<K, V> of(K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10) {
        return E.i(o.a(k6, v6), o.a(k7, v7), o.a(k8, v8), o.a(k9, v9), o.a(k10, v10));
    }

    public static final <K, V> Map<K, V> of(K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10, K k11, V v11) {
        return E.i(o.a(k6, v6), o.a(k7, v7), o.a(k8, v8), o.a(k9, v9), o.a(k10, v10), o.a(k11, v11));
    }

    public static final <K, V> Map<K, V> of(K k6, V v6, K k7, V v7, K k8, V v8, K k9, V v9, K k10, V v10, K k11, V v11, K k12, V v12) {
        return E.i(o.a(k6, v6), o.a(k7, v7), o.a(k8, v8), o.a(k9, v9), o.a(k10, v10), o.a(k11, v11), o.a(k12, v12));
    }
}
