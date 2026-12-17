package com.cccis.cccone.xrfmobile.common.services;

import com.cccis.cccone.domainObjects.rfcloud.repairer.PartAccount;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ISharedReferenceDataService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "", "getVendors", "", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "electronicEnabledOnly", "", "repairFacilityId", "", "(ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartAccounts", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ISharedReferenceDataService {
    Object getPartAccounts(Continuation<? super List<PartAccount>> continuation) throws Exception;

    Object getVendors(boolean z, int i, Continuation<? super List<Vendor>> continuation) throws Exception;
}
