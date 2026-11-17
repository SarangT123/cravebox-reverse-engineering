package com.facebook.hermes.intl;

import android.icu.text.CompactDecimalFormat;
import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.MeasureFormat;
import android.icu.text.NumberFormat;
import android.icu.text.NumberingSystem;
import android.icu.util.Currency;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import android.os.Build;
import com.facebook.hermes.intl.c;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.text.AttributedCharacterIterator;
import java.text.Format;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j implements c {

    /* renamed from: a, reason: collision with root package name */
    private Format f10228a;

    /* renamed from: b, reason: collision with root package name */
    private android.icu.text.NumberFormat f10229b;

    /* renamed from: c, reason: collision with root package name */
    private S0.g f10230c;

    /* renamed from: d, reason: collision with root package name */
    private c.h f10231d;

    /* renamed from: e, reason: collision with root package name */
    private MeasureUnit f10232e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10233a;

        static {
            int[] iArr = new int[c.g.values().length];
            f10233a = iArr;
            try {
                iArr[c.g.NEVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10233a[c.g.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10233a[c.g.EXCEPTZERO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    j() {
    }

    public static int n(String str) throws JSRangeErrorException {
        try {
            return Currency.getInstance(str).getDefaultFractionDigits();
        } catch (IllegalArgumentException unused) {
            throw new JSRangeErrorException("Invalid currency code !");
        }
    }

    private void o(android.icu.text.NumberFormat numberFormat, S0.b bVar, c.h hVar) {
        this.f10229b = numberFormat;
        this.f10228a = numberFormat;
        this.f10230c = (S0.g) bVar;
        this.f10231d = hVar;
        numberFormat.setRoundingMode(4);
    }

    private static MeasureUnit p(String str) throws JSRangeErrorException {
        for (MeasureUnit measureUnit : MeasureUnit.getAvailable()) {
            if (!measureUnit.getSubtype().equals(str)) {
                if (measureUnit.getSubtype().equals(measureUnit.getType() + "-" + str)) {
                }
            }
            return measureUnit;
        }
        throw new JSRangeErrorException("Unknown unit: " + str);
    }

    @Override // com.facebook.hermes.intl.c
    public AttributedCharacterIterator a(double d6) {
        try {
            try {
                Format format = this.f10228a;
                return (!(format instanceof MeasureFormat) || this.f10232e == null) ? format.formatToCharacterIterator(Double.valueOf(d6)) : format.formatToCharacterIterator(new Measure(Double.valueOf(d6), this.f10232e));
            } catch (RuntimeException unused) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d6));
            }
        } catch (NumberFormatException unused2) {
            return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).formatToCharacterIterator(Double.valueOf(d6));
        } catch (Exception unused3) {
            return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).formatToCharacterIterator(Double.valueOf(d6));
        }
    }

    @Override // com.facebook.hermes.intl.c
    public String b(double d6) {
        try {
            try {
                Format format = this.f10228a;
                return (!(format instanceof MeasureFormat) || this.f10232e == null) ? format.format(Double.valueOf(d6)) : format.format(new Measure(Double.valueOf(d6), this.f10232e));
            } catch (NumberFormatException unused) {
                return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).format(d6);
            }
        } catch (RuntimeException unused2) {
            return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag("en")).format(d6);
        }
    }

    @Override // com.facebook.hermes.intl.c
    public String c(S0.b bVar) {
        return NumberingSystem.getInstance((ULocale) bVar.h()).getName();
    }

    @Override // com.facebook.hermes.intl.c
    public String i(AttributedCharacterIterator.Attribute attribute, double d6) {
        return attribute == NumberFormat.Field.SIGN ? Double.compare(d6, 0.0d) >= 0 ? "plusSign" : "minusSign" : attribute == NumberFormat.Field.INTEGER ? Double.isNaN(d6) ? "nan" : Double.isInfinite(d6) ? "infinity" : "integer" : attribute == NumberFormat.Field.FRACTION ? "fraction" : attribute == NumberFormat.Field.EXPONENT ? "exponentInteger" : attribute == NumberFormat.Field.EXPONENT_SIGN ? "exponentMinusSign" : attribute == NumberFormat.Field.EXPONENT_SYMBOL ? "exponentSeparator" : attribute == NumberFormat.Field.DECIMAL_SEPARATOR ? "decimal" : attribute == NumberFormat.Field.GROUPING_SEPARATOR ? "group" : attribute == NumberFormat.Field.PERCENT ? "percentSign" : attribute == NumberFormat.Field.PERMILLE ? "permilleSign" : attribute == NumberFormat.Field.CURRENCY ? "currency" : attribute.toString().equals("android.icu.text.NumberFormat$Field(compact)") ? "compact" : "literal";
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public j f(S0.b bVar, String str, c.h hVar, c.d dVar, c.e eVar, c.b bVar2) throws JSRangeErrorException {
        if (!str.isEmpty()) {
            try {
                if (NumberingSystem.getInstanceByName(S0.d.h(str)) == null) {
                    throw new JSRangeErrorException("Invalid numbering system: " + str);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(S0.d.h(str));
                bVar.g("nu", arrayList);
            } catch (RuntimeException unused) {
                throw new JSRangeErrorException("Invalid numbering system: " + str);
            }
        }
        if (eVar == c.e.COMPACT && (hVar == c.h.DECIMAL || hVar == c.h.UNIT)) {
            o(CompactDecimalFormat.getInstance((ULocale) bVar.h(), bVar2 == c.b.SHORT ? CompactDecimalFormat.CompactStyle.SHORT : CompactDecimalFormat.CompactStyle.LONG), bVar, hVar);
            return this;
        }
        android.icu.text.NumberFormat numberFormat = android.icu.text.NumberFormat.getInstance((ULocale) bVar.h(), hVar.i(eVar, dVar));
        if (eVar == c.e.ENGINEERING) {
            numberFormat.setMaximumIntegerDigits(3);
        }
        o(numberFormat, bVar, hVar);
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public j g(String str, c.EnumC0201c enumC0201c) {
        if (this.f10231d == c.h.CURRENCY) {
            Currency currency = Currency.getInstance(str);
            this.f10229b.setCurrency(currency);
            if (enumC0201c != c.EnumC0201c.CODE) {
                str = currency.getName(this.f10230c.h(), enumC0201c.i(), (boolean[]) null);
            }
            android.icu.text.NumberFormat numberFormat = this.f10229b;
            if (numberFormat instanceof DecimalFormat) {
                DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
                DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
                decimalFormatSymbols.setCurrencySymbol(str);
                decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public j l(c.f fVar, int i6, int i7) {
        if (fVar == c.f.FRACTION_DIGITS) {
            if (i6 >= 0) {
                this.f10229b.setMinimumFractionDigits(i6);
            }
            if (i7 >= 0) {
                this.f10229b.setMaximumFractionDigits(i7);
            }
            android.icu.text.NumberFormat numberFormat = this.f10229b;
            if (numberFormat instanceof DecimalFormat) {
                ((DecimalFormat) numberFormat).setSignificantDigitsUsed(false);
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public j k(boolean z6) {
        this.f10229b.setGroupingUsed(z6);
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public j j(int i6) {
        if (i6 != -1) {
            this.f10229b.setMinimumIntegerDigits(i6);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public j e(c.g gVar) {
        android.icu.text.NumberFormat numberFormat = this.f10229b;
        if (numberFormat instanceof DecimalFormat) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            if (Build.VERSION.SDK_INT >= 31) {
                int i6 = a.f10233a[gVar.ordinal()];
                if (i6 == 1) {
                    decimalFormat.setSignAlwaysShown(false);
                    return this;
                }
                if (i6 == 2 || i6 == 3) {
                    decimalFormat.setSignAlwaysShown(true);
                    return this;
                }
            } else {
                int i7 = a.f10233a[gVar.ordinal()];
                if (i7 == 1) {
                    decimalFormat.setPositivePrefix(PointerEventHelper.POINTER_TYPE_UNKNOWN);
                    decimalFormat.setPositiveSuffix(PointerEventHelper.POINTER_TYPE_UNKNOWN);
                    decimalFormat.setNegativePrefix(PointerEventHelper.POINTER_TYPE_UNKNOWN);
                    decimalFormat.setNegativeSuffix(PointerEventHelper.POINTER_TYPE_UNKNOWN);
                } else if (i7 == 2 || i7 == 3) {
                    if (!decimalFormat.getNegativePrefix().isEmpty()) {
                        decimalFormat.setPositivePrefix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                    }
                    if (!decimalFormat.getNegativeSuffix().isEmpty()) {
                        decimalFormat.setPositiveSuffix(new String(new char[]{decimalFormatSymbols.getPlusSign()}));
                        return this;
                    }
                }
            }
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public j h(c.f fVar, int i6, int i7) throws JSRangeErrorException {
        android.icu.text.NumberFormat numberFormat = this.f10229b;
        if ((numberFormat instanceof DecimalFormat) && fVar == c.f.SIGNIFICANT_DIGITS) {
            DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
            if (i6 >= 0) {
                decimalFormat.setMinimumSignificantDigits(i6);
            }
            if (i7 >= 0) {
                if (i7 < decimalFormat.getMinimumSignificantDigits()) {
                    throw new JSRangeErrorException("maximumSignificantDigits should be at least equal to minimumSignificantDigits");
                }
                decimalFormat.setMaximumSignificantDigits(i7);
            }
            decimalFormat.setSignificantDigitsUsed(true);
        }
        return this;
    }

    @Override // com.facebook.hermes.intl.c
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public j d(String str, c.i iVar) {
        if (this.f10231d == c.h.UNIT) {
            this.f10232e = p(str);
            this.f10228a = MeasureFormat.getInstance(this.f10230c.h(), iVar.i(), this.f10229b);
        }
        return this;
    }
}
