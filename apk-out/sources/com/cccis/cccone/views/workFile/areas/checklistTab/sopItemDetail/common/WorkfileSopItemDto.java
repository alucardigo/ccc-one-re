package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SopItemDetailDto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0013HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0003J\u0099\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015HÆ\u0001J\u0006\u0010;\u001a\u00020\u0005J\u0014\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0083\u0004J\n\u0010@\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010A\u001a\u00020\tHÖ\u0081\u0004J\u0016\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006G"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/WorkfileSopItemDto;", "Landroid/os/Parcelable;", "workfileID", "", "sopItemID", "", "sopItemStatus", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "sopItemName", "", "sopItemName2", "modifiedDateTime", "Ljava/util/Date;", "sequence", "sopItemDescription", "sopItemDescription2", "trainingUrl", "repairOrderSopItemID", "sopItemType", "Lcom/cccis/cccone/domainobjects/SopItemType;", "historyItems", "", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopHistoryItemDto;", "<init>", "(JILcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/cccis/cccone/domainobjects/SopItemType;Ljava/util/List;)V", "getWorkfileID", "()J", "getSopItemID", "()I", "getSopItemStatus", "()Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "getSopItemName", "()Ljava/lang/String;", "getSopItemName2", "getModifiedDateTime", "()Ljava/util/Date;", "getSequence", "getSopItemDescription", "getSopItemDescription2", "getTrainingUrl", "getRepairOrderSopItemID", "getSopItemType", "()Lcom/cccis/cccone/domainobjects/SopItemType;", "getHistoryItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileSopItemDto implements Parcelable {
    private final List<SopHistoryItemDto> historyItems;
    private final Date modifiedDateTime;
    private final long repairOrderSopItemID;
    private final int sequence;
    private final String sopItemDescription;
    private final String sopItemDescription2;
    private final int sopItemID;
    private final String sopItemName;
    private final String sopItemName2;
    private final WorkFileSopItemStatusType sopItemStatus;
    private final SopItemType sopItemType;
    private final String trainingUrl;
    private final long workfileID;
    public static final Parcelable.Creator<WorkfileSopItemDto> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SopItemDetailDto.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkfileSopItemDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileSopItemDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            int i = parcel.readInt();
            WorkFileSopItemStatusType workFileSopItemStatusTypeValueOf = WorkFileSopItemStatusType.valueOf(parcel.readString());
            String string = parcel.readString();
            String string2 = parcel.readString();
            Date date = (Date) parcel.readSerializable();
            int i2 = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            long j2 = parcel.readLong();
            SopItemType sopItemTypeValueOf = SopItemType.valueOf(parcel.readString());
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(SopHistoryItemDto.CREATOR.createFromParcel(parcel));
            }
            return new WorkfileSopItemDto(j, i, workFileSopItemStatusTypeValueOf, string, string2, date, i2, string3, string4, string5, j2, sopItemTypeValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileSopItemDto[] newArray(int i) {
            return new WorkfileSopItemDto[i];
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileID() {
        return this.workfileID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTrainingUrl() {
        return this.trainingUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final SopItemType getSopItemType() {
        return this.sopItemType;
    }

    public final List<SopHistoryItemDto> component13() {
        return this.historyItems;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSopItemID() {
        return this.sopItemID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSopItemName() {
        return this.sopItemName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSopItemName2() {
        return this.sopItemName2;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSopItemDescription() {
        return this.sopItemDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSopItemDescription2() {
        return this.sopItemDescription2;
    }

    public final WorkfileSopItemDto copy(long workfileID, int sopItemID, WorkFileSopItemStatusType sopItemStatus, String sopItemName, String sopItemName2, Date modifiedDateTime, int sequence, String sopItemDescription, String sopItemDescription2, String trainingUrl, long repairOrderSopItemID, SopItemType sopItemType, List<SopHistoryItemDto> historyItems) {
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        Intrinsics.checkNotNullParameter(sopItemName, "sopItemName");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(sopItemType, "sopItemType");
        Intrinsics.checkNotNullParameter(historyItems, "historyItems");
        return new WorkfileSopItemDto(workfileID, sopItemID, sopItemStatus, sopItemName, sopItemName2, modifiedDateTime, sequence, sopItemDescription, sopItemDescription2, trainingUrl, repairOrderSopItemID, sopItemType, historyItems);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileSopItemDto)) {
            return false;
        }
        WorkfileSopItemDto workfileSopItemDto = (WorkfileSopItemDto) other;
        return this.workfileID == workfileSopItemDto.workfileID && this.sopItemID == workfileSopItemDto.sopItemID && this.sopItemStatus == workfileSopItemDto.sopItemStatus && Intrinsics.areEqual(this.sopItemName, workfileSopItemDto.sopItemName) && Intrinsics.areEqual(this.sopItemName2, workfileSopItemDto.sopItemName2) && Intrinsics.areEqual(this.modifiedDateTime, workfileSopItemDto.modifiedDateTime) && this.sequence == workfileSopItemDto.sequence && Intrinsics.areEqual(this.sopItemDescription, workfileSopItemDto.sopItemDescription) && Intrinsics.areEqual(this.sopItemDescription2, workfileSopItemDto.sopItemDescription2) && Intrinsics.areEqual(this.trainingUrl, workfileSopItemDto.trainingUrl) && this.repairOrderSopItemID == workfileSopItemDto.repairOrderSopItemID && this.sopItemType == workfileSopItemDto.sopItemType && Intrinsics.areEqual(this.historyItems, workfileSopItemDto.historyItems);
    }

    public int hashCode() {
        int iHashCode = ((((((Long.hashCode(this.workfileID) * 31) + Integer.hashCode(this.sopItemID)) * 31) + this.sopItemStatus.hashCode()) * 31) + this.sopItemName.hashCode()) * 31;
        String str = this.sopItemName2;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.modifiedDateTime.hashCode()) * 31) + Integer.hashCode(this.sequence)) * 31;
        String str2 = this.sopItemDescription;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sopItemDescription2;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.trainingUrl;
        return ((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Long.hashCode(this.repairOrderSopItemID)) * 31) + this.sopItemType.hashCode()) * 31) + this.historyItems.hashCode();
    }

    public String toString() {
        return "WorkfileSopItemDto(workfileID=" + this.workfileID + ", sopItemID=" + this.sopItemID + ", sopItemStatus=" + this.sopItemStatus + ", sopItemName=" + this.sopItemName + ", sopItemName2=" + this.sopItemName2 + ", modifiedDateTime=" + this.modifiedDateTime + ", sequence=" + this.sequence + ", sopItemDescription=" + this.sopItemDescription + ", sopItemDescription2=" + this.sopItemDescription2 + ", trainingUrl=" + this.trainingUrl + ", repairOrderSopItemID=" + this.repairOrderSopItemID + ", sopItemType=" + this.sopItemType + ", historyItems=" + this.historyItems + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.workfileID);
        dest.writeInt(this.sopItemID);
        dest.writeString(this.sopItemStatus.name());
        dest.writeString(this.sopItemName);
        dest.writeString(this.sopItemName2);
        dest.writeSerializable(this.modifiedDateTime);
        dest.writeInt(this.sequence);
        dest.writeString(this.sopItemDescription);
        dest.writeString(this.sopItemDescription2);
        dest.writeString(this.trainingUrl);
        dest.writeLong(this.repairOrderSopItemID);
        dest.writeString(this.sopItemType.name());
        List<SopHistoryItemDto> list = this.historyItems;
        dest.writeInt(list.size());
        Iterator<SopHistoryItemDto> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public WorkfileSopItemDto(long j, int i, WorkFileSopItemStatusType sopItemStatus, String sopItemName, String str, Date modifiedDateTime, int i2, String str2, String str3, String str4, long j2, SopItemType sopItemType, List<SopHistoryItemDto> historyItems) {
        Intrinsics.checkNotNullParameter(sopItemStatus, "sopItemStatus");
        Intrinsics.checkNotNullParameter(sopItemName, "sopItemName");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        Intrinsics.checkNotNullParameter(sopItemType, "sopItemType");
        Intrinsics.checkNotNullParameter(historyItems, "historyItems");
        this.workfileID = j;
        this.sopItemID = i;
        this.sopItemStatus = sopItemStatus;
        this.sopItemName = sopItemName;
        this.sopItemName2 = str;
        this.modifiedDateTime = modifiedDateTime;
        this.sequence = i2;
        this.sopItemDescription = str2;
        this.sopItemDescription2 = str3;
        this.trainingUrl = str4;
        this.repairOrderSopItemID = j2;
        this.sopItemType = sopItemType;
        this.historyItems = historyItems;
    }

    public final long getWorkfileID() {
        return this.workfileID;
    }

    public final int getSopItemID() {
        return this.sopItemID;
    }

    public final WorkFileSopItemStatusType getSopItemStatus() {
        return this.sopItemStatus;
    }

    public final String getSopItemName() {
        return this.sopItemName;
    }

    public final String getSopItemName2() {
        return this.sopItemName2;
    }

    public final Date getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final String getSopItemDescription() {
        return this.sopItemDescription;
    }

    public final String getSopItemDescription2() {
        return this.sopItemDescription2;
    }

    public final String getTrainingUrl() {
        return this.trainingUrl;
    }

    public final long getRepairOrderSopItemID() {
        return this.repairOrderSopItemID;
    }

    public final SopItemType getSopItemType() {
        return this.sopItemType;
    }

    public final List<SopHistoryItemDto> getHistoryItems() {
        return this.historyItems;
    }
}
