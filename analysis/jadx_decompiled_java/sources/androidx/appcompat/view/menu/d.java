package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    e f7133a;

    /* renamed from: b, reason: collision with root package name */
    private int f7134b = -1;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7135c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f7136d;

    /* renamed from: e, reason: collision with root package name */
    private final LayoutInflater f7137e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7138f;

    public d(e eVar, LayoutInflater layoutInflater, boolean z6, int i6) {
        this.f7136d = z6;
        this.f7137e = layoutInflater;
        this.f7133a = eVar;
        this.f7138f = i6;
        a();
    }

    void a() {
        g gVarV = this.f7133a.v();
        if (gVarV != null) {
            ArrayList arrayListZ = this.f7133a.z();
            int size = arrayListZ.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((g) arrayListZ.get(i6)) == gVarV) {
                    this.f7134b = i6;
                    return;
                }
            }
        }
        this.f7134b = -1;
    }

    public e b() {
        return this.f7133a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public g getItem(int i6) {
        ArrayList arrayListZ = this.f7136d ? this.f7133a.z() : this.f7133a.E();
        int i7 = this.f7134b;
        if (i7 >= 0 && i6 >= i7) {
            i6++;
        }
        return (g) arrayListZ.get(i6);
    }

    public void d(boolean z6) {
        this.f7135c = z6;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f7134b < 0 ? (this.f7136d ? this.f7133a.z() : this.f7133a.E()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        return i6;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f7137e.inflate(this.f7138f, viewGroup, false);
        }
        int groupId = getItem(i6).getGroupId();
        int i7 = i6 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f7133a.G() && groupId != (i7 >= 0 ? getItem(i7).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f7135c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i6), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
