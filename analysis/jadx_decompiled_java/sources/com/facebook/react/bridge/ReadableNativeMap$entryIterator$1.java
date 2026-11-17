package com.facebook.react.bridge;

import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReadableNativeMap$entryIterator$1 implements Iterator<Map.Entry<? extends String, ? extends Object>>, InterfaceC1569a {
    final /* synthetic */ String[] $iteratorKeys;
    final /* synthetic */ Object[] $iteratorValues;
    private int currentIndex;

    ReadableNativeMap$entryIterator$1(String[] strArr, Object[] objArr) {
        this.$iteratorKeys = strArr;
        this.$iteratorValues = objArr;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.currentIndex < this.$iteratorKeys.length;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setCurrentIndex(int i6) {
        this.currentIndex = i6;
    }

    @Override // java.util.Iterator
    public Map.Entry<? extends String, ? extends Object> next() {
        int i6 = this.currentIndex;
        this.currentIndex = i6 + 1;
        return new ReadableNativeMap$entryIterator$1$next$1(this.$iteratorKeys, i6, this.$iteratorValues);
    }
}
