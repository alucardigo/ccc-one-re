package com.cccis.cccone.services.clientFeature;

import com.cccis.cccone.p002domainobjects.ClientFeature;
import com.cccis.cccone.p002domainobjects.ReferenceDataType;
import com.cccis.cccone.services.referenceData.ReferenceDataService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ClientFeatureService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/services/clientFeature/ClientFeatureService;", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "referenceDataService", "Lcom/cccis/cccone/services/referenceData/ReferenceDataService;", "<init>", "(Lcom/cccis/cccone/services/referenceData/ReferenceDataService;)V", "isClientFeatureEnabled", "", "featureCode", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClientFeatureService implements IClientFeatureService {
    public static final int $stable = 8;
    private final ReferenceDataService referenceDataService;

    @Inject
    public ClientFeatureService(ReferenceDataService referenceDataService) {
        Intrinsics.checkNotNullParameter(referenceDataService, "referenceDataService");
        this.referenceDataService = referenceDataService;
    }

    @Override // com.cccis.cccone.services.clientFeature.IClientFeatureService
    public boolean isClientFeatureEnabled(String featureCode) {
        Intrinsics.checkNotNullParameter(featureCode, "featureCode");
        List listMo10966getItemList = this.referenceDataService.mo10966getItemList(ReferenceDataType.REFERENCE_DATA_TYPE_CLIENT_FEATURE, true);
        if ((listMo10966getItemList instanceof Collection) && listMo10966getItemList.isEmpty()) {
            return false;
        }
        Iterator it = listMo10966getItemList.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals(((ClientFeature) it.next()).getClientFeatureGuid(), featureCode, true)) {
                return true;
            }
        }
        return false;
    }
}
