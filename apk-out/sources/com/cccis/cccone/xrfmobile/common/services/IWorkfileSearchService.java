package com.cccis.cccone.xrfmobile.common.services;

import com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IWorkfileSearchService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/services/IWorkfileSearchService;", "", FirebaseAnalytics.Event.SEARCH, "", "Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "repairFacilityId", "", "useCache", "", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileSearchService {
    Object search(int i, boolean z, Continuation<? super List<WorkfileSearchResult>> continuation) throws Exception;
}
