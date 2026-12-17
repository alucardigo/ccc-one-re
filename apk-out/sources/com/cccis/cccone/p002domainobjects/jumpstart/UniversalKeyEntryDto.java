package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartBeginResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001.BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ\u0006\u0010\u0019\u001a\u00020\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003JW\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\"\u001a\u00020\u0003J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0006HÖ\u0081\u0004J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014¨\u0006/"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntryDto;", "Landroid/os/Parcelable;", "groupId", "", "groupOrder", "order", "", "groupName", FirebaseAnalytics.Param.LOCATION, "universalKey", "description", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "key", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;", "(Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;)V", "getGroupId", "()I", "getGroupOrder", "getOrder", "()Ljava/lang/String;", "getGroupName", "getLocation", "getUniversalKey", "getDescription", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UniversalKeyEntryDto implements Parcelable {
    private final String description;
    private final int groupId;
    private final String groupName;
    private final int groupOrder;
    private final String location;
    private final String order;
    private final int universalKey;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<UniversalKeyEntryDto> CREATOR = new Creator();

    /* JADX INFO: compiled from: JumpStartBeginResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UniversalKeyEntryDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalKeyEntryDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UniversalKeyEntryDto(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UniversalKeyEntryDto[] newArray(int i) {
            return new UniversalKeyEntryDto[i];
        }
    }

    public static /* synthetic */ UniversalKeyEntryDto copy$default(UniversalKeyEntryDto universalKeyEntryDto, int i, int i2, String str, String str2, String str3, int i3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = universalKeyEntryDto.groupId;
        }
        if ((i4 & 2) != 0) {
            i2 = universalKeyEntryDto.groupOrder;
        }
        if ((i4 & 4) != 0) {
            str = universalKeyEntryDto.order;
        }
        if ((i4 & 8) != 0) {
            str2 = universalKeyEntryDto.groupName;
        }
        if ((i4 & 16) != 0) {
            str3 = universalKeyEntryDto.location;
        }
        if ((i4 & 32) != 0) {
            i3 = universalKeyEntryDto.universalKey;
        }
        if ((i4 & 64) != 0) {
            str4 = universalKeyEntryDto.description;
        }
        int i5 = i3;
        String str5 = str4;
        String str6 = str3;
        String str7 = str;
        return universalKeyEntryDto.copy(i, i2, str7, str2, str6, i5, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGroupOrder() {
        return this.groupOrder;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUniversalKey() {
        return this.universalKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final UniversalKeyEntryDto copy(int groupId, int groupOrder, String order, String groupName, String location, int universalKey, String description) {
        return new UniversalKeyEntryDto(groupId, groupOrder, order, groupName, location, universalKey, description);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalKeyEntryDto)) {
            return false;
        }
        UniversalKeyEntryDto universalKeyEntryDto = (UniversalKeyEntryDto) other;
        return this.groupId == universalKeyEntryDto.groupId && this.groupOrder == universalKeyEntryDto.groupOrder && Intrinsics.areEqual(this.order, universalKeyEntryDto.order) && Intrinsics.areEqual(this.groupName, universalKeyEntryDto.groupName) && Intrinsics.areEqual(this.location, universalKeyEntryDto.location) && this.universalKey == universalKeyEntryDto.universalKey && Intrinsics.areEqual(this.description, universalKeyEntryDto.description);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.groupId) * 31) + Integer.hashCode(this.groupOrder)) * 31;
        String str = this.order;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.groupName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.location;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.universalKey)) * 31;
        String str4 = this.description;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "UniversalKeyEntryDto(groupId=" + this.groupId + ", groupOrder=" + this.groupOrder + ", order=" + this.order + ", groupName=" + this.groupName + ", location=" + this.location + ", universalKey=" + this.universalKey + ", description=" + this.description + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.groupId);
        dest.writeInt(this.groupOrder);
        dest.writeString(this.order);
        dest.writeString(this.groupName);
        dest.writeString(this.location);
        dest.writeInt(this.universalKey);
        dest.writeString(this.description);
    }

    public UniversalKeyEntryDto(int i, int i2, String str, String str2, String str3, int i3, String str4) {
        this.groupId = i;
        this.groupOrder = i2;
        this.order = str;
        this.groupName = str2;
        this.location = str3;
        this.universalKey = i3;
        this.description = str4;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final int getGroupOrder() {
        return this.groupOrder;
    }

    public final String getOrder() {
        return this.order;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getLocation() {
        return this.location;
    }

    public final int getUniversalKey() {
        return this.universalKey;
    }

    public final String getDescription() {
        return this.description;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniversalKeyEntryDto(UniversalKeyEntry key) {
        this(key.getGroupId(), key.getGroupOrder(), key.getOrder(), key.getGroupName(), key.getLocation(), key.getUniversalKey(), key.getDescription());
        Intrinsics.checkNotNullParameter(key, "key");
    }

    public final UniversalKeyEntry toDomainObject() {
        return new UniversalKeyEntry(this.groupId, this.groupOrder, this.order, this.groupName, this.location, this.universalKey, this.description);
    }

    /* JADX INFO: compiled from: JumpStartBeginResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntryDto$Companion;", "", "<init>", "()V", "toUKEntryDtoList", "", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntryDto;", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntry;", "toUKEntryDOList", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<UniversalKeyEntryDto> toUKEntryDtoList(List<UniversalKeyEntry> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<UniversalKeyEntry> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new UniversalKeyEntryDto((UniversalKeyEntry) it.next()));
            }
            return arrayList;
        }

        public final List<UniversalKeyEntry> toUKEntryDOList(List<UniversalKeyEntryDto> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<UniversalKeyEntryDto> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((UniversalKeyEntryDto) it.next()).toDomainObject());
            }
            return arrayList;
        }
    }
}
