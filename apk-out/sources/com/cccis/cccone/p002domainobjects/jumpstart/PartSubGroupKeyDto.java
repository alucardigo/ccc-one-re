package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001(B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\fJ\u0006\u0010\u0014\u001a\u00020\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J=\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006)"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKeyDto;", "Landroid/os/Parcelable;", "key", "", "subGroupID", "", "groupID", "subGroupOrder", "groupOrder", "<init>", "(Ljava/lang/String;SSSS)V", "Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKey;", "(Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKey;)V", "getKey", "()Ljava/lang/String;", "getSubGroupID", "()S", "getGroupID", "getSubGroupOrder", "getGroupOrder", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartSubGroupKeyDto implements Parcelable {
    private final short groupID;
    private final short groupOrder;
    private final String key;
    private final short subGroupID;
    private final short subGroupOrder;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<PartSubGroupKeyDto> CREATOR = new Creator();

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PartSubGroupKeyDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PartSubGroupKeyDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PartSubGroupKeyDto(parcel.readString(), (short) parcel.readInt(), (short) parcel.readInt(), (short) parcel.readInt(), (short) parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PartSubGroupKeyDto[] newArray(int i) {
            return new PartSubGroupKeyDto[i];
        }
    }

    public static /* synthetic */ PartSubGroupKeyDto copy$default(PartSubGroupKeyDto partSubGroupKeyDto, String str, short s, short s2, short s3, short s4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partSubGroupKeyDto.key;
        }
        if ((i & 2) != 0) {
            s = partSubGroupKeyDto.subGroupID;
        }
        if ((i & 4) != 0) {
            s2 = partSubGroupKeyDto.groupID;
        }
        if ((i & 8) != 0) {
            s3 = partSubGroupKeyDto.subGroupOrder;
        }
        if ((i & 16) != 0) {
            s4 = partSubGroupKeyDto.groupOrder;
        }
        short s5 = s4;
        short s6 = s2;
        return partSubGroupKeyDto.copy(str, s, s6, s3, s5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final short getSubGroupID() {
        return this.subGroupID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final short getGroupID() {
        return this.groupID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final short getSubGroupOrder() {
        return this.subGroupOrder;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final short getGroupOrder() {
        return this.groupOrder;
    }

    public final PartSubGroupKeyDto copy(String key, short subGroupID, short groupID, short subGroupOrder, short groupOrder) {
        return new PartSubGroupKeyDto(key, subGroupID, groupID, subGroupOrder, groupOrder);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartSubGroupKeyDto)) {
            return false;
        }
        PartSubGroupKeyDto partSubGroupKeyDto = (PartSubGroupKeyDto) other;
        return Intrinsics.areEqual(this.key, partSubGroupKeyDto.key) && this.subGroupID == partSubGroupKeyDto.subGroupID && this.groupID == partSubGroupKeyDto.groupID && this.subGroupOrder == partSubGroupKeyDto.subGroupOrder && this.groupOrder == partSubGroupKeyDto.groupOrder;
    }

    public int hashCode() {
        String str = this.key;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + Short.hashCode(this.subGroupID)) * 31) + Short.hashCode(this.groupID)) * 31) + Short.hashCode(this.subGroupOrder)) * 31) + Short.hashCode(this.groupOrder);
    }

    public String toString() {
        return "PartSubGroupKeyDto(key=" + this.key + ", subGroupID=" + ((int) this.subGroupID) + ", groupID=" + ((int) this.groupID) + ", subGroupOrder=" + ((int) this.subGroupOrder) + ", groupOrder=" + ((int) this.groupOrder) + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.key);
        dest.writeInt(this.subGroupID);
        dest.writeInt(this.groupID);
        dest.writeInt(this.subGroupOrder);
        dest.writeInt(this.groupOrder);
    }

    public PartSubGroupKeyDto(String str, short s, short s2, short s3, short s4) {
        this.key = str;
        this.subGroupID = s;
        this.groupID = s2;
        this.subGroupOrder = s3;
        this.groupOrder = s4;
    }

    public final String getKey() {
        return this.key;
    }

    public final short getSubGroupID() {
        return this.subGroupID;
    }

    public final short getGroupID() {
        return this.groupID;
    }

    public final short getSubGroupOrder() {
        return this.subGroupOrder;
    }

    public final short getGroupOrder() {
        return this.groupOrder;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PartSubGroupKeyDto(PartSubGroupKey key) {
        this(key.getKey(), key.getSubGroupID(), key.getGroupID(), key.getSubGroupOrder(), key.getGroupOrder());
        Intrinsics.checkNotNullParameter(key, "key");
    }

    public final PartSubGroupKey toDomainObject() {
        return new PartSubGroupKey(this.key, this.subGroupID, this.groupID, this.subGroupOrder, this.groupOrder);
    }

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKeyDto$Companion;", "", "<init>", "()V", "toPartSubgroupKeyDtoList", "", "Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKeyDto;", "Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKey;", "toPartSubgroupKeyDOList", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<PartSubGroupKeyDto> toPartSubgroupKeyDtoList(List<PartSubGroupKey> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<PartSubGroupKey> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new PartSubGroupKeyDto((PartSubGroupKey) it.next()));
            }
            return arrayList;
        }

        public final List<PartSubGroupKey> toPartSubgroupKeyDOList(List<PartSubGroupKeyDto> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<PartSubGroupKeyDto> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((PartSubGroupKeyDto) it.next()).toDomainObject());
            }
            return arrayList;
        }
    }
}
