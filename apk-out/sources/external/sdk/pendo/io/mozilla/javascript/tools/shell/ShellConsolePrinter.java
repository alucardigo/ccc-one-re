package external.sdk.pendo.io.mozilla.javascript.tools.shell;

import external.sdk.pendo.io.mozilla.javascript.Context;
import external.sdk.pendo.io.mozilla.javascript.NativeConsole;
import external.sdk.pendo.io.mozilla.javascript.ScriptStackElement;
import external.sdk.pendo.io.mozilla.javascript.Scriptable;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
class ShellConsolePrinter implements NativeConsole.ConsolePrinter {
    private static final long serialVersionUID = 5869832740127501857L;

    ShellConsolePrinter() {
    }

    @Override // external.sdk.pendo.io.mozilla.javascript.NativeConsole.ConsolePrinter
    public void print(Context context, Scriptable scriptable, NativeConsole.Level level, Object[] objArr, ScriptStackElement[] scriptStackElementArr) {
        if (objArr.length == 0) {
            return;
        }
        String str = NativeConsole.format(context, scriptable, objArr);
        ShellConsole console = Main.getGlobal().getConsole(Charset.defaultCharset());
        try {
            console.println(level + ServerSentEventKt.SPACE + str);
            if (scriptStackElementArr != null) {
                for (ScriptStackElement scriptStackElement : scriptStackElementArr) {
                    console.println(scriptStackElement.toString());
                }
            }
        } catch (IOException e) {
            throw Context.reportRuntimeError(e.getMessage());
        }
    }
}
