package com.cccis.cccone.views.logs;

import com.cccis.framework.ui.services.ApplicationInactivityService;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/logs/ApplicationInactivityServiceImpl;", "Lcom/cccis/framework/ui/services/ApplicationInactivityService;", "<init>", "()V", "onUserInteraction", "", "setInactiveTimeout", "timeoutMillis", "", "registerInactivityListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/framework/ui/services/ApplicationInactivityService$Listener;", "unregisterInactivityListener", "enable", "disable", "handleTimeout", "didUserTimeout", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ApplicationInactivityServiceImpl implements ApplicationInactivityService {
    public static final int $stable = 0;

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public boolean didUserTimeout() {
        return false;
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void disable() {
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void enable() {
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void handleTimeout() {
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void onUserInteraction() {
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void registerInactivityListener(ApplicationInactivityService.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void setInactiveTimeout(long timeoutMillis) {
    }

    @Override // com.cccis.framework.ui.services.ApplicationInactivityService
    public void unregisterInactivityListener(ApplicationInactivityService.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
