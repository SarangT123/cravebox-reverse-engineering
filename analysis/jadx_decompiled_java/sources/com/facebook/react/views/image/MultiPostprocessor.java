package com.facebook.react.views.image;

import T4.AbstractC0390o;
import W0.b;
import android.graphics.Bitmap;
import com.facebook.imagepipeline.request.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import k0.d;
import k0.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MultiPostprocessor implements c {
    public static final Companion Companion = new Companion(null);
    private final List<c> postprocessors;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c from(List<? extends c> postprocessors) {
            m.f(postprocessors, "postprocessors");
            int size = postprocessors.size();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (size != 0) {
                return size != 1 ? new MultiPostprocessor(postprocessors, defaultConstructorMarker) : postprocessors.get(0);
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MultiPostprocessor(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public static final c from(List<? extends c> list) {
        return Companion.from(list);
    }

    @Override // com.facebook.imagepipeline.request.c
    public String getName() {
        return "MultiPostProcessor (" + AbstractC0390o.T(this.postprocessors, ",", null, null, 0, null, null, 62, null) + ")";
    }

    @Override // com.facebook.imagepipeline.request.c
    public d getPostprocessorCacheKey() {
        List<c> list = this.postprocessors;
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((c) it.next()).getPostprocessorCacheKey());
        }
        return new f(arrayList);
    }

    public final List<c> getPostprocessors$ReactAndroid_release() {
        return this.postprocessors;
    }

    @Override // com.facebook.imagepipeline.request.c
    public AbstractC1951a process(Bitmap sourceBitmap, b bitmapFactory) {
        Bitmap bitmap;
        m.f(sourceBitmap, "sourceBitmap");
        m.f(bitmapFactory, "bitmapFactory");
        AbstractC1951a abstractC1951aProcess = null;
        try {
            AbstractC1951a abstractC1951aClone = null;
            for (c cVar : this.postprocessors) {
                if (abstractC1951aClone == null || (bitmap = (Bitmap) abstractC1951aClone.V()) == null) {
                    bitmap = sourceBitmap;
                }
                abstractC1951aProcess = cVar.process(bitmap, bitmapFactory);
                AbstractC1951a.T(abstractC1951aClone);
                abstractC1951aClone = abstractC1951aProcess.clone();
            }
            if (abstractC1951aProcess != null) {
                AbstractC1951a abstractC1951aClone2 = abstractC1951aProcess.clone();
                m.e(abstractC1951aClone2, "clone(...)");
                AbstractC1951a.T(abstractC1951aProcess);
                return abstractC1951aClone2;
            }
            throw new IllegalStateException(("MultiPostprocessor returned null bitmap - Number of Postprocessors: " + this.postprocessors.size()).toString());
        } catch (Throwable th) {
            AbstractC1951a.T(null);
            throw th;
        }
    }

    private MultiPostprocessor(List<? extends c> list) {
        this.postprocessors = new LinkedList(list);
    }
}
