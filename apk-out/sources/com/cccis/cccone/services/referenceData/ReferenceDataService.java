package com.cccis.cccone.services.referenceData;

import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ReferenceDataService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH¦@¢\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\r0\f\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "", "cachedReferenceData", "Lcom/cccis/cccone/domainobjects/ReferenceData;", "getCachedReferenceData", "()Lcom/cccis/cccone/domainobjects/ReferenceData;", "getAllReferenceDataAsync", "repairerId", "", "repairFacilityID", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemList", "", "T", "referenceDataType", "Lcom/cccis/cccone/domainobjects/ReferenceDataType;", "activeOnly", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReferenceDataService {
    Object getAllReferenceDataAsync(int i, int i2, Continuation<? super ReferenceData> continuation);

    ReferenceData getCachedReferenceData();

    /* JADX INFO: renamed from: getItemList */
    <T> List<T> mo10966getItemList(ReferenceDataType referenceDataType, boolean activeOnly);
}
