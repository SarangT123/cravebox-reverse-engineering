package com.facebook.hermes.unicode;

import java.text.Collator;
import java.text.DateFormat;
import java.text.Normalizer;
import java.util.Locale;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public class AndroidUnicodeUtils {
    @InterfaceC1858a
    public static String convertToCase(String str, int i6, boolean z6) {
        Locale locale = z6 ? Locale.getDefault() : Locale.ENGLISH;
        if (i6 == 0) {
            return str.toUpperCase(locale);
        }
        if (i6 == 1) {
            return str.toLowerCase(locale);
        }
        throw new RuntimeException("Invalid target case");
    }

    @InterfaceC1858a
    public static String dateFormat(double d6, boolean z6, boolean z7) {
        DateFormat timeInstance;
        if (z6 && z7) {
            timeInstance = DateFormat.getDateTimeInstance(2, 2);
        } else if (z6) {
            timeInstance = DateFormat.getDateInstance(2);
        } else {
            if (!z7) {
                throw new RuntimeException("Bad dateFormat configuration");
            }
            timeInstance = DateFormat.getTimeInstance(2);
        }
        return timeInstance.format(Long.valueOf((long) d6)).toString();
    }

    @InterfaceC1858a
    public static int localeCompare(String str, String str2) {
        return Collator.getInstance().compare(str, str2);
    }

    @InterfaceC1858a
    public static String normalize(String str, int i6) {
        if (i6 == 0) {
            return Normalizer.normalize(str, Normalizer.Form.NFC);
        }
        if (i6 == 1) {
            return Normalizer.normalize(str, Normalizer.Form.NFD);
        }
        if (i6 == 2) {
            return Normalizer.normalize(str, Normalizer.Form.NFKC);
        }
        if (i6 == 3) {
            return Normalizer.normalize(str, Normalizer.Form.NFKD);
        }
        throw new RuntimeException("Invalid form");
    }
}
