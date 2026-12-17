package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.xrfmobile.core.pendo.IPendoService;
import com.cccis.cccone.xrfmobile.core.pendo.PendoSessionData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PendoServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J(\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/PendoServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/core/pendo/IPendoService;", "wrappedValue", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "<init>", "(Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "configurePendo", "", "key", "", "startPendoSession", "Lcom/cccis/cccone/xrfmobile/core/pendo/PendoSessionData;", "restartPendoSession", "track", "eventName", "properties", "", "", "trackPage", "pageId", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PendoServiceWrapper implements IPendoService {
    public static final int $stable = 8;
    private final IAndroidPendoService wrappedValue;

    public PendoServiceWrapper(IAndroidPendoService wrappedValue) {
        Intrinsics.checkNotNullParameter(wrappedValue, "wrappedValue");
        this.wrappedValue = wrappedValue;
    }

    @Override // com.cccis.cccone.xrfmobile.core.pendo.IPendoService
    public void configurePendo(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.wrappedValue.configurePendo(key);
    }

    @Override // com.cccis.cccone.xrfmobile.core.pendo.IPendoService
    public PendoSessionData startPendoSession() {
        return this.wrappedValue.startPendoSession();
    }

    @Override // com.cccis.cccone.xrfmobile.core.pendo.IPendoService
    public PendoSessionData restartPendoSession() {
        return this.wrappedValue.restartPendoSession();
    }

    @Override // com.cccis.cccone.xrfmobile.core.pendo.IPendoService
    public void track(String eventName, Map<String, ? extends Object> properties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.wrappedValue.track(eventName, properties);
    }

    @Override // com.cccis.cccone.xrfmobile.core.pendo.IPendoService
    public void trackPage(String pageId) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.wrappedValue.trackPage(pageId);
    }
}
