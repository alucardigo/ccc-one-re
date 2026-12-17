package com.cccis.cccone.xrfmobile.services.error;

import kotlin.Metadata;

/* JADX INFO: compiled from: ICrashlyticsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H&J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/error/ICrashlyticsService;", "", "record", "", "ex", "log", "message", "", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ICrashlyticsService {
    void log(String message);

    void record(Object ex);
}
