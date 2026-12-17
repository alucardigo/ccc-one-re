package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.claim.Claim;
import com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceDeductibleType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.RepairOrderPayerType;
import com.cccis.cccone.domainObjects.rfcloud.workfile.WorkfileContact;
import com.cccis.cccone.p002domainobjects.AssignmentType;
import com.cccis.cccone.p002domainobjects.ClaimType;
import com.cccis.cccone.p002domainobjects.InsuranceCompany;
import com.cccis.cccone.p002domainobjects.WorkfileInsuranceLoss;
import com.cccis.cccone.p002domainobjects.WorkfileOrigin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Claim+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"toSharedClaim", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/Claim;", "Lcom/cccis/cccone/domainobjects/Claim;", "adjusterContact", "Lcom/cccis/cccone/domainObjects/rfcloud/workfile/WorkfileContact;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class Claim_ExtKt {
    public static /* synthetic */ Claim toSharedClaim$default(com.cccis.cccone.p002domainobjects.Claim claim, WorkfileContact workfileContact, int i, Object obj) {
        if ((i & 1) != 0) {
            workfileContact = null;
        }
        return toSharedClaim(claim, workfileContact);
    }

    public static final Claim toSharedClaim(com.cccis.cccone.p002domainobjects.Claim claim, WorkfileContact workfileContact) {
        Intrinsics.checkNotNullParameter(claim, "<this>");
        ClaimType claimTypeId = claim.getClaimTypeId();
        if (claimTypeId != null) {
            com.cccis.cccone.domainObjects.rfcloud.claim.ClaimType claimTypeFromRawValue = com.cccis.cccone.domainObjects.rfcloud.claim.ClaimType.INSTANCE.fromRawValue(claimTypeId.getValue().intValue());
            if (claimTypeFromRawValue != null) {
                RepairOrderPayerType.Companion companion = RepairOrderPayerType.INSTANCE;
                com.cccis.cccone.p002domainobjects.RepairOrderPayerType payer = claim.getPayer();
                RepairOrderPayerType repairOrderPayerTypeFromRawValue = companion.fromRawValue(payer != null ? payer.getValue() : null);
                InsuranceDeductibleType.Companion companion2 = InsuranceDeductibleType.INSTANCE;
                com.cccis.cccone.p002domainobjects.InsuranceDeductibleType deductibleType = claim.getDeductibleType();
                InsuranceDeductibleType insuranceDeductibleTypeFromRawValue = companion2.fromRawValue(deductibleType != null ? deductibleType.getValue() : null);
                WorkfileOrigin workfileOrigin = claim.getWorkfileOrigin();
                if (workfileOrigin != null) {
                    com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileOrigin workfileOriginFromRawValue = com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileOrigin.INSTANCE.fromRawValue(workfileOrigin.getValue().intValue());
                    if (workfileOriginFromRawValue != null) {
                        AssignmentType assignmentType = claim.getAssignmentType();
                        if (assignmentType != null) {
                            com.cccis.cccone.domainObjects.eaas.assignment.AssignmentType assignmentTypeFromRawValue = com.cccis.cccone.domainObjects.eaas.assignment.AssignmentType.INSTANCE.fromRawValue(assignmentType.getValue().intValue());
                            if (assignmentTypeFromRawValue != null) {
                                String claimNumber = claim.getClaimNumber();
                                InsuranceCompany insuranceCompany = claim.getInsuranceCompany();
                                com.cccis.cccone.domainObjects.rfcloud.claim.InsuranceCompany sharedInsuranceCompany = insuranceCompany != null ? InsuranceCompany_ExtKt.toSharedInsuranceCompany(insuranceCompany) : null;
                                WorkfileInsuranceLoss loss = claim.getLoss();
                                return new Claim(claimNumber, claimTypeFromRawValue, sharedInsuranceCompany, repairOrderPayerTypeFromRawValue, workfileContact, insuranceDeductibleTypeFromRawValue, claim.getDeductibleAmount(), claim.getDeductiblePercent(), loss != null ? WorkfileInsuranceLoss_ExtKt.toSharedWorkfileInsuranceLoss(loss) : null, assignmentTypeFromRawValue, workfileOriginFromRawValue);
                            }
                        }
                        throw new IllegalArgumentException("Invalid assignment type");
                    }
                }
                throw new IllegalArgumentException("Invalid workfile origin");
            }
        }
        throw new IllegalArgumentException("Invalid claim type");
    }
}
