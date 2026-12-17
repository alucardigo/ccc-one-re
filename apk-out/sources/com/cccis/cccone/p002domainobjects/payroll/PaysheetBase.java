package com.cccis.cccone.p002domainobjects.payroll;

import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b?\u0018\u00002\u00020\u0001Bá\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u0017\u001a\u00020\u0013\u0012\u0006\u0010\u0018\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001b\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001b\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001b\u0012\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001b\u0012\u0006\u0010%\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00105\"\u0004\b9\u00107R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010-\"\u0004\b?\u0010/R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010@\"\u0004\bA\u0010BR\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010@\"\u0004\bC\u0010BR\u001a\u0010\u0011\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010@\"\u0004\bD\u0010BR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010\u0014\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010HR\u001a\u0010\u0015\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010F\"\u0004\bL\u0010HR\u001a\u0010\u0016\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010F\"\u0004\bN\u0010HR\u001a\u0010\u0017\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010F\"\u0004\bP\u0010HR\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010F\"\u0004\bR\u0010HR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010-\"\u0004\bT\u0010/R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010V\"\u0004\bZ\u0010XR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010V\"\u0004\b\\\u0010XR \u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010V\"\u0004\b^\u0010XR\"\u0010#\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010V\"\u0004\b`\u0010XR\u001a\u0010%\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010F\"\u0004\bb\u0010H¨\u0006c"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "", "id", "", "paysheetType", "", "payPeriodId", "", "payPeriodStartDate", "Ljava/util/Date;", "payPeriodEndDate", "abstractWorker", "Lcom/cccis/cccone/domainobjects/payroll/AbstractWorker;", "wagePayType", "isCurrent", "", "isAllocationUsed", "isApproved", "guaranteeAmount", "", "bonusAmount", "advanceAmount", "salaryPerPayPeriodAmount", "guaranteeActualPayAmount", "paysheetTotalAmount", "payPeriodType", "assignmentItems", "", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetAssignmentItem;", "paysheetOtherPays", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetOtherPay;", "teamItems", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetTeamItem;", "timecardItems", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetTimeCardItem;", "timecards", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetModernTimecardItem;", "totalFlatRateHours", "<init>", "(JLjava/lang/String;ILjava/util/Date;Ljava/util/Date;Lcom/cccis/cccone/domainobjects/payroll/AbstractWorker;Ljava/lang/String;ZZZDDDDDDLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;D)V", "getId", "()J", "setId", "(J)V", "getPaysheetType", "()Ljava/lang/String;", "setPaysheetType", "(Ljava/lang/String;)V", "getPayPeriodId", "()I", "setPayPeriodId", "(I)V", "getPayPeriodStartDate", "()Ljava/util/Date;", "setPayPeriodStartDate", "(Ljava/util/Date;)V", "getPayPeriodEndDate", "setPayPeriodEndDate", "getAbstractWorker", "()Lcom/cccis/cccone/domainobjects/payroll/AbstractWorker;", "setAbstractWorker", "(Lcom/cccis/cccone/domainobjects/payroll/AbstractWorker;)V", "getWagePayType", "setWagePayType", "()Z", "setCurrent", "(Z)V", "setAllocationUsed", "setApproved", "getGuaranteeAmount", "()D", "setGuaranteeAmount", "(D)V", "getBonusAmount", "setBonusAmount", "getAdvanceAmount", "setAdvanceAmount", "getSalaryPerPayPeriodAmount", "setSalaryPerPayPeriodAmount", "getGuaranteeActualPayAmount", "setGuaranteeActualPayAmount", "getPaysheetTotalAmount", "setPaysheetTotalAmount", "getPayPeriodType", "setPayPeriodType", "getAssignmentItems", "()Ljava/util/List;", "setAssignmentItems", "(Ljava/util/List;)V", "getPaysheetOtherPays", "setPaysheetOtherPays", "getTeamItems", "setTeamItems", "getTimecardItems", "setTimecardItems", "getTimecards", "setTimecards", "getTotalFlatRateHours", "setTotalFlatRateHours", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PaysheetBase {
    private AbstractWorker abstractWorker;
    private double advanceAmount;
    private List<PaysheetAssignmentItem> assignmentItems;
    private double bonusAmount;
    private double guaranteeActualPayAmount;
    private double guaranteeAmount;
    private long id;
    private boolean isAllocationUsed;
    private boolean isApproved;
    private boolean isCurrent;
    private Date payPeriodEndDate;
    private int payPeriodId;
    private Date payPeriodStartDate;
    private String payPeriodType;
    private List<PaysheetOtherPay> paysheetOtherPays;
    private double paysheetTotalAmount;

    @SerializedName("$type")
    private String paysheetType;
    private double salaryPerPayPeriodAmount;
    private List<PaysheetTeamItem> teamItems;
    private List<PaysheetTimeCardItem> timecardItems;
    private List<PaysheetModernTimecardItem> timecards;
    private double totalFlatRateHours;
    private String wagePayType;

    public PaysheetBase(long j, String paysheetType, int i, Date payPeriodStartDate, Date payPeriodEndDate, AbstractWorker abstractWorker, String wagePayType, boolean z, boolean z2, boolean z3, double d, double d2, double d3, double d4, double d5, double d6, String payPeriodType, List<PaysheetAssignmentItem> assignmentItems, List<PaysheetOtherPay> list, List<PaysheetTeamItem> teamItems, List<PaysheetTimeCardItem> timecardItems, List<PaysheetModernTimecardItem> list2, double d7) {
        Intrinsics.checkNotNullParameter(paysheetType, "paysheetType");
        Intrinsics.checkNotNullParameter(payPeriodStartDate, "payPeriodStartDate");
        Intrinsics.checkNotNullParameter(payPeriodEndDate, "payPeriodEndDate");
        Intrinsics.checkNotNullParameter(abstractWorker, "abstractWorker");
        Intrinsics.checkNotNullParameter(wagePayType, "wagePayType");
        Intrinsics.checkNotNullParameter(payPeriodType, "payPeriodType");
        Intrinsics.checkNotNullParameter(assignmentItems, "assignmentItems");
        Intrinsics.checkNotNullParameter(teamItems, "teamItems");
        Intrinsics.checkNotNullParameter(timecardItems, "timecardItems");
        this.id = j;
        this.paysheetType = paysheetType;
        this.payPeriodId = i;
        this.payPeriodStartDate = payPeriodStartDate;
        this.payPeriodEndDate = payPeriodEndDate;
        this.abstractWorker = abstractWorker;
        this.wagePayType = wagePayType;
        this.isCurrent = z;
        this.isAllocationUsed = z2;
        this.isApproved = z3;
        this.guaranteeAmount = d;
        this.bonusAmount = d2;
        this.advanceAmount = d3;
        this.salaryPerPayPeriodAmount = d4;
        this.guaranteeActualPayAmount = d5;
        this.paysheetTotalAmount = d6;
        this.payPeriodType = payPeriodType;
        this.assignmentItems = assignmentItems;
        this.paysheetOtherPays = list;
        this.teamItems = teamItems;
        this.timecardItems = timecardItems;
        this.timecards = list2;
        this.totalFlatRateHours = d7;
    }

    public final long getId() {
        return this.id;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final String getPaysheetType() {
        return this.paysheetType;
    }

    public final void setPaysheetType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.paysheetType = str;
    }

    public final int getPayPeriodId() {
        return this.payPeriodId;
    }

    public final void setPayPeriodId(int i) {
        this.payPeriodId = i;
    }

    public final Date getPayPeriodStartDate() {
        return this.payPeriodStartDate;
    }

    public final void setPayPeriodStartDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.payPeriodStartDate = date;
    }

    public final Date getPayPeriodEndDate() {
        return this.payPeriodEndDate;
    }

    public final void setPayPeriodEndDate(Date date) {
        Intrinsics.checkNotNullParameter(date, "<set-?>");
        this.payPeriodEndDate = date;
    }

    public final AbstractWorker getAbstractWorker() {
        return this.abstractWorker;
    }

    public final void setAbstractWorker(AbstractWorker abstractWorker) {
        Intrinsics.checkNotNullParameter(abstractWorker, "<set-?>");
        this.abstractWorker = abstractWorker;
    }

    public final String getWagePayType() {
        return this.wagePayType;
    }

    public final void setWagePayType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.wagePayType = str;
    }

    /* JADX INFO: renamed from: isCurrent, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    public final void setCurrent(boolean z) {
        this.isCurrent = z;
    }

    /* JADX INFO: renamed from: isAllocationUsed, reason: from getter */
    public final boolean getIsAllocationUsed() {
        return this.isAllocationUsed;
    }

    public final void setAllocationUsed(boolean z) {
        this.isAllocationUsed = z;
    }

    /* JADX INFO: renamed from: isApproved, reason: from getter */
    public final boolean getIsApproved() {
        return this.isApproved;
    }

    public final void setApproved(boolean z) {
        this.isApproved = z;
    }

    public final double getGuaranteeAmount() {
        return this.guaranteeAmount;
    }

    public final void setGuaranteeAmount(double d) {
        this.guaranteeAmount = d;
    }

    public final double getBonusAmount() {
        return this.bonusAmount;
    }

    public final void setBonusAmount(double d) {
        this.bonusAmount = d;
    }

    public final double getAdvanceAmount() {
        return this.advanceAmount;
    }

    public final void setAdvanceAmount(double d) {
        this.advanceAmount = d;
    }

    public final double getSalaryPerPayPeriodAmount() {
        return this.salaryPerPayPeriodAmount;
    }

    public final void setSalaryPerPayPeriodAmount(double d) {
        this.salaryPerPayPeriodAmount = d;
    }

    public final double getGuaranteeActualPayAmount() {
        return this.guaranteeActualPayAmount;
    }

    public final void setGuaranteeActualPayAmount(double d) {
        this.guaranteeActualPayAmount = d;
    }

    public final double getPaysheetTotalAmount() {
        return this.paysheetTotalAmount;
    }

    public final void setPaysheetTotalAmount(double d) {
        this.paysheetTotalAmount = d;
    }

    public final String getPayPeriodType() {
        return this.payPeriodType;
    }

    public final void setPayPeriodType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payPeriodType = str;
    }

    public final List<PaysheetAssignmentItem> getAssignmentItems() {
        return this.assignmentItems;
    }

    public final void setAssignmentItems(List<PaysheetAssignmentItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.assignmentItems = list;
    }

    public final List<PaysheetOtherPay> getPaysheetOtherPays() {
        return this.paysheetOtherPays;
    }

    public final void setPaysheetOtherPays(List<PaysheetOtherPay> list) {
        this.paysheetOtherPays = list;
    }

    public final List<PaysheetTeamItem> getTeamItems() {
        return this.teamItems;
    }

    public final void setTeamItems(List<PaysheetTeamItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.teamItems = list;
    }

    public final List<PaysheetTimeCardItem> getTimecardItems() {
        return this.timecardItems;
    }

    public final void setTimecardItems(List<PaysheetTimeCardItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timecardItems = list;
    }

    public final List<PaysheetModernTimecardItem> getTimecards() {
        return this.timecards;
    }

    public final void setTimecards(List<PaysheetModernTimecardItem> list) {
        this.timecards = list;
    }

    public final double getTotalFlatRateHours() {
        return this.totalFlatRateHours;
    }

    public final void setTotalFlatRateHours(double d) {
        this.totalFlatRateHours = d;
    }
}
