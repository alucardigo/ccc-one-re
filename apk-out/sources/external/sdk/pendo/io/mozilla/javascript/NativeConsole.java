package external.sdk.pendo.io.mozilla.javascript;

import com.google.firebase.messaging.Constants;
import io.ktor.sse.ServerSentEventKt;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public class NativeConsole extends IdScriptableObject {
    private static final String DEFAULT_LABEL = "default";
    private static final int Id_assert = 8;
    private static final int Id_count = 9;
    private static final int Id_countReset = 10;
    private static final int Id_debug = 3;
    private static final int Id_error = 7;
    private static final int Id_info = 5;
    private static final int Id_log = 4;
    private static final int Id_time = 11;
    private static final int Id_timeEnd = 12;
    private static final int Id_timeLog = 13;
    private static final int Id_toSource = 1;
    private static final int Id_trace = 2;
    private static final int Id_warn = 6;
    private static final int LAST_METHOD_ID = 13;
    private static final int MAX_ID = 13;
    private static final long serialVersionUID = 5694613212458273057L;
    private final ConsolePrinter printer;
    private static final Object CONSOLE_TAG = "Console";
    private static final Pattern FMT_REG = Pattern.compile("%[sfdioOc%]");
    private final Map<String, Long> timers = new ConcurrentHashMap();
    private final Map<String, AtomicInteger> counters = new ConcurrentHashMap();

    public interface ConsolePrinter extends Serializable {
        void print(Context context, Scriptable scriptable, Level level, Object[] objArr, ScriptStackElement[] scriptStackElementArr);
    }

    public enum Level {
        TRACE,
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    private NativeConsole(ConsolePrinter consolePrinter) {
        this.printer = consolePrinter;
    }

    private void count(Context context, Scriptable scriptable, Object[] objArr) {
        String string = objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : "default";
        int iIncrementAndGet = this.counters.computeIfAbsent(string, new java.util.function.Function() { // from class: external.sdk.pendo.io.mozilla.javascript.NativeConsole$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return NativeConsole.lambda$count$0((String) obj);
            }
        }).incrementAndGet();
        print(context, scriptable, Level.INFO, string + ": " + iIncrementAndGet);
    }

    private void countReset(Context context, Scriptable scriptable, Object[] objArr) {
        String string = objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : "default";
        if (this.counters.remove(string) == null) {
            print(context, scriptable, Level.WARN, "Count for '" + string + "' does not exist.");
        }
    }

    public static String format(Context context, Scriptable scriptable, Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        Object obj = objArr[0];
        if ((obj instanceof String) || (obj instanceof ConsString)) {
            Matcher matcher = FMT_REG.matcher(obj.toString());
            int i2 = 1;
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (strGroup.equals("%%")) {
                    strGroup = "%";
                } else {
                    if (i2 < objArr.length) {
                        Object obj2 = objArr[i2];
                        strGroup.hashCode();
                        switch (strGroup) {
                            case "%O":
                            case "%o":
                                strGroup = formatObj(context, scriptable, obj2);
                                break;
                            case "%d":
                            case "%i":
                                strGroup = formatInt(obj2);
                                break;
                            case "%f":
                                strGroup = formatFloat(obj2);
                                break;
                            case "%s":
                                strGroup = formatString(obj2);
                                break;
                            default:
                                strGroup = "";
                                break;
                        }
                    }
                    i2++;
                }
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(strGroup));
            }
            matcher.appendTail(stringBuffer);
            i = i2;
        }
        while (i < objArr.length) {
            if (stringBuffer.length() > 0) {
                stringBuffer.append(' ');
            }
            Object obj3 = objArr[i];
            stringBuffer.append(obj3 instanceof String ? formatString(obj3) : formatObj(context, scriptable, obj3));
            i++;
        }
        return stringBuffer.toString();
    }

    private static String formatFloat(Object obj) {
        return ((obj instanceof BigInteger) || ScriptRuntime.isSymbol(obj)) ? ScriptRuntime.NaNobj.toString() : ScriptRuntime.numberToString(ScriptRuntime.toNumber(obj), 10);
    }

    private static String formatInt(Object obj) {
        if (obj instanceof BigInteger) {
            return ScriptRuntime.bigIntToString((BigInteger) obj, 10) + "n";
        }
        if (ScriptRuntime.isSymbol(obj)) {
            return ScriptRuntime.NaNobj.toString();
        }
        double number = ScriptRuntime.toNumber(obj);
        return (Double.isInfinite(number) || Double.isNaN(number)) ? ScriptRuntime.toString(number) : String.valueOf((long) number);
    }

    private static String formatObj(Context context, Scriptable scriptable, final Object obj) {
        if (obj == null) {
            return AbstractJsonLexerKt.NULL;
        }
        if (Undefined.isUndefined(obj)) {
            return Undefined.SCRIPTABLE_UNDEFINED.toString();
        }
        if (!(obj instanceof NativeError)) {
            try {
                return ScriptRuntime.toString(NativeJSON.stringify(context, scriptable, obj, new Callable() { // from class: external.sdk.pendo.io.mozilla.javascript.NativeConsole.1
                    @Override // external.sdk.pendo.io.mozilla.javascript.Callable
                    public Object call(Context context2, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                        Object delegee = objArr[1];
                        while (delegee instanceof Delegator) {
                            delegee = ((Delegator) delegee).getDelegee();
                        }
                        if (delegee instanceof BaseFunction) {
                            return "function " + ((BaseFunction) delegee).getFunctionName() + "() {...}";
                        }
                        if (delegee instanceof Callable) {
                            return ScriptRuntime.toString(delegee);
                        }
                        Object obj2 = obj;
                        return obj2 instanceof NativeError ? ((NativeError) obj2).toString() : delegee;
                    }
                }, null));
            } catch (EcmaError e) {
                if ("TypeError".equals(e.getName())) {
                    return ScriptRuntime.toString(obj);
                }
                throw e;
            }
        }
        NativeError nativeError = (NativeError) obj;
        return (nativeError.toString() + "\n") + nativeError.get("stack");
    }

    private static String formatString(Object obj) {
        if (!(obj instanceof BigInteger)) {
            return ScriptRuntime.isSymbol(obj) ? obj.toString() : ScriptRuntime.toString(obj);
        }
        return ScriptRuntime.toString(obj) + "n";
    }

    public static void init(Scriptable scriptable, boolean z, ConsolePrinter consolePrinter) {
        NativeConsole nativeConsole = new NativeConsole(consolePrinter);
        nativeConsole.activatePrototypeMap(13);
        nativeConsole.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeConsole.setParentScope(scriptable);
        if (z) {
            nativeConsole.sealObject();
        }
        ScriptableObject.defineProperty(scriptable, "console", nativeConsole, 2);
    }

    private void jsAssert(Context context, Scriptable scriptable, Object[] objArr) {
        Object[] objArr2;
        if (objArr == null || objArr.length <= 0 || !ScriptRuntime.toBoolean(objArr[0])) {
            if (objArr == null || objArr.length < 2) {
                this.printer.print(context, scriptable, Level.ERROR, new String[]{"Assertion failed: console.assert"}, null);
                return;
            }
            Object obj = objArr[1];
            if (obj instanceof String) {
                objArr[1] = "Assertion failed: " + obj;
                int length = objArr.length - 1;
                Object[] objArr3 = new Object[length];
                System.arraycopy(objArr, 1, objArr3, 0, length);
                objArr2 = objArr3;
            } else {
                objArr[0] = "Assertion failed:";
                objArr2 = objArr;
            }
            this.printer.print(context, scriptable, Level.ERROR, objArr2, null);
        }
    }

    static /* synthetic */ AtomicInteger lambda$count$0(String str) {
        return new AtomicInteger(0);
    }

    private double nano2Milli(Long l) {
        return l.longValue() / 1000000.0d;
    }

    private void print(Context context, Scriptable scriptable, Level level, String str) {
        this.printer.print(context, scriptable, level, new String[]{str}, null);
    }

    private void time(Context context, Scriptable scriptable, Object[] objArr) {
        String string = objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : "default";
        if (this.timers.get(string) == null) {
            this.timers.put(string, Long.valueOf(System.nanoTime()));
            return;
        }
        print(context, scriptable, Level.WARN, "Timer '" + string + "' already exists.");
    }

    private void timeEnd(Context context, Scriptable scriptable, Object[] objArr) {
        String string = objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : "default";
        Long lRemove = this.timers.remove(string);
        if (lRemove == null) {
            print(context, scriptable, Level.WARN, "Timer '" + string + "' does not exist.");
            return;
        }
        print(context, scriptable, Level.INFO, string + ": " + nano2Milli(Long.valueOf(System.nanoTime() - lRemove.longValue())) + "ms");
    }

    private void timeLog(Context context, Scriptable scriptable, Object[] objArr) {
        Level level;
        String string;
        String string2 = objArr.length > 0 ? ScriptRuntime.toString(objArr[0]) : "default";
        Long l = this.timers.get(string2);
        if (l == null) {
            level = Level.WARN;
            string = "Timer '" + string2 + "' does not exist.";
        } else {
            StringBuilder sb = new StringBuilder(string2 + ": " + nano2Milli(Long.valueOf(System.nanoTime() - l.longValue())) + "ms");
            if (objArr.length > 1) {
                for (int i = 1; i < objArr.length; i++) {
                    sb.append(ServerSentEventKt.SPACE);
                    sb.append(ScriptRuntime.toString(objArr[i]));
                }
            }
            level = Level.INFO;
            string = sb.toString();
        }
        print(context, scriptable, level, string);
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.IdScriptableObject, external.sdk.pendo.io.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (!idFunctionObject.hasTag(CONSOLE_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int iMethodId = idFunctionObject.methodId();
        switch (iMethodId) {
            case 1:
                return "Console";
            case 2:
                this.printer.print(context, scriptable, Level.TRACE, objArr, new EvaluatorException("[object Object]").getScriptStack());
                break;
            case 3:
                this.printer.print(context, scriptable, Level.DEBUG, objArr, null);
                break;
            case 4:
            case 5:
                this.printer.print(context, scriptable, Level.INFO, objArr, null);
                break;
            case 6:
                this.printer.print(context, scriptable, Level.WARN, objArr, null);
                break;
            case 7:
                this.printer.print(context, scriptable, Level.ERROR, objArr, null);
                break;
            case 8:
                jsAssert(context, scriptable, objArr);
                break;
            case 9:
                count(context, scriptable, objArr);
                break;
            case 10:
                countReset(context, scriptable, objArr);
                break;
            case 11:
                time(context, scriptable, objArr);
                break;
            case 12:
                timeEnd(context, scriptable, objArr);
                break;
            case 13:
                timeLog(context, scriptable, objArr);
                break;
            default:
                throw new IllegalStateException(String.valueOf(iMethodId));
        }
        return Undefined.instance;
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.IdScriptableObject
    protected int findPrototypeId(String str) {
        str.hashCode();
        str.hashCode();
        switch (str) {
            case "toSource":
                return 1;
            case "assert":
                return 8;
            case "timeEnd":
                return 12;
            case "timeLog":
                return 13;
            case "countReset":
                return 10;
            case "log":
                return 4;
            case "info":
                return 5;
            case "time":
                return 11;
            case "warn":
                return 6;
            case "count":
                return 9;
            case "debug":
                return 3;
            case "error":
                return 7;
            case "trace":
                return 2;
            default:
                return 0;
        }
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.ScriptableObject, external.sdk.pendo.io.mozilla.javascript.Scriptable
    public String getClassName() {
        return "Console";
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.IdScriptableObject
    protected void initPrototypeId(int i) {
        String str;
        String str2;
        if (i > 13) {
            throw new IllegalStateException(String.valueOf(i));
        }
        int i2 = 2;
        switch (i) {
            case 1:
                i2 = 0;
                str = "toSource";
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 2:
                str2 = "trace";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 3:
                str2 = "debug";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 4:
                str2 = "log";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 5:
                str2 = "info";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 6:
                str2 = "warn";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 7:
                str2 = Constants.IPC_BUNDLE_KEY_SEND_ERROR;
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 8:
                str = "assert";
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 9:
                str2 = "count";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 10:
                str2 = "countReset";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 11:
                str2 = "time";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 12:
                str2 = "timeEnd";
                str = str2;
                i2 = 1;
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            case 13:
                str = "timeLog";
                initPrototypeMethod(CONSOLE_TAG, i, str, i2);
                return;
            default:
                throw new IllegalStateException(String.valueOf(i));
        }
    }
}
