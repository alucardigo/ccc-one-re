package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisambiguationResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0007\u0010\u000bJ\u0006\u0010\u000f\u001a\u00020\nJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponseDto;", "Landroid/os/Parcelable;", "questions", "", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationQuestionDto;", "graphics", "Lcom/cccis/cccone/domainobjects/jumpstart/GraphicDataDto;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "resp", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;)V", "getQuestions", "()Ljava/util/List;", "getGraphics", "toDomainObject", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisambiguationResponseDto implements Parcelable {
    public static final Parcelable.Creator<DisambiguationResponseDto> CREATOR = new Creator();
    private final List<GraphicDataDto> graphics;
    private final List<DisambiguationQuestionDto> questions;

    /* JADX INFO: compiled from: DisambiguationResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DisambiguationResponseDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DisambiguationResponseDto createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(DisambiguationQuestionDto.CREATOR.createFromParcel(parcel));
                }
            }
            ArrayList arrayList3 = arrayList;
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(GraphicDataDto.CREATOR.createFromParcel(parcel));
                }
            }
            return new DisambiguationResponseDto(arrayList3, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DisambiguationResponseDto[] newArray(int i) {
            return new DisambiguationResponseDto[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DisambiguationResponseDto copy$default(DisambiguationResponseDto disambiguationResponseDto, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = disambiguationResponseDto.questions;
        }
        if ((i & 2) != 0) {
            list2 = disambiguationResponseDto.graphics;
        }
        return disambiguationResponseDto.copy(list, list2);
    }

    public final List<DisambiguationQuestionDto> component1() {
        return this.questions;
    }

    public final List<GraphicDataDto> component2() {
        return this.graphics;
    }

    public final DisambiguationResponseDto copy(List<DisambiguationQuestionDto> questions, List<GraphicDataDto> graphics) {
        return new DisambiguationResponseDto(questions, graphics);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisambiguationResponseDto)) {
            return false;
        }
        DisambiguationResponseDto disambiguationResponseDto = (DisambiguationResponseDto) other;
        return Intrinsics.areEqual(this.questions, disambiguationResponseDto.questions) && Intrinsics.areEqual(this.graphics, disambiguationResponseDto.graphics);
    }

    public int hashCode() {
        List<DisambiguationQuestionDto> list = this.questions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<GraphicDataDto> list2 = this.graphics;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "DisambiguationResponseDto(questions=" + this.questions + ", graphics=" + this.graphics + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<DisambiguationQuestionDto> list = this.questions;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<DisambiguationQuestionDto> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<GraphicDataDto> list2 = this.graphics;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<GraphicDataDto> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }

    public DisambiguationResponseDto(List<DisambiguationQuestionDto> list, List<GraphicDataDto> list2) {
        this.questions = list;
        this.graphics = list2;
    }

    public final List<DisambiguationQuestionDto> getQuestions() {
        return this.questions;
    }

    public final List<GraphicDataDto> getGraphics() {
        return this.graphics;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DisambiguationResponseDto(DisambiguationResponse resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<DisambiguationQuestion> questions = resp.getQuestions();
        List<DisambiguationQuestionDto> disambiguationQuestionDtoList = questions != null ? DisambiguationQuestionDto.INSTANCE.toDisambiguationQuestionDtoList(questions) : null;
        List<GraphicData> graphics = resp.getGraphics();
        this(disambiguationQuestionDtoList, graphics != null ? GraphicDataDto.INSTANCE.toDisambiguationGraphicDtoList(graphics) : null);
    }

    public final DisambiguationResponse toDomainObject() {
        List<DisambiguationQuestionDto> list = this.questions;
        List<DisambiguationQuestion> disambiguationQuestionDOList = list != null ? DisambiguationQuestionDto.INSTANCE.toDisambiguationQuestionDOList(list) : null;
        List<GraphicDataDto> list2 = this.graphics;
        return new DisambiguationResponse(disambiguationQuestionDOList, list2 != null ? GraphicDataDto.INSTANCE.toDisambiguationGraphicDOList(list2) : null);
    }
}
