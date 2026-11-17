package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.O;
import androidx.appcompat.widget.g0;
import androidx.core.view.AbstractC0548b;
import androidx.core.view.AbstractC0585z;
import d.j;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import o.InterfaceMenuC1736a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g extends MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final Class[] f6992e;

    /* renamed from: f, reason: collision with root package name */
    static final Class[] f6993f;

    /* renamed from: a, reason: collision with root package name */
    final Object[] f6994a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f6995b;

    /* renamed from: c, reason: collision with root package name */
    Context f6996c;

    /* renamed from: d, reason: collision with root package name */
    private Object f6997d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final Class[] f6998c = {MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private Object f6999a;

        /* renamed from: b, reason: collision with root package name */
        private Method f7000b;

        public a(Object obj, String str) {
            this.f6999a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f7000b = cls.getMethod(str, f6998c);
            } catch (Exception e6) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e6);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                if (this.f7000b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f7000b.invoke(this.f6999a, menuItem)).booleanValue();
                }
                this.f7000b.invoke(this.f6999a, menuItem);
                return true;
            } catch (Exception e6) {
                throw new RuntimeException(e6);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class b {

        /* renamed from: A, reason: collision with root package name */
        AbstractC0548b f7001A;

        /* renamed from: B, reason: collision with root package name */
        private CharSequence f7002B;

        /* renamed from: C, reason: collision with root package name */
        private CharSequence f7003C;

        /* renamed from: D, reason: collision with root package name */
        private ColorStateList f7004D = null;

        /* renamed from: E, reason: collision with root package name */
        private PorterDuff.Mode f7005E = null;

        /* renamed from: a, reason: collision with root package name */
        private Menu f7007a;

        /* renamed from: b, reason: collision with root package name */
        private int f7008b;

        /* renamed from: c, reason: collision with root package name */
        private int f7009c;

        /* renamed from: d, reason: collision with root package name */
        private int f7010d;

        /* renamed from: e, reason: collision with root package name */
        private int f7011e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f7012f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f7013g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f7014h;

        /* renamed from: i, reason: collision with root package name */
        private int f7015i;

        /* renamed from: j, reason: collision with root package name */
        private int f7016j;

        /* renamed from: k, reason: collision with root package name */
        private CharSequence f7017k;

        /* renamed from: l, reason: collision with root package name */
        private CharSequence f7018l;

        /* renamed from: m, reason: collision with root package name */
        private int f7019m;

        /* renamed from: n, reason: collision with root package name */
        private char f7020n;

        /* renamed from: o, reason: collision with root package name */
        private int f7021o;

        /* renamed from: p, reason: collision with root package name */
        private char f7022p;

        /* renamed from: q, reason: collision with root package name */
        private int f7023q;

        /* renamed from: r, reason: collision with root package name */
        private int f7024r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f7025s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f7026t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f7027u;

        /* renamed from: v, reason: collision with root package name */
        private int f7028v;

        /* renamed from: w, reason: collision with root package name */
        private int f7029w;

        /* renamed from: x, reason: collision with root package name */
        private String f7030x;

        /* renamed from: y, reason: collision with root package name */
        private String f7031y;

        /* renamed from: z, reason: collision with root package name */
        private String f7032z;

        public b(Menu menu) {
            this.f7007a = menu;
            h();
        }

        private char c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private Object e(String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
            try {
                Constructor<?> constructor = Class.forName(str, false, g.this.f6996c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e6) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e6);
                return null;
            }
        }

        private void i(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            boolean z6 = false;
            menuItem.setChecked(this.f7025s).setVisible(this.f7026t).setEnabled(this.f7027u).setCheckable(this.f7024r >= 1).setTitleCondensed(this.f7018l).setIcon(this.f7019m);
            int i6 = this.f7028v;
            if (i6 >= 0) {
                menuItem.setShowAsAction(i6);
            }
            if (this.f7032z != null) {
                if (g.this.f6996c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(g.this.b(), this.f7032z));
            }
            if (this.f7024r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof i.c) {
                    ((i.c) menuItem).h(true);
                }
            }
            String str = this.f7030x;
            if (str != null) {
                menuItem.setActionView((View) e(str, g.f6992e, g.this.f6994a));
                z6 = true;
            }
            int i7 = this.f7029w;
            if (i7 > 0) {
                if (z6) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i7);
                }
            }
            AbstractC0548b abstractC0548b = this.f7001A;
            if (abstractC0548b != null) {
                AbstractC0585z.a(menuItem, abstractC0548b);
            }
            AbstractC0585z.c(menuItem, this.f7002B);
            AbstractC0585z.g(menuItem, this.f7003C);
            AbstractC0585z.b(menuItem, this.f7020n, this.f7021o);
            AbstractC0585z.f(menuItem, this.f7022p, this.f7023q);
            PorterDuff.Mode mode = this.f7005E;
            if (mode != null) {
                AbstractC0585z.e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f7004D;
            if (colorStateList != null) {
                AbstractC0585z.d(menuItem, colorStateList);
            }
        }

        public void a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f7014h = true;
            i(this.f7007a.add(this.f7008b, this.f7015i, this.f7016j, this.f7017k));
        }

        public SubMenu b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f7014h = true;
            SubMenu subMenuAddSubMenu = this.f7007a.addSubMenu(this.f7008b, this.f7015i, this.f7016j, this.f7017k);
            i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean d() {
            return this.f7014h;
        }

        public void f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = g.this.f6996c.obtainStyledAttributes(attributeSet, j.f14717o1);
            this.f7008b = typedArrayObtainStyledAttributes.getResourceId(j.f14727q1, 0);
            this.f7009c = typedArrayObtainStyledAttributes.getInt(j.f14737s1, 0);
            this.f7010d = typedArrayObtainStyledAttributes.getInt(j.f14742t1, 0);
            this.f7011e = typedArrayObtainStyledAttributes.getInt(j.f14747u1, 0);
            this.f7012f = typedArrayObtainStyledAttributes.getBoolean(j.f14732r1, true);
            this.f7013g = typedArrayObtainStyledAttributes.getBoolean(j.f14722p1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void g(AttributeSet attributeSet) {
            g0 g0VarT = g0.t(g.this.f6996c, attributeSet, j.f14752v1);
            this.f7015i = g0VarT.m(j.f14767y1, 0);
            this.f7016j = (g0VarT.j(j.f14547B1, this.f7009c) & (-65536)) | (g0VarT.j(j.f14551C1, this.f7010d) & 65535);
            this.f7017k = g0VarT.o(j.f14555D1);
            this.f7018l = g0VarT.o(j.f14559E1);
            this.f7019m = g0VarT.m(j.f14757w1, 0);
            this.f7020n = c(g0VarT.n(j.f14563F1));
            this.f7021o = g0VarT.j(j.f14591M1, 4096);
            this.f7022p = c(g0VarT.n(j.f14567G1));
            this.f7023q = g0VarT.j(j.f14607Q1, 4096);
            if (g0VarT.r(j.f14571H1)) {
                this.f7024r = g0VarT.a(j.f14571H1, false) ? 1 : 0;
            } else {
                this.f7024r = this.f7011e;
            }
            this.f7025s = g0VarT.a(j.f14772z1, false);
            this.f7026t = g0VarT.a(j.f14542A1, this.f7012f);
            this.f7027u = g0VarT.a(j.f14762x1, this.f7013g);
            this.f7028v = g0VarT.j(j.f14611R1, -1);
            this.f7032z = g0VarT.n(j.f14575I1);
            this.f7029w = g0VarT.m(j.f14579J1, 0);
            this.f7030x = g0VarT.n(j.f14587L1);
            String strN = g0VarT.n(j.f14583K1);
            this.f7031y = strN;
            boolean z6 = strN != null;
            if (z6 && this.f7029w == 0 && this.f7030x == null) {
                this.f7001A = (AbstractC0548b) e(strN, g.f6993f, g.this.f6995b);
            } else {
                if (z6) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f7001A = null;
            }
            this.f7002B = g0VarT.o(j.f14595N1);
            this.f7003C = g0VarT.o(j.f14615S1);
            if (g0VarT.r(j.f14603P1)) {
                this.f7005E = O.d(g0VarT.j(j.f14603P1, -1), this.f7005E);
            } else {
                this.f7005E = null;
            }
            if (g0VarT.r(j.f14599O1)) {
                this.f7004D = g0VarT.c(j.f14599O1);
            } else {
                this.f7004D = null;
            }
            g0VarT.w();
            this.f7014h = false;
        }

        public void h() {
            this.f7008b = 0;
            this.f7009c = 0;
            this.f7010d = 0;
            this.f7011e = 0;
            this.f7012f = true;
            this.f7013g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f6992e = clsArr;
        f6993f = clsArr;
    }

    public g(Context context) {
        super(context);
        this.f6996c = context;
        Object[] objArr = {context};
        this.f6994a = objArr;
        this.f6995b = objArr;
    }

    private Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z6 = false;
        boolean z7 = false;
        String str = null;
        while (!z6) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z7 && name2.equals(str)) {
                        z7 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.h();
                    } else if (name2.equals("item")) {
                        if (!bVar.d()) {
                            AbstractC0548b abstractC0548b = bVar.f7001A;
                            if (abstractC0548b == null || !abstractC0548b.a()) {
                                bVar.a();
                            } else {
                                bVar.b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z6 = true;
                    }
                }
            } else if (!z7) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.g(attributeSet);
                } else if (name3.equals("menu")) {
                    c(xmlPullParser, attributeSet, bVar.b());
                } else {
                    str = name3;
                    z7 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    Object b() {
        if (this.f6997d == null) {
            this.f6997d = a(this.f6996c);
        }
        return this.f6997d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i6, Menu menu) {
        if (!(menu instanceof InterfaceMenuC1736a)) {
            super.inflate(i6, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z6 = false;
        try {
            try {
                layout = this.f6996c.getResources().getLayout(i6);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.F()) {
                        eVar.e0();
                        z6 = true;
                    }
                }
                c(layout, attributeSetAsAttributeSet, menu);
                if (z6) {
                    ((androidx.appcompat.view.menu.e) menu).d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            } catch (XmlPullParserException e7) {
                throw new InflateException("Error inflating menu XML", e7);
            }
        } catch (Throwable th) {
            if (z6) {
                ((androidx.appcompat.view.menu.e) menu).d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
