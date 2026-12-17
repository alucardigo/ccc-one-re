package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaborAccount.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u0081\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0014\u0010?\u001a\u00020\u00072\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010A\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010B\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u001c\"\u0004\b%\u0010\u001eR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0019\"\u0004\b+\u0010\u001bR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0019\"\u0004\b1\u0010\u001b¨\u0006C"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/LaborAccount;", "", "id", "", "name", "", "isActive", "", "sequence", "accountType", "accountTypeDefinitionName", "isCustom", "grossProfitGoalPercent", "", "getTypeName", "fullName", "accountDefinitionId", "laborType", "<init>", "(ILjava/lang/String;ZILjava/lang/String;Ljava/lang/String;ZDLjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "()Z", "setActive", "(Z)V", "getSequence", "setSequence", "getAccountType", "setAccountType", "getAccountTypeDefinitionName", "setAccountTypeDefinitionName", "setCustom", "getGrossProfitGoalPercent", "()D", "setGrossProfitGoalPercent", "(D)V", "getGetTypeName", "setGetTypeName", "getFullName", "setFullName", "getAccountDefinitionId", "setAccountDefinitionId", "getLaborType", "setLaborType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LaborAccount {
    private int accountDefinitionId;
    private String accountType;
    private String accountTypeDefinitionName;
    private String fullName;
    private String getTypeName;
    private double grossProfitGoalPercent;
    private int id;
    private boolean isActive;
    private boolean isCustom;
    private String laborType;
    private String name;
    private int sequence;

    public static /* synthetic */ LaborAccount copy$default(LaborAccount laborAccount, int i, String str, boolean z, int i2, String str2, String str3, boolean z2, double d, String str4, String str5, int i3, String str6, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = laborAccount.id;
        }
        return laborAccount.copy(i, (i4 & 2) != 0 ? laborAccount.name : str, (i4 & 4) != 0 ? laborAccount.isActive : z, (i4 & 8) != 0 ? laborAccount.sequence : i2, (i4 & 16) != 0 ? laborAccount.accountType : str2, (i4 & 32) != 0 ? laborAccount.accountTypeDefinitionName : str3, (i4 & 64) != 0 ? laborAccount.isCustom : z2, (i4 & 128) != 0 ? laborAccount.grossProfitGoalPercent : d, (i4 & 256) != 0 ? laborAccount.getTypeName : str4, (i4 & 512) != 0 ? laborAccount.fullName : str5, (i4 & 1024) != 0 ? laborAccount.accountDefinitionId : i3, (i4 & 2048) != 0 ? laborAccount.laborType : str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAccountDefinitionId() {
        return this.accountDefinitionId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLaborType() {
        return this.laborType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGetTypeName() {
        return this.getTypeName;
    }

    public final LaborAccount copy(int id, String name, boolean isActive, int sequence, String accountType, String accountTypeDefinitionName, boolean isCustom, double grossProfitGoalPercent, String getTypeName, String fullName, int accountDefinitionId, String laborType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(accountTypeDefinitionName, "accountTypeDefinitionName");
        Intrinsics.checkNotNullParameter(getTypeName, "getTypeName");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        return new LaborAccount(id, name, isActive, sequence, accountType, accountTypeDefinitionName, isCustom, grossProfitGoalPercent, getTypeName, fullName, accountDefinitionId, laborType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaborAccount)) {
            return false;
        }
        LaborAccount laborAccount = (LaborAccount) other;
        return this.id == laborAccount.id && Intrinsics.areEqual(this.name, laborAccount.name) && this.isActive == laborAccount.isActive && this.sequence == laborAccount.sequence && Intrinsics.areEqual(this.accountType, laborAccount.accountType) && Intrinsics.areEqual(this.accountTypeDefinitionName, laborAccount.accountTypeDefinitionName) && this.isCustom == laborAccount.isCustom && Double.compare(this.grossProfitGoalPercent, laborAccount.grossProfitGoalPercent) == 0 && Intrinsics.areEqual(this.getTypeName, laborAccount.getTypeName) && Intrinsics.areEqual(this.fullName, laborAccount.fullName) && this.accountDefinitionId == laborAccount.accountDefinitionId && Intrinsics.areEqual(this.laborType, laborAccount.laborType);
    }

    public int hashCode() {
        return (((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isActive)) * 31) + Integer.hashCode(this.sequence)) * 31) + this.accountType.hashCode()) * 31) + this.accountTypeDefinitionName.hashCode()) * 31) + Boolean.hashCode(this.isCustom)) * 31) + Double.hashCode(this.grossProfitGoalPercent)) * 31) + this.getTypeName.hashCode()) * 31) + this.fullName.hashCode()) * 31) + Integer.hashCode(this.accountDefinitionId)) * 31) + this.laborType.hashCode();
    }

    public String toString() {
        return "LaborAccount(id=" + this.id + ", name=" + this.name + ", isActive=" + this.isActive + ", sequence=" + this.sequence + ", accountType=" + this.accountType + ", accountTypeDefinitionName=" + this.accountTypeDefinitionName + ", isCustom=" + this.isCustom + ", grossProfitGoalPercent=" + this.grossProfitGoalPercent + ", getTypeName=" + this.getTypeName + ", fullName=" + this.fullName + ", accountDefinitionId=" + this.accountDefinitionId + ", laborType=" + this.laborType + ")";
    }

    public LaborAccount(int i, String name, boolean z, int i2, String accountType, String accountTypeDefinitionName, boolean z2, double d, String getTypeName, String fullName, int i3, String laborType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(accountTypeDefinitionName, "accountTypeDefinitionName");
        Intrinsics.checkNotNullParameter(getTypeName, "getTypeName");
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        this.id = i;
        this.name = name;
        this.isActive = z;
        this.sequence = i2;
        this.accountType = accountType;
        this.accountTypeDefinitionName = accountTypeDefinitionName;
        this.isCustom = z2;
        this.grossProfitGoalPercent = d;
        this.getTypeName = getTypeName;
        this.fullName = fullName;
        this.accountDefinitionId = i3;
        this.laborType = laborType;
    }

    public /* synthetic */ LaborAccount(int i, String str, boolean z, int i2, String str2, String str3, boolean z2, double d, String str4, String str5, int i3, String str6, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, str, (i4 & 4) != 0 ? false : z, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? 0.0d : d, (i4 & 256) != 0 ? "" : str4, (i4 & 512) != 0 ? "" : str5, (i4 & 1024) != 0 ? 0 : i3, str6);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final void setActive(boolean z) {
        this.isActive = z;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final void setSequence(int i) {
        this.sequence = i;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final void setAccountType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountType = str;
    }

    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    public final void setAccountTypeDefinitionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountTypeDefinitionName = str;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final void setCustom(boolean z) {
        this.isCustom = z;
    }

    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    public final void setGrossProfitGoalPercent(double d) {
        this.grossProfitGoalPercent = d;
    }

    public final String getGetTypeName() {
        return this.getTypeName;
    }

    public final void setGetTypeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.getTypeName = str;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final void setFullName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fullName = str;
    }

    public final int getAccountDefinitionId() {
        return this.accountDefinitionId;
    }

    public final void setAccountDefinitionId(int i) {
        this.accountDefinitionId = i;
    }

    public final String getLaborType() {
        return this.laborType;
    }

    public final void setLaborType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.laborType = str;
    }
}
