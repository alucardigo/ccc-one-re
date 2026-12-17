package sdk.pendo.io.n6;

import sdk.pendo.io.logging.PendoLogger;

/* JADX INFO: loaded from: classes10.dex */
public final class c implements sdk.pendo.io.a5.a.InterfaceC0222a {
    @Override // sdk.pendo.io.a5.a.InterfaceC0222a
    public void call(Object... objArr) {
        PendoLogger.d("SocketIO device got: captureModeScreenRecieved", new Object[0]);
        sdk.pendo.io.o6.a.d().a(sdk.pendo.io.o6.a.d.EVENT_CAPTURE_MODE_SCREEN_RECEIVED, new Object[0]);
    }
}
