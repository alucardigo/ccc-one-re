package com.cccis.cccone.p002domainobjects.payroll;

import com.cccis.cccone.p002domainobjects.RepairFacility;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GetPaysheetByIdResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00066"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/GetPaysheetByIdResponse;", "", "updateResult", "", "workerWagePayType", "paysheet", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "payPeriodTimestamp", "Ljava/math/BigInteger;", "payPeriodAmount", "", "payPeriodStatus", "repairFacility", "Lcom/cccis/cccone/domainobjects/RepairFacility;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;Ljava/math/BigInteger;DLjava/lang/String;Lcom/cccis/cccone/domainobjects/RepairFacility;)V", "getUpdateResult", "()Ljava/lang/String;", "setUpdateResult", "(Ljava/lang/String;)V", "getWorkerWagePayType", "setWorkerWagePayType", "getPaysheet", "()Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;", "setPaysheet", "(Lcom/cccis/cccone/domainobjects/payroll/PaysheetBase;)V", "getPayPeriodTimestamp", "()Ljava/math/BigInteger;", "setPayPeriodTimestamp", "(Ljava/math/BigInteger;)V", "getPayPeriodAmount", "()D", "setPayPeriodAmount", "(D)V", "getPayPeriodStatus", "setPayPeriodStatus", "getRepairFacility", "()Lcom/cccis/cccone/domainobjects/RepairFacility;", "setRepairFacility", "(Lcom/cccis/cccone/domainobjects/RepairFacility;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GetPaysheetByIdResponse {
    private double payPeriodAmount;
    private String payPeriodStatus;
    private BigInteger payPeriodTimestamp;
    private PaysheetBase paysheet;
    private RepairFacility repairFacility;
    private String updateResult;
    private String workerWagePayType;

    public static /* synthetic */ GetPaysheetByIdResponse copy$default(GetPaysheetByIdResponse getPaysheetByIdResponse, String str, String str2, PaysheetBase paysheetBase, BigInteger bigInteger, double d, String str3, RepairFacility repairFacility, int i, Object obj) {
        if ((i & 1) != 0) {
            str = getPaysheetByIdResponse.updateResult;
        }
        if ((i & 2) != 0) {
            str2 = getPaysheetByIdResponse.workerWagePayType;
        }
        if ((i & 4) != 0) {
            paysheetBase = getPaysheetByIdResponse.paysheet;
        }
        if ((i & 8) != 0) {
            bigInteger = getPaysheetByIdResponse.payPeriodTimestamp;
        }
        if ((i & 16) != 0) {
            d = getPaysheetByIdResponse.payPeriodAmount;
        }
        if ((i & 32) != 0) {
            str3 = getPaysheetByIdResponse.payPeriodStatus;
        }
        if ((i & 64) != 0) {
            repairFacility = getPaysheetByIdResponse.repairFacility;
        }
        double d2 = d;
        PaysheetBase paysheetBase2 = paysheetBase;
        BigInteger bigInteger2 = bigInteger;
        return getPaysheetByIdResponse.copy(str, str2, paysheetBase2, bigInteger2, d2, str3, repairFacility);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUpdateResult() {
        return this.updateResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWorkerWagePayType() {
        return this.workerWagePayType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaysheetBase getPaysheet() {
        return this.paysheet;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BigInteger getPayPeriodTimestamp() {
        return this.payPeriodTimestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getPayPeriodAmount() {
        return this.payPeriodAmount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayPeriodStatus() {
        return this.payPeriodStatus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }

    public final GetPaysheetByIdResponse copy(String updateResult, String workerWagePayType, PaysheetBase paysheet, BigInteger payPeriodTimestamp, double payPeriodAmount, String payPeriodStatus, RepairFacility repairFacility) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        Intrinsics.checkNotNullParameter(workerWagePayType, "workerWagePayType");
        Intrinsics.checkNotNullParameter(paysheet, "paysheet");
        Intrinsics.checkNotNullParameter(payPeriodTimestamp, "payPeriodTimestamp");
        Intrinsics.checkNotNullParameter(payPeriodStatus, "payPeriodStatus");
        return new GetPaysheetByIdResponse(updateResult, workerWagePayType, paysheet, payPeriodTimestamp, payPeriodAmount, payPeriodStatus, repairFacility);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetPaysheetByIdResponse)) {
            return false;
        }
        GetPaysheetByIdResponse getPaysheetByIdResponse = (GetPaysheetByIdResponse) other;
        return Intrinsics.areEqual(this.updateResult, getPaysheetByIdResponse.updateResult) && Intrinsics.areEqual(this.workerWagePayType, getPaysheetByIdResponse.workerWagePayType) && Intrinsics.areEqual(this.paysheet, getPaysheetByIdResponse.paysheet) && Intrinsics.areEqual(this.payPeriodTimestamp, getPaysheetByIdResponse.payPeriodTimestamp) && Double.compare(this.payPeriodAmount, getPaysheetByIdResponse.payPeriodAmount) == 0 && Intrinsics.areEqual(this.payPeriodStatus, getPaysheetByIdResponse.payPeriodStatus) && Intrinsics.areEqual(this.repairFacility, getPaysheetByIdResponse.repairFacility);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.updateResult.hashCode() * 31) + this.workerWagePayType.hashCode()) * 31) + this.paysheet.hashCode()) * 31) + this.payPeriodTimestamp.hashCode()) * 31) + Double.hashCode(this.payPeriodAmount)) * 31) + this.payPeriodStatus.hashCode()) * 31;
        RepairFacility repairFacility = this.repairFacility;
        return iHashCode + (repairFacility == null ? 0 : repairFacility.hashCode());
    }

    public String toString() {
        return "GetPaysheetByIdResponse(updateResult=" + this.updateResult + ", workerWagePayType=" + this.workerWagePayType + ", paysheet=" + this.paysheet + ", payPeriodTimestamp=" + this.payPeriodTimestamp + ", payPeriodAmount=" + this.payPeriodAmount + ", payPeriodStatus=" + this.payPeriodStatus + ", repairFacility=" + this.repairFacility + ")";
    }

    public GetPaysheetByIdResponse(String updateResult, String workerWagePayType, PaysheetBase paysheet, BigInteger payPeriodTimestamp, double d, String payPeriodStatus, RepairFacility repairFacility) {
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        Intrinsics.checkNotNullParameter(workerWagePayType, "workerWagePayType");
        Intrinsics.checkNotNullParameter(paysheet, "paysheet");
        Intrinsics.checkNotNullParameter(payPeriodTimestamp, "payPeriodTimestamp");
        Intrinsics.checkNotNullParameter(payPeriodStatus, "payPeriodStatus");
        this.updateResult = updateResult;
        this.workerWagePayType = workerWagePayType;
        this.paysheet = paysheet;
        this.payPeriodTimestamp = payPeriodTimestamp;
        this.payPeriodAmount = d;
        this.payPeriodStatus = payPeriodStatus;
        this.repairFacility = repairFacility;
    }

    public final String getUpdateResult() {
        return this.updateResult;
    }

    public final void setUpdateResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.updateResult = str;
    }

    public final String getWorkerWagePayType() {
        return this.workerWagePayType;
    }

    public final void setWorkerWagePayType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.workerWagePayType = str;
    }

    public final PaysheetBase getPaysheet() {
        return this.paysheet;
    }

    public final void setPaysheet(PaysheetBase paysheetBase) {
        Intrinsics.checkNotNullParameter(paysheetBase, "<set-?>");
        this.paysheet = paysheetBase;
    }

    public final BigInteger getPayPeriodTimestamp() {
        return this.payPeriodTimestamp;
    }

    public final void setPayPeriodTimestamp(BigInteger bigInteger) {
        Intrinsics.checkNotNullParameter(bigInteger, "<set-?>");
        this.payPeriodTimestamp = bigInteger;
    }

    public final double getPayPeriodAmount() {
        return this.payPeriodAmount;
    }

    public final void setPayPeriodAmount(double d) {
        this.payPeriodAmount = d;
    }

    public final String getPayPeriodStatus() {
        return this.payPeriodStatus;
    }

    public final void setPayPeriodStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.payPeriodStatus = str;
    }

    public final RepairFacility getRepairFacility() {
        return this.repairFacility;
    }

    public final void setRepairFacility(RepairFacility repairFacility) {
        this.repairFacility = repairFacility;
    }
}
