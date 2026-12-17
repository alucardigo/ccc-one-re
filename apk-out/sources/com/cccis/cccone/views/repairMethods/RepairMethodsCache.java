package com.cccis.cccone.views.repairMethods;

import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.caching.MemoryCache;
import com.cccis.framework.core.common.caching.MemoryCacheItem;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RepairMethodsCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0006J\u0006\u0010\u0011\u001a\u00020\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/repairMethods/RepairMethodsCache;", "", "<init>", "()V", UserMetadata.KEYDATA_FILENAME, "", "", "cache", "Lcom/cccis/framework/core/common/caching/MemoryCache;", "Lcom/cccis/framework/core/common/caching/MemoryCacheItem;", "setVehicleId", "", "vehicleId", "cccRefId", "getVehicleId", "removeVehicleId", "", "clearAll", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RepairMethodsCache {
    public static final int $stable = 8;
    private final List<String> keys = new ArrayList();
    private final MemoryCache<String, MemoryCacheItem<String>> cache = new MemoryCache<>();

    public final void setVehicleId(String vehicleId, String cccRefId) {
        Intrinsics.checkNotNullParameter(vehicleId, "vehicleId");
        Intrinsics.checkNotNullParameter(cccRefId, "cccRefId");
        if (!this.keys.contains(cccRefId)) {
            this.keys.add(cccRefId);
        }
        this.cache.put(cccRefId, vehicleId);
    }

    public final String getVehicleId(String cccRefId) {
        Intrinsics.checkNotNullParameter(cccRefId, "cccRefId");
        return this.cache.get2(String.class, cccRefId);
    }

    public final boolean removeVehicleId(String cccRefId) {
        Intrinsics.checkNotNullParameter(cccRefId, "cccRefId");
        if (!this.keys.contains(cccRefId)) {
            this.keys.remove(cccRefId);
        }
        return this.cache.remove(cccRefId);
    }

    public final void clearAll() {
        Iterator<T> it = this.keys.iterator();
        while (it.hasNext()) {
            this.cache.remove((String) it.next());
        }
        this.keys.clear();
        Tracer.traceDebugC("RepairMethods", "Cleared all cached vehicleId's", new Object[0]);
    }
}
