package c1;

import e1.C1435j;
import java.io.IOException;
import java.io.InputStream;
import q0.AbstractC1816b;
import q0.AbstractC1825k;
import q0.p;
import t0.InterfaceC1925a;
import y0.AbstractC2082c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e {

    /* renamed from: g, reason: collision with root package name */
    private boolean f9546g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC1925a f9547h;

    /* renamed from: c, reason: collision with root package name */
    private int f9542c = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f9541b = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f9543d = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f9545f = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f9544e = 0;

    /* renamed from: a, reason: collision with root package name */
    private int f9540a = 0;

    public e(InterfaceC1925a interfaceC1925a) {
        this.f9547h = (InterfaceC1925a) AbstractC1825k.g(interfaceC1925a);
    }

    private boolean a(InputStream inputStream) throws Throwable {
        int i6;
        int i7 = this.f9544e;
        while (this.f9540a != 6 && (i6 = inputStream.read()) != -1) {
            try {
                int i8 = this.f9542c;
                this.f9542c = i8 + 1;
                if (this.f9546g) {
                    this.f9540a = 6;
                    this.f9546g = false;
                    return false;
                }
                int i9 = this.f9540a;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 4) {
                                    this.f9540a = 5;
                                } else if (i9 != 5) {
                                    AbstractC1825k.i(false);
                                } else {
                                    int i10 = ((this.f9541b << 8) + i6) - 2;
                                    AbstractC2082c.a(inputStream, i10);
                                    this.f9542c += i10;
                                    this.f9540a = 2;
                                }
                            } else if (i6 == 255) {
                                this.f9540a = 3;
                            } else if (i6 == 0) {
                                this.f9540a = 2;
                            } else if (i6 == 217) {
                                this.f9546g = true;
                                f(i8 - 1);
                                this.f9540a = 2;
                            } else {
                                if (i6 == 218) {
                                    f(i8 - 1);
                                }
                                if (b(i6)) {
                                    this.f9540a = 4;
                                } else {
                                    this.f9540a = 2;
                                }
                            }
                        } else if (i6 == 255) {
                            this.f9540a = 3;
                        }
                    } else if (i6 == 216) {
                        this.f9540a = 2;
                    } else {
                        this.f9540a = 6;
                    }
                } else if (i6 == 255) {
                    this.f9540a = 1;
                } else {
                    this.f9540a = 6;
                }
                this.f9541b = i6;
            } catch (IOException e6) {
                p.a(e6);
            }
        }
        return (this.f9540a == 6 || this.f9544e == i7) ? false : true;
    }

    private static boolean b(int i6) {
        if (i6 == 1) {
            return false;
        }
        return ((i6 >= 208 && i6 <= 215) || i6 == 217 || i6 == 216) ? false : true;
    }

    private void f(int i6) {
        int i7 = this.f9543d;
        if (i7 > 0) {
            this.f9545f = i6;
        }
        this.f9543d = i7 + 1;
        this.f9544e = i7;
    }

    public int c() {
        return this.f9545f;
    }

    public int d() {
        return this.f9544e;
    }

    public boolean e() {
        return this.f9546g;
    }

    public boolean g(C1435j c1435j) {
        if (this.f9540a == 6 || c1435j.V() <= this.f9542c) {
            return false;
        }
        t0.g gVar = new t0.g(c1435j.R(), (byte[]) this.f9547h.get(16384), this.f9547h);
        try {
            AbstractC2082c.a(gVar, this.f9542c);
            return a(gVar);
        } catch (IOException e6) {
            p.a(e6);
            return false;
        } finally {
            AbstractC1816b.b(gVar);
        }
    }
}
