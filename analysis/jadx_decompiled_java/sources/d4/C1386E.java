package d4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.react.views.text.TextAttributeProps;
import x4.InterfaceC2051c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1386E extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    private final u4.l f15088m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.E$a */
    class a implements u4.n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f15089a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: d4.E$a$a, reason: collision with other inner class name */
        class C0224a extends BroadcastReceiver {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ u4.m f15091a;

            C0224a(u4.m mVar) {
                this.f15091a = mVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                b bVarG0 = C1386E.G0(intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1));
                f4.p.k("Adapter state changed: %s", bVarG0);
                this.f15091a.d(bVarG0);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: d4.E$a$b */
        class b implements InterfaceC2051c {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ BroadcastReceiver f15093m;

            b(BroadcastReceiver broadcastReceiver) {
                this.f15093m = broadcastReceiver;
            }

            @Override // x4.InterfaceC2051c
            public void cancel() {
                a.this.f15089a.unregisterReceiver(this.f15093m);
            }
        }

        a(Context context) {
            this.f15089a = context;
        }

        @Override // u4.n
        public void a(u4.m mVar) {
            C0224a c0224a = new C0224a(mVar);
            this.f15089a.registerReceiver(c0224a, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
            mVar.g(new b(c0224a));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.E$b */
    public static class b {

        /* renamed from: c, reason: collision with root package name */
        public static final b f15095c = new b(true, "STATE_ON");

        /* renamed from: d, reason: collision with root package name */
        public static final b f15096d = new b(false, "STATE_OFF");

        /* renamed from: e, reason: collision with root package name */
        public static final b f15097e = new b(false, "STATE_TURNING_ON");

        /* renamed from: f, reason: collision with root package name */
        public static final b f15098f = new b(false, "STATE_TURNING_OFF");

        /* renamed from: a, reason: collision with root package name */
        private final boolean f15099a;

        /* renamed from: b, reason: collision with root package name */
        private final String f15100b;

        private b(boolean z6, String str) {
            this.f15099a = z6;
            this.f15100b = str;
        }

        public boolean a() {
            return this.f15099a;
        }

        public String toString() {
            return this.f15100b;
        }
    }

    public C1386E(Context context) {
        this.f15088m = u4.l.n(new a(context)).o0(Q4.a.d()).C0(Q4.a.d()).h0();
    }

    static b G0(int i6) {
        switch (i6) {
            case 11:
                return b.f15097e;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return b.f15095c;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return b.f15098f;
            default:
                return b.f15096d;
        }
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        this.f15088m.a(qVar);
    }
}
