package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.squareup.otto.Bus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ValuationOffice.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 92\u00020\u0001:\u000289B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fBe\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003Ja\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0014\u0010,\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0005HÖ\u0081\u0004J%\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00002\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0001¢\u0006\u0002\b7R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001c¨\u0006:"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOffice;", "", "classification", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;", "officeId", "", "displayName", "referenceId", Bus.DEFAULT_IDENTIFIER, "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "lastUpdated", "Lkotlinx/datetime/LocalDateTime;", "returnValuations", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/datetime/LocalDateTime;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/datetime/LocalDateTime;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getClassification", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;", "getOfficeId", "()Ljava/lang/String;", "getDisplayName", "getReferenceId", "getDefault", "()Z", "getActive", "getLastUpdated$annotations", "()V", "getLastUpdated", "()Lkotlinx/datetime/LocalDateTime;", "getReturnValuations", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ValuationOffice {
    private final boolean active;
    private final CompanyProfileValuationClaimType classification;
    private final boolean default;
    private final String displayName;
    private final LocalDateTime lastUpdated;
    private final String officeId;
    private final String referenceId;
    private final boolean returnValuations;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOffice$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ValuationOffice._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOffice$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ValuationOffice._childSerializers$_anonymous_$0();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return CompanyProfileValuationClaimType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ ValuationOffice copy$default(ValuationOffice valuationOffice, CompanyProfileValuationClaimType companyProfileValuationClaimType, String str, String str2, String str3, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            companyProfileValuationClaimType = valuationOffice.classification;
        }
        if ((i & 2) != 0) {
            str = valuationOffice.officeId;
        }
        if ((i & 4) != 0) {
            str2 = valuationOffice.displayName;
        }
        if ((i & 8) != 0) {
            str3 = valuationOffice.referenceId;
        }
        if ((i & 16) != 0) {
            z = valuationOffice.default;
        }
        if ((i & 32) != 0) {
            z2 = valuationOffice.active;
        }
        if ((i & 64) != 0) {
            localDateTime = valuationOffice.lastUpdated;
        }
        if ((i & 128) != 0) {
            z3 = valuationOffice.returnValuations;
        }
        LocalDateTime localDateTime2 = localDateTime;
        boolean z4 = z3;
        boolean z5 = z;
        boolean z6 = z2;
        return valuationOffice.copy(companyProfileValuationClaimType, str, str2, str3, z5, z6, localDateTime2, z4);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLastUpdated$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CompanyProfileValuationClaimType getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfficeId() {
        return this.officeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LocalDateTime getLastUpdated() {
        return this.lastUpdated;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getReturnValuations() {
        return this.returnValuations;
    }

    public final ValuationOffice copy(CompanyProfileValuationClaimType classification, String officeId, String displayName, String referenceId, boolean z, boolean active, LocalDateTime lastUpdated, boolean returnValuations) {
        Intrinsics.checkNotNullParameter(officeId, "officeId");
        return new ValuationOffice(classification, officeId, displayName, referenceId, z, active, lastUpdated, returnValuations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValuationOffice)) {
            return false;
        }
        ValuationOffice valuationOffice = (ValuationOffice) other;
        return this.classification == valuationOffice.classification && Intrinsics.areEqual(this.officeId, valuationOffice.officeId) && Intrinsics.areEqual(this.displayName, valuationOffice.displayName) && Intrinsics.areEqual(this.referenceId, valuationOffice.referenceId) && this.default == valuationOffice.default && this.active == valuationOffice.active && Intrinsics.areEqual(this.lastUpdated, valuationOffice.lastUpdated) && this.returnValuations == valuationOffice.returnValuations;
    }

    public int hashCode() {
        CompanyProfileValuationClaimType companyProfileValuationClaimType = this.classification;
        int iHashCode = (((companyProfileValuationClaimType == null ? 0 : companyProfileValuationClaimType.hashCode()) * 31) + this.officeId.hashCode()) * 31;
        String str = this.displayName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.referenceId;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.default)) * 31) + Boolean.hashCode(this.active)) * 31;
        LocalDateTime localDateTime = this.lastUpdated;
        return ((iHashCode3 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + Boolean.hashCode(this.returnValuations);
    }

    public String toString() {
        return "ValuationOffice(classification=" + this.classification + ", officeId=" + this.officeId + ", displayName=" + this.displayName + ", referenceId=" + this.referenceId + ", default=" + this.default + ", active=" + this.active + ", lastUpdated=" + this.lastUpdated + ", returnValuations=" + this.returnValuations + ")";
    }

    /* JADX INFO: compiled from: ValuationOffice.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOffice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOffice;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ValuationOffice> serializer() {
            return ValuationOffice$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ValuationOffice(int i, CompanyProfileValuationClaimType companyProfileValuationClaimType, String str, String str2, String str3, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, SerializationConstructorMarker serializationConstructorMarker) {
        if (2 != (i & 2)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2, ValuationOffice$$serializer.INSTANCE.getDescriptor());
        }
        if ((i & 1) == 0) {
            this.classification = null;
        } else {
            this.classification = companyProfileValuationClaimType;
        }
        this.officeId = str;
        if ((i & 4) == 0) {
            this.displayName = null;
        } else {
            this.displayName = str2;
        }
        if ((i & 8) == 0) {
            this.referenceId = null;
        } else {
            this.referenceId = str3;
        }
        if ((i & 16) == 0) {
            this.default = false;
        } else {
            this.default = z;
        }
        if ((i & 32) == 0) {
            this.active = false;
        } else {
            this.active = z2;
        }
        if ((i & 64) == 0) {
            this.lastUpdated = null;
        } else {
            this.lastUpdated = localDateTime;
        }
        if ((i & 128) == 0) {
            this.returnValuations = false;
        } else {
            this.returnValuations = z3;
        }
    }

    public ValuationOffice(CompanyProfileValuationClaimType companyProfileValuationClaimType, String officeId, String str, String str2, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3) {
        Intrinsics.checkNotNullParameter(officeId, "officeId");
        this.classification = companyProfileValuationClaimType;
        this.officeId = officeId;
        this.displayName = str;
        this.referenceId = str2;
        this.default = z;
        this.active = z2;
        this.lastUpdated = localDateTime;
        this.returnValuations = z3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(ValuationOffice self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.classification != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.classification);
        }
        output.encodeStringElement(serialDesc, 1, self.officeId);
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.displayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.displayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.referenceId != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.referenceId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.default) {
            output.encodeBooleanElement(serialDesc, 4, self.default);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.active) {
            output.encodeBooleanElement(serialDesc, 5, self.active);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.lastUpdated != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.lastUpdated);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.returnValuations) {
            output.encodeBooleanElement(serialDesc, 7, self.returnValuations);
        }
    }

    public /* synthetic */ ValuationOffice(CompanyProfileValuationClaimType companyProfileValuationClaimType, String str, String str2, String str3, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : companyProfileValuationClaimType, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : localDateTime, (i & 128) != 0 ? false : z3);
    }

    public final CompanyProfileValuationClaimType getClassification() {
        return this.classification;
    }

    public final String getOfficeId() {
        return this.officeId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final boolean getDefault() {
        return this.default;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final LocalDateTime getLastUpdated() {
        return this.lastUpdated;
    }

    public final boolean getReturnValuations() {
        return this.returnValuations;
    }
}
