package com.cccis.cccone.rfmobilex.workfilecommon.services;

import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.MandatoryFieldsResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: WorkfileValidationService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/services/IWorkfileValidationService;", "", "getMandatoryFields", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cachedResponse", "getCachedResponse", "()Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/MandatoryFieldsResponse;", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IWorkfileValidationService {
    MandatoryFieldsResponse getCachedResponse();

    Object getMandatoryFields(Continuation<? super MandatoryFieldsResponse> continuation);
}
