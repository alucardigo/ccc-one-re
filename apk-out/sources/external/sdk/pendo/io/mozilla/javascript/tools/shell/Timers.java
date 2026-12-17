package external.sdk.pendo.io.mozilla.javascript.tools.shell;

import external.sdk.pendo.io.mozilla.javascript.Callable;
import external.sdk.pendo.io.mozilla.javascript.Context;
import external.sdk.pendo.io.mozilla.javascript.Function;
import external.sdk.pendo.io.mozilla.javascript.LambdaFunction;
import external.sdk.pendo.io.mozilla.javascript.ScriptRuntime;
import external.sdk.pendo.io.mozilla.javascript.Scriptable;
import external.sdk.pendo.io.mozilla.javascript.ScriptableObject;
import external.sdk.pendo.io.mozilla.javascript.Undefined;
import java.util.HashMap;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes9.dex */
public class Timers {
    private int lastId = 0;
    private final HashMap<Integer, Timeout> timers = new HashMap<>();
    private final PriorityQueue<Timeout> timerQueue = new PriorityQueue<>();

    /* JADX INFO: Access modifiers changed from: private */
    static final class Timeout implements Comparable<Timeout> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        long expiration;
        Function func;
        Object[] funcArgs;
        int id;

        private Timeout() {
            this.funcArgs = ScriptRuntime.emptyArgs;
        }

        @Override // java.lang.Comparable
        public int compareTo(Timeout timeout) {
            return Long.compare(this.expiration, timeout.expiration);
        }

        public boolean equals(Object obj) {
            try {
                return this.expiration == ((Timeout) obj).expiration;
            } catch (ClassCastException unused) {
            }
        }

        public int hashCode() {
            return (int) this.expiration;
        }
    }

    private Object clearTimeout(Object[] objArr) {
        if (objArr.length == 0) {
            throw ScriptRuntime.typeError("Expected function parameter");
        }
        Timeout timeoutRemove = this.timers.remove(Integer.valueOf(ScriptRuntime.toInt32(objArr[0])));
        if (timeoutRemove != null) {
            this.timerQueue.remove(timeoutRemove);
        }
        return Undefined.instance;
    }

    private boolean executeNext(final Context context, final Scriptable scriptable) throws InterruptedException {
        final Timeout timeoutPeek = this.timerQueue.peek();
        if (timeoutPeek == null) {
            return false;
        }
        long jCurrentTimeMillis = timeoutPeek.expiration - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            Thread.sleep(jCurrentTimeMillis);
        }
        this.timerQueue.remove();
        this.timers.remove(Integer.valueOf(timeoutPeek.id));
        context.enqueueMicrotask(new Runnable() { // from class: external.sdk.pendo.io.mozilla.javascript.tools.shell.Timers$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Timers.Timeout timeout = timeoutPeek;
                Context context2 = context;
                Scriptable scriptable2 = scriptable;
                timeout.func.call(context2, scriptable2, scriptable2, timeout.funcArgs);
            }
        });
        return true;
    }

    private Object setTimeout(Object[] objArr) {
        if (objArr.length == 0) {
            throw ScriptRuntime.typeError("Expected function parameter");
        }
        if (!(objArr[0] instanceof Function)) {
            throw ScriptRuntime.typeError("Expected first argument to be a function");
        }
        int i = this.lastId + 1;
        this.lastId = i;
        Timeout timeout = new Timeout();
        timeout.id = i;
        timeout.func = (Function) objArr[0];
        timeout.expiration = System.currentTimeMillis() + ((long) (objArr.length > 1 ? ScriptRuntime.toInt32(objArr[1]) : 0));
        if (objArr.length > 2) {
            int length = objArr.length - 2;
            Object[] objArr2 = new Object[length];
            timeout.funcArgs = objArr2;
            System.arraycopy(objArr, 2, objArr2, 0, length);
        }
        this.timers.put(Integer.valueOf(i), timeout);
        this.timerQueue.add(timeout);
        return Integer.valueOf(i);
    }

    public void install(Scriptable scriptable) {
        ScriptableObject.defineProperty(scriptable, "setTimeout", new LambdaFunction(scriptable, "setTimeout", 1, new Callable() { // from class: external.sdk.pendo.io.mozilla.javascript.tools.shell.Timers$$ExternalSyntheticLambda1
            @Override // external.sdk.pendo.io.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                return this.f$0.m11846x7b795c5d(context, scriptable2, scriptable3, objArr);
            }
        }), 2);
        ScriptableObject.defineProperty(scriptable, "clearTimeout", new LambdaFunction(scriptable, "clearTimeout", 1, new Callable() { // from class: external.sdk.pendo.io.mozilla.javascript.tools.shell.Timers$$ExternalSyntheticLambda2
            @Override // external.sdk.pendo.io.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                return this.f$0.m11847x35eefcde(context, scriptable2, scriptable3, objArr);
            }
        }), 2);
    }

    /* JADX INFO: renamed from: lambda$install$0$external-sdk-pendo-io-mozilla-javascript-tools-shell-Timers, reason: not valid java name */
    /* synthetic */ Object m11846x7b795c5d(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return setTimeout(objArr);
    }

    /* JADX INFO: renamed from: lambda$install$1$external-sdk-pendo-io-mozilla-javascript-tools-shell-Timers, reason: not valid java name */
    /* synthetic */ Object m11847x35eefcde(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return clearTimeout(objArr);
    }

    public void runAllTimers(Context context, Scriptable scriptable) {
        do {
            context.processMicrotasks();
        } while (executeNext(context, scriptable));
        context.processMicrotasks();
    }
}
