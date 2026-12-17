package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.events.ConditionData;

/* JADX INFO: compiled from: WorkfileContact.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/domainobjects/ContactPhone;", "", ConditionData.NUMBER_VALUE, "", "extension", "phoneType", "Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType;)V", "getNumber", "()Ljava/lang/String;", "setNumber", "(Ljava/lang/String;)V", "getExtension", "setExtension", "getPhoneType", "()Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType;", "setPhoneType", "(Lcom/cccis/cccone/domainobjects/RFAppWorkfileContactPhoneType;)V", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "copy", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContactPhone {
    private String extension;
    private String number;
    private RFAppWorkfileContactPhoneType phoneType;

    public ContactPhone() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ContactPhone copy$default(ContactPhone contactPhone, String str, String str2, RFAppWorkfileContactPhoneType rFAppWorkfileContactPhoneType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contactPhone.number;
        }
        if ((i & 2) != 0) {
            str2 = contactPhone.extension;
        }
        if ((i & 4) != 0) {
            rFAppWorkfileContactPhoneType = contactPhone.phoneType;
        }
        return contactPhone.copy(str, str2, rFAppWorkfileContactPhoneType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RFAppWorkfileContactPhoneType getPhoneType() {
        return this.phoneType;
    }

    public final ContactPhone copy(String number, String extension, RFAppWorkfileContactPhoneType phoneType) {
        return new ContactPhone(number, extension, phoneType);
    }

    public String toString() {
        return "ContactPhone(number=" + this.number + ", extension=" + this.extension + ", phoneType=" + this.phoneType + ")";
    }

    public ContactPhone(String str, String str2, RFAppWorkfileContactPhoneType rFAppWorkfileContactPhoneType) {
        this.number = str;
        this.extension = str2;
        this.phoneType = rFAppWorkfileContactPhoneType;
    }

    public /* synthetic */ ContactPhone(String str, String str2, RFAppWorkfileContactPhoneType rFAppWorkfileContactPhoneType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : rFAppWorkfileContactPhoneType);
    }

    public final String getNumber() {
        return this.number;
    }

    public final void setNumber(String str) {
        this.number = str;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final void setExtension(String str) {
        this.extension = str;
    }

    public final RFAppWorkfileContactPhoneType getPhoneType() {
        return this.phoneType;
    }

    public final void setPhoneType(RFAppWorkfileContactPhoneType rFAppWorkfileContactPhoneType) {
        this.phoneType = rFAppWorkfileContactPhoneType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactPhone)) {
            return false;
        }
        ContactPhone contactPhone = (ContactPhone) other;
        return Intrinsics.areEqual(this.number, contactPhone.number) && Intrinsics.areEqual(this.extension, contactPhone.extension) && this.phoneType == contactPhone.phoneType;
    }

    public int hashCode() {
        String str = this.number;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.extension;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        RFAppWorkfileContactPhoneType rFAppWorkfileContactPhoneType = this.phoneType;
        return iHashCode2 + (rFAppWorkfileContactPhoneType != null ? rFAppWorkfileContactPhoneType.hashCode() : 0);
    }
}
