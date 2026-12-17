package sdk.pendo.io.l5;

import io.ktor.sse.ServerSentEventKt;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
public class f implements e {
    @Override // sdk.pendo.io.l5.e
    public void a(String str, Throwable th) {
        PendoLogger.d("ERROR " + b.class.getName() + ServerSentEventKt.SPACE + str, new Object[0]);
    }

    @Override // sdk.pendo.io.l5.e
    public void a(String str, Object... objArr) {
        PendoLogger.i("INFO " + b.class.getName() + ServerSentEventKt.SPACE + String.format(str, objArr), new Object[0]);
    }
}
