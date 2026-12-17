package com.cccis.cccone.app.pendo;

import com.cccis.cccone.xrfmobile.core.pendo.PendoSessionData;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidPendoService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H&J*\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "", "configurePendo", "", "key", "", "startPendoSession", "Lcom/cccis/cccone/xrfmobile/core/pendo/PendoSessionData;", "restartPendoSession", "track", "eventName", "properties", "", "trackPage", "pageId", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IAndroidPendoService {
    void configurePendo(String key);

    PendoSessionData restartPendoSession();

    PendoSessionData startPendoSession();

    void track(String eventName, Map<String, ? extends Object> properties);

    void trackPage(String pageId);

    /* JADX INFO: compiled from: AndroidPendoService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void track$default(IAndroidPendoService iAndroidPendoService, String str, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: track");
        }
        if ((i & 2) != 0) {
            map = null;
        }
        iAndroidPendoService.track(str, map);
    }
}
