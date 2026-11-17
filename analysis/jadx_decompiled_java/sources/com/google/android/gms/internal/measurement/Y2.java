package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.microsoft.codepush.react.CodePushConstants;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Y2 extends V4 implements InterfaceC1085u5 {
    private static final Y2 zzat;
    private int zzA;
    private boolean zzD;
    private int zzG;
    private int zzH;
    private int zzI;
    private long zzK;
    private long zzL;
    private int zzO;
    private C0923b3 zzQ;
    private long zzS;
    private long zzT;
    private int zzW;
    private boolean zzX;
    private boolean zzZ;
    private S2 zzaa;
    private long zzae;
    private boolean zzaf;
    private boolean zzah;
    private int zzaj;
    private C1114y2 zzal;
    private int zzam;
    private C1082u2 zzan;
    private C1028n3 zzap;
    private long zzaq;
    private I2 zzas;
    private int zzb;
    private int zzd;
    private int zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private int zzq;
    private long zzu;
    private long zzv;
    private boolean zzx;
    private long zzz;
    private InterfaceC0925b5 zzf = V4.A();
    private InterfaceC0925b5 zzg = V4.A();
    private String zzm = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzn = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzo = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzp = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzr = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzs = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzt = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzw = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzy = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzB = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzC = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzE = V4.A();
    private String zzF = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzJ = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzM = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzN = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzP = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private Z4 zzR = V4.v();
    private String zzU = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzV = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzY = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzab = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private InterfaceC0925b5 zzac = V4.A();
    private String zzad = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzag = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzai = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzak = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzao = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    private String zzar = PointerEventHelper.POINTER_TYPE_UNKNOWN;

    static {
        Y2 y22 = new Y2();
        zzat = y22;
        V4.s(Y2.class, y22);
    }

    private Y2() {
    }

    private final void j2() {
        InterfaceC0925b5 interfaceC0925b5 = this.zzf;
        if (interfaceC0925b5.a()) {
            return;
        }
        this.zzf = V4.B(interfaceC0925b5);
    }

    public static X2 k0() {
        return (X2) zzat.o();
    }

    private final void k2() {
        InterfaceC0925b5 interfaceC0925b5 = this.zzg;
        if (interfaceC0925b5.a()) {
            return;
        }
        this.zzg = V4.B(interfaceC0925b5);
    }

    public static X2 l0(Y2 y22) {
        T4 t4O = zzat.o();
        t4O.q(y22);
        return (X2) t4O;
    }

    final /* synthetic */ void A0(long j6) {
        this.zzb |= 16;
        this.zzk = j6;
    }

    final /* synthetic */ void A1(C1114y2 c1114y2) {
        c1114y2.getClass();
        this.zzal = c1114y2;
        this.zzd |= 4194304;
    }

    public final String A2() {
        return this.zzm;
    }

    final /* synthetic */ void B0() {
        this.zzb &= -17;
        this.zzk = 0L;
    }

    final /* synthetic */ void B1(int i6) {
        this.zzd |= 8388608;
        this.zzam = i6;
    }

    public final String B2() {
        return this.zzn;
    }

    final /* synthetic */ void C0(long j6) {
        this.zzb |= 32;
        this.zzl = j6;
    }

    final /* synthetic */ void C1(C1082u2 c1082u2) {
        c1082u2.getClass();
        this.zzan = c1082u2;
        this.zzd |= PointerEventHelper.X_FLAG_SUPPORTS_HOVER;
    }

    public final String C2() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.measurement.V4
    protected final Object D(int i6, Object obj, Object obj2) {
        int i7 = i6 - 1;
        if (i7 == 0) {
            return (byte) 1;
        }
        if (i7 == 2) {
            return V4.t(zzat, "\u0004C\u0000\u0002\u0001VC\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9Qဉ:Rဂ;Sဈ<Vဉ=", new Object[]{"zzb", "zzd", "zze", "zzf", M2.class, "zzg", C1044p3.class, "zzh", "zzi", "zzj", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzk", "zzD", "zzE", A2.class, "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", C1043p2.f12125a, "zzX", "zzY", "zzZ", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas"});
        }
        if (i7 == 3) {
            return new Y2();
        }
        byte[] bArr = null;
        if (i7 == 4) {
            return new X2(bArr);
        }
        if (i7 == 5) {
            return zzat;
        }
        throw null;
    }

    final /* synthetic */ void D0() {
        this.zzb &= -33;
        this.zzl = 0L;
    }

    final /* synthetic */ void D1(C1028n3 c1028n3) {
        this.zzap = c1028n3;
        this.zzd |= 67108864;
    }

    public final String D2() {
        return this.zzp;
    }

    public final String E() {
        return this.zzs;
    }

    final /* synthetic */ void E0(String str) {
        this.zzb |= 64;
        this.zzm = "android";
    }

    final /* synthetic */ void E1(long j6) {
        this.zzd |= 134217728;
        this.zzaq = j6;
    }

    public final boolean E2() {
        return (this.zzb & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0;
    }

    final /* synthetic */ void F0(String str) {
        str.getClass();
        this.zzb |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        this.zzn = str;
    }

    final /* synthetic */ void F1(String str) {
        this.zzd |= 268435456;
        this.zzar = PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public final int F2() {
        return this.zzq;
    }

    public final String G() {
        return this.zzt;
    }

    public final boolean G0() {
        return (this.zzd & 2) != 0;
    }

    final /* synthetic */ void G1(I2 i22) {
        i22.getClass();
        this.zzas = i22;
        this.zzd |= 536870912;
    }

    public final String G2() {
        return this.zzr;
    }

    public final boolean H() {
        return (this.zzb & 16384) != 0;
    }

    public final int H0() {
        return this.zzO;
    }

    final /* synthetic */ void H1(String str) {
        str.getClass();
        this.zzb |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        this.zzo = str;
    }

    public final long I() {
        return this.zzu;
    }

    public final boolean I0() {
        return (this.zzd & 16) != 0;
    }

    final /* synthetic */ void I1() {
        this.zzb &= -257;
        this.zzo = zzat.zzo;
    }

    public final boolean J() {
        return (this.zzb & 32768) != 0;
    }

    public final long J0() {
        return this.zzS;
    }

    final /* synthetic */ void J1(String str) {
        str.getClass();
        this.zzb |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        this.zzp = str;
    }

    public final long K() {
        return this.zzv;
    }

    public final boolean K0() {
        return (this.zzd & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
    }

    final /* synthetic */ void K1(int i6) {
        this.zzb |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        this.zzq = i6;
    }

    public final String L() {
        return this.zzw;
    }

    public final String L0() {
        return this.zzV;
    }

    final /* synthetic */ void L1(String str) {
        str.getClass();
        this.zzb |= 2048;
        this.zzr = str;
    }

    public final boolean M() {
        return (this.zzb & 131072) != 0;
    }

    public final boolean M0() {
        return (this.zzd & 8192) != 0;
    }

    final /* synthetic */ void M1(String str) {
        str.getClass();
        this.zzb |= 4096;
        this.zzs = str;
    }

    public final boolean N() {
        return this.zzx;
    }

    public final String N0() {
        return this.zzab;
    }

    final /* synthetic */ void N1(String str) {
        str.getClass();
        this.zzb |= 8192;
        this.zzt = str;
    }

    public final String O() {
        return this.zzy;
    }

    public final boolean O0() {
        return (this.zzd & 32768) != 0;
    }

    final /* synthetic */ void O1(long j6) {
        this.zzb |= 16384;
        this.zzu = j6;
    }

    public final boolean P() {
        return (this.zzb & 524288) != 0;
    }

    public final long P0() {
        return this.zzae;
    }

    final /* synthetic */ void P1(long j6) {
        this.zzb |= 32768;
        this.zzv = 133005L;
    }

    public final long Q() {
        return this.zzz;
    }

    public final boolean Q0() {
        return this.zzaf;
    }

    final /* synthetic */ void Q1(String str) {
        str.getClass();
        this.zzb |= 65536;
        this.zzw = str;
    }

    public final boolean R() {
        return (this.zzb & 1048576) != 0;
    }

    public final boolean R0() {
        return (this.zzd & 131072) != 0;
    }

    final /* synthetic */ void R1() {
        this.zzb &= -65537;
        this.zzw = zzat.zzw;
    }

    public final int S() {
        return this.zzA;
    }

    public final String S0() {
        return this.zzag;
    }

    final /* synthetic */ void S1(boolean z6) {
        this.zzb |= 131072;
        this.zzx = z6;
    }

    public final String T() {
        return this.zzB;
    }

    public final boolean T0() {
        return (this.zzd & CodePushConstants.DOWNLOAD_BUFFER_SIZE) != 0;
    }

    final /* synthetic */ void T1() {
        this.zzb &= -131073;
        this.zzx = false;
    }

    public final String U() {
        return this.zzC;
    }

    public final boolean U0() {
        return this.zzah;
    }

    final /* synthetic */ void U1(String str) {
        str.getClass();
        this.zzb |= CodePushConstants.DOWNLOAD_BUFFER_SIZE;
        this.zzy = str;
    }

    public final boolean V() {
        return (this.zzb & 8388608) != 0;
    }

    public final boolean V0() {
        return (this.zzd & 524288) != 0;
    }

    final /* synthetic */ void V1() {
        this.zzb &= -262145;
        this.zzy = zzat.zzy;
    }

    public final boolean W() {
        return this.zzD;
    }

    public final String W0() {
        return this.zzai;
    }

    final /* synthetic */ void W1(long j6) {
        this.zzb |= 524288;
        this.zzz = j6;
    }

    public final List X() {
        return this.zzE;
    }

    public final int X0() {
        return this.zzaj;
    }

    final /* synthetic */ void X1(int i6) {
        this.zzb |= 1048576;
        this.zzA = i6;
    }

    public final String Y() {
        return this.zzF;
    }

    public final boolean Y0() {
        return (this.zzd & 4194304) != 0;
    }

    final /* synthetic */ void Y1(String str) {
        this.zzb |= 2097152;
        this.zzB = str;
    }

    public final boolean Z() {
        return (this.zzb & 33554432) != 0;
    }

    public final C1114y2 Z0() {
        C1114y2 c1114y2 = this.zzal;
        return c1114y2 == null ? C1114y2.N() : c1114y2;
    }

    final /* synthetic */ void Z1() {
        this.zzb &= -2097153;
        this.zzB = zzat.zzB;
    }

    public final int a0() {
        return this.zzG;
    }

    public final boolean a1() {
        return (this.zzd & 8388608) != 0;
    }

    final /* synthetic */ void a2(String str) {
        str.getClass();
        this.zzb |= 4194304;
        this.zzC = str;
    }

    public final boolean b0() {
        return (this.zzb & 536870912) != 0;
    }

    public final int b1() {
        return this.zzam;
    }

    final /* synthetic */ void b2(boolean z6) {
        this.zzb |= 8388608;
        this.zzD = z6;
    }

    public final long c0() {
        return this.zzK;
    }

    public final boolean c1() {
        return (this.zzd & PointerEventHelper.X_FLAG_SUPPORTS_HOVER) != 0;
    }

    final /* synthetic */ void c2(Iterable iterable) {
        InterfaceC0925b5 interfaceC0925b5 = this.zzE;
        if (!interfaceC0925b5.a()) {
            this.zzE = V4.B(interfaceC0925b5);
        }
        AbstractC1029n4.g(iterable, this.zzE);
    }

    public final boolean d0() {
        return (this.zzb & androidx.customview.widget.a.INVALID_ID) != 0;
    }

    public final C1082u2 d1() {
        C1082u2 c1082u2 = this.zzan;
        return c1082u2 == null ? C1082u2.g0() : c1082u2;
    }

    final /* synthetic */ void d2() {
        this.zzE = V4.A();
    }

    public final String e0() {
        return this.zzM;
    }

    public final boolean e1() {
        return (this.zzd & 67108864) != 0;
    }

    final /* synthetic */ void e2(String str) {
        str.getClass();
        this.zzb |= PointerEventHelper.X_FLAG_SUPPORTS_HOVER;
        this.zzF = str;
    }

    public final boolean f0() {
        return (this.zzb & 1) != 0;
    }

    public final C1028n3 f1() {
        C1028n3 c1028n3 = this.zzap;
        return c1028n3 == null ? C1028n3.H() : c1028n3;
    }

    final /* synthetic */ void f2(int i6) {
        this.zzb |= 33554432;
        this.zzG = i6;
    }

    public final boolean g0() {
        return (this.zzd & 134217728) != 0;
    }

    public final int g1() {
        return this.zze;
    }

    final /* synthetic */ void g2() {
        this.zzb &= -268435457;
        this.zzJ = zzat.zzJ;
    }

    public final long h0() {
        return this.zzaq;
    }

    final /* synthetic */ void h1(long j6) {
        this.zzb |= 536870912;
        this.zzK = j6;
    }

    public final List h2() {
        return this.zzf;
    }

    public final boolean i0() {
        return (this.zzd & 536870912) != 0;
    }

    final /* synthetic */ void i1(String str) {
        str.getClass();
        this.zzb |= androidx.customview.widget.a.INVALID_ID;
        this.zzM = str;
    }

    public final I2 j0() {
        I2 i22 = this.zzas;
        return i22 == null ? I2.H() : i22;
    }

    final /* synthetic */ void j1() {
        this.zzb &= ViewDefaults.NUMBER_OF_LINES;
        this.zzM = zzat.zzM;
    }

    final /* synthetic */ void k1(int i6) {
        this.zzd |= 2;
        this.zzO = i6;
    }

    final /* synthetic */ void l1(C0923b3 c0923b3) {
        c0923b3.getClass();
        this.zzQ = c0923b3;
        this.zzd |= 8;
    }

    public final int l2() {
        return this.zzf.size();
    }

    final /* synthetic */ void m0(int i6) {
        this.zzb |= 1;
        this.zze = 1;
    }

    final /* synthetic */ void m1(Iterable iterable) {
        Z4 z42 = this.zzR;
        if (!z42.a()) {
            int size = z42.size();
            this.zzR = z42.s(size + size);
        }
        AbstractC1029n4.g(iterable, this.zzR);
    }

    public final M2 m2(int i6) {
        return (M2) this.zzf.get(i6);
    }

    final /* synthetic */ void n0(int i6, M2 m22) {
        m22.getClass();
        j2();
        this.zzf.set(i6, m22);
    }

    final /* synthetic */ void n1(long j6) {
        this.zzd |= 16;
        this.zzS = j6;
    }

    public final List n2() {
        return this.zzg;
    }

    final /* synthetic */ void o0(M2 m22) {
        m22.getClass();
        j2();
        this.zzf.add(m22);
    }

    final /* synthetic */ void o1(long j6) {
        this.zzd |= 32;
        this.zzT = j6;
    }

    public final int o2() {
        return this.zzg.size();
    }

    final /* synthetic */ void p0(Iterable iterable) {
        j2();
        AbstractC1029n4.g(iterable, this.zzf);
    }

    final /* synthetic */ void p1(String str) {
        this.zzd |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        this.zzV = str;
    }

    public final C1044p3 p2(int i6) {
        return (C1044p3) this.zzg.get(i6);
    }

    final /* synthetic */ void q0() {
        this.zzf = V4.A();
    }

    final /* synthetic */ void q1(String str) {
        str.getClass();
        this.zzd |= 8192;
        this.zzab = str;
    }

    public final boolean q2() {
        return (this.zzb & 2) != 0;
    }

    final /* synthetic */ void r0(int i6) {
        j2();
        this.zzf.remove(i6);
    }

    final /* synthetic */ void r1() {
        this.zzd &= -8193;
        this.zzab = zzat.zzab;
    }

    public final long r2() {
        return this.zzh;
    }

    final /* synthetic */ void s0(int i6, C1044p3 c1044p3) {
        c1044p3.getClass();
        k2();
        this.zzg.set(i6, c1044p3);
    }

    final /* synthetic */ void s1(Iterable iterable) {
        InterfaceC0925b5 interfaceC0925b5 = this.zzac;
        if (!interfaceC0925b5.a()) {
            this.zzac = V4.B(interfaceC0925b5);
        }
        AbstractC1029n4.g(iterable, this.zzac);
    }

    public final boolean s2() {
        return (this.zzb & 4) != 0;
    }

    final /* synthetic */ void t0(C1044p3 c1044p3) {
        c1044p3.getClass();
        k2();
        this.zzg.add(c1044p3);
    }

    final /* synthetic */ void t1(String str) {
        str.getClass();
        this.zzd |= 16384;
        this.zzad = str;
    }

    public final long t2() {
        return this.zzi;
    }

    final /* synthetic */ void u0(Iterable iterable) {
        k2();
        AbstractC1029n4.g(iterable, this.zzg);
    }

    final /* synthetic */ void u1(long j6) {
        this.zzd |= 32768;
        this.zzae = j6;
    }

    public final boolean u2() {
        return (this.zzb & 8) != 0;
    }

    final /* synthetic */ void v0(int i6) {
        k2();
        this.zzg.remove(i6);
    }

    final /* synthetic */ void v1(boolean z6) {
        this.zzd |= 65536;
        this.zzaf = z6;
    }

    public final long v2() {
        return this.zzj;
    }

    final /* synthetic */ void w0(long j6) {
        this.zzb |= 2;
        this.zzh = j6;
    }

    final /* synthetic */ void w1(String str) {
        this.zzd |= 131072;
        this.zzag = str;
    }

    public final boolean w2() {
        return (this.zzb & 16) != 0;
    }

    final /* synthetic */ void x0() {
        this.zzb &= -3;
        this.zzh = 0L;
    }

    final /* synthetic */ void x1(boolean z6) {
        this.zzd |= CodePushConstants.DOWNLOAD_BUFFER_SIZE;
        this.zzah = z6;
    }

    public final long x2() {
        return this.zzk;
    }

    final /* synthetic */ void y0(long j6) {
        this.zzb |= 4;
        this.zzi = j6;
    }

    final /* synthetic */ void y1(String str) {
        str.getClass();
        this.zzd |= 524288;
        this.zzai = str;
    }

    public final boolean y2() {
        return (this.zzb & 32) != 0;
    }

    final /* synthetic */ void z0(long j6) {
        this.zzb |= 8;
        this.zzj = j6;
    }

    final /* synthetic */ void z1(int i6) {
        this.zzd |= 1048576;
        this.zzaj = i6;
    }

    public final long z2() {
        return this.zzl;
    }
}
