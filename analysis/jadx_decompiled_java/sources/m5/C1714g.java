package m5;

import T4.AbstractC0390o;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1714g implements Serializable {

    /* renamed from: n, reason: collision with root package name */
    public static final a f16528n = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final Pattern f16529m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m5.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1714g(Pattern nativePattern) {
        kotlin.jvm.internal.m.f(nativePattern, "nativePattern");
        this.f16529m = nativePattern;
    }

    public final boolean a(CharSequence input) {
        kotlin.jvm.internal.m.f(input, "input");
        return this.f16529m.matcher(input).matches();
    }

    public final String b(CharSequence input, String replacement) {
        kotlin.jvm.internal.m.f(input, "input");
        kotlin.jvm.internal.m.f(replacement, "replacement");
        String strReplaceAll = this.f16529m.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final List c(CharSequence input, int i6) {
        kotlin.jvm.internal.m.f(input, "input");
        v.u0(i6);
        Matcher matcher = this.f16529m.matcher(input);
        if (i6 == 1 || !matcher.find()) {
            return AbstractC0390o.d(input.toString());
        }
        ArrayList arrayList = new ArrayList(i6 > 0 ? j5.d.f(i6, 10) : 10);
        int i7 = i6 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i7 >= 0 && arrayList.size() == i7) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.f16529m.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1714g(String pattern) {
        kotlin.jvm.internal.m.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
