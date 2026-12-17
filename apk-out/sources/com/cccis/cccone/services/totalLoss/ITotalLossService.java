package com.cccis.cccone.services.totalLoss;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.RFAppPredictionVehicleInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ITotalLossService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/totalLoss/ITotalLossService;", "", "predictTotalLoss", "", "roId", "", "companyCode", "", "claimNumber", "attachmentList", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITotalLossService {
    Object predictTotalLoss(int i, String str, String str2, List<WorkFileAttachment> list, RFAppPredictionVehicleInfo rFAppPredictionVehicleInfo, Continuation<? super Unit> continuation);
}
