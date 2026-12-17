package com.cccis.cccone.services.workfile;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkfileSearchService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "", "searchAsync", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "repairFacilityId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedSearchResults", "getCachedSearchResultWithId", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "workfileId", "", "updateCachedSearchResultWithIdAndVehicle", "", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileSearchService {
    WorkfileSearchResult getCachedSearchResultWithId(int repairFacilityId, long workfileId);

    WorkfileSearchResults getCachedSearchResults(int repairFacilityId);

    Object searchAsync(int i, Continuation<? super WorkfileSearchResults> continuation) throws CCCBusinessLogicException;

    void updateCachedSearchResultWithIdAndVehicle(int repairFacilityId, long workfileId, Vehicle vehicle);
}
