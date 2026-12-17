package com.cccis.cccone.domainObjects.rfcloud.claim;

import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress;
import com.cccis.cccone.domainObjects.rfcloud.contact.ContactAddress$$serializer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InsuranceCompany.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;", "", "carrierCode", "", "carrierName", "claimOfficeName", "claimOfficeAddress", "Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCarrierCode", "()Ljava/lang/String;", "getCarrierName", "getClaimOfficeName", "getClaimOfficeAddress", "()Lcom/cccis/cccone/domainObjects/rfcloud/contact/ContactAddress;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "$serializer", "Companion", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InsuranceCompany {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String carrierCode;
    private final String carrierName;
    private final ContactAddress claimOfficeAddress;
    private final String claimOfficeName;

    public InsuranceCompany() {
        this((String) null, (String) null, (String) null, (ContactAddress) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ InsuranceCompany copy$default(InsuranceCompany insuranceCompany, String str, String str2, String str3, ContactAddress contactAddress, int i, Object obj) {
        if ((i & 1) != 0) {
            str = insuranceCompany.carrierCode;
        }
        if ((i & 2) != 0) {
            str2 = insuranceCompany.carrierName;
        }
        if ((i & 4) != 0) {
            str3 = insuranceCompany.claimOfficeName;
        }
        if ((i & 8) != 0) {
            contactAddress = insuranceCompany.claimOfficeAddress;
        }
        return insuranceCompany.copy(str, str2, str3, contactAddress);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarrierCode() {
        return this.carrierCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCarrierName() {
        return this.carrierName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getClaimOfficeName() {
        return this.claimOfficeName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContactAddress getClaimOfficeAddress() {
        return this.claimOfficeAddress;
    }

    public final InsuranceCompany copy(String carrierCode, String carrierName, String claimOfficeName, ContactAddress claimOfficeAddress) {
        return new InsuranceCompany(carrierCode, carrierName, claimOfficeName, claimOfficeAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InsuranceCompany)) {
            return false;
        }
        InsuranceCompany insuranceCompany = (InsuranceCompany) other;
        return Intrinsics.areEqual(this.carrierCode, insuranceCompany.carrierCode) && Intrinsics.areEqual(this.carrierName, insuranceCompany.carrierName) && Intrinsics.areEqual(this.claimOfficeName, insuranceCompany.claimOfficeName) && Intrinsics.areEqual(this.claimOfficeAddress, insuranceCompany.claimOfficeAddress);
    }

    public int hashCode() {
        String str = this.carrierCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.carrierName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.claimOfficeName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ContactAddress contactAddress = this.claimOfficeAddress;
        return iHashCode3 + (contactAddress != null ? contactAddress.hashCode() : 0);
    }

    public String toString() {
        return "InsuranceCompany(carrierCode=" + this.carrierCode + ", carrierName=" + this.carrierName + ", claimOfficeName=" + this.claimOfficeName + ", claimOfficeAddress=" + this.claimOfficeAddress + ")";
    }

    /* JADX INFO: compiled from: InsuranceCompany.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/InsuranceCompany;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InsuranceCompany> serializer() {
            return InsuranceCompany$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InsuranceCompany(int i, String str, String str2, String str3, ContactAddress contactAddress, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.carrierCode = null;
        } else {
            this.carrierCode = str;
        }
        if ((i & 2) == 0) {
            this.carrierName = null;
        } else {
            this.carrierName = str2;
        }
        if ((i & 4) == 0) {
            this.claimOfficeName = null;
        } else {
            this.claimOfficeName = str3;
        }
        if ((i & 8) == 0) {
            this.claimOfficeAddress = null;
        } else {
            this.claimOfficeAddress = contactAddress;
        }
    }

    public InsuranceCompany(String str, String str2, String str3, ContactAddress contactAddress) {
        this.carrierCode = str;
        this.carrierName = str2;
        this.claimOfficeName = str3;
        this.claimOfficeAddress = contactAddress;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(InsuranceCompany self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.carrierCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.carrierCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.carrierName != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.carrierName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.claimOfficeName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.claimOfficeName);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.claimOfficeAddress == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, ContactAddress$$serializer.INSTANCE, self.claimOfficeAddress);
    }

    public /* synthetic */ InsuranceCompany(String str, String str2, String str3, ContactAddress contactAddress, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : contactAddress);
    }

    public final String getCarrierCode() {
        return this.carrierCode;
    }

    public final String getCarrierName() {
        return this.carrierName;
    }

    public final String getClaimOfficeName() {
        return this.claimOfficeName;
    }

    public final ContactAddress getClaimOfficeAddress() {
        return this.claimOfficeAddress;
    }
}
