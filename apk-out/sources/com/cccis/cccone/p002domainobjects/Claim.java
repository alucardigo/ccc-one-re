package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;

/* JADX INFO: compiled from: Claim.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010)\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b*\u0010%\"\u0004\b+\u0010'R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lcom/cccis/cccone/domainobjects/Claim;", "", "<init>", "()V", "claimNumber", "", "getClaimNumber", "()Ljava/lang/String;", "setClaimNumber", "(Ljava/lang/String;)V", "claimTypeId", "Lcom/cccis/cccone/domainobjects/ClaimType;", "getClaimTypeId", "()Lcom/cccis/cccone/domainobjects/ClaimType;", "setClaimTypeId", "(Lcom/cccis/cccone/domainobjects/ClaimType;)V", "insuranceCompany", "Lcom/cccis/cccone/domainobjects/InsuranceCompany;", "getInsuranceCompany", "()Lcom/cccis/cccone/domainobjects/InsuranceCompany;", "setInsuranceCompany", "(Lcom/cccis/cccone/domainobjects/InsuranceCompany;)V", "payer", "Lcom/cccis/cccone/domainobjects/RepairOrderPayerType;", "getPayer", "()Lcom/cccis/cccone/domainobjects/RepairOrderPayerType;", "setPayer", "(Lcom/cccis/cccone/domainobjects/RepairOrderPayerType;)V", "deductibleType", "Lcom/cccis/cccone/domainobjects/InsuranceDeductibleType;", "getDeductibleType", "()Lcom/cccis/cccone/domainobjects/InsuranceDeductibleType;", "setDeductibleType", "(Lcom/cccis/cccone/domainobjects/InsuranceDeductibleType;)V", "deductibleAmount", "", "getDeductibleAmount", "()Ljava/lang/Double;", "setDeductibleAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "deductiblePercent", "getDeductiblePercent", "setDeductiblePercent", "loss", "Lcom/cccis/cccone/domainobjects/WorkfileInsuranceLoss;", "getLoss", "()Lcom/cccis/cccone/domainobjects/WorkfileInsuranceLoss;", "setLoss", "(Lcom/cccis/cccone/domainobjects/WorkfileInsuranceLoss;)V", "workfileOrigin", "Lcom/cccis/cccone/domainobjects/WorkfileOrigin;", "getWorkfileOrigin", "()Lcom/cccis/cccone/domainobjects/WorkfileOrigin;", "setWorkfileOrigin", "(Lcom/cccis/cccone/domainobjects/WorkfileOrigin;)V", "assignmentType", "Lcom/cccis/cccone/domainobjects/AssignmentType;", "getAssignmentType", "()Lcom/cccis/cccone/domainobjects/AssignmentType;", "setAssignmentType", "(Lcom/cccis/cccone/domainobjects/AssignmentType;)V", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Claim {
    private AssignmentType assignmentType;
    private String claimNumber;
    private ClaimType claimTypeId;
    private Double deductibleAmount;
    private Double deductiblePercent;
    private InsuranceDeductibleType deductibleType;
    private InsuranceCompany insuranceCompany;
    private WorkfileInsuranceLoss loss;
    private RepairOrderPayerType payer;
    private WorkfileOrigin workfileOrigin;

    public final String getClaimNumber() {
        return this.claimNumber;
    }

    public final void setClaimNumber(String str) {
        this.claimNumber = str;
    }

    public final ClaimType getClaimTypeId() {
        return this.claimTypeId;
    }

    public final void setClaimTypeId(ClaimType claimType) {
        this.claimTypeId = claimType;
    }

    public final InsuranceCompany getInsuranceCompany() {
        return this.insuranceCompany;
    }

    public final void setInsuranceCompany(InsuranceCompany insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
    }

    public final RepairOrderPayerType getPayer() {
        return this.payer;
    }

    public final void setPayer(RepairOrderPayerType repairOrderPayerType) {
        this.payer = repairOrderPayerType;
    }

    public final InsuranceDeductibleType getDeductibleType() {
        return this.deductibleType;
    }

    public final void setDeductibleType(InsuranceDeductibleType insuranceDeductibleType) {
        this.deductibleType = insuranceDeductibleType;
    }

    public final Double getDeductibleAmount() {
        return this.deductibleAmount;
    }

    public final void setDeductibleAmount(Double d) {
        this.deductibleAmount = d;
    }

    public final Double getDeductiblePercent() {
        return this.deductiblePercent;
    }

    public final void setDeductiblePercent(Double d) {
        this.deductiblePercent = d;
    }

    public final WorkfileInsuranceLoss getLoss() {
        return this.loss;
    }

    public final void setLoss(WorkfileInsuranceLoss workfileInsuranceLoss) {
        this.loss = workfileInsuranceLoss;
    }

    public final WorkfileOrigin getWorkfileOrigin() {
        return this.workfileOrigin;
    }

    public final void setWorkfileOrigin(WorkfileOrigin workfileOrigin) {
        this.workfileOrigin = workfileOrigin;
    }

    public final AssignmentType getAssignmentType() {
        return this.assignmentType;
    }

    public final void setAssignmentType(AssignmentType assignmentType) {
        this.assignmentType = assignmentType;
    }
}
