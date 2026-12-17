package com.cccis.cccone.p002domainobjects;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u0096\u0080\u0004J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainobjects/ContactAddress;", "", HintConstants.AUTOFILL_HINT_POSTAL_ADDRESS_STREET_ADDRESS, "", "streetAddress2", "city", "stateCode", "zip", "zipExtension", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStreetAddress", "()Ljava/lang/String;", "setStreetAddress", "(Ljava/lang/String;)V", "getStreetAddress2", "setStreetAddress2", "getCity", "setCity", "getStateCode", "setStateCode", "getZip", "setZip", "getZipExtension", "setZipExtension", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContactAddress {
    private String city;
    private String stateCode;
    private String streetAddress;
    private String streetAddress2;
    private String zip;
    private String zipExtension;

    public ContactAddress() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ ContactAddress copy$default(ContactAddress contactAddress, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contactAddress.streetAddress;
        }
        if ((i & 2) != 0) {
            str2 = contactAddress.streetAddress2;
        }
        if ((i & 4) != 0) {
            str3 = contactAddress.city;
        }
        if ((i & 8) != 0) {
            str4 = contactAddress.stateCode;
        }
        if ((i & 16) != 0) {
            str5 = contactAddress.zip;
        }
        if ((i & 32) != 0) {
            str6 = contactAddress.zipExtension;
        }
        String str7 = str5;
        String str8 = str6;
        return contactAddress.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStreetAddress() {
        return this.streetAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStreetAddress2() {
        return this.streetAddress2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCity() {
        return this.city;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getZip() {
        return this.zip;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getZipExtension() {
        return this.zipExtension;
    }

    public final ContactAddress copy(String streetAddress, String streetAddress2, String city, String stateCode, String zip, String zipExtension) {
        return new ContactAddress(streetAddress, streetAddress2, city, stateCode, zip, zipExtension);
    }

    public String toString() {
        return "ContactAddress(streetAddress=" + this.streetAddress + ", streetAddress2=" + this.streetAddress2 + ", city=" + this.city + ", stateCode=" + this.stateCode + ", zip=" + this.zip + ", zipExtension=" + this.zipExtension + ")";
    }

    public ContactAddress(String str, String str2, String str3, String str4, String str5, String str6) {
        this.streetAddress = str;
        this.streetAddress2 = str2;
        this.city = str3;
        this.stateCode = str4;
        this.zip = str5;
        this.zipExtension = str6;
    }

    public /* synthetic */ ContactAddress(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
    }

    public final String getStreetAddress() {
        return this.streetAddress;
    }

    public final void setStreetAddress(String str) {
        this.streetAddress = str;
    }

    public final String getStreetAddress2() {
        return this.streetAddress2;
    }

    public final void setStreetAddress2(String str) {
        this.streetAddress2 = str;
    }

    public final String getCity() {
        return this.city;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final void setStateCode(String str) {
        this.stateCode = str;
    }

    public final String getZip() {
        return this.zip;
    }

    public final void setZip(String str) {
        this.zip = str;
    }

    public final String getZipExtension() {
        return this.zipExtension;
    }

    public final void setZipExtension(String str) {
        this.zipExtension = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactAddress)) {
            return false;
        }
        ContactAddress contactAddress = (ContactAddress) other;
        return Intrinsics.areEqual(this.streetAddress, contactAddress.streetAddress) && Intrinsics.areEqual(this.streetAddress2, contactAddress.streetAddress2) && Intrinsics.areEqual(this.city, contactAddress.city) && Intrinsics.areEqual(this.stateCode, contactAddress.stateCode) && Intrinsics.areEqual(this.zip, contactAddress.zip) && Intrinsics.areEqual(this.zipExtension, contactAddress.zipExtension);
    }

    public int hashCode() {
        String str = this.streetAddress;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.streetAddress2;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.city;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.stateCode;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.zip;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.zipExtension;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }
}
