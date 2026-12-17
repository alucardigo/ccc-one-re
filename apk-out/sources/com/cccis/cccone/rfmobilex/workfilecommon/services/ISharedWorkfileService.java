package com.cccis.cccone.rfmobilex.workfilecommon.services;

import com.cccis.cccone.domainObjects.eaas.contact.InsuranceContact;
import com.cccis.cccone.domainObjects.eaas.contact.StandardContact;
import com.cccis.cccone.rfmobilex.workfilecommon.domainObjects.GetContactsResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: SharedWorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/workfilecommon/services/ISharedWorkfileService;", "", "getContacts", "Lcom/cccis/cccone/rfmobilex/workfilecommon/domainObjects/GetContactsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setOtherContact", "", "contact", "Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;", "(Lcom/cccis/cccone/domainObjects/eaas/contact/StandardContact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInsuranceContact", "insuranceContact", "Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;", "(Lcom/cccis/cccone/domainObjects/eaas/contact/InsuranceContact;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWorkfile", "workfileCommon"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISharedWorkfileService {
    Object getContacts(Continuation<? super GetContactsResponse> continuation);

    Object saveWorkfile(Continuation<? super Unit> continuation);

    Object setInsuranceContact(InsuranceContact insuranceContact, Continuation<? super Unit> continuation);

    Object setOtherContact(StandardContact standardContact, Continuation<? super Unit> continuation);
}
