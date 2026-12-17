package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import androidx.core.view.PointerIconCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TimecardLaborAccount.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002@AB_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013Bw\b\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0017J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\u0010HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003Jv\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u00103J\u0014\u00104\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00106\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00107\u001a\u00020\u0005HÖ\u0081\u0004J%\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0001¢\u0006\u0002\b?R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006B"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "", "id", "", "name", "", "sequence", "isActive", "", "accountType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAccountType;", "accountTypeDefinitionName", "laborType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;", "isCustom", "grossProfitGoalPercent", "", "accountDefinitionId", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAccountType;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;ZDI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAccountType;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;ZDILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getName", "()Ljava/lang/String;", "getSequence", "()Z", "getAccountType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAccountType;", "getAccountTypeDefinitionName", "getLaborType", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;", "getGrossProfitGoalPercent", "()D", "getAccountDefinitionId", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;ZLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardAccountType;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborType;ZDI)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "Companion", "$serializer", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TimecardLaborAccount {
    private final int accountDefinitionId;
    private final TimecardAccountType accountType;
    private final String accountTypeDefinitionName;
    private final double grossProfitGoalPercent;
    private final Integer id;
    private final boolean isActive;
    private final boolean isCustom;
    private final TimecardLaborType laborType;
    private final String name;
    private final Integer sequence;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardLaborAccount._childSerializers$_anonymous_();
        }
    }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardLaborAccount$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimecardLaborAccount._childSerializers$_anonymous_$0();
        }
    }), null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return TimecardAccountType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return TimecardLaborType.INSTANCE.serializer();
    }

    public static /* synthetic */ TimecardLaborAccount copy$default(TimecardLaborAccount timecardLaborAccount, Integer num, String str, Integer num2, boolean z, TimecardAccountType timecardAccountType, String str2, TimecardLaborType timecardLaborType, boolean z2, double d, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = timecardLaborAccount.id;
        }
        if ((i2 & 2) != 0) {
            str = timecardLaborAccount.name;
        }
        if ((i2 & 4) != 0) {
            num2 = timecardLaborAccount.sequence;
        }
        if ((i2 & 8) != 0) {
            z = timecardLaborAccount.isActive;
        }
        if ((i2 & 16) != 0) {
            timecardAccountType = timecardLaborAccount.accountType;
        }
        if ((i2 & 32) != 0) {
            str2 = timecardLaborAccount.accountTypeDefinitionName;
        }
        if ((i2 & 64) != 0) {
            timecardLaborType = timecardLaborAccount.laborType;
        }
        if ((i2 & 128) != 0) {
            z2 = timecardLaborAccount.isCustom;
        }
        if ((i2 & 256) != 0) {
            d = timecardLaborAccount.grossProfitGoalPercent;
        }
        if ((i2 & 512) != 0) {
            i = timecardLaborAccount.accountDefinitionId;
        }
        int i3 = i;
        double d2 = d;
        TimecardLaborType timecardLaborType2 = timecardLaborType;
        boolean z3 = z2;
        TimecardAccountType timecardAccountType2 = timecardAccountType;
        String str3 = str2;
        return timecardLaborAccount.copy(num, str, num2, z, timecardAccountType2, str3, timecardLaborType2, z3, d2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getAccountDefinitionId() {
        return this.accountDefinitionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TimecardAccountType getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TimecardLaborType getLaborType() {
        return this.laborType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    public final TimecardLaborAccount copy(Integer id, String name, Integer sequence, boolean isActive, TimecardAccountType accountType, String accountTypeDefinitionName, TimecardLaborType laborType, boolean isCustom, double grossProfitGoalPercent, int accountDefinitionId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(accountTypeDefinitionName, "accountTypeDefinitionName");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        return new TimecardLaborAccount(id, name, sequence, isActive, accountType, accountTypeDefinitionName, laborType, isCustom, grossProfitGoalPercent, accountDefinitionId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimecardLaborAccount)) {
            return false;
        }
        TimecardLaborAccount timecardLaborAccount = (TimecardLaborAccount) other;
        return Intrinsics.areEqual(this.id, timecardLaborAccount.id) && Intrinsics.areEqual(this.name, timecardLaborAccount.name) && Intrinsics.areEqual(this.sequence, timecardLaborAccount.sequence) && this.isActive == timecardLaborAccount.isActive && this.accountType == timecardLaborAccount.accountType && Intrinsics.areEqual(this.accountTypeDefinitionName, timecardLaborAccount.accountTypeDefinitionName) && this.laborType == timecardLaborAccount.laborType && this.isCustom == timecardLaborAccount.isCustom && Double.compare(this.grossProfitGoalPercent, timecardLaborAccount.grossProfitGoalPercent) == 0 && this.accountDefinitionId == timecardLaborAccount.accountDefinitionId;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.name.hashCode()) * 31;
        Integer num2 = this.sequence;
        return ((((((((((((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isActive)) * 31) + this.accountType.hashCode()) * 31) + this.accountTypeDefinitionName.hashCode()) * 31) + this.laborType.hashCode()) * 31) + Boolean.hashCode(this.isCustom)) * 31) + Double.hashCode(this.grossProfitGoalPercent)) * 31) + Integer.hashCode(this.accountDefinitionId);
    }

    public String toString() {
        return "TimecardLaborAccount(id=" + this.id + ", name=" + this.name + ", sequence=" + this.sequence + ", isActive=" + this.isActive + ", accountType=" + this.accountType + ", accountTypeDefinitionName=" + this.accountTypeDefinitionName + ", laborType=" + this.laborType + ", isCustom=" + this.isCustom + ", grossProfitGoalPercent=" + this.grossProfitGoalPercent + ", accountDefinitionId=" + this.accountDefinitionId + ")";
    }

    public /* synthetic */ TimecardLaborAccount(int i, Integer num, String str, Integer num2, boolean z, TimecardAccountType timecardAccountType, String str2, TimecardLaborType timecardLaborType, boolean z2, double d, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1018 != (i & PointerIconCompat.TYPE_ZOOM_IN)) {
            PluginExceptionsKt.throwMissingFieldException(i, PointerIconCompat.TYPE_ZOOM_IN, TimecardLaborAccount$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = num;
        }
        this.name = str;
        if ((i & 4) == 0) {
            this.sequence = null;
        } else {
            this.sequence = num2;
        }
        this.isActive = z;
        this.accountType = timecardAccountType;
        this.accountTypeDefinitionName = str2;
        this.laborType = timecardLaborType;
        this.isCustom = z2;
        this.grossProfitGoalPercent = d;
        this.accountDefinitionId = i2;
    }

    public TimecardLaborAccount(Integer num, String name, Integer num2, boolean z, TimecardAccountType accountType, String accountTypeDefinitionName, TimecardLaborType laborType, boolean z2, double d, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(accountTypeDefinitionName, "accountTypeDefinitionName");
        Intrinsics.checkNotNullParameter(laborType, "laborType");
        this.id = num;
        this.name = name;
        this.sequence = num2;
        this.isActive = z;
        this.accountType = accountType;
        this.accountTypeDefinitionName = accountTypeDefinitionName;
        this.laborType = laborType;
        this.isCustom = z2;
        this.grossProfitGoalPercent = d;
        this.accountDefinitionId = i;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(TimecardLaborAccount self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, IntSerializer.INSTANCE, self.id);
        }
        output.encodeStringElement(serialDesc, 1, self.name);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.sequence != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.sequence);
        }
        output.encodeBooleanElement(serialDesc, 3, self.isActive);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.accountType);
        output.encodeStringElement(serialDesc, 5, self.accountTypeDefinitionName);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.laborType);
        output.encodeBooleanElement(serialDesc, 7, self.isCustom);
        output.encodeDoubleElement(serialDesc, 8, self.grossProfitGoalPercent);
        output.encodeIntElement(serialDesc, 9, self.accountDefinitionId);
    }

    public /* synthetic */ TimecardLaborAccount(Integer num, String str, Integer num2, boolean z, TimecardAccountType timecardAccountType, String str2, TimecardLaborType timecardLaborType, boolean z2, double d, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, str, (i2 & 4) != 0 ? null : num2, z, timecardAccountType, str2, timecardLaborType, z2, d, i);
    }

    public final Integer getId() {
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

    public final TimecardAccountType getAccountType() {
        return this.accountType;
    }

    public final String getAccountTypeDefinitionName() {
        return this.accountTypeDefinitionName;
    }

    public final TimecardLaborType getLaborType() {
        return this.laborType;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public final double getGrossProfitGoalPercent() {
        return this.grossProfitGoalPercent;
    }

    public final int getAccountDefinitionId() {
        return this.accountDefinitionId;
    }

    /* JADX INFO: compiled from: TimecardLaborAccount.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount$Companion;", "", "<init>", "()V", "fromROSearchLaborAccount", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardLaborAccount;", "roSearchLaborAccount", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchLaborAccount;", "serializer", "Lkotlinx/serialization/KSerializer;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TimecardLaborAccount> serializer() {
            return TimecardLaborAccount$$serializer.INSTANCE;
        }

        public final TimecardLaborAccount fromROSearchLaborAccount(ROSearchLaborAccount roSearchLaborAccount) {
            Intrinsics.checkNotNullParameter(roSearchLaborAccount, "roSearchLaborAccount");
            return new TimecardLaborAccount(Integer.valueOf(roSearchLaborAccount.getLaborAccountId()), roSearchLaborAccount.getLaborAccountName(), null, true, TimecardAccountType.LaborAccount, "", TimecardLaborType.LAB, false, 0.0d, roSearchLaborAccount.getLaborAccountId());
        }
    }
}
