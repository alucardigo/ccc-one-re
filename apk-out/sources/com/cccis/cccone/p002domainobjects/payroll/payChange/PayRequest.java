package com.cccis.cccone.p002domainobjects.payroll.payChange;

import com.cccis.cccone.p002domainobjects.payroll.LaborAccount;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\\\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\tHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006*"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "", "payRequestId", "", "payRequestType", "", "payRequestStatus", "repairOrderId", "laborAccountId", "", "repairOrderNumber", "laborAccountName", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getPayRequestId", "()J", "getPayRequestType", "()Ljava/lang/String;", "getPayRequestStatus", "getRepairOrderId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLaborAccountId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRepairOrderNumber", "getLaborAccountName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "equals", "", "other", "hashCode", "toString", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PayRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer laborAccountId;
    private final String laborAccountName;
    private final long payRequestId;
    private final String payRequestStatus;
    private final String payRequestType;
    private final Long repairOrderId;
    private final String repairOrderNumber;

    public static /* synthetic */ PayRequest copy$default(PayRequest payRequest, long j, String str, String str2, Long l, Integer num, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = payRequest.payRequestId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = payRequest.payRequestType;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = payRequest.payRequestStatus;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            l = payRequest.repairOrderId;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            num = payRequest.laborAccountId;
        }
        return payRequest.copy(j2, str5, str6, l2, num, (i & 32) != 0 ? payRequest.repairOrderNumber : str3, (i & 64) != 0 ? payRequest.laborAccountName : str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getPayRequestId() {
        return this.payRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayRequestType() {
        return this.payRequestType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayRequestStatus() {
        return this.payRequestStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getRepairOrderId() {
        return this.repairOrderId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLaborAccountId() {
        return this.laborAccountId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    public final PayRequest copy(long payRequestId, String payRequestType, String payRequestStatus, Long repairOrderId, Integer laborAccountId, String repairOrderNumber, String laborAccountName) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(payRequestStatus, "payRequestStatus");
        return new PayRequest(payRequestId, payRequestType, payRequestStatus, repairOrderId, laborAccountId, repairOrderNumber, laborAccountName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayRequest)) {
            return false;
        }
        PayRequest payRequest = (PayRequest) other;
        return this.payRequestId == payRequest.payRequestId && Intrinsics.areEqual(this.payRequestType, payRequest.payRequestType) && Intrinsics.areEqual(this.payRequestStatus, payRequest.payRequestStatus) && Intrinsics.areEqual(this.repairOrderId, payRequest.repairOrderId) && Intrinsics.areEqual(this.laborAccountId, payRequest.laborAccountId) && Intrinsics.areEqual(this.repairOrderNumber, payRequest.repairOrderNumber) && Intrinsics.areEqual(this.laborAccountName, payRequest.laborAccountName);
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.payRequestId) * 31) + this.payRequestType.hashCode()) * 31) + this.payRequestStatus.hashCode()) * 31;
        Long l = this.repairOrderId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.laborAccountId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.repairOrderNumber;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.laborAccountName;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PayRequest(payRequestId=" + this.payRequestId + ", payRequestType=" + this.payRequestType + ", payRequestStatus=" + this.payRequestStatus + ", repairOrderId=" + this.repairOrderId + ", laborAccountId=" + this.laborAccountId + ", repairOrderNumber=" + this.repairOrderNumber + ", laborAccountName=" + this.laborAccountName + ")";
    }

    public PayRequest(long j, String payRequestType, String payRequestStatus, Long l, Integer num, String str, String str2) {
        Intrinsics.checkNotNullParameter(payRequestType, "payRequestType");
        Intrinsics.checkNotNullParameter(payRequestStatus, "payRequestStatus");
        this.payRequestId = j;
        this.payRequestType = payRequestType;
        this.payRequestStatus = payRequestStatus;
        this.repairOrderId = l;
        this.laborAccountId = num;
        this.repairOrderNumber = str;
        this.laborAccountName = str2;
    }

    public final long getPayRequestId() {
        return this.payRequestId;
    }

    public final String getPayRequestType() {
        return this.payRequestType;
    }

    public final String getPayRequestStatus() {
        return this.payRequestStatus;
    }

    public final Long getRepairOrderId() {
        return this.repairOrderId;
    }

    public final Integer getLaborAccountId() {
        return this.laborAccountId;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getLaborAccountName() {
        return this.laborAccountName;
    }

    /* JADX INFO: compiled from: PayRequest.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest$Companion;", "", "<init>", "()V", "create", "Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "payRequestId", "", "requestType", "", "roId", "roNumber", "laborAccount", "Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "(JLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;)Lcom/cccis/cccone/domainobjects/payroll/payChange/PayRequest;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ PayRequest create$default(Companion companion, long j, String str, Long l, String str2, LaborAccount laborAccount, int i, Object obj) {
            if ((i & 4) != 0) {
                l = null;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            if ((i & 16) != 0) {
                laborAccount = null;
            }
            return companion.create(j, str, l, str2, laborAccount);
        }

        public final PayRequest create(long payRequestId, String requestType, Long roId, String roNumber, LaborAccount laborAccount) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            return new PayRequest(payRequestId, requestType, "Pending", roId, laborAccount != null ? Integer.valueOf(laborAccount.getId()) : null, roNumber, laborAccount != null ? laborAccount.getName() : null);
        }
    }
}
