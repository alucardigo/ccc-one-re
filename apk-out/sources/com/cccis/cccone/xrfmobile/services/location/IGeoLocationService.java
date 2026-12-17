package com.cccis.cccone.xrfmobile.services.location;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IGeoLocationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0004¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "", "getPermissionStatus", "Lcom/cccis/cccone/xrfmobile/services/location/LocationPermissionStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestLocationPermission", "getCurrentLocation", "Lcom/cccis/cccone/xrfmobile/services/location/GeoCoordinates;", "services"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IGeoLocationService {
    Object getCurrentLocation(Continuation<? super GeoCoordinates> continuation) throws Exception;

    Object getPermissionStatus(Continuation<? super LocationPermissionStatus> continuation);

    Object requestLocationPermission(Continuation<? super LocationPermissionStatus> continuation) throws Exception;
}
