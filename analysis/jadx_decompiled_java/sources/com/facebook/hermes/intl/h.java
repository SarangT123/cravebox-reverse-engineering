package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import com.facebook.hermes.intl.a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h implements com.facebook.hermes.intl.a {

    /* renamed from: a, reason: collision with root package name */
    private RuleBasedCollator f10222a = null;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10223a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10224b;

        static {
            int[] iArr = new int[a.b.values().length];
            f10224b = iArr;
            try {
                iArr[a.b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10224b[a.b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10224b[a.b.FALSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[a.c.values().length];
            f10223a = iArr2;
            try {
                iArr2[a.c.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10223a[a.c.ACCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10223a[a.c.CASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f10223a[a.c.VARIANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    h() {
    }

    @Override // com.facebook.hermes.intl.a
    public com.facebook.hermes.intl.a a(S0.b bVar) {
        RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) android.icu.text.Collator.getInstance(((S0.g) bVar).h());
        this.f10222a = ruleBasedCollator;
        ruleBasedCollator.setDecomposition(17);
        return this;
    }

    @Override // com.facebook.hermes.intl.a
    public int b(String str, String str2) {
        return this.f10222a.compare(str, str2);
    }

    @Override // com.facebook.hermes.intl.a
    public a.c c() {
        RuleBasedCollator ruleBasedCollator = this.f10222a;
        if (ruleBasedCollator == null) {
            return a.c.LOCALE;
        }
        int strength = ruleBasedCollator.getStrength();
        return strength == 0 ? this.f10222a.isCaseLevel() ? a.c.CASE : a.c.BASE : strength == 1 ? a.c.ACCENT : a.c.VARIANT;
    }

    @Override // com.facebook.hermes.intl.a
    public com.facebook.hermes.intl.a d(a.b bVar) {
        int i6 = a.f10224b[bVar.ordinal()];
        if (i6 == 1) {
            this.f10222a.setUpperCaseFirst(true);
            return this;
        }
        if (i6 != 2) {
            this.f10222a.setCaseFirstDefault();
            return this;
        }
        this.f10222a.setLowerCaseFirst(true);
        return this;
    }

    @Override // com.facebook.hermes.intl.a
    public com.facebook.hermes.intl.a e(boolean z6) {
        if (z6) {
            this.f10222a.setNumericCollation(S0.d.e(Boolean.TRUE));
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.a
    public com.facebook.hermes.intl.a f(a.c cVar) {
        int i6 = a.f10223a[cVar.ordinal()];
        if (i6 == 1) {
            this.f10222a.setStrength(0);
            return this;
        }
        if (i6 == 2) {
            this.f10222a.setStrength(1);
            return this;
        }
        if (i6 == 3) {
            this.f10222a.setStrength(0);
            this.f10222a.setCaseLevel(true);
            return this;
        }
        if (i6 != 4) {
            return this;
        }
        this.f10222a.setStrength(2);
        return this;
    }

    @Override // com.facebook.hermes.intl.a
    public com.facebook.hermes.intl.a g(boolean z6) {
        if (z6) {
            this.f10222a.setAlternateHandlingShifted(true);
        }
        return this;
    }
}
