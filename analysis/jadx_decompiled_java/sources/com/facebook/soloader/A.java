package com.facebook.soloader;

import android.content.Context;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class A extends B {
    public A(String str, String str2) {
        super(str, str2);
    }

    public static A b(String str, Context context, D[] dArr) {
        StringBuilder sb = new StringBuilder("couldn't find DSO to load: ");
        sb.append(str);
        sb.append("\n\texisting SO sources: ");
        for (int i6 = 0; i6 < dArr.length; i6++) {
            sb.append("\n\t\tSoSource ");
            sb.append(i6);
            sb.append(": ");
            sb.append(dArr[i6].toString());
        }
        if (context != null) {
            sb.append("\n\tNative lib dir: ");
            sb.append(context.getApplicationInfo().nativeLibraryDir);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        return new A(str, sb.toString());
    }
}
