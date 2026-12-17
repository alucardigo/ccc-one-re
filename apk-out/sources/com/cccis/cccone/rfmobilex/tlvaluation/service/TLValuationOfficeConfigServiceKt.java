package com.cccis.cccone.rfmobilex.tlvaluation.service;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.RequirementType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossConditionType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossGenericConditionDescriptionType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossPrePostTaxType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossUserProfile;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.estimating.EstimatingTotalLossConditionCommentsType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TLValuationOfficeConfigService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"toTotalLossUserProfile", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "companyCode", "", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationOfficeConfigServiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final TotalLossUserProfile toTotalLossUserProfile(TotalLossIdResponse totalLossIdResponse, String str) {
        String totalLossId = totalLossIdResponse.getTotalLossId();
        String officeShortName = totalLossIdResponse.getOfficeShortName();
        TotalLossCalculationTaxType.Companion companion = TotalLossCalculationTaxType.INSTANCE;
        String taxCalcType = totalLossIdResponse.getTaxCalcType();
        if (taxCalcType == null) {
            taxCalcType = "";
        }
        TotalLossCalculationTaxType totalLossCalculationTaxTypeFromCode = companion.fromCode(taxCalcType);
        EstimatingTotalLossConditionCommentsType estimatingTotalLossConditionCommentsTypeFromValue$tlvaluation = EstimatingTotalLossConditionCommentsType.INSTANCE.fromValue$tlvaluation(totalLossIdResponse.getConditionCommentFlag().name());
        Boolean conditionDescFlag = totalLossIdResponse.getConditionDescFlag();
        return new TotalLossUserProfile(totalLossId, str, officeShortName, (TotalLossConditionType) null, false, (short) 0, false, (String) null, (String) null, estimatingTotalLossConditionCommentsTypeFromValue$tlvaluation, false, false, false, false, false, false, false, false, false, (String) null, false, false, false, (TotalLossPrePostTaxType) null, false, (RequirementType) null, false, 0, false, (String) null, (String) null, 0, false, conditionDescFlag != null ? conditionDescFlag.booleanValue() : false, false, (TotalLossGenericConditionDescriptionType) null, false, (String) null, (String) null, false, false, false, false, 0, false, 0, false, false, totalLossCalculationTaxTypeFromCode, -520, 65533, (DefaultConstructorMarker) null);
    }
}
