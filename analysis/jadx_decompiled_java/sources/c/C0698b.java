package c;

import S4.j;
import S4.o;
import T4.AbstractC0384i;
import T4.AbstractC0390o;
import T4.E;
import android.content.Context;
import android.content.Intent;
import c.AbstractC0697a;
import j5.d;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0698b extends AbstractC0697a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f9523a = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(String[] input) {
            m.f(input, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
            m.e(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // c.AbstractC0697a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] input) {
        m.f(context, "context");
        m.f(input, "input");
        return f9523a.a(input);
    }

    @Override // c.AbstractC0697a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC0697a.C0194a b(Context context, String[] input) {
        m.f(context, "context");
        m.f(input, "input");
        if (input.length == 0) {
            return new AbstractC0697a.C0194a(E.g());
        }
        for (String str : input) {
            if (androidx.core.content.a.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.c(E.d(input.length), 16));
        for (String str2 : input) {
            j jVarA = o.a(str2, Boolean.TRUE);
            linkedHashMap.put(jVarA.c(), jVarA.d());
        }
        return new AbstractC0697a.C0194a(linkedHashMap);
    }

    @Override // c.AbstractC0697a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i6, Intent intent) {
        if (i6 != -1) {
            return E.g();
        }
        if (intent == null) {
            return E.g();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return E.g();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i7 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i7 == 0));
        }
        return E.p(AbstractC0390o.k0(AbstractC0384i.q(stringArrayExtra), arrayList));
    }
}
