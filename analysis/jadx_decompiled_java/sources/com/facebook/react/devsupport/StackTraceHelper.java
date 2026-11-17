package com.facebook.react.devsupport;

import T4.AbstractC0390o;
import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.devsupport.interfaces.StackFrame;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.C1714g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class StackTraceHelper {
    public static final String COLLAPSE_KEY = "collapse";
    public static final String COLUMN_KEY = "column";
    public static final String COMPONENT_STACK_KEY = "componentStack";
    public static final String EXTRA_DATA_KEY = "extraData";
    public static final String FILE_KEY = "file";
    public static final String ID_KEY = "id";
    public static final StackTraceHelper INSTANCE = new StackTraceHelper();
    public static final String IS_FATAL_KEY = "isFatal";
    public static final String LINE_NUMBER_KEY = "lineNumber";
    public static final String MESSAGE_KEY = "message";
    public static final String METHOD_NAME_KEY = "methodName";
    public static final String NAME_KEY = "name";
    public static final String ORIGINAL_MESSAGE_KEY = "originalMessage";
    private static final Pattern STACK_FRAME_PATTERN1;
    private static final Pattern STACK_FRAME_PATTERN2;
    public static final String STACK_KEY = "stack";

    static {
        Pattern patternCompile = Pattern.compile("^(?:(.*?)@)?(.*?)\\:([0-9]+)\\:([0-9]+)$");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        STACK_FRAME_PATTERN1 = patternCompile;
        Pattern patternCompile2 = Pattern.compile("\\s*(?:at)\\s*(.+?)\\s*[@(](.*):([0-9]+):([0-9]+)[)]$");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        STACK_FRAME_PATTERN2 = patternCompile2;
    }

    private StackTraceHelper() {
    }

    public static final StackFrame[] convertJavaStackTrace(Throwable exception) {
        kotlin.jvm.internal.m.f(exception, "exception");
        StackTraceElement[] stackTrace = exception.getStackTrace();
        int length = stackTrace.length;
        StackFrame[] stackFrameArr = new StackFrame[length];
        for (int i6 = 0; i6 < length; i6++) {
            String className = stackTrace[i6].getClassName();
            String fileName = stackTrace[i6].getFileName();
            String methodName = stackTrace[i6].getMethodName();
            kotlin.jvm.internal.m.e(methodName, "getMethodName(...)");
            stackFrameArr[i6] = new StackFrameImpl(className, fileName, methodName, stackTrace[i6].getLineNumber(), -1, false, 32, null);
        }
        return stackFrameArr;
    }

    public static final StackFrame[] convertJsStackTrace(ReadableArray readableArray) {
        StackFrameImpl stackFrameImpl;
        int size = readableArray != null ? readableArray.size() : 0;
        if (readableArray == null) {
            return new StackFrame[0];
        }
        StackFrame[] stackFrameArr = new StackFrame[size];
        for (int i6 = 0; i6 < size; i6++) {
            ReadableType type = readableArray.getType(i6);
            if (type == ReadableType.Map) {
                ReadableMap map = readableArray.getMap(i6);
                if (map == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String string = map.getString("methodName");
                if (string == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String string2 = map.getString("file");
                if (string2 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                boolean z6 = map.hasKey(COLLAPSE_KEY) && !map.isNull(COLLAPSE_KEY) && map.getBoolean(COLLAPSE_KEY);
                int i7 = -1;
                int i8 = (!map.hasKey("lineNumber") || map.isNull("lineNumber")) ? -1 : map.getInt("lineNumber");
                if (map.hasKey("column") && !map.isNull("column")) {
                    i7 = map.getInt("column");
                }
                stackFrameImpl = new StackFrameImpl(string2, null, string, i8, i7, z6, 2, null);
            } else {
                if (type != ReadableType.String) {
                    throw new IllegalStateException(("Cannot parse the stackframe for " + readableArray).toString());
                }
                String string3 = readableArray.getString(i6);
                if (string3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                stackFrameImpl = new StackFrameImpl(null, null, string3, -1, -1, false, 34, null);
            }
            stackFrameArr[i6] = stackFrameImpl;
        }
        return stackFrameArr;
    }

    public static final JavaOnlyMap convertProcessedError$ReactAndroid_release(ReactJsExceptionHandler.ProcessedError error) {
        kotlin.jvm.internal.m.f(error, "error");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        for (ReactJsExceptionHandler.ProcessedError.StackFrame stackFrame : error.getStack()) {
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            if (stackFrame.getColumn() != null) {
                javaOnlyMap.putDouble("column", r4.intValue());
            }
            if (stackFrame.getLineNumber() != null) {
                javaOnlyMap.putDouble("lineNumber", r4.intValue());
            }
            javaOnlyMap.putString("file", stackFrame.getFile());
            javaOnlyMap.putString("methodName", stackFrame.getMethodName());
            javaOnlyArray.pushMap(javaOnlyMap);
        }
        JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
        javaOnlyMap2.putString("message", error.getMessage());
        String originalMessage = error.getOriginalMessage();
        if (originalMessage != null) {
            javaOnlyMap2.putString(ORIGINAL_MESSAGE_KEY, originalMessage);
        }
        String name = error.getName();
        if (name != null) {
            javaOnlyMap2.putString(NAME_KEY, name);
        }
        String componentStack = error.getComponentStack();
        if (componentStack != null) {
            javaOnlyMap2.putString(COMPONENT_STACK_KEY, componentStack);
        }
        javaOnlyMap2.putArray(STACK_KEY, javaOnlyArray);
        javaOnlyMap2.putInt(ID_KEY, error.getId());
        javaOnlyMap2.putBoolean(IS_FATAL_KEY, error.isFatal());
        javaOnlyMap2.putMap("extraData", error.getExtraData());
        return javaOnlyMap2;
    }

    public static final String formatStackTrace(String str, StackFrame[] stack) {
        kotlin.jvm.internal.m.f(stack, "stack");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        for (StackFrame stackFrame : stack) {
            sb.append(stackFrame.getMethod());
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            sb.append("    ");
            sb.append(INSTANCE.formatFrameSource(stackFrame));
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final String formatFrameSource(StackFrame frame) {
        kotlin.jvm.internal.m.f(frame, "frame");
        StringBuilder sb = new StringBuilder();
        sb.append(frame.getFileName());
        int line = frame.getLine();
        if (line > 0) {
            sb.append(":");
            sb.append(line);
            int column = frame.getColumn();
            if (column > 0) {
                sb.append(":");
                sb.append(column);
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class StackFrameImpl implements StackFrame {
        private final int column;
        private final String file;
        private final String fileName;
        private final boolean isCollapsed;
        private final int line;
        private final String method;

        public StackFrameImpl(String str, String str2, String method, int i6, int i7, boolean z6) {
            kotlin.jvm.internal.m.f(method, "method");
            this.file = str;
            this.fileName = str2;
            this.method = method;
            this.line = i6;
            this.column = i7;
            this.isCollapsed = z6;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public int getColumn() {
            return this.column;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public String getFile() {
            return this.file;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public String getFileName() {
            return this.fileName;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public int getLine() {
            return this.line;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public String getMethod() {
            return this.method;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public boolean isCollapsed() {
            return this.isCollapsed;
        }

        @Override // com.facebook.react.devsupport.interfaces.StackFrame
        public JSONObject toJSON() {
            String file = getFile();
            if (file == null) {
                file = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            return new JSONObject(T4.E.j(S4.o.a("file", file), S4.o.a("methodName", getMethod()), S4.o.a("lineNumber", Integer.valueOf(getLine())), S4.o.a("column", Integer.valueOf(getColumn())), S4.o.a(StackTraceHelper.COLLAPSE_KEY, Boolean.valueOf(isCollapsed()))));
        }

        public /* synthetic */ StackFrameImpl(String str, String str2, String str3, int i6, int i7, boolean z6, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i8 & 2) != 0 ? str != null ? new File(str).getName() : null : str2, str3, i6, i7, (i8 & 32) != 0 ? false : z6);
        }
    }

    public final StackFrame[] convertJsStackTrace(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return new StackFrame[0];
        }
        int length = jSONArray.length();
        try {
            StackFrame[] stackFrameArr = new StackFrame[length];
            for (int i6 = 0; i6 < length; i6++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i6);
                String string = jSONObject.getString("methodName");
                String string2 = jSONObject.getString("file");
                int i7 = -1;
                int i8 = (!jSONObject.has("lineNumber") || jSONObject.isNull("lineNumber")) ? -1 : jSONObject.getInt("lineNumber");
                if (jSONObject.has("column") && !jSONObject.isNull("column")) {
                    i7 = jSONObject.getInt("column");
                }
                int i9 = i7;
                boolean z6 = jSONObject.has(COLLAPSE_KEY) && !jSONObject.isNull(COLLAPSE_KEY) && jSONObject.getBoolean(COLLAPSE_KEY);
                kotlin.jvm.internal.m.c(string);
                stackFrameArr[i6] = new StackFrameImpl(string2, null, string, i8, i9, z6, 2, null);
            }
            return stackFrameArr;
        } catch (JSONException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final StackFrame[] convertJsStackTrace(String stack) throws NumberFormatException {
        List listI;
        StackFrameImpl stackFrameImpl;
        kotlin.jvm.internal.m.f(stack, "stack");
        List listC = new C1714g(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).c(stack, 0);
        if (!listC.isEmpty()) {
            ListIterator listIterator = listC.listIterator(listC.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listI = AbstractC0390o.c0(listC, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listI = AbstractC0390o.i();
        } else {
            listI = AbstractC0390o.i();
        }
        String[] strArr = (String[]) listI.toArray(new String[0]);
        int length = strArr.length;
        StackFrame[] stackFrameArr = new StackFrame[length];
        for (int i6 = 0; i6 < length; i6++) {
            Matcher matcher = STACK_FRAME_PATTERN1.matcher(strArr[i6]);
            Matcher matcher2 = STACK_FRAME_PATTERN2.matcher(strArr[i6]);
            if (matcher2.find()) {
                matcher = matcher2;
            } else if (!matcher.find()) {
                matcher = null;
            }
            if (matcher != null) {
                String strGroup = matcher.group(2);
                String strGroup2 = matcher.group(1);
                if (strGroup2 == null) {
                    strGroup2 = "(unknown)";
                }
                String str = strGroup2;
                String strGroup3 = matcher.group(3);
                String strGroup4 = matcher.group(4);
                if (strGroup3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                int i7 = Integer.parseInt(strGroup3);
                if (strGroup4 != null) {
                    stackFrameImpl = new StackFrameImpl(strGroup, null, str, i7, Integer.parseInt(strGroup4), false, 34, null);
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            } else {
                stackFrameImpl = new StackFrameImpl(null, null, strArr[i6], -1, -1, false, 34, null);
            }
            stackFrameArr[i6] = stackFrameImpl;
        }
        return stackFrameArr;
    }
}
