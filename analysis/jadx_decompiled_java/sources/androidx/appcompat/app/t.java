package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.C0524d;
import androidx.appcompat.widget.C0526f;
import androidx.appcompat.widget.C0527g;
import androidx.appcompat.widget.C0528h;
import androidx.appcompat.widget.C0532l;
import androidx.appcompat.widget.C0536p;
import androidx.appcompat.widget.C0538s;
import androidx.appcompat.widget.C0541v;
import androidx.appcompat.widget.C0542w;
import androidx.appcompat.widget.C0544y;
import androidx.appcompat.widget.D;
import androidx.appcompat.widget.H;
import androidx.appcompat.widget.d0;
import androidx.core.view.X;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t {

    /* renamed from: b, reason: collision with root package name */
    private static final Class[] f6934b = {Context.class, AttributeSet.class};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f6935c = {R.attr.onClick};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f6936d = {R.attr.accessibilityHeading};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f6937e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f6938f = {R.attr.screenReaderFocusable};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f6939g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h, reason: collision with root package name */
    private static final m.g f6940h = new m.g();

    /* renamed from: a, reason: collision with root package name */
    private final Object[] f6941a = new Object[2];

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a implements View.OnClickListener {

        /* renamed from: m, reason: collision with root package name */
        private final View f6942m;

        /* renamed from: n, reason: collision with root package name */
        private final String f6943n;

        /* renamed from: o, reason: collision with root package name */
        private Method f6944o;

        /* renamed from: p, reason: collision with root package name */
        private Context f6945p;

        public a(View view, String str) {
            this.f6942m = view;
            this.f6943n = str;
        }

        private void a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f6943n, View.class)) != null) {
                        this.f6944o = method;
                        this.f6945p = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.f6942m.getId();
            if (id == -1) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            } else {
                str = " with id '" + this.f6942m.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f6943n + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f6942m.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (this.f6944o == null) {
                a(this.f6942m.getContext());
            }
            try {
                this.f6944o.invoke(this.f6945p, view);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException("Could not execute method for android:onClick", e7);
            }
        }
    }

    private void a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6936d);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            X.X(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f6937e);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            X.Z(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f6938f);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            X.i0(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    private void b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6935c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private View s(Context context, String str, String str2) throws NoSuchMethodException, SecurityException {
        String str3;
        m.g gVar = f6940h;
        Constructor constructor = (Constructor) gVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f6934b);
            gVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f6941a);
    }

    private View t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f6941a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return s(context, str, null);
            }
            int i6 = 0;
            while (true) {
                String[] strArr = f6939g;
                if (i6 >= strArr.length) {
                    return null;
                }
                View viewS = s(context, str, strArr[i6]);
                if (viewS != null) {
                    return viewS;
                }
                i6++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f6941a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    private static Context u(Context context, AttributeSet attributeSet, boolean z6, boolean z7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f14729q3, 0, 0);
        int resourceId = z6 ? typedArrayObtainStyledAttributes.getResourceId(d.j.f14734r3, 0) : 0;
        if (z7 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(d.j.f14739s3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof androidx.appcompat.view.d) && ((androidx.appcompat.view.d) context).c() == resourceId)) ? context : new androidx.appcompat.view.d(context, resourceId);
    }

    private void v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    protected C0524d c(Context context, AttributeSet attributeSet) {
        return new C0524d(context, attributeSet);
    }

    protected C0526f d(Context context, AttributeSet attributeSet) {
        return new C0526f(context, attributeSet);
    }

    protected C0527g e(Context context, AttributeSet attributeSet) {
        return new C0527g(context, attributeSet);
    }

    protected C0528h f(Context context, AttributeSet attributeSet) {
        return new C0528h(context, attributeSet);
    }

    protected C0532l g(Context context, AttributeSet attributeSet) {
        return new C0532l(context, attributeSet);
    }

    protected C0536p h(Context context, AttributeSet attributeSet) {
        return new C0536p(context, attributeSet);
    }

    protected androidx.appcompat.widget.r i(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.r(context, attributeSet);
    }

    protected C0538s j(Context context, AttributeSet attributeSet) {
        return new C0538s(context, attributeSet);
    }

    protected C0541v k(Context context, AttributeSet attributeSet) {
        return new C0541v(context, attributeSet);
    }

    protected C0542w l(Context context, AttributeSet attributeSet) {
        return new C0542w(context, attributeSet);
    }

    protected C0544y m(Context context, AttributeSet attributeSet) {
        return new C0544y(context, attributeSet);
    }

    protected androidx.appcompat.widget.A n(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.A(context, attributeSet);
    }

    protected D o(Context context, AttributeSet attributeSet) {
        return new D(context, attributeSet);
    }

    protected H p(Context context, AttributeSet attributeSet) {
        return new H(context, attributeSet);
    }

    protected View q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public final View r(View view, String str, Context context, AttributeSet attributeSet, boolean z6, boolean z7, boolean z8, boolean z9) {
        Context context2;
        View viewL;
        context2 = (!z6 || view == null) ? context : view.getContext();
        if (z7 || z8) {
            context2 = u(context2, attributeSet, z7, z8);
        }
        if (z9) {
            context2 = d0.b(context2);
        }
        str.getClass();
        switch (str) {
            case "RatingBar":
                viewL = l(context2, attributeSet);
                v(viewL, str);
                break;
            case "CheckedTextView":
                viewL = f(context2, attributeSet);
                v(viewL, str);
                break;
            case "MultiAutoCompleteTextView":
                viewL = j(context2, attributeSet);
                v(viewL, str);
                break;
            case "TextView":
                viewL = o(context2, attributeSet);
                v(viewL, str);
                break;
            case "ImageButton":
                viewL = h(context2, attributeSet);
                v(viewL, str);
                break;
            case "SeekBar":
                viewL = m(context2, attributeSet);
                v(viewL, str);
                break;
            case "Spinner":
                viewL = n(context2, attributeSet);
                v(viewL, str);
                break;
            case "RadioButton":
                viewL = k(context2, attributeSet);
                v(viewL, str);
                break;
            case "ToggleButton":
                viewL = p(context2, attributeSet);
                v(viewL, str);
                break;
            case "ImageView":
                viewL = i(context2, attributeSet);
                v(viewL, str);
                break;
            case "AutoCompleteTextView":
                viewL = c(context2, attributeSet);
                v(viewL, str);
                break;
            case "CheckBox":
                viewL = e(context2, attributeSet);
                v(viewL, str);
                break;
            case "EditText":
                viewL = g(context2, attributeSet);
                v(viewL, str);
                break;
            case "Button":
                viewL = d(context2, attributeSet);
                v(viewL, str);
                break;
            default:
                viewL = q(context2, str, attributeSet);
                break;
        }
        if (viewL == null && context != context2) {
            viewL = t(context2, str, attributeSet);
        }
        if (viewL != null) {
            b(viewL, attributeSet);
            a(context2, viewL, attributeSet);
        }
        return viewL;
    }
}
