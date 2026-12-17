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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0001AB\u0081\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0011\u0010\u0015J\u0006\u0010%\u001a\u00020\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u00104\u001a\u000205J\u0014\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0083\u0004J\n\u0010:\u001a\u000205HÖ\u0081\u0004J\n\u0010;\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u000205R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017¨\u0006B"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/GraphicDataDto;", "Landroid/os/Parcelable;", "id", "", "artId", "artImageUrl", "groupId", "", "groupOrder", "subGroupId", "subGroupOrder", "groupDescription", "groupDescription1", "groupDescription2", "subGroupDescription", "subGroupDescription1", "subGroupDescription2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SSSSLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "graphicData", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "(Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;)V", "getId", "()Ljava/lang/String;", "getArtId", "getArtImageUrl", "getGroupId", "()S", "getGroupOrder", "getSubGroupId", "getSubGroupOrder", "getGroupDescription", "getGroupDescription1", "getGroupDescription2", "getSubGroupDescription", "getSubGroupDescription1", "getSubGroupDescription2", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GraphicDataDto implements Parcelable {
    private final String artId;
    private final String artImageUrl;
    private final String groupDescription;
    private final String groupDescription1;
    private final String groupDescription2;
    private final short groupId;
    private final short groupOrder;
    private final String id;
    private final String subGroupDescription;
    private final String subGroupDescription1;
    private final String subGroupDescription2;
    private final short subGroupId;
    private final short subGroupOrder;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<GraphicDataDto> CREATOR = new Creator();

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GraphicDataDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GraphicDataDto createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GraphicDataDto(parcel.readString(), parcel.readString(), parcel.readString(), (short) parcel.readInt(), (short) parcel.readInt(), (short) parcel.readInt(), (short) parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GraphicDataDto[] newArray(int i) {
            return new GraphicDataDto[i];
        }
    }

    public static /* synthetic */ GraphicDataDto copy$default(GraphicDataDto graphicDataDto, String str, String str2, String str3, short s, short s2, short s3, short s4, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = graphicDataDto.id;
        }
        return graphicDataDto.copy(str, (i & 2) != 0 ? graphicDataDto.artId : str2, (i & 4) != 0 ? graphicDataDto.artImageUrl : str3, (i & 8) != 0 ? graphicDataDto.groupId : s, (i & 16) != 0 ? graphicDataDto.groupOrder : s2, (i & 32) != 0 ? graphicDataDto.subGroupId : s3, (i & 64) != 0 ? graphicDataDto.subGroupOrder : s4, (i & 128) != 0 ? graphicDataDto.groupDescription : str4, (i & 256) != 0 ? graphicDataDto.groupDescription1 : str5, (i & 512) != 0 ? graphicDataDto.groupDescription2 : str6, (i & 1024) != 0 ? graphicDataDto.subGroupDescription : str7, (i & 2048) != 0 ? graphicDataDto.subGroupDescription1 : str8, (i & 4096) != 0 ? graphicDataDto.subGroupDescription2 : str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGroupDescription2() {
        return this.groupDescription2;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSubGroupDescription() {
        return this.subGroupDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSubGroupDescription1() {
        return this.subGroupDescription1;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSubGroupDescription2() {
        return this.subGroupDescription2;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getArtId() {
        return this.artId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArtImageUrl() {
        return this.artImageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final short getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final short getGroupOrder() {
        return this.groupOrder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final short getSubGroupId() {
        return this.subGroupId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final short getSubGroupOrder() {
        return this.subGroupOrder;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGroupDescription() {
        return this.groupDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGroupDescription1() {
        return this.groupDescription1;
    }

    public final GraphicDataDto copy(String id, String artId, String artImageUrl, short groupId, short groupOrder, short subGroupId, short subGroupOrder, String groupDescription, String groupDescription1, String groupDescription2, String subGroupDescription, String subGroupDescription1, String subGroupDescription2) {
        return new GraphicDataDto(id, artId, artImageUrl, groupId, groupOrder, subGroupId, subGroupOrder, groupDescription, groupDescription1, groupDescription2, subGroupDescription, subGroupDescription1, subGroupDescription2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphicDataDto)) {
            return false;
        }
        GraphicDataDto graphicDataDto = (GraphicDataDto) other;
        return Intrinsics.areEqual(this.id, graphicDataDto.id) && Intrinsics.areEqual(this.artId, graphicDataDto.artId) && Intrinsics.areEqual(this.artImageUrl, graphicDataDto.artImageUrl) && this.groupId == graphicDataDto.groupId && this.groupOrder == graphicDataDto.groupOrder && this.subGroupId == graphicDataDto.subGroupId && this.subGroupOrder == graphicDataDto.subGroupOrder && Intrinsics.areEqual(this.groupDescription, graphicDataDto.groupDescription) && Intrinsics.areEqual(this.groupDescription1, graphicDataDto.groupDescription1) && Intrinsics.areEqual(this.groupDescription2, graphicDataDto.groupDescription2) && Intrinsics.areEqual(this.subGroupDescription, graphicDataDto.subGroupDescription) && Intrinsics.areEqual(this.subGroupDescription1, graphicDataDto.subGroupDescription1) && Intrinsics.areEqual(this.subGroupDescription2, graphicDataDto.subGroupDescription2);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.artId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.artImageUrl;
        int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Short.hashCode(this.groupId)) * 31) + Short.hashCode(this.groupOrder)) * 31) + Short.hashCode(this.subGroupId)) * 31) + Short.hashCode(this.subGroupOrder)) * 31;
        String str4 = this.groupDescription;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.groupDescription1;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.groupDescription2;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subGroupDescription;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.subGroupDescription1;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subGroupDescription2;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.artId;
        String str3 = this.artImageUrl;
        short s = this.groupId;
        short s2 = this.groupOrder;
        short s3 = this.subGroupId;
        short s4 = this.subGroupOrder;
        return "GraphicDataDto(id=" + str + ", artId=" + str2 + ", artImageUrl=" + str3 + ", groupId=" + ((int) s) + ", groupOrder=" + ((int) s2) + ", subGroupId=" + ((int) s3) + ", subGroupOrder=" + ((int) s4) + ", groupDescription=" + this.groupDescription + ", groupDescription1=" + this.groupDescription1 + ", groupDescription2=" + this.groupDescription2 + ", subGroupDescription=" + this.subGroupDescription + ", subGroupDescription1=" + this.subGroupDescription1 + ", subGroupDescription2=" + this.subGroupDescription2 + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.artId);
        dest.writeString(this.artImageUrl);
        dest.writeInt(this.groupId);
        dest.writeInt(this.groupOrder);
        dest.writeInt(this.subGroupId);
        dest.writeInt(this.subGroupOrder);
        dest.writeString(this.groupDescription);
        dest.writeString(this.groupDescription1);
        dest.writeString(this.groupDescription2);
        dest.writeString(this.subGroupDescription);
        dest.writeString(this.subGroupDescription1);
        dest.writeString(this.subGroupDescription2);
    }

    public GraphicDataDto(String str, String str2, String str3, short s, short s2, short s3, short s4, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.id = str;
        this.artId = str2;
        this.artImageUrl = str3;
        this.groupId = s;
        this.groupOrder = s2;
        this.subGroupId = s3;
        this.subGroupOrder = s4;
        this.groupDescription = str4;
        this.groupDescription1 = str5;
        this.groupDescription2 = str6;
        this.subGroupDescription = str7;
        this.subGroupDescription1 = str8;
        this.subGroupDescription2 = str9;
    }

    public final String getId() {
        return this.id;
    }

    public final String getArtId() {
        return this.artId;
    }

    public final String getArtImageUrl() {
        return this.artImageUrl;
    }

    public final short getGroupId() {
        return this.groupId;
    }

    public final short getGroupOrder() {
        return this.groupOrder;
    }

    public final short getSubGroupId() {
        return this.subGroupId;
    }

    public final short getSubGroupOrder() {
        return this.subGroupOrder;
    }

    public final String getGroupDescription() {
        return this.groupDescription;
    }

    public final String getGroupDescription1() {
        return this.groupDescription1;
    }

    public final String getGroupDescription2() {
        return this.groupDescription2;
    }

    public final String getSubGroupDescription() {
        return this.subGroupDescription;
    }

    public final String getSubGroupDescription1() {
        return this.subGroupDescription1;
    }

    public final String getSubGroupDescription2() {
        return this.subGroupDescription2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GraphicDataDto(GraphicData graphicData) {
        this(graphicData.getId(), graphicData.getArtId(), graphicData.getArtImageUrl(), graphicData.getGroupId(), graphicData.getGroupOrder(), graphicData.getSubGroupId(), graphicData.getSubGroupOrder(), graphicData.getGroupDescription(), graphicData.getGroupDescription1(), graphicData.getGroupDescription2(), graphicData.getSubGroupDescription(), graphicData.getSubGroupDescription1(), graphicData.getSubGroupDescription2());
        Intrinsics.checkNotNullParameter(graphicData, "graphicData");
    }

    public final GraphicData toDomainObject() {
        return new GraphicData(this.id, this.artId, this.artImageUrl, this.groupId, this.groupOrder, this.subGroupId, this.subGroupOrder, this.groupDescription, this.groupDescription1, this.groupDescription2, this.subGroupDescription, this.subGroupDescription1, this.subGroupDescription2);
    }

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/GraphicDataDto$Companion;", "", "<init>", "()V", "toDisambiguationGraphicDtoList", "", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicDataDto;", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicData;", "toDisambiguationGraphicDOList", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<GraphicDataDto> toDisambiguationGraphicDtoList(List<GraphicData> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<GraphicData> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new GraphicDataDto((GraphicData) it.next()));
            }
            return arrayList;
        }

        public final List<GraphicData> toDisambiguationGraphicDOList(List<GraphicDataDto> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<GraphicDataDto> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((GraphicDataDto) it.next()).toDomainObject());
            }
            return arrayList;
        }
    }
}
