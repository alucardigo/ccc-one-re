package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.services.crashlytics.FabricCrashlyticsAdapter;
import com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashlyticsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/CrashlyticsService;", "Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "crashlyticsAdapter", "Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;", "<init>", "(Lcom/cccis/cccone/services/crashlytics/FabricCrashlyticsAdapter;)V", "record", "", "ex", "", "log", "message", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CrashlyticsService implements ICrashlyticsService {
    public static final int $stable = 8;
    private final FabricCrashlyticsAdapter crashlyticsAdapter;

    public CrashlyticsService(FabricCrashlyticsAdapter crashlyticsAdapter) {
        Intrinsics.checkNotNullParameter(crashlyticsAdapter, "crashlyticsAdapter");
        this.crashlyticsAdapter = crashlyticsAdapter;
    }

    @Override // com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService
    public void record(Object ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (ex instanceof Throwable) {
            this.crashlyticsAdapter.logError((Throwable) ex);
        }
    }

    @Override // com.cccis.cccone.xrfmobile.services.error.ICrashlyticsService
    public void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.crashlyticsAdapter.logMessage(message);
    }
}
