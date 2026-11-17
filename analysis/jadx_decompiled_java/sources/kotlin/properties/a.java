package kotlin.properties;

import k5.j;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements c {
    private Object value;

    public a(Object obj) {
        this.value = obj;
    }

    protected abstract void afterChange(j jVar, Object obj, Object obj2);

    protected boolean beforeChange(j property, Object obj, Object obj2) {
        m.f(property, "property");
        return true;
    }

    @Override // kotlin.properties.c, kotlin.properties.b
    public Object getValue(Object obj, j property) {
        m.f(property, "property");
        return this.value;
    }

    @Override // kotlin.properties.c
    public void setValue(Object obj, j property, Object obj2) {
        m.f(property, "property");
        Object obj3 = this.value;
        if (beforeChange(property, obj3, obj2)) {
            this.value = obj2;
            afterChange(property, obj3, obj2);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
