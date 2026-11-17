package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import n.AbstractC1718a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.AbstractC1795a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f7959a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return d(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    private static TypedValue c() {
        ThreadLocal threadLocal = f7959a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        Resources resources2 = resources;
        int i6 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrA = new int[20];
        int i7 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i6 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayG = g(resources2, theme, attributeSet, n.d.f16589b);
                int resourceId = typedArrayG.getResourceId(n.d.f16590c, -1);
                if (resourceId == -1 || e(resources2, resourceId)) {
                    color = typedArrayG.getColor(n.d.f16590c, -65281);
                } else {
                    try {
                        color = a(resources2, resources2.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayG.getColor(n.d.f16590c, -65281);
                    }
                }
                float f6 = 1.0f;
                if (typedArrayG.hasValue(n.d.f16591d)) {
                    f6 = typedArrayG.getFloat(n.d.f16591d, 1.0f);
                } else if (typedArrayG.hasValue(n.d.f16593f)) {
                    f6 = typedArrayG.getFloat(n.d.f16593f, 1.0f);
                }
                float f7 = (Build.VERSION.SDK_INT < 31 || !typedArrayG.hasValue(n.d.f16592e)) ? typedArrayG.getFloat(n.d.f16594g, -1.0f) : typedArrayG.getFloat(n.d.f16592e, -1.0f);
                typedArrayG.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i8 = 0;
                for (int i9 = 0; i9 < attributeCount; i9++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != AbstractC1718a.f16536a && attributeNameResource != AbstractC1718a.f16537b) {
                        int i10 = i8 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i8] = attributeNameResource;
                        i8 = i10;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i8);
                iArrA = e.a(iArrA, i7, f(color, f6, f7));
                iArr = (int[][]) e.b(iArr, i7, iArrTrimStateSet);
                i7++;
            }
            i6 = 1;
            resources2 = resources;
        }
        int[] iArr3 = new int[i7];
        int[][] iArr4 = new int[i7][];
        System.arraycopy(iArrA, 0, iArr3, 0, i7);
        System.arraycopy(iArr, 0, iArr4, 0, i7);
        return new ColorStateList(iArr4, iArr3);
    }

    private static boolean e(Resources resources, int i6) throws Resources.NotFoundException {
        TypedValue typedValueC = c();
        resources.getValue(i6, typedValueC, true);
        int i7 = typedValueC.type;
        return i7 >= 28 && i7 <= 31;
    }

    private static int f(int i6, float f6, float f7) {
        boolean z6 = f7 >= 0.0f && f7 <= 100.0f;
        if (f6 == 1.0f && !z6) {
            return i6;
        }
        int iA = AbstractC1795a.a((int) ((Color.alpha(i6) * f6) + 0.5f), 0, 255);
        if (z6) {
            a aVarC = a.c(i6);
            i6 = a.m(aVarC.j(), aVarC.i(), f7);
        }
        return (i6 & 16777215) | (iA << 24);
    }

    private static TypedArray g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
