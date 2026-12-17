package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00018Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0010\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0011\u0010\u0015J\u0006\u0010\"\u001a\u00020\u0014J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\u001d\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0010\u0018\u00010\u000fHÆ\u0003J{\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0010\u0018\u00010\u000fHÆ\u0001J\u0006\u0010+\u001a\u00020,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0083\u0004J\n\u00101\u001a\u00020,HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020,R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR%\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00069"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswerDto;", "Landroid/os/Parcelable;", "answerText", "", "key", "callouts", "", "", "subGroupKeys", "Lcom/cccis/cccone/domainobjects/jumpstart/PartSubGroupKeyDto;", "acknowledgment", "Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgmentDto;", "aiRecommendation", "Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendationDto;", "subGroupCallouts", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgmentDto;Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendationDto;Ljava/util/Map;)V", "answer", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;)V", "getAnswerText", "()Ljava/lang/String;", "getKey", "getCallouts", "()Ljava/util/List;", "getSubGroupKeys", "getAcknowledgment", "()Lcom/cccis/cccone/domainobjects/jumpstart/FacetAcknowledgmentDto;", "getAiRecommendation", "()Lcom/cccis/cccone/domainobjects/jumpstart/AiRecommendationDto;", "getSubGroupCallouts", "()Ljava/util/Map;", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisambiguationAnswerDto implements Parcelable {
    private final FacetAcknowledgmentDto acknowledgment;
    private final AiRecommendationDto aiRecommendation;
    private final String answerText;
    private final List<Number> callouts;
    private final String key;
    private final Map<String, Number[]> subGroupCallouts;
    private final List<PartSubGroupKeyDto> subGroupKeys;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DisambiguationAnswerDto> CREATOR = new Creator();

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DisambiguationAnswerDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable.Creator
        public final DisambiguationAnswerDto createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            LinkedHashMap linkedHashMap = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            ArrayList arrayList3 = arrayList;
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(PartSubGroupKeyDto.CREATOR.createFromParcel(parcel));
                }
            }
            ArrayList arrayList4 = arrayList2;
            FacetAcknowledgmentDto facetAcknowledgmentDtoCreateFromParcel = parcel.readInt() == 0 ? null : FacetAcknowledgmentDto.CREATOR.createFromParcel(parcel);
            AiRecommendationDto aiRecommendationDtoCreateFromParcel = parcel.readInt() == 0 ? null : AiRecommendationDto.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    String string3 = parcel.readString();
                    int i7 = parcel.readInt();
                    Number[] numberArr = new Number[i7];
                    for (int i8 = 0; i8 != i7; i8++) {
                        numberArr[i8] = parcel.readSerializable();
                    }
                    linkedHashMap2.put(string3, numberArr);
                }
                linkedHashMap = linkedHashMap2;
            }
            return new DisambiguationAnswerDto(string, string2, arrayList3, arrayList4, facetAcknowledgmentDtoCreateFromParcel, aiRecommendationDtoCreateFromParcel, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DisambiguationAnswerDto[] newArray(int i) {
            return new DisambiguationAnswerDto[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisambiguationAnswerDto copy$default(DisambiguationAnswerDto disambiguationAnswerDto, String str, String str2, List list, List list2, FacetAcknowledgmentDto facetAcknowledgmentDto, AiRecommendationDto aiRecommendationDto, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = disambiguationAnswerDto.answerText;
        }
        if ((i & 2) != 0) {
            str2 = disambiguationAnswerDto.key;
        }
        if ((i & 4) != 0) {
            list = disambiguationAnswerDto.callouts;
        }
        if ((i & 8) != 0) {
            list2 = disambiguationAnswerDto.subGroupKeys;
        }
        if ((i & 16) != 0) {
            facetAcknowledgmentDto = disambiguationAnswerDto.acknowledgment;
        }
        if ((i & 32) != 0) {
            aiRecommendationDto = disambiguationAnswerDto.aiRecommendation;
        }
        if ((i & 64) != 0) {
            map = disambiguationAnswerDto.subGroupCallouts;
        }
        AiRecommendationDto aiRecommendationDto2 = aiRecommendationDto;
        Map map2 = map;
        FacetAcknowledgmentDto facetAcknowledgmentDto2 = facetAcknowledgmentDto;
        List list3 = list;
        return disambiguationAnswerDto.copy(str, str2, list3, list2, facetAcknowledgmentDto2, aiRecommendationDto2, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAnswerText() {
        return this.answerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    public final List<Number> component3() {
        return this.callouts;
    }

    public final List<PartSubGroupKeyDto> component4() {
        return this.subGroupKeys;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final FacetAcknowledgmentDto getAcknowledgment() {
        return this.acknowledgment;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AiRecommendationDto getAiRecommendation() {
        return this.aiRecommendation;
    }

    public final Map<String, Number[]> component7() {
        return this.subGroupCallouts;
    }

    public final DisambiguationAnswerDto copy(String answerText, String key, List<? extends Number> callouts, List<PartSubGroupKeyDto> subGroupKeys, FacetAcknowledgmentDto acknowledgment, AiRecommendationDto aiRecommendation, Map<String, Number[]> subGroupCallouts) {
        return new DisambiguationAnswerDto(answerText, key, callouts, subGroupKeys, acknowledgment, aiRecommendation, subGroupCallouts);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisambiguationAnswerDto)) {
            return false;
        }
        DisambiguationAnswerDto disambiguationAnswerDto = (DisambiguationAnswerDto) other;
        return Intrinsics.areEqual(this.answerText, disambiguationAnswerDto.answerText) && Intrinsics.areEqual(this.key, disambiguationAnswerDto.key) && Intrinsics.areEqual(this.callouts, disambiguationAnswerDto.callouts) && Intrinsics.areEqual(this.subGroupKeys, disambiguationAnswerDto.subGroupKeys) && Intrinsics.areEqual(this.acknowledgment, disambiguationAnswerDto.acknowledgment) && Intrinsics.areEqual(this.aiRecommendation, disambiguationAnswerDto.aiRecommendation) && Intrinsics.areEqual(this.subGroupCallouts, disambiguationAnswerDto.subGroupCallouts);
    }

    public int hashCode() {
        String str = this.answerText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.key;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Number> list = this.callouts;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<PartSubGroupKeyDto> list2 = this.subGroupKeys;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        FacetAcknowledgmentDto facetAcknowledgmentDto = this.acknowledgment;
        int iHashCode5 = (iHashCode4 + (facetAcknowledgmentDto == null ? 0 : facetAcknowledgmentDto.hashCode())) * 31;
        AiRecommendationDto aiRecommendationDto = this.aiRecommendation;
        int iHashCode6 = (iHashCode5 + (aiRecommendationDto == null ? 0 : aiRecommendationDto.hashCode())) * 31;
        Map<String, Number[]> map = this.subGroupCallouts;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "DisambiguationAnswerDto(answerText=" + this.answerText + ", key=" + this.key + ", callouts=" + this.callouts + ", subGroupKeys=" + this.subGroupKeys + ", acknowledgment=" + this.acknowledgment + ", aiRecommendation=" + this.aiRecommendation + ", subGroupCallouts=" + this.subGroupCallouts + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.answerText);
        dest.writeString(this.key);
        List<Number> list = this.callouts;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Number> it = list.iterator();
            while (it.hasNext()) {
                dest.writeSerializable(it.next());
            }
        }
        List<PartSubGroupKeyDto> list2 = this.subGroupKeys;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<PartSubGroupKeyDto> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        FacetAcknowledgmentDto facetAcknowledgmentDto = this.acknowledgment;
        if (facetAcknowledgmentDto == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            facetAcknowledgmentDto.writeToParcel(dest, flags);
        }
        AiRecommendationDto aiRecommendationDto = this.aiRecommendation;
        if (aiRecommendationDto == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aiRecommendationDto.writeToParcel(dest, flags);
        }
        Map<String, Number[]> map = this.subGroupCallouts;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, Number[]> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            Number[] value = entry.getValue();
            int length = value.length;
            dest.writeInt(length);
            for (int i = 0; i != length; i++) {
                dest.writeSerializable(value[i]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DisambiguationAnswerDto(String str, String str2, List<? extends Number> list, List<PartSubGroupKeyDto> list2, FacetAcknowledgmentDto facetAcknowledgmentDto, AiRecommendationDto aiRecommendationDto, Map<String, Number[]> map) {
        this.answerText = str;
        this.key = str2;
        this.callouts = list;
        this.subGroupKeys = list2;
        this.acknowledgment = facetAcknowledgmentDto;
        this.aiRecommendation = aiRecommendationDto;
        this.subGroupCallouts = map;
    }

    public /* synthetic */ DisambiguationAnswerDto(String str, String str2, List list, List list2, FacetAcknowledgmentDto facetAcknowledgmentDto, AiRecommendationDto aiRecommendationDto, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, list2, facetAcknowledgmentDto, (i & 32) != 0 ? null : aiRecommendationDto, (i & 64) != 0 ? null : map);
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final String getKey() {
        return this.key;
    }

    public final List<Number> getCallouts() {
        return this.callouts;
    }

    public final List<PartSubGroupKeyDto> getSubGroupKeys() {
        return this.subGroupKeys;
    }

    public final FacetAcknowledgmentDto getAcknowledgment() {
        return this.acknowledgment;
    }

    public final AiRecommendationDto getAiRecommendation() {
        return this.aiRecommendation;
    }

    public final Map<String, Number[]> getSubGroupCallouts() {
        return this.subGroupCallouts;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DisambiguationAnswerDto(DisambiguationAnswer answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        String answerText = answer.getAnswerText();
        String key = answer.getKey();
        List<Number> callouts = answer.getCallouts();
        List<PartSubGroupKey> subGroupKeys = answer.getSubGroupKeys();
        List<PartSubGroupKeyDto> partSubgroupKeyDtoList = subGroupKeys != null ? PartSubGroupKeyDto.INSTANCE.toPartSubgroupKeyDtoList(subGroupKeys) : null;
        FacetAcknowledgmentDto facetAcknowledgmentDto = answer.getAcknowledgment() != null ? new FacetAcknowledgmentDto(answer.getAcknowledgment()) : null;
        AiRecommendation aiRecommendation = answer.getAiRecommendation();
        this(answerText, key, callouts, partSubgroupKeyDtoList, facetAcknowledgmentDto, aiRecommendation != null ? new AiRecommendationDto(aiRecommendation) : null, answer.getSubGroupCallouts());
    }

    public final DisambiguationAnswer toDomainObject() {
        String str = this.answerText;
        String str2 = this.key;
        List<Number> list = this.callouts;
        List<PartSubGroupKeyDto> list2 = this.subGroupKeys;
        List<PartSubGroupKey> partSubgroupKeyDOList = list2 != null ? PartSubGroupKeyDto.INSTANCE.toPartSubgroupKeyDOList(list2) : null;
        FacetAcknowledgmentDto facetAcknowledgmentDto = this.acknowledgment;
        FacetAcknowledgment domainObject = facetAcknowledgmentDto != null ? facetAcknowledgmentDto.toDomainObject() : null;
        AiRecommendationDto aiRecommendationDto = this.aiRecommendation;
        return new DisambiguationAnswer(str, str2, list, partSubgroupKeyDOList, domainObject, aiRecommendationDto != null ? aiRecommendationDto.toDomainObject() : null, this.subGroupCallouts);
    }

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswerDto$Companion;", "", "<init>", "()V", "toDisambiguationAnswerDtoList", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswerDto;", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswer;", "toDisambiguationAnswerDOList", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<DisambiguationAnswerDto> toDisambiguationAnswerDtoList(List<DisambiguationAnswer> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<DisambiguationAnswer> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new DisambiguationAnswerDto((DisambiguationAnswer) it.next()));
            }
            return arrayList;
        }

        public final List<DisambiguationAnswer> toDisambiguationAnswerDOList(List<DisambiguationAnswerDto> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<DisambiguationAnswerDto> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((DisambiguationAnswerDto) it.next()).toDomainObject());
            }
            return arrayList;
        }
    }
}
