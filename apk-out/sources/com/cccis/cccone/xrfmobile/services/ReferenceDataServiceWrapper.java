package com.cccis.cccone.xrfmobile.services;

import com.cccis.cccone.domainObjects.rfcloud.repairer.PartAccount;
import com.cccis.cccone.domainObjects.rfcloud.vendor.Vendor;
import com.cccis.cccone.p002domainobjects.ReferenceData;
import com.cccis.cccone.p002domainobjects.ReferenceDataEntry;
import com.cccis.cccone.p002domainobjects.referenceData.VendorReferenceData;
import com.cccis.cccone.p002domainobjects.repairer.RFAppPartAccount;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReferenceDataServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/ReferenceDataServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/common/services/ISharedReferenceDataService;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "getVendors", "", "Lcom/cccis/cccone/domainObjects/rfcloud/vendor/Vendor;", "electronicEnabledOnly", "", "repairFacilityId", "", "(ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartAccounts", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ReferenceDataServiceWrapper implements ISharedReferenceDataService {
    public static final int $stable = 8;
    private final ReferenceDataService referenceDataService;

    public ReferenceDataServiceWrapper(ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.referenceDataService = referenceDataService;
    }

    @Override // com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService
    public Object getVendors(boolean z, int i, Continuation<? super List<Vendor>> continuation) {
        ReferenceDataEntry<VendorReferenceData> referenceDataEntry;
        ArrayList<VendorReferenceData> arrayList;
        ReferenceData cachedReferenceData = this.referenceDataService.getCachedReferenceData();
        if (cachedReferenceData == null || (referenceDataEntry = cachedReferenceData.vendors) == null || (arrayList = referenceDataEntry.items) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (z ? ((VendorReferenceData) obj).getAllowElectronicOrdering() : true) {
                arrayList2.add(obj);
            }
        }
        ArrayList<VendorReferenceData> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (VendorReferenceData vendorReferenceData : arrayList3) {
            Intrinsics.checkNotNull(vendorReferenceData);
            arrayList4.add(ReferenceDataServiceWrapperKt.toVendor(vendorReferenceData));
        }
        return arrayList4;
    }

    @Override // com.cccis.cccone.xrfmobile.common.services.ISharedReferenceDataService
    public Object getPartAccounts(Continuation<? super List<PartAccount>> continuation) {
        ReferenceDataEntry<RFAppPartAccount> referenceDataEntry;
        ArrayList<RFAppPartAccount> arrayList;
        ReferenceData cachedReferenceData = this.referenceDataService.getCachedReferenceData();
        if (cachedReferenceData == null || (referenceDataEntry = cachedReferenceData.partAccounts) == null || (arrayList = referenceDataEntry.items) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((RFAppPartAccount) obj).isActive()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<RFAppPartAccount> arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (RFAppPartAccount rFAppPartAccount : arrayList3) {
            Intrinsics.checkNotNull(rFAppPartAccount);
            arrayList4.add(ReferenceDataServiceWrapperKt.toPartAccount(rFAppPartAccount));
        }
        return arrayList4;
    }
}
