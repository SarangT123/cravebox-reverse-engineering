package F5;

import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.json.internal.JsonDecodingException;
import kotlinx.serialization.json.internal.JsonEncodingException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class n {
    public static final JsonEncodingException a(Number value, String output) {
        kotlin.jvm.internal.m.f(value, "value");
        kotlin.jvm.internal.m.f(output, "output");
        return new JsonEncodingException("Unexpected special floating-point value " + value + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) h(output, 0, 1, null)));
    }

    public static final JsonEncodingException b(B5.d keyDescriptor) {
        kotlin.jvm.internal.m.f(keyDescriptor, "keyDescriptor");
        return new JsonEncodingException("Value of type '" + keyDescriptor.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final JsonDecodingException c(int i6, String message) {
        kotlin.jvm.internal.m.f(message, "message");
        if (i6 >= 0) {
            message = "Unexpected JSON token at offset " + i6 + ": " + message;
        }
        return new JsonDecodingException(message);
    }

    public static final JsonDecodingException d(int i6, String message, CharSequence input) {
        kotlin.jvm.internal.m.f(message, "message");
        kotlin.jvm.internal.m.f(input, "input");
        return c(i6, message + "\nJSON input: " + ((Object) g(input, i6)));
    }

    public static final Void e(AbstractC0315a abstractC0315a, String entity) {
        kotlin.jvm.internal.m.f(abstractC0315a, "<this>");
        kotlin.jvm.internal.m.f(entity, "entity");
        abstractC0315a.u("Trailing comma before the end of JSON " + entity, abstractC0315a.f1205a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ Void f(AbstractC0315a abstractC0315a, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = "object";
        }
        return e(abstractC0315a, str);
    }

    public static final CharSequence g(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i6 != -1) {
                int i7 = i6 - 30;
                int i8 = i6 + 30;
                return (i7 <= 0 ? PointerEventHelper.POINTER_TYPE_UNKNOWN : ".....") + charSequence.subSequence(j5.d.c(i7, 0), j5.d.f(i8, charSequence.length())).toString() + (i8 >= charSequence.length() ? PointerEventHelper.POINTER_TYPE_UNKNOWN : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ CharSequence h(CharSequence charSequence, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = -1;
        }
        return g(charSequence, i6);
    }

    public static final Void i(AbstractC0315a abstractC0315a, Number result) {
        kotlin.jvm.internal.m.f(abstractC0315a, "<this>");
        kotlin.jvm.internal.m.f(result, "result");
        AbstractC0315a.v(abstractC0315a, "Unexpected special floating-point value " + result + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new KotlinNothingValueException();
    }
}
