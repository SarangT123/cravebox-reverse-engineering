package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.T;
import androidx.core.view.X;
import androidx.core.widget.NestedScrollView;
import d.AbstractC1343a;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class AlertController {

    /* renamed from: A, reason: collision with root package name */
    NestedScrollView f6661A;

    /* renamed from: C, reason: collision with root package name */
    private Drawable f6663C;

    /* renamed from: D, reason: collision with root package name */
    private ImageView f6664D;

    /* renamed from: E, reason: collision with root package name */
    private TextView f6665E;

    /* renamed from: F, reason: collision with root package name */
    private TextView f6666F;

    /* renamed from: G, reason: collision with root package name */
    private View f6667G;

    /* renamed from: H, reason: collision with root package name */
    ListAdapter f6668H;

    /* renamed from: J, reason: collision with root package name */
    private int f6670J;

    /* renamed from: K, reason: collision with root package name */
    private int f6671K;

    /* renamed from: L, reason: collision with root package name */
    int f6672L;

    /* renamed from: M, reason: collision with root package name */
    int f6673M;

    /* renamed from: N, reason: collision with root package name */
    int f6674N;

    /* renamed from: O, reason: collision with root package name */
    int f6675O;

    /* renamed from: P, reason: collision with root package name */
    private boolean f6676P;

    /* renamed from: R, reason: collision with root package name */
    Handler f6678R;

    /* renamed from: a, reason: collision with root package name */
    private final Context f6680a;

    /* renamed from: b, reason: collision with root package name */
    final s f6681b;

    /* renamed from: c, reason: collision with root package name */
    private final Window f6682c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6683d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f6684e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f6685f;

    /* renamed from: g, reason: collision with root package name */
    ListView f6686g;

    /* renamed from: h, reason: collision with root package name */
    private View f6687h;

    /* renamed from: i, reason: collision with root package name */
    private int f6688i;

    /* renamed from: j, reason: collision with root package name */
    private int f6689j;

    /* renamed from: k, reason: collision with root package name */
    private int f6690k;

    /* renamed from: l, reason: collision with root package name */
    private int f6691l;

    /* renamed from: m, reason: collision with root package name */
    private int f6692m;

    /* renamed from: o, reason: collision with root package name */
    Button f6694o;

    /* renamed from: p, reason: collision with root package name */
    private CharSequence f6695p;

    /* renamed from: q, reason: collision with root package name */
    Message f6696q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f6697r;

    /* renamed from: s, reason: collision with root package name */
    Button f6698s;

    /* renamed from: t, reason: collision with root package name */
    private CharSequence f6699t;

    /* renamed from: u, reason: collision with root package name */
    Message f6700u;

    /* renamed from: v, reason: collision with root package name */
    private Drawable f6701v;

    /* renamed from: w, reason: collision with root package name */
    Button f6702w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f6703x;

    /* renamed from: y, reason: collision with root package name */
    Message f6704y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f6705z;

    /* renamed from: n, reason: collision with root package name */
    private boolean f6693n = false;

    /* renamed from: B, reason: collision with root package name */
    private int f6662B = 0;

    /* renamed from: I, reason: collision with root package name */
    int f6669I = -1;

    /* renamed from: Q, reason: collision with root package name */
    private int f6677Q = 0;

    /* renamed from: S, reason: collision with root package name */
    private final View.OnClickListener f6679S = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class RecycleListView extends ListView {

        /* renamed from: m, reason: collision with root package name */
        private final int f6706m;

        /* renamed from: n, reason: collision with root package name */
        private final int f6707n;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.j.f14658c2);
            this.f6707n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.f14663d2, -1);
            this.f6706m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(d.j.f14668e2, -1);
        }

        public void a(boolean z6, boolean z7) {
            if (z7 && z6) {
                return;
            }
            setPadding(getPaddingLeft(), z6 ? getPaddingTop() : this.f6706m, getPaddingRight(), z7 ? getPaddingBottom() : this.f6707n);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            Message messageObtain = (view != alertController.f6694o || (message3 = alertController.f6696q) == null) ? (view != alertController.f6698s || (message2 = alertController.f6700u) == null) ? (view != alertController.f6702w || (message = alertController.f6704y) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.f6678R.obtainMessage(1, alertController2.f6681b).sendToTarget();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: A, reason: collision with root package name */
        public int f6709A;

        /* renamed from: B, reason: collision with root package name */
        public int f6710B;

        /* renamed from: C, reason: collision with root package name */
        public int f6711C;

        /* renamed from: D, reason: collision with root package name */
        public int f6712D;

        /* renamed from: F, reason: collision with root package name */
        public boolean[] f6714F;

        /* renamed from: G, reason: collision with root package name */
        public boolean f6715G;

        /* renamed from: H, reason: collision with root package name */
        public boolean f6716H;

        /* renamed from: J, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f6718J;

        /* renamed from: K, reason: collision with root package name */
        public Cursor f6719K;

        /* renamed from: L, reason: collision with root package name */
        public String f6720L;

        /* renamed from: M, reason: collision with root package name */
        public String f6721M;

        /* renamed from: N, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f6722N;

        /* renamed from: a, reason: collision with root package name */
        public final Context f6724a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f6725b;

        /* renamed from: d, reason: collision with root package name */
        public Drawable f6727d;

        /* renamed from: f, reason: collision with root package name */
        public CharSequence f6729f;

        /* renamed from: g, reason: collision with root package name */
        public View f6730g;

        /* renamed from: h, reason: collision with root package name */
        public CharSequence f6731h;

        /* renamed from: i, reason: collision with root package name */
        public CharSequence f6732i;

        /* renamed from: j, reason: collision with root package name */
        public Drawable f6733j;

        /* renamed from: k, reason: collision with root package name */
        public DialogInterface.OnClickListener f6734k;

        /* renamed from: l, reason: collision with root package name */
        public CharSequence f6735l;

        /* renamed from: m, reason: collision with root package name */
        public Drawable f6736m;

        /* renamed from: n, reason: collision with root package name */
        public DialogInterface.OnClickListener f6737n;

        /* renamed from: o, reason: collision with root package name */
        public CharSequence f6738o;

        /* renamed from: p, reason: collision with root package name */
        public Drawable f6739p;

        /* renamed from: q, reason: collision with root package name */
        public DialogInterface.OnClickListener f6740q;

        /* renamed from: s, reason: collision with root package name */
        public DialogInterface.OnCancelListener f6742s;

        /* renamed from: t, reason: collision with root package name */
        public DialogInterface.OnDismissListener f6743t;

        /* renamed from: u, reason: collision with root package name */
        public DialogInterface.OnKeyListener f6744u;

        /* renamed from: v, reason: collision with root package name */
        public CharSequence[] f6745v;

        /* renamed from: w, reason: collision with root package name */
        public ListAdapter f6746w;

        /* renamed from: x, reason: collision with root package name */
        public DialogInterface.OnClickListener f6747x;

        /* renamed from: y, reason: collision with root package name */
        public int f6748y;

        /* renamed from: z, reason: collision with root package name */
        public View f6749z;

        /* renamed from: c, reason: collision with root package name */
        public int f6726c = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f6728e = 0;

        /* renamed from: E, reason: collision with root package name */
        public boolean f6713E = false;

        /* renamed from: I, reason: collision with root package name */
        public int f6717I = -1;

        /* renamed from: O, reason: collision with root package name */
        public boolean f6723O = true;

        /* renamed from: r, reason: collision with root package name */
        public boolean f6741r = true;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends ArrayAdapter {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ RecycleListView f6750a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, int i6, int i7, CharSequence[] charSequenceArr, RecycleListView recycleListView) {
                super(context, i6, i7, charSequenceArr);
                this.f6750a = recycleListView;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i6, View view, ViewGroup viewGroup) {
                View view2 = super.getView(i6, view, viewGroup);
                boolean[] zArr = b.this.f6714F;
                if (zArr != null && zArr[i6]) {
                    this.f6750a.setItemChecked(i6, true);
                }
                return view2;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.appcompat.app.AlertController$b$b, reason: collision with other inner class name */
        class C0139b extends CursorAdapter {

            /* renamed from: a, reason: collision with root package name */
            private final int f6752a;

            /* renamed from: b, reason: collision with root package name */
            private final int f6753b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ RecycleListView f6754c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ AlertController f6755d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0139b(Context context, Cursor cursor, boolean z6, RecycleListView recycleListView, AlertController alertController) {
                super(context, cursor, z6);
                this.f6754c = recycleListView;
                this.f6755d = alertController;
                Cursor cursor2 = getCursor();
                this.f6752a = cursor2.getColumnIndexOrThrow(b.this.f6720L);
                this.f6753b = cursor2.getColumnIndexOrThrow(b.this.f6721M);
            }

            @Override // android.widget.CursorAdapter
            public void bindView(View view, Context context, Cursor cursor) {
                ((CheckedTextView) view.findViewById(R.id.text1)).setText(cursor.getString(this.f6752a));
                this.f6754c.setItemChecked(cursor.getPosition(), cursor.getInt(this.f6753b) == 1);
            }

            @Override // android.widget.CursorAdapter
            public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
                return b.this.f6725b.inflate(this.f6755d.f6673M, viewGroup, false);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class c implements AdapterView.OnItemClickListener {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ AlertController f6757m;

            c(AlertController alertController) {
                this.f6757m = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
                b.this.f6747x.onClick(this.f6757m.f6681b, i6);
                if (b.this.f6716H) {
                    return;
                }
                this.f6757m.f6681b.dismiss();
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class d implements AdapterView.OnItemClickListener {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ RecycleListView f6759m;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ AlertController f6760n;

            d(RecycleListView recycleListView, AlertController alertController) {
                this.f6759m = recycleListView;
                this.f6760n = alertController;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
                boolean[] zArr = b.this.f6714F;
                if (zArr != null) {
                    zArr[i6] = this.f6759m.isItemChecked(i6);
                }
                b.this.f6718J.onClick(this.f6760n.f6681b, i6, this.f6759m.isItemChecked(i6));
            }
        }

        public b(Context context) {
            this.f6724a = context;
            this.f6725b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        private void b(AlertController alertController) {
            b bVar;
            AlertController alertController2;
            ListAdapter dVar;
            RecycleListView recycleListView = (RecycleListView) this.f6725b.inflate(alertController.f6672L, (ViewGroup) null);
            if (!this.f6715G) {
                bVar = this;
                alertController2 = alertController;
                int i6 = bVar.f6716H ? alertController2.f6674N : alertController2.f6675O;
                if (bVar.f6719K != null) {
                    dVar = new SimpleCursorAdapter(bVar.f6724a, i6, bVar.f6719K, new String[]{bVar.f6720L}, new int[]{R.id.text1});
                } else {
                    dVar = bVar.f6746w;
                    if (dVar == null) {
                        dVar = new d(bVar.f6724a, i6, R.id.text1, bVar.f6745v);
                    }
                }
            } else if (this.f6719K == null) {
                bVar = this;
                dVar = bVar.new a(this.f6724a, alertController.f6673M, R.id.text1, this.f6745v, recycleListView);
                recycleListView = recycleListView;
                alertController2 = alertController;
            } else {
                bVar = this;
                alertController2 = alertController;
                dVar = bVar.new C0139b(bVar.f6724a, bVar.f6719K, false, recycleListView, alertController2);
            }
            alertController2.f6668H = dVar;
            alertController2.f6669I = bVar.f6717I;
            if (bVar.f6747x != null) {
                recycleListView.setOnItemClickListener(new c(alertController2));
            } else if (bVar.f6718J != null) {
                recycleListView.setOnItemClickListener(new d(recycleListView, alertController2));
            }
            AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.f6722N;
            if (onItemSelectedListener != null) {
                recycleListView.setOnItemSelectedListener(onItemSelectedListener);
            }
            if (bVar.f6716H) {
                recycleListView.setChoiceMode(1);
            } else if (bVar.f6715G) {
                recycleListView.setChoiceMode(2);
            }
            alertController2.f6686g = recycleListView;
        }

        public void a(AlertController alertController) {
            AlertController alertController2;
            View view = this.f6730g;
            if (view != null) {
                alertController.k(view);
            } else {
                CharSequence charSequence = this.f6729f;
                if (charSequence != null) {
                    alertController.p(charSequence);
                }
                Drawable drawable = this.f6727d;
                if (drawable != null) {
                    alertController.m(drawable);
                }
                int i6 = this.f6726c;
                if (i6 != 0) {
                    alertController.l(i6);
                }
                int i7 = this.f6728e;
                if (i7 != 0) {
                    alertController.l(alertController.c(i7));
                }
            }
            CharSequence charSequence2 = this.f6731h;
            if (charSequence2 != null) {
                alertController.n(charSequence2);
            }
            CharSequence charSequence3 = this.f6732i;
            if (charSequence3 == null && this.f6733j == null) {
                alertController2 = alertController;
            } else {
                alertController.j(-1, charSequence3, this.f6734k, null, this.f6733j);
                alertController2 = alertController;
            }
            CharSequence charSequence4 = this.f6735l;
            if (charSequence4 != null || this.f6736m != null) {
                alertController2.j(-2, charSequence4, this.f6737n, null, this.f6736m);
            }
            CharSequence charSequence5 = this.f6738o;
            if (charSequence5 != null || this.f6739p != null) {
                alertController2.j(-3, charSequence5, this.f6740q, null, this.f6739p);
            }
            if (this.f6745v != null || this.f6719K != null || this.f6746w != null) {
                b(alertController2);
            }
            View view2 = this.f6749z;
            if (view2 != null) {
                if (this.f6713E) {
                    alertController2.s(view2, this.f6709A, this.f6710B, this.f6711C, this.f6712D);
                    return;
                } else {
                    alertController2.r(view2);
                    return;
                }
            }
            int i8 = this.f6748y;
            if (i8 != 0) {
                alertController2.q(i8);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private WeakReference f6762a;

        public c(DialogInterface dialogInterface) {
            this.f6762a = new WeakReference(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == -3 || i6 == -2 || i6 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.f6762a.get(), message.what);
            } else {
                if (i6 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d extends ArrayAdapter {
        public d(Context context, int i6, int i7, CharSequence[] charSequenceArr) {
            super(context, i6, i7, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i6) {
            return i6;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, s sVar, Window window) {
        this.f6680a = context;
        this.f6681b = sVar;
        this.f6682c = window;
        this.f6678R = new c(sVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, d.j.f14561F, AbstractC1343a.f14394k, 0);
        this.f6670J = typedArrayObtainStyledAttributes.getResourceId(d.j.f14565G, 0);
        this.f6671K = typedArrayObtainStyledAttributes.getResourceId(d.j.f14573I, 0);
        this.f6672L = typedArrayObtainStyledAttributes.getResourceId(d.j.f14581K, 0);
        this.f6673M = typedArrayObtainStyledAttributes.getResourceId(d.j.f14585L, 0);
        this.f6674N = typedArrayObtainStyledAttributes.getResourceId(d.j.f14593N, 0);
        this.f6675O = typedArrayObtainStyledAttributes.getResourceId(d.j.f14577J, 0);
        this.f6676P = typedArrayObtainStyledAttributes.getBoolean(d.j.f14589M, true);
        this.f6683d = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.j.f14569H, 0);
        typedArrayObtainStyledAttributes.recycle();
        sVar.h(1);
    }

    static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    private void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    private ViewGroup h(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    private int i() {
        int i6 = this.f6671K;
        return i6 == 0 ? this.f6670J : this.f6677Q == 1 ? i6 : this.f6670J;
    }

    private void o(ViewGroup viewGroup, View view, int i6, int i7) {
        View viewFindViewById = this.f6682c.findViewById(d.f.f14499u);
        View viewFindViewById2 = this.f6682c.findViewById(d.f.f14498t);
        X.j0(view, i6, i7);
        if (viewFindViewById != null) {
            viewGroup.removeView(viewFindViewById);
        }
        if (viewFindViewById2 != null) {
            viewGroup.removeView(viewFindViewById2);
        }
    }

    private void t(ViewGroup viewGroup) {
        int i6;
        Button button = (Button) viewGroup.findViewById(R.id.button1);
        this.f6694o = button;
        button.setOnClickListener(this.f6679S);
        if (TextUtils.isEmpty(this.f6695p) && this.f6697r == null) {
            this.f6694o.setVisibility(8);
            i6 = 0;
        } else {
            this.f6694o.setText(this.f6695p);
            Drawable drawable = this.f6697r;
            if (drawable != null) {
                int i7 = this.f6683d;
                drawable.setBounds(0, 0, i7, i7);
                this.f6694o.setCompoundDrawables(this.f6697r, null, null, null);
            }
            this.f6694o.setVisibility(0);
            i6 = 1;
        }
        Button button2 = (Button) viewGroup.findViewById(R.id.button2);
        this.f6698s = button2;
        button2.setOnClickListener(this.f6679S);
        if (TextUtils.isEmpty(this.f6699t) && this.f6701v == null) {
            this.f6698s.setVisibility(8);
        } else {
            this.f6698s.setText(this.f6699t);
            Drawable drawable2 = this.f6701v;
            if (drawable2 != null) {
                int i8 = this.f6683d;
                drawable2.setBounds(0, 0, i8, i8);
                this.f6698s.setCompoundDrawables(this.f6701v, null, null, null);
            }
            this.f6698s.setVisibility(0);
            i6 |= 2;
        }
        Button button3 = (Button) viewGroup.findViewById(R.id.button3);
        this.f6702w = button3;
        button3.setOnClickListener(this.f6679S);
        if (TextUtils.isEmpty(this.f6703x) && this.f6705z == null) {
            this.f6702w.setVisibility(8);
        } else {
            this.f6702w.setText(this.f6703x);
            Drawable drawable3 = this.f6705z;
            if (drawable3 != null) {
                int i9 = this.f6683d;
                drawable3.setBounds(0, 0, i9, i9);
                this.f6702w.setCompoundDrawables(this.f6705z, null, null, null);
            }
            this.f6702w.setVisibility(0);
            i6 |= 4;
        }
        if (y(this.f6680a)) {
            if (i6 == 1) {
                b(this.f6694o);
            } else if (i6 == 2) {
                b(this.f6698s);
            } else if (i6 == 4) {
                b(this.f6702w);
            }
        }
        if (i6 != 0) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    private void u(ViewGroup viewGroup) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f6682c.findViewById(d.f.f14500v);
        this.f6661A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        this.f6661A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup.findViewById(R.id.message);
        this.f6666F = textView;
        if (textView == null) {
            return;
        }
        CharSequence charSequence = this.f6685f;
        if (charSequence != null) {
            textView.setText(charSequence);
            return;
        }
        textView.setVisibility(8);
        this.f6661A.removeView(this.f6666F);
        if (this.f6686g == null) {
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f6661A.getParent();
        int iIndexOfChild = viewGroup2.indexOfChild(this.f6661A);
        viewGroup2.removeViewAt(iIndexOfChild);
        viewGroup2.addView(this.f6686g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
    }

    private void v(ViewGroup viewGroup) {
        View viewInflate = this.f6687h;
        if (viewInflate == null) {
            viewInflate = this.f6688i != 0 ? LayoutInflater.from(this.f6680a).inflate(this.f6688i, viewGroup, false) : null;
        }
        boolean z6 = viewInflate != null;
        if (!z6 || !a(viewInflate)) {
            this.f6682c.setFlags(131072, 131072);
        }
        if (!z6) {
            viewGroup.setVisibility(8);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.f6682c.findViewById(d.f.f14492n);
        frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        if (this.f6693n) {
            frameLayout.setPadding(this.f6689j, this.f6690k, this.f6691l, this.f6692m);
        }
        if (this.f6686g != null) {
            ((LinearLayout.LayoutParams) ((T.a) viewGroup.getLayoutParams())).weight = 0.0f;
        }
    }

    private void w(ViewGroup viewGroup) {
        if (this.f6667G != null) {
            viewGroup.addView(this.f6667G, 0, new ViewGroup.LayoutParams(-1, -2));
            this.f6682c.findViewById(d.f.f14477E).setVisibility(8);
            return;
        }
        this.f6664D = (ImageView) this.f6682c.findViewById(R.id.icon);
        if (TextUtils.isEmpty(this.f6684e) || !this.f6676P) {
            this.f6682c.findViewById(d.f.f14477E).setVisibility(8);
            this.f6664D.setVisibility(8);
            viewGroup.setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.f6682c.findViewById(d.f.f14488j);
        this.f6665E = textView;
        textView.setText(this.f6684e);
        int i6 = this.f6662B;
        if (i6 != 0) {
            this.f6664D.setImageResource(i6);
            return;
        }
        Drawable drawable = this.f6663C;
        if (drawable != null) {
            this.f6664D.setImageDrawable(drawable);
        } else {
            this.f6665E.setPadding(this.f6664D.getPaddingLeft(), this.f6664D.getPaddingTop(), this.f6664D.getPaddingRight(), this.f6664D.getPaddingBottom());
            this.f6664D.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        View viewFindViewById;
        ListAdapter listAdapter;
        View viewFindViewById2;
        View viewFindViewById3 = this.f6682c.findViewById(d.f.f14497s);
        View viewFindViewById4 = viewFindViewById3.findViewById(d.f.f14478F);
        View viewFindViewById5 = viewFindViewById3.findViewById(d.f.f14491m);
        View viewFindViewById6 = viewFindViewById3.findViewById(d.f.f14489k);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(d.f.f14493o);
        v(viewGroup);
        View viewFindViewById7 = viewGroup.findViewById(d.f.f14478F);
        View viewFindViewById8 = viewGroup.findViewById(d.f.f14491m);
        View viewFindViewById9 = viewGroup.findViewById(d.f.f14489k);
        ViewGroup viewGroupH = h(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupH2 = h(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupH3 = h(viewFindViewById9, viewFindViewById6);
        u(viewGroupH2);
        t(viewGroupH3);
        w(viewGroupH);
        boolean z6 = viewGroup.getVisibility() != 8;
        boolean z7 = (viewGroupH == null || viewGroupH.getVisibility() == 8) ? 0 : 1;
        boolean z8 = (viewGroupH3 == null || viewGroupH3.getVisibility() == 8) ? false : true;
        if (!z8 && viewGroupH2 != null && (viewFindViewById2 = viewGroupH2.findViewById(d.f.f14473A)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (z7 != 0) {
            NestedScrollView nestedScrollView = this.f6661A;
            if (nestedScrollView != null) {
                nestedScrollView.setClipToPadding(true);
            }
            View viewFindViewById10 = (this.f6685f == null && this.f6686g == null) ? null : viewGroupH.findViewById(d.f.f14476D);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        } else if (viewGroupH2 != null && (viewFindViewById = viewGroupH2.findViewById(d.f.f14474B)) != null) {
            viewFindViewById.setVisibility(0);
        }
        ListView listView = this.f6686g;
        if (listView instanceof RecycleListView) {
            ((RecycleListView) listView).a(z7, z8);
        }
        if (!z6) {
            View view = this.f6686g;
            if (view == null) {
                view = this.f6661A;
            }
            if (view != null) {
                o(viewGroupH2, view, z7 | (z8 ? 2 : 0), 3);
            }
        }
        ListView listView2 = this.f6686g;
        if (listView2 == null || (listAdapter = this.f6668H) == null) {
            return;
        }
        listView2.setAdapter(listAdapter);
        int i6 = this.f6669I;
        if (i6 > -1) {
            listView2.setItemChecked(i6, true);
            listView2.setSelection(i6);
        }
    }

    private static boolean y(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC1343a.f14393j, typedValue, true);
        return typedValue.data != 0;
    }

    public int c(int i6) {
        TypedValue typedValue = new TypedValue();
        this.f6680a.getTheme().resolveAttribute(i6, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView d() {
        return this.f6686g;
    }

    public void e() {
        this.f6681b.setContentView(i());
        x();
    }

    public boolean f(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f6661A;
        return nestedScrollView != null && nestedScrollView.n(keyEvent);
    }

    public boolean g(int i6, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f6661A;
        return nestedScrollView != null && nestedScrollView.n(keyEvent);
    }

    public void j(int i6, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        if (message == null && onClickListener != null) {
            message = this.f6678R.obtainMessage(i6, onClickListener);
        }
        if (i6 == -3) {
            this.f6703x = charSequence;
            this.f6704y = message;
            this.f6705z = drawable;
        } else if (i6 == -2) {
            this.f6699t = charSequence;
            this.f6700u = message;
            this.f6701v = drawable;
        } else {
            if (i6 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f6695p = charSequence;
            this.f6696q = message;
            this.f6697r = drawable;
        }
    }

    public void k(View view) {
        this.f6667G = view;
    }

    public void l(int i6) {
        this.f6663C = null;
        this.f6662B = i6;
        ImageView imageView = this.f6664D;
        if (imageView != null) {
            if (i6 == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f6664D.setImageResource(this.f6662B);
            }
        }
    }

    public void m(Drawable drawable) {
        this.f6663C = drawable;
        this.f6662B = 0;
        ImageView imageView = this.f6664D;
        if (imageView != null) {
            if (drawable == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f6664D.setImageDrawable(drawable);
            }
        }
    }

    public void n(CharSequence charSequence) {
        this.f6685f = charSequence;
        TextView textView = this.f6666F;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void p(CharSequence charSequence) {
        this.f6684e = charSequence;
        TextView textView = this.f6665E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void q(int i6) {
        this.f6687h = null;
        this.f6688i = i6;
        this.f6693n = false;
    }

    public void r(View view) {
        this.f6687h = view;
        this.f6688i = 0;
        this.f6693n = false;
    }

    public void s(View view, int i6, int i7, int i8, int i9) {
        this.f6687h = view;
        this.f6688i = 0;
        this.f6693n = true;
        this.f6689j = i6;
        this.f6690k = i7;
        this.f6691l = i8;
        this.f6692m = i9;
    }
}
