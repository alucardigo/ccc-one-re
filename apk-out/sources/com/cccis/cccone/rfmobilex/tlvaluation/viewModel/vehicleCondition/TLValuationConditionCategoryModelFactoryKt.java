package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ECACategoryVO;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.ConditionRatingConfig;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRating;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TLValuationConditionCategoryModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0012\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003*\u00020\tH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"overallECATypeCode", "", "getRatingDescription", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;", "ratingType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRating;", "getRatingsConfig", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/ConditionRatingConfig;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationConditionCategoryModelFactoryKt {
    public static final String overallECATypeCode = "OA";

    /* JADX INFO: compiled from: TLValuationConditionCategoryModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VehicleConditionRating.values().length];
            try {
                iArr[VehicleConditionRating.Rating0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VehicleConditionRating.Rating1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VehicleConditionRating.Rating2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VehicleConditionRating.Rating3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<String> getRatingDescription(ECACategoryVO eCACategoryVO, VehicleConditionRating vehicleConditionRating) {
        String topRatingDescription;
        List listSplit$default;
        int i = WhenMappings.$EnumSwitchMapping$0[vehicleConditionRating.ordinal()];
        if (i == 1) {
            topRatingDescription = eCACategoryVO.getTopRatingDescription();
        } else if (i == 2) {
            topRatingDescription = eCACategoryVO.getSecondRatingDescription();
        } else if (i == 3) {
            topRatingDescription = eCACategoryVO.getThirdRatingDescription();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            topRatingDescription = eCACategoryVO.getWorstRatingDescription();
        }
        if (topRatingDescription == null || (listSplit$default = StringsKt.split$default((CharSequence) topRatingDescription, new String[]{"."}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ConditionRatingConfig> getRatingsConfig(SearchConditionsDetailResponse searchConditionsDetailResponse) {
        ConditionRatingConfig conditionRatingConfig;
        ConditionRatingConfig conditionRatingConfig2;
        ConditionRatingConfig conditionRatingConfig3;
        ConditionRatingConfig[] conditionRatingConfigArr = new ConditionRatingConfig[4];
        ConditionRatingConfig conditionRatingConfig4 = null;
        if (searchConditionsDetailResponse.getWorstRatingDisplayCode() == null || searchConditionsDetailResponse.getWorstRatingDisplayName() == null) {
            conditionRatingConfig = null;
        } else {
            conditionRatingConfig = new ConditionRatingConfig(VehicleConditionRating.Rating3, searchConditionsDetailResponse.getWorstRatingDisplayName(), searchConditionsDetailResponse.getWorstRatingDisplayCode());
        }
        conditionRatingConfigArr[0] = conditionRatingConfig;
        if (searchConditionsDetailResponse.getThirdRatingDisplayCode() == null || searchConditionsDetailResponse.getThirdRatingDisplayName() == null) {
            conditionRatingConfig2 = null;
        } else {
            conditionRatingConfig2 = new ConditionRatingConfig(VehicleConditionRating.Rating2, searchConditionsDetailResponse.getThirdRatingDisplayName(), searchConditionsDetailResponse.getThirdRatingDisplayCode());
        }
        conditionRatingConfigArr[1] = conditionRatingConfig2;
        if (searchConditionsDetailResponse.getSecondRatingDisplayCode() == null || searchConditionsDetailResponse.getSecondRatingDisplayName() == null) {
            conditionRatingConfig3 = null;
        } else {
            conditionRatingConfig3 = new ConditionRatingConfig(VehicleConditionRating.Rating1, searchConditionsDetailResponse.getSecondRatingDisplayName(), searchConditionsDetailResponse.getSecondRatingDisplayCode());
        }
        conditionRatingConfigArr[2] = conditionRatingConfig3;
        if (searchConditionsDetailResponse.getTopRatingDisplayCode() != null && searchConditionsDetailResponse.getTopRatingDisplayName() != null) {
            conditionRatingConfig4 = new ConditionRatingConfig(VehicleConditionRating.Rating0, searchConditionsDetailResponse.getTopRatingDisplayName(), searchConditionsDetailResponse.getTopRatingDisplayCode());
        }
        conditionRatingConfigArr[3] = conditionRatingConfig4;
        return CollectionsKt.listOfNotNull((Object[]) conditionRatingConfigArr);
    }
}
