package com.cccis.cccone.views.workFile.areas.estimate;

import androidx.lifecycle.LiveData;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.services.workfile.EstimateResult;
import com.cccis.cccone.services.workfile.IEstimateController;
import com.cccis.cccone.views.workFile.areas.estimate.lines.EstimateLineViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: EstimateViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010*\u001a\u00020+H¦@¢\u0006\u0002\u0010,R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0012\u0010\u001b\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0012\u0010\u001c\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0012\u0010\u001d\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0005R\u0012\u0010\u001f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0005R\u001a\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\"X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001e\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\"X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010%¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/estimate/IEstimateViewModel;", "", "totalPartsAmount", "", "getTotalPartsAmount", "()Ljava/lang/String;", "totalLaborAmount", "getTotalLaborAmount", "totalMaterialAmount", "getTotalMaterialAmount", "totalOtherAmount", "getTotalOtherAmount", "totalCustomerPayAmount", "getTotalCustomerPayAmount", "totalInsurancePaysAmount", "getTotalInsurancePaysAmount", "grandTotal", "getGrandTotal", "estimateVersion", "getEstimateVersion", "estimateController", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "getEstimateController", "()Lcom/cccis/cccone/services/workfile/IEstimateController;", "isNoEstimateViewVisible", "", "()Z", "isGrandTotalsVisible", "isSwipeIndicatorVisible", "noEstimateText", "getNoEstimateText", "noEstimateSubText", "getNoEstimateSubText", "estimate", "Landroidx/lifecycle/LiveData;", "Lcom/cccis/cccone/domainobjects/Estimate;", "getEstimate", "()Landroidx/lifecycle/LiveData;", "lines", "", "Lcom/cccis/cccone/views/workFile/areas/estimate/lines/EstimateLineViewModel;", "getLines", "getEstimateAsync", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEstimateViewModel {
    LiveData<Estimate> getEstimate();

    Object getEstimateAsync(Continuation<? super EstimateResult> continuation);

    IEstimateController getEstimateController();

    String getEstimateVersion();

    String getGrandTotal();

    LiveData<List<EstimateLineViewModel>> getLines();

    String getNoEstimateSubText();

    String getNoEstimateText();

    String getTotalCustomerPayAmount();

    String getTotalInsurancePaysAmount();

    String getTotalLaborAmount();

    String getTotalMaterialAmount();

    String getTotalOtherAmount();

    String getTotalPartsAmount();

    boolean isGrandTotalsVisible();

    boolean isNoEstimateViewVisible();

    boolean isSwipeIndicatorVisible();
}
