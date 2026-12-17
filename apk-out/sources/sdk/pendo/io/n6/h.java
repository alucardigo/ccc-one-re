package sdk.pendo.io.n6;

import java.util.Arrays;
import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
public final class h implements sdk.pendo.io.a5.a.InterfaceC0222a {
    @Override // sdk.pendo.io.a5.a.InterfaceC0222a
    public void call(Object... objArr) {
        StringBuilder sb = new StringBuilder("SocketIO device got error: ");
        sb.append(objArr != null ? Arrays.toString(objArr) : "");
        PendoLogger.d(sb.toString(), new Object[0]);
        Object obj = objArr != null ? objArr[0] : null;
        if (obj != null) {
            sdk.pendo.io.w7.a.a.b(obj.toString());
        }
        sdk.pendo.io.p6.b.a(objArr);
    }
}
