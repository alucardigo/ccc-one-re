package com.cccis.cccone.rfmobilex.tlvaluation.service;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationProfilesResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOfficeConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TLValuationOfficeConfigService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u001e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationOfficeConfigService;", "", "getCurrentConfig", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeConfig;", "onCurrentValuationOfficeChanged", "valuationOfficeId", "", "workfileId", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValuationOfficeProfiles", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/GetValuationProfilesResponse;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConditionSettings", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "request", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITLValuationOfficeConfigService {
    Object getConditionSettings(SearchConditionsDetailRequest searchConditionsDetailRequest, Continuation<? super SearchConditionsDetailResponse> continuation);

    ValuationOfficeConfig getCurrentConfig();

    Object getValuationOfficeProfiles(long j, Continuation<? super GetValuationProfilesResponse> continuation);

    Object onCurrentValuationOfficeChanged(String str, long j, Continuation<? super ValuationOfficeConfig> continuation);
}
