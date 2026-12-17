package com.cccis.cccone.domainObjects.rfcloud.repairer;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: PartAccount.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 H2\u00020\u0001:\u0002GHBY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011Bs\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0015J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\t\u00109\u001a\u00020\u000fHÆ\u0003Jo\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0014\u0010;\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010=\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0001¢\u0006\u0002\bFR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0017\"\u0004\b#\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010$\"\u0004\b'\u0010&R\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\r\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006I"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount;", "", "partType", "", "accountTypeDefinitionName", "accountDefinitionID", "", "accountType", "name", "isActive", "", "isCustom", "accountID", "sequence", "grossProfitGoalPercent", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZIID)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZIIDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPartType", "()Ljava/lang/String;", "setPartType", "(Ljava/lang/String;)V", "getAccountTypeDefinitionName", "setAccountTypeDefinitionName", "getAccountDefinitionID", "()I", "setAccountDefinitionID", "(I)V", "getAccountType", "setAccountType", "getName", "setName", "()Z", "setActive", "(Z)V", "setCustom", "getAccountID", "setAccountID", "getSequence", "setSequence", "getGrossProfitGoalPercent", "()D", "setGrossProfitGoalPercent", "(D)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class PartAccount {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int accountDefinitionID;
    private int accountID;
    private String accountType;
    private String accountTypeDefinitionName;
    private double grossProfitGoalPercent;
    private boolean isActive;
    private boolean isCustom;
    private String name;
    private String partType;
    private int sequence;

    public static /* synthetic */ PartAccount copy$default(PartAccount partAccount, String str, String str2, int i, String str3, String str4, boolean z, boolean z2, int i2, int i3, double d, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = partAccount.partType;
        }
        if ((i4 & 2) != 0) {
            str2 = partAccount.accountTypeDefinitionName;
        }
        if ((i4 & 4) != 0) {
            i = partAccount.accountDefinitionID;
        }
        if ((i4 & 8) != 0) {
            str3 = partAccount.accountType;
        }
        if ((i4 & 16) != 0) {
            str4 = partAccount.name;
        }
        if ((i4 & 32) != 0) {
            z = partAccount.isActive;
        }
        if ((i4 & 64) != 0) {
            z2 = partAccount.isCustom;
        }
        if ((i4 & 128) != 0) {
            i2 = partAccount.accountID;
        }
        if ((i4 & 256) != 0) {
            i3 = partAccount.sequence;
        }
        if ((i4 & 512) != 0) {
            d = partAccount.grossProfitGoalPercent;
        }
        double d2 = d;
        int i5 = i2;
        int i6 = i3;
        boolean z3 = z;
        boolean z4 = z2;
        String str5 = str4;
        int i7 = i;
        return partAccount.copy(str, str2, i7, str3, str5, z3, z4, i5, i6, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPartType() {
        return this.partType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAccountDefinitionID() {
        return this.accountDefinitionID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAccountID() {
        return this.accountID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    public final PartAccount copy(String partType, String accountTypeDefinitionName, int accountDefinitionID, String accountType, String name, boolean isActive, boolean isCustom, int accountID, int sequence, double grossProfitGoalPercent) {
        Intrinsics.checkNotNullParameter(accountTypeDefinitionName, "accountTypeDefinitionName");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(name, "name");
        return new PartAccount(partType, accountTypeDefinitionName, accountDefinitionID, accountType, name, isActive, isCustom, accountID, sequence, grossProfitGoalPercent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartAccount)) {
            return false;
        }
        PartAccount partAccount = (PartAccount) other;
        return Intrinsics.areEqual(this.partType, partAccount.partType) && Intrinsics.areEqual(this.accountTypeDefinitionName, partAccount.accountTypeDefinitionName) && this.accountDefinitionID == partAccount.accountDefinitionID && Intrinsics.areEqual(this.accountType, partAccount.accountType) && Intrinsics.areEqual(this.name, partAccount.name) && this.isActive == partAccount.isActive && this.isCustom == partAccount.isCustom && this.accountID == partAccount.accountID && this.sequence == partAccount.sequence && Double.compare(this.grossProfitGoalPercent, partAccount.grossProfitGoalPercent) == 0;
    }

    public int hashCode() {
        String str = this.partType;
        return ((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.accountTypeDefinitionName.hashCode()) * 31) + Integer.hashCode(this.accountDefinitionID)) * 31) + this.accountType.hashCode()) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isActive)) * 31) + Boolean.hashCode(this.isCustom)) * 31) + Integer.hashCode(this.accountID)) * 31) + Integer.hashCode(this.sequence)) * 31) + Double.hashCode(this.grossProfitGoalPercent);
    }

    public String toString() {
        return "PartAccount(partType=" + this.partType + ", accountTypeDefinitionName=" + this.accountTypeDefinitionName + ", accountDefinitionID=" + this.accountDefinitionID + ", accountType=" + this.accountType + ", name=" + this.name + ", isActive=" + this.isActive + ", isCustom=" + this.isCustom + ", accountID=" + this.accountID + ", sequence=" + this.sequence + ", grossProfitGoalPercent=" + this.grossProfitGoalPercent + ")";
    }

    /* JADX INFO: compiled from: PartAccount.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/repairer/PartAccount;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<PartAccount> serializer() {
            return PartAccount$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PartAccount(int i, String str, String str2, int i2, String str3, String str4, boolean z, boolean z2, int i3, int i4, double d, SerializationConstructorMarker serializationConstructorMarker) {
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1023, PartAccount$$serializer.INSTANCE.getDescriptor());
        }
        this.partType = str;
        this.accountTypeDefinitionName = str2;
        this.accountDefinitionID = i2;
        this.accountType = str3;
        this.name = str4;
        this.isActive = z;
        this.isCustom = z2;
        this.accountID = i3;
        this.sequence = i4;
        this.grossProfitGoalPercent = d;
    }

    public PartAccount(String str, String accountTypeDefinitionName, int i, String accountType, String name, boolean z, boolean z2, int i2, int i3, double d) {
        Intrinsics.checkNotNullParameter(accountTypeDefinitionName, "accountTypeDefinitionName");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(name, "name");
        this.partType = str;
        this.accountTypeDefinitionName = accountTypeDefinitionName;
        this.accountDefinitionID = i;
        this.accountType = accountType;
        this.name = name;
        this.isActive = z;
        this.isCustom = z2;
        this.accountID = i2;
        this.sequence = i3;
        this.grossProfitGoalPercent = d;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(PartAccount self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.partType);
        output.encodeStringElement(serialDesc, 1, self.accountTypeDefinitionName);
        output.encodeIntElement(serialDesc, 2, self.accountDefinitionID);
        output.encodeStringElement(serialDesc, 3, self.accountType);
        output.encodeStringElement(serialDesc, 4, self.name);
        output.encodeBooleanElement(serialDesc, 5, self.isActive);
        output.encodeBooleanElement(serialDesc, 6, self.isCustom);
        output.encodeIntElement(serialDesc, 7, self.accountID);
        output.encodeIntElement(serialDesc, 8, self.sequence);
        output.encodeDoubleElement(serialDesc, 9, self.grossProfitGoalPercent);
    }

    public final String getPartType() {
        return this.partType;
    }

    public final void setPartType(String str) {
        this.partType = str;
    }

    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    public final void setAccountTypeDefinitionName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountTypeDefinitionName = str;
    }

    public final int getAccountDefinitionID() {
        return this.accountDefinitionID;
    }

    public final void setAccountDefinitionID(int i) {
        this.accountDefinitionID = i;
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final void setAccountType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.accountType = str;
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

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final void setCustom(boolean z) {
        this.isCustom = z;
    }

    public final int getAccountID() {
        return this.accountID;
    }

    public final void setAccountID(int i) {
        this.accountID = i;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final void setSequence(int i) {
        this.sequence = i;
    }

    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    public final void setGrossProfitGoalPercent(double d) {
        this.grossProfitGoalPercent = d;
    }
}
