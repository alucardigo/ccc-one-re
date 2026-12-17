package com.cccis.cccone.p002domainobjects.payroll;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaysheetTeamItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JJ\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010-\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0006HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006/"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetTeamItem;", "", "id", "", "teamId", "teamName", "", "teamPayTotalAmount", "", "teamAssignmentItems", "", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetTeamAssignmentItem;", "<init>", "(Ljava/lang/Integer;ILjava/lang/String;DLjava/util/List;)V", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTeamId", "()I", "setTeamId", "(I)V", "getTeamName", "()Ljava/lang/String;", "setTeamName", "(Ljava/lang/String;)V", "getTeamPayTotalAmount", "()D", "setTeamPayTotalAmount", "(D)V", "getTeamAssignmentItems", "()Ljava/util/List;", "setTeamAssignmentItems", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;ILjava/lang/String;DLjava/util/List;)Lcom/cccis/cccone/domainobjects/payroll/PaysheetTeamItem;", "equals", "", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaysheetTeamItem {
    private Integer id;
    private List<PaysheetTeamAssignmentItem> teamAssignmentItems;
    private int teamId;
    private String teamName;
    private double teamPayTotalAmount;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaysheetTeamItem copy$default(PaysheetTeamItem paysheetTeamItem, Integer num, int i, String str, double d, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = paysheetTeamItem.id;
        }
        if ((i2 & 2) != 0) {
            i = paysheetTeamItem.teamId;
        }
        if ((i2 & 4) != 0) {
            str = paysheetTeamItem.teamName;
        }
        if ((i2 & 8) != 0) {
            d = paysheetTeamItem.teamPayTotalAmount;
        }
        if ((i2 & 16) != 0) {
            list = paysheetTeamItem.teamAssignmentItems;
        }
        List list2 = list;
        String str2 = str;
        return paysheetTeamItem.copy(num, i, str2, d, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTeamId() {
        return this.teamId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTeamName() {
        return this.teamName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTeamPayTotalAmount() {
        return this.teamPayTotalAmount;
    }

    public final List<PaysheetTeamAssignmentItem> component5() {
        return this.teamAssignmentItems;
    }

    public final PaysheetTeamItem copy(Integer id, int teamId, String teamName, double teamPayTotalAmount, List<PaysheetTeamAssignmentItem> teamAssignmentItems) {
        Intrinsics.checkNotNullParameter(teamName, "teamName");
        return new PaysheetTeamItem(id, teamId, teamName, teamPayTotalAmount, teamAssignmentItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaysheetTeamItem)) {
            return false;
        }
        PaysheetTeamItem paysheetTeamItem = (PaysheetTeamItem) other;
        return Intrinsics.areEqual(this.id, paysheetTeamItem.id) && this.teamId == paysheetTeamItem.teamId && Intrinsics.areEqual(this.teamName, paysheetTeamItem.teamName) && Double.compare(this.teamPayTotalAmount, paysheetTeamItem.teamPayTotalAmount) == 0 && Intrinsics.areEqual(this.teamAssignmentItems, paysheetTeamItem.teamAssignmentItems);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((((((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.teamId)) * 31) + this.teamName.hashCode()) * 31) + Double.hashCode(this.teamPayTotalAmount)) * 31;
        List<PaysheetTeamAssignmentItem> list = this.teamAssignmentItems;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "PaysheetTeamItem(id=" + this.id + ", teamId=" + this.teamId + ", teamName=" + this.teamName + ", teamPayTotalAmount=" + this.teamPayTotalAmount + ", teamAssignmentItems=" + this.teamAssignmentItems + ")";
    }

    public PaysheetTeamItem(Integer num, int i, String teamName, double d, List<PaysheetTeamAssignmentItem> list) {
        Intrinsics.checkNotNullParameter(teamName, "teamName");
        this.id = num;
        this.teamId = i;
        this.teamName = teamName;
        this.teamPayTotalAmount = d;
        this.teamAssignmentItems = list;
    }

    public final Integer getId() {
        return this.id;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final int getTeamId() {
        return this.teamId;
    }

    public final void setTeamId(int i) {
        this.teamId = i;
    }

    public final String getTeamName() {
        return this.teamName;
    }

    public final void setTeamName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teamName = str;
    }

    public final double getTeamPayTotalAmount() {
        return this.teamPayTotalAmount;
    }

    public final void setTeamPayTotalAmount(double d) {
        this.teamPayTotalAmount = d;
    }

    public final List<PaysheetTeamAssignmentItem> getTeamAssignmentItems() {
        return this.teamAssignmentItems;
    }

    public final void setTeamAssignmentItems(List<PaysheetTeamAssignmentItem> list) {
        this.teamAssignmentItems = list;
    }
}
