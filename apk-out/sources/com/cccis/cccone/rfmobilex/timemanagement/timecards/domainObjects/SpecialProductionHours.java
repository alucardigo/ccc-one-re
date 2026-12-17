package com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0004\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006)"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SpecialProductionHours;", "", "specialDate", "", "isOpen", "", "openTime", "closeTime", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSpecialDate", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOpenTime", "getCloseTime", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SpecialProductionHours;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$timemanagement", "$serializer", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SpecialProductionHours {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String closeTime;
    private final Boolean isOpen;
    private final String openTime;
    private final String specialDate;

    public SpecialProductionHours() {
        this((String) null, (Boolean) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SpecialProductionHours copy$default(SpecialProductionHours specialProductionHours, String str, Boolean bool, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = specialProductionHours.specialDate;
        }
        if ((i & 2) != 0) {
            bool = specialProductionHours.isOpen;
        }
        if ((i & 4) != 0) {
            str2 = specialProductionHours.openTime;
        }
        if ((i & 8) != 0) {
            str3 = specialProductionHours.closeTime;
        }
        return specialProductionHours.copy(str, bool, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSpecialDate() {
        return this.specialDate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsOpen() {
        return this.isOpen;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOpenTime() {
        return this.openTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCloseTime() {
        return this.closeTime;
    }

    public final SpecialProductionHours copy(String specialDate, Boolean isOpen, String openTime, String closeTime) {
        return new SpecialProductionHours(specialDate, isOpen, openTime, closeTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpecialProductionHours)) {
            return false;
        }
        SpecialProductionHours specialProductionHours = (SpecialProductionHours) other;
        return Intrinsics.areEqual(this.specialDate, specialProductionHours.specialDate) && Intrinsics.areEqual(this.isOpen, specialProductionHours.isOpen) && Intrinsics.areEqual(this.openTime, specialProductionHours.openTime) && Intrinsics.areEqual(this.closeTime, specialProductionHours.closeTime);
    }

    public int hashCode() {
        String str = this.specialDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isOpen;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.openTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.closeTime;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "SpecialProductionHours(specialDate=" + this.specialDate + ", isOpen=" + this.isOpen + ", openTime=" + this.openTime + ", closeTime=" + this.closeTime + ")";
    }

    /* JADX INFO: compiled from: GetGeofenceSettingsByWorkerResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SpecialProductionHours$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/SpecialProductionHours;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SpecialProductionHours> serializer() {
            return SpecialProductionHours$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SpecialProductionHours(int i, String str, Boolean bool, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.specialDate = null;
        } else {
            this.specialDate = str;
        }
        if ((i & 2) == 0) {
            this.isOpen = null;
        } else {
            this.isOpen = bool;
        }
        if ((i & 4) == 0) {
            this.openTime = null;
        } else {
            this.openTime = str2;
        }
        if ((i & 8) == 0) {
            this.closeTime = null;
        } else {
            this.closeTime = str3;
        }
    }

    public SpecialProductionHours(String str, Boolean bool, String str2, String str3) {
        this.specialDate = str;
        this.isOpen = bool;
        this.openTime = str2;
        this.closeTime = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$timemanagement(SpecialProductionHours self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.specialDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.specialDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.isOpen != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, BooleanSerializer.INSTANCE, self.isOpen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.openTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.openTime);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.closeTime == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.closeTime);
    }

    public /* synthetic */ SpecialProductionHours(String str, Boolean bool, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    public final String getSpecialDate() {
        return this.specialDate;
    }

    public final Boolean isOpen() {
        return this.isOpen;
    }

    public final String getOpenTime() {
        return this.openTime;
    }

    public final String getCloseTime() {
        return this.closeTime;
    }
}
