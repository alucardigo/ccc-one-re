package com.cccis.cccone.services.referenceData;

import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReferenceDataService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u00020\t\"\n\b\u0000\u0010\u000f*\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/services/referenceData/MockReferenceDataService;", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "()V", "cachedReferenceData", "Lcom/cccis/cccone/domainobjects/ReferenceData;", "getCachedReferenceData", "()Lcom/cccis/cccone/domainobjects/ReferenceData;", "getAllReferenceDataAsync", "", "repairerId", "", "repairFacilityID", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getItemList", "T", "", "referenceDataType", "Lcom/cccis/cccone/domainobjects/ReferenceDataType;", "activeOnly", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockReferenceDataService implements ReferenceDataService {
    public static final int $stable = 8;
    private final ReferenceData cachedReferenceData;

    @Override // com.cccis.cccone.services.referenceData.ReferenceDataService
    /* JADX INFO: renamed from: getItemList, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ List mo10966getItemList(ReferenceDataType referenceDataType, boolean z) {
        return (List) getItemList(referenceDataType, z);
    }

    @Override // com.cccis.cccone.services.referenceData.ReferenceDataService
    public ReferenceData getCachedReferenceData() {
        return this.cachedReferenceData;
    }

    @Override // com.cccis.cccone.services.referenceData.ReferenceDataService
    public Object getAllReferenceDataAsync(int i, int i2, Continuation<?> continuation) {
        throw new NotImplementedError(null, 1, null);
    }

    public <T> Void getItemList(ReferenceDataType referenceDataType, boolean activeOnly) {
        Intrinsics.checkNotNullParameter(referenceDataType, "referenceDataType");
        throw new NotImplementedError(null, 1, null);
    }
}
