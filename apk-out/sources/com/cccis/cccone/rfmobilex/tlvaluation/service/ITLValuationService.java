package com.cccis.cccone.rfmobilex.tlvaluation.service;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetConditionsResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetRefurbsResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetConditionsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SetRefurbsRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SubmitTotalLossValuationResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOffice;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TLValuationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001fH¦@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\"H¦@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u0004\u0018\u00010%H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(H¦@¢\u0006\u0002\u0010)¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "", "getValuationOffices", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOffice;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequest;", "workfileId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SubmitTotalLossValuationResponse;", "officeId", "", "companyCode", "(JLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationRequestStatus", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationRequestStatusResponse;", "vrNumber", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRefurbishments", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetRefurbsResponse;", "setRefurbishments", "", "request", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetRefurbsRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetRefurbsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConditions", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetConditionsResponse;", "setConditions", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetConditionsRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SetConditionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setValuationData", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationData", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationResponse;", "saveSession", "overrideLock", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITLValuationService {
    Object getConditions(Continuation<? super GetConditionsResponse> continuation);

    Object getRefurbishments(Continuation<? super GetRefurbsResponse> continuation);

    Object getValuationData(Continuation<? super ValuationResponse> continuation);

    Object getValuationOffices(Continuation<? super List<ValuationOffice>> continuation);

    Object getValuationRequest(long j, Continuation<? super TLValuationRequest> continuation);

    Object getValuationRequestStatus(String str, Continuation<? super GetValuationRequestStatusResponse> continuation);

    Object saveSession(boolean z, Continuation<? super Unit> continuation);

    Object setConditions(SetConditionsRequest setConditionsRequest, Continuation<? super Unit> continuation);

    Object setRefurbishments(SetRefurbsRequest setRefurbsRequest, Continuation<? super Unit> continuation);

    Object setValuationData(ValuationRequest valuationRequest, Continuation<? super Unit> continuation);

    Object submitValuationRequest(long j, String str, String str2, Continuation<? super SubmitTotalLossValuationResponse> continuation);
}
