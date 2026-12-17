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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 12\u00020\u0001:\u00011BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\r\u0010\u0011J\u0006\u0010\u001c\u001a\u00020\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0006\u0010%\u001a\u00020\bJ\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\bHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00062"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestionDto;", "Landroid/os/Parcelable;", "type", "", "category", "questionText", "dependencyKey", "relatedUniversalKey", "", "relatedLocationId", "answers", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationAnswerDto;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "question", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;)V", "getType", "()Ljava/lang/String;", "getCategory", "getQuestionText", "getDependencyKey", "getRelatedUniversalKey", "()I", "getRelatedLocationId", "getAnswers", "()Ljava/util/List;", "toDomainObject", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisambiguationQuestionDto implements Parcelable {
    private final List<DisambiguationAnswerDto> answers;
    private final String category;
    private final String dependencyKey;
    private final String questionText;
    private final String relatedLocationId;
    private final int relatedUniversalKey;
    private final String type;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<DisambiguationQuestionDto> CREATOR = new Creator();

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DisambiguationQuestionDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DisambiguationQuestionDto createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i = parcel.readInt();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList2.add(DisambiguationAnswerDto.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new DisambiguationQuestionDto(string, string2, string3, string4, i, string5, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DisambiguationQuestionDto[] newArray(int i) {
            return new DisambiguationQuestionDto[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisambiguationQuestionDto copy$default(DisambiguationQuestionDto disambiguationQuestionDto, String str, String str2, String str3, String str4, int i, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = disambiguationQuestionDto.type;
        }
        if ((i2 & 2) != 0) {
            str2 = disambiguationQuestionDto.category;
        }
        if ((i2 & 4) != 0) {
            str3 = disambiguationQuestionDto.questionText;
        }
        if ((i2 & 8) != 0) {
            str4 = disambiguationQuestionDto.dependencyKey;
        }
        if ((i2 & 16) != 0) {
            i = disambiguationQuestionDto.relatedUniversalKey;
        }
        if ((i2 & 32) != 0) {
            str5 = disambiguationQuestionDto.relatedLocationId;
        }
        if ((i2 & 64) != 0) {
            list = disambiguationQuestionDto.answers;
        }
        String str6 = str5;
        List list2 = list;
        int i3 = i;
        String str7 = str3;
        return disambiguationQuestionDto.copy(str, str2, str7, str4, i3, str6, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDependencyKey() {
        return this.dependencyKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRelatedUniversalKey() {
        return this.relatedUniversalKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRelatedLocationId() {
        return this.relatedLocationId;
    }

    public final List<DisambiguationAnswerDto> component7() {
        return this.answers;
    }

    public final DisambiguationQuestionDto copy(String type, String category, String questionText, String dependencyKey, int relatedUniversalKey, String relatedLocationId, List<DisambiguationAnswerDto> answers) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(category, "category");
        return new DisambiguationQuestionDto(type, category, questionText, dependencyKey, relatedUniversalKey, relatedLocationId, answers);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisambiguationQuestionDto)) {
            return false;
        }
        DisambiguationQuestionDto disambiguationQuestionDto = (DisambiguationQuestionDto) other;
        return Intrinsics.areEqual(this.type, disambiguationQuestionDto.type) && Intrinsics.areEqual(this.category, disambiguationQuestionDto.category) && Intrinsics.areEqual(this.questionText, disambiguationQuestionDto.questionText) && Intrinsics.areEqual(this.dependencyKey, disambiguationQuestionDto.dependencyKey) && this.relatedUniversalKey == disambiguationQuestionDto.relatedUniversalKey && Intrinsics.areEqual(this.relatedLocationId, disambiguationQuestionDto.relatedLocationId) && Intrinsics.areEqual(this.answers, disambiguationQuestionDto.answers);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.category.hashCode()) * 31;
        String str = this.questionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.dependencyKey;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.relatedUniversalKey)) * 31;
        String str3 = this.relatedLocationId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<DisambiguationAnswerDto> list = this.answers;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DisambiguationQuestionDto(type=" + this.type + ", category=" + this.category + ", questionText=" + this.questionText + ", dependencyKey=" + this.dependencyKey + ", relatedUniversalKey=" + this.relatedUniversalKey + ", relatedLocationId=" + this.relatedLocationId + ", answers=" + this.answers + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type);
        dest.writeString(this.category);
        dest.writeString(this.questionText);
        dest.writeString(this.dependencyKey);
        dest.writeInt(this.relatedUniversalKey);
        dest.writeString(this.relatedLocationId);
        List<DisambiguationAnswerDto> list = this.answers;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<DisambiguationAnswerDto> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public DisambiguationQuestionDto(String type, String category, String str, String str2, int i, String str3, List<DisambiguationAnswerDto> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(category, "category");
        this.type = type;
        this.category = category;
        this.questionText = str;
        this.dependencyKey = str2;
        this.relatedUniversalKey = i;
        this.relatedLocationId = str3;
        this.answers = list;
    }

    public /* synthetic */ DisambiguationQuestionDto(String str, String str2, String str3, String str4, int i, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, i, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : list);
    }

    public final String getType() {
        return this.type;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getQuestionText() {
        return this.questionText;
    }

    public final String getDependencyKey() {
        return this.dependencyKey;
    }

    public final int getRelatedUniversalKey() {
        return this.relatedUniversalKey;
    }

    public final String getRelatedLocationId() {
        return this.relatedLocationId;
    }

    public final List<DisambiguationAnswerDto> getAnswers() {
        return this.answers;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DisambiguationQuestionDto(DisambiguationQuestion question) {
        Intrinsics.checkNotNullParameter(question, "question");
        String type = question.getType();
        String category = question.getCategory();
        String questionText = question.getQuestionText();
        String dependencyKey = question.getDependencyKey();
        int relatedUniversalKey = question.getRelatedUniversalKey();
        String relatedLocationId = question.getRelatedLocationId();
        List<DisambiguationAnswer> answers = question.getAnswers();
        this(type, category, questionText, dependencyKey, relatedUniversalKey, relatedLocationId, answers != null ? DisambiguationAnswerDto.INSTANCE.toDisambiguationAnswerDtoList(answers) : null);
    }

    public final DisambiguationQuestion toDomainObject() {
        String str = this.type;
        String str2 = this.category;
        String str3 = this.questionText;
        String str4 = this.dependencyKey;
        int i = this.relatedUniversalKey;
        String str5 = this.relatedLocationId;
        List<DisambiguationAnswerDto> list = this.answers;
        return new DisambiguationQuestion(str, str2, str3, str4, i, str5, list != null ? DisambiguationAnswerDto.INSTANCE.toDisambiguationAnswerDOList(list) : null, null, 128, null);
    }

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00070\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestionDto$Companion;", "", "<init>", "()V", "toDisambiguationQuestionDtoList", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestionDto;", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestion;", "toDisambiguationQuestionDOList", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<DisambiguationQuestionDto> toDisambiguationQuestionDtoList(List<DisambiguationQuestion> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<DisambiguationQuestion> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new DisambiguationQuestionDto((DisambiguationQuestion) it.next()));
            }
            return arrayList;
        }

        public final List<DisambiguationQuestion> toDisambiguationQuestionDOList(List<DisambiguationQuestionDto> list) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            List<DisambiguationQuestionDto> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((DisambiguationQuestionDto) it.next()).toDomainObject());
            }
            return arrayList;
        }
    }
}
