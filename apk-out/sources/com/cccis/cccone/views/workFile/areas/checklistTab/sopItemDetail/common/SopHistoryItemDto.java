package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDetailDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0083\u0004J\n\u0010%\u001a\u00020 HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopHistoryItemDto;", "Landroid/os/Parcelable;", "sopItemStatus", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "createdByDisplayName", "", "notes", "attachmentGuid", "createdDateTime", "Ljava/util/Date;", "repairOrderSopItemHistoryID", "", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;J)V", "getSopItemStatus", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "getCreatedByDisplayName", "()Ljava/lang/String;", "getNotes", "getAttachmentGuid", "getCreatedDateTime", "()Ljava/util/Date;", "getRepairOrderSopItemHistoryID", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SopHistoryItemDto implements Parcelable {
    private final String attachmentGuid;
    private final String createdByDisplayName;
    private final Date createdDateTime;
    private final String notes;
    private final long repairOrderSopItemHistoryID;
    private final WorkFileSopItemStatusType sopItemStatus;
    public static final Parcelable.Creator<SopHistoryItemDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SopItemDetailDto.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SopHistoryItemDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SopHistoryItemDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SopHistoryItemDto(WorkFileSopItemStatusType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SopHistoryItemDto[] newArray(int i) {
            return new SopHistoryItemDto[i];
        }
    }

    public static /* synthetic */ SopHistoryItemDto copy$default(SopHistoryItemDto sopHistoryItemDto, WorkFileSopItemStatusType workFileSopItemStatusType, String str, String str2, String str3, Date date, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            workFileSopItemStatusType = sopHistoryItemDto.sopItemStatus;
        }
        if ((i & 2) != 0) {
            str = sopHistoryItemDto.createdByDisplayName;
        }
        if ((i & 4) != 0) {
            str2 = sopHistoryItemDto.notes;
        }
        if ((i & 8) != 0) {
            str3 = sopHistoryItemDto.attachmentGuid;
        }
        if ((i & 16) != 0) {
            date = sopHistoryItemDto.createdDateTime;
        }
        if ((i & 32) != 0) {
            j = sopHistoryItemDto.repairOrderSopItemHistoryID;
        }
        long j2 = j;
        Date date2 = date;
        String str4 = str2;
        return sopHistoryItemDto.copy(workFileSopItemStatusType, str, str4, str3, date2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreatedByDisplayName() {
        return this.createdByDisplayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRepairOrderSopItemHistoryID() {
        return this.repairOrderSopItemHistoryID;
    }

    public final SopHistoryItemDto copy(WorkFileSopItemStatusType sopItemStatus, String createdByDisplayName, String notes, String attachmentGuid, Date createdDateTime, long repairOrderSopItemHistoryID) {
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        return new SopHistoryItemDto(sopItemStatus, createdByDisplayName, notes, attachmentGuid, createdDateTime, repairOrderSopItemHistoryID);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SopHistoryItemDto)) {
            return false;
        }
        SopHistoryItemDto sopHistoryItemDto = (SopHistoryItemDto) other;
        return this.sopItemStatus == sopHistoryItemDto.sopItemStatus && Intrinsics.areEqual(this.createdByDisplayName, sopHistoryItemDto.createdByDisplayName) && Intrinsics.areEqual(this.notes, sopHistoryItemDto.notes) && Intrinsics.areEqual(this.attachmentGuid, sopHistoryItemDto.attachmentGuid) && Intrinsics.areEqual(this.createdDateTime, sopHistoryItemDto.createdDateTime) && this.repairOrderSopItemHistoryID == sopHistoryItemDto.repairOrderSopItemHistoryID;
    }

    public int hashCode() {
        int iHashCode = this.sopItemStatus.hashCode() * 31;
        String str = this.createdByDisplayName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.notes;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.attachmentGuid;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.createdDateTime.hashCode()) * 31) + Long.hashCode(this.repairOrderSopItemHistoryID);
    }

    public String toString() {
        return "SopHistoryItemDto(sopItemStatus=" + this.sopItemStatus + ", createdByDisplayName=" + this.createdByDisplayName + ", notes=" + this.notes + ", attachmentGuid=" + this.attachmentGuid + ", createdDateTime=" + this.createdDateTime + ", repairOrderSopItemHistoryID=" + this.repairOrderSopItemHistoryID + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sopItemStatus.name());
        dest.writeString(this.createdByDisplayName);
        dest.writeString(this.notes);
        dest.writeString(this.attachmentGuid);
        dest.writeSerializable(this.createdDateTime);
        dest.writeLong(this.repairOrderSopItemHistoryID);
    }

    public SopHistoryItemDto(WorkFileSopItemStatusType sopItemStatus, String str, String str2, String str3, Date createdDateTime, long j) {
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        this.sopItemStatus = sopItemStatus;
        this.createdByDisplayName = str;
        this.notes = str2;
        this.attachmentGuid = str3;
        this.createdDateTime = createdDateTime;
        this.repairOrderSopItemHistoryID = j;
    }

    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    public final String getCreatedByDisplayName() {
        return this.createdByDisplayName;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final long getRepairOrderSopItemHistoryID() {
        return this.repairOrderSopItemHistoryID;
    }
}
