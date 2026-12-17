package com.cccis.cccone.domainObjects.rfcloud.account;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Account.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002?@Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012B\u0081\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0011\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010$J\t\u00100\u001a\u00020\u0006HÆ\u0003J\u0086\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0010\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u00102J\u0014\u00103\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\fHÖ\u0081\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004J%\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\b>R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001a¨\u0006A"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "", "accountType", "", "accountTypeDefinitionName", "isCustom", "", "grossProfitGoalPercent", "", "getTypeName", "fullName", "accountDefinitionID", "", "id", "name", "sequence", "isActive", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZDLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAccountType", "()Ljava/lang/String;", "getAccountTypeDefinitionName", "()Z", "getGrossProfitGoalPercent", "()D", "getGetTypeName", "getFullName", "getAccountDefinitionID", "()I", "getId", "getName", "getSequence", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;ZDLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class Account {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int accountDefinitionID;
    private final String accountType;
    private final String accountTypeDefinitionName;
    private final String fullName;
    private final String getTypeName;
    private final double grossProfitGoalPercent;
    private final String id;
    private final boolean isActive;
    private final boolean isCustom;
    private final String name;
    private final Integer sequence;

    public static /* synthetic */ Account copy$default(Account account, String str, String str2, boolean z, double d, String str3, String str4, int i, String str5, String str6, Integer num, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = account.accountType;
        }
        if ((i2 & 2) != 0) {
            str2 = account.accountTypeDefinitionName;
        }
        if ((i2 & 4) != 0) {
            z = account.isCustom;
        }
        if ((i2 & 8) != 0) {
            d = account.grossProfitGoalPercent;
        }
        if ((i2 & 16) != 0) {
            str3 = account.getTypeName;
        }
        if ((i2 & 32) != 0) {
            str4 = account.fullName;
        }
        if ((i2 & 64) != 0) {
            i = account.accountDefinitionID;
        }
        if ((i2 & 128) != 0) {
            str5 = account.id;
        }
        if ((i2 & 256) != 0) {
            str6 = account.name;
        }
        if ((i2 & 512) != 0) {
            num = account.sequence;
        }
        if ((i2 & 1024) != 0) {
            z2 = account.isActive;
        }
        Integer num2 = num;
        boolean z3 = z2;
        String str7 = str6;
        int i3 = i;
        String str8 = str3;
        double d2 = d;
        boolean z4 = z;
        return account.copy(str, str2, z4, d2, str8, str4, i3, str5, str7, num2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGetTypeName() {
        return this.getTypeName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAccountDefinitionID() {
        return this.accountDefinitionID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Account copy(String accountType, String accountTypeDefinitionName, boolean isCustom, double grossProfitGoalPercent, String getTypeName, String fullName, int accountDefinitionID, String id, String name, Integer sequence, boolean isActive) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(id, "id");
        return new Account(accountType, accountTypeDefinitionName, isCustom, grossProfitGoalPercent, getTypeName, fullName, accountDefinitionID, id, name, sequence, isActive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Account)) {
            return false;
        }
        Account account = (Account) other;
        return Intrinsics.areEqual(this.accountType, account.accountType) && Intrinsics.areEqual(this.accountTypeDefinitionName, account.accountTypeDefinitionName) && this.isCustom == account.isCustom && Double.compare(this.grossProfitGoalPercent, account.grossProfitGoalPercent) == 0 && Intrinsics.areEqual(this.getTypeName, account.getTypeName) && Intrinsics.areEqual(this.fullName, account.fullName) && this.accountDefinitionID == account.accountDefinitionID && Intrinsics.areEqual(this.id, account.id) && Intrinsics.areEqual(this.name, account.name) && Intrinsics.areEqual(this.sequence, account.sequence) && this.isActive == account.isActive;
    }

    public int hashCode() {
        int iHashCode = this.accountType.hashCode() * 31;
        String str = this.accountTypeDefinitionName;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isCustom)) * 31) + Double.hashCode(this.grossProfitGoalPercent)) * 31;
        String str2 = this.getTypeName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fullName;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.accountDefinitionID)) * 31) + this.id.hashCode()) * 31;
        String str4 = this.name;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.sequence;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.isActive);
    }

    public String toString() {
        return "Account(accountType=" + this.accountType + ", accountTypeDefinitionName=" + this.accountTypeDefinitionName + ", isCustom=" + this.isCustom + ", grossProfitGoalPercent=" + this.grossProfitGoalPercent + ", getTypeName=" + this.getTypeName + ", fullName=" + this.fullName + ", accountDefinitionID=" + this.accountDefinitionID + ", id=" + this.id + ", name=" + this.name + ", sequence=" + this.sequence + ", isActive=" + this.isActive + ")";
    }

    /* JADX INFO: compiled from: Account.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/account/Account$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/account/Account;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<Account> serializer() {
            return Account$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Account(int i, String str, String str2, boolean z, double d, String str3, String str4, int i2, String str5, String str6, Integer num, boolean z2, SerializationConstructorMarker serializationConstructorMarker) {
        if (2047 != (i & 2047)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2047, Account$$serializer.INSTANCE.getDescriptor());
        }
        this.accountType = str;
        this.accountTypeDefinitionName = str2;
        this.isCustom = z;
        this.grossProfitGoalPercent = d;
        this.getTypeName = str3;
        this.fullName = str4;
        this.accountDefinitionID = i2;
        this.id = str5;
        this.name = str6;
        this.sequence = num;
        this.isActive = z2;
    }

    public Account(String accountType, String str, boolean z, double d, String str2, String str3, int i, String id, String str4, Integer num, boolean z2) {
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(id, "id");
        this.accountType = accountType;
        this.accountTypeDefinitionName = str;
        this.isCustom = z;
        this.grossProfitGoalPercent = d;
        this.getTypeName = str2;
        this.fullName = str3;
        this.accountDefinitionID = i;
        this.id = id;
        this.name = str4;
        this.sequence = num;
        this.isActive = z2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(Account self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeStringElement(serialDesc, 0, self.accountType);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.accountTypeDefinitionName);
        output.encodeBooleanElement(serialDesc, 2, self.isCustom);
        output.encodeDoubleElement(serialDesc, 3, self.grossProfitGoalPercent);
        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.getTypeName);
        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.fullName);
        output.encodeIntElement(serialDesc, 6, self.accountDefinitionID);
        output.encodeStringElement(serialDesc, 7, self.id);
        output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.name);
        output.encodeNullableSerializableElement(serialDesc, 9, IntSerializer.INSTANCE, self.sequence);
        output.encodeBooleanElement(serialDesc, 10, self.isActive);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    public final String getGetTypeName() {
        return this.getTypeName;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final int getAccountDefinitionID() {
        return this.accountDefinitionID;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final boolean isActive() {
        return this.isActive;
    }
}
