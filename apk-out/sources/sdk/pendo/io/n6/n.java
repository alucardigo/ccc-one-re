package sdk.pendo.io.n6;

import java.util.Arrays;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
public final class n implements sdk.pendo.io.a5.a.InterfaceC0222a {
    @Override // sdk.pendo.io.a5.a.InterfaceC0222a
    public void call(Object... objArr) {
        StringBuilder sb = new StringBuilder("SocketIO device got terminate: ");
        sb.append(objArr != null ? Arrays.toString(objArr) : "args is null");
        PendoLogger.d(sb.toString(), new Object[0]);
        sdk.pendo.io.k6.a.a.f();
    }
}
