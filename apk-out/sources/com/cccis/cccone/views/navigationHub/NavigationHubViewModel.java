package com.cccis.cccone.views.navigationHub;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.RepairFacilityReferenceData;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import com.cccis.framework.core.android.objectModel.BaseModel;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationHubViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/navigationHub/NavigationHubViewModel;", "Lcom/cccis/framework/core/android/objectModel/BaseModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "carwiseUrl", "", "getCarwiseUrl", "()Ljava/lang/String;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NavigationHubViewModel extends BaseModel {
    public static final int $stable = 8;
    private final AppViewModel appViewModel;
    private final ReferenceDataService referenceDataService;

    @Inject
    public NavigationHubViewModel(AppViewModel appViewModel, ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.appViewModel = appViewModel;
        this.referenceDataService = referenceDataService;
    }

    public final String getCarwiseUrl() {
        final RepairFacility selectedRepairFacility = this.appViewModel.getSelectedRepairFacility();
        Intrinsics.checkNotNull(selectedRepairFacility);
        RepairFacilityReferenceData repairFacilityReferenceData = (RepairFacilityReferenceData) CollectionUtil.single(this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_REPAIR_FACILITIES, true), new Predicate() { // from class: com.cccis.cccone.views.navigationHub.NavigationHubViewModel$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return NavigationHubViewModel._get_carwiseUrl_$lambda$0(selectedRepairFacility, (RepairFacilityReferenceData) obj);
            }
        });
        if ((repairFacilityReferenceData != null ? repairFacilityReferenceData.carwiseShopUrl : null) == null) {
            return "https://www.carwise.com";
        }
        String str = repairFacilityReferenceData.carwiseShopUrl;
        Intrinsics.checkNotNull(str);
        return str;
    }

    static final boolean _get_carwiseUrl_$lambda$0(RepairFacility repairFacility, RepairFacilityReferenceData repairFacilityReferenceData) {
        return repairFacility.id == repairFacilityReferenceData.repairFacilityID;
    }
}
