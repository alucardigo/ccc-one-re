package com.cccis.cccone.p002domainobjects.jumpstart;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JumpStartBeginResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\t\u0010\rJ\u0006\u0010\u0012\u001a\u00020\fJ\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0018R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006%"}, d2 = {"Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponseDto;", "Landroid/os/Parcelable;", "universalKeys", "", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyEntryDto;", "predictions", "Lcom/cccis/cccone/domainobjects/jumpstart/UniversalKeyPredictionDto;", "settings", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartSettingsDto;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "resp", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "(Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;)V", "getUniversalKeys", "()Ljava/util/List;", "getPredictions", "getSettings", "toDomainObject", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JumpStartBeginResponseDto implements Parcelable {
    public static final Parcelable.Creator<JumpStartBeginResponseDto> CREATOR = new Creator();
    private final List<UniversalKeyPredictionDto> predictions;
    private final List<JumpStartSettingsDto> settings;
    private final List<UniversalKeyEntryDto> universalKeys;

    /* JADX INFO: compiled from: JumpStartBeginResponse.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JumpStartBeginResponseDto> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JumpStartBeginResponseDto createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList3 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(UniversalKeyEntryDto.CREATOR.createFromParcel(parcel));
                }
            }
            ArrayList arrayList4 = arrayList;
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(UniversalKeyPredictionDto.CREATOR.createFromParcel(parcel));
                }
            }
            ArrayList arrayList5 = arrayList2;
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                arrayList3 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList3.add(JumpStartSettingsDto.CREATOR.createFromParcel(parcel));
                }
            }
            return new JumpStartBeginResponseDto(arrayList4, arrayList5, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JumpStartBeginResponseDto[] newArray(int i) {
            return new JumpStartBeginResponseDto[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JumpStartBeginResponseDto copy$default(JumpStartBeginResponseDto jumpStartBeginResponseDto, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = jumpStartBeginResponseDto.universalKeys;
        }
        if ((i & 2) != 0) {
            list2 = jumpStartBeginResponseDto.predictions;
        }
        if ((i & 4) != 0) {
            list3 = jumpStartBeginResponseDto.settings;
        }
        return jumpStartBeginResponseDto.copy(list, list2, list3);
    }

    public final List<UniversalKeyEntryDto> component1() {
        return this.universalKeys;
    }

    public final List<UniversalKeyPredictionDto> component2() {
        return this.predictions;
    }

    public final List<JumpStartSettingsDto> component3() {
        return this.settings;
    }

    public final JumpStartBeginResponseDto copy(List<UniversalKeyEntryDto> universalKeys, List<UniversalKeyPredictionDto> predictions, List<JumpStartSettingsDto> settings) {
        return new JumpStartBeginResponseDto(universalKeys, predictions, settings);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JumpStartBeginResponseDto)) {
            return false;
        }
        JumpStartBeginResponseDto jumpStartBeginResponseDto = (JumpStartBeginResponseDto) other;
        return Intrinsics.areEqual(this.universalKeys, jumpStartBeginResponseDto.universalKeys) && Intrinsics.areEqual(this.predictions, jumpStartBeginResponseDto.predictions) && Intrinsics.areEqual(this.settings, jumpStartBeginResponseDto.settings);
    }

    public int hashCode() {
        List<UniversalKeyEntryDto> list = this.universalKeys;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<UniversalKeyPredictionDto> list2 = this.predictions;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<JumpStartSettingsDto> list3 = this.settings;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        return "JumpStartBeginResponseDto(universalKeys=" + this.universalKeys + ", predictions=" + this.predictions + ", settings=" + this.settings + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<UniversalKeyEntryDto> list = this.universalKeys;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<UniversalKeyEntryDto> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<UniversalKeyPredictionDto> list2 = this.predictions;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<UniversalKeyPredictionDto> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<JumpStartSettingsDto> list3 = this.settings;
        if (list3 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list3.size());
        Iterator<JumpStartSettingsDto> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
    }

    public JumpStartBeginResponseDto(List<UniversalKeyEntryDto> list, List<UniversalKeyPredictionDto> list2, List<JumpStartSettingsDto> list3) {
        this.universalKeys = list;
        this.predictions = list2;
        this.settings = list3;
    }

    public final List<UniversalKeyEntryDto> getUniversalKeys() {
        return this.universalKeys;
    }

    public final List<UniversalKeyPredictionDto> getPredictions() {
        return this.predictions;
    }

    public final List<JumpStartSettingsDto> getSettings() {
        return this.settings;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public JumpStartBeginResponseDto(JumpStartBeginResponse resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        List<UniversalKeyEntry> universalKeys = resp.getUniversalKeys();
        List<UniversalKeyEntryDto> uKEntryDtoList = universalKeys != null ? UniversalKeyEntryDto.INSTANCE.toUKEntryDtoList(universalKeys) : null;
        List<UniversalKeyPrediction> predictions = resp.getPredictions();
        List<UniversalKeyPredictionDto> uKPredictionDtoList = predictions != null ? UniversalKeyPredictionDto.INSTANCE.toUKPredictionDtoList(predictions) : null;
        List<JumpStartSettings> settings = resp.getSettings();
        this(uKEntryDtoList, uKPredictionDtoList, settings != null ? JumpStartSettingsDto.INSTANCE.toJSSettingsDtoList(settings) : null);
    }

    public final JumpStartBeginResponse toDomainObject() {
        List<UniversalKeyEntryDto> list = this.universalKeys;
        List<UniversalKeyEntry> uKEntryDOList = list != null ? UniversalKeyEntryDto.INSTANCE.toUKEntryDOList(list) : null;
        List<UniversalKeyPredictionDto> list2 = this.predictions;
        List<UniversalKeyPrediction> uKPredictionDOList = list2 != null ? UniversalKeyPredictionDto.INSTANCE.toUKPredictionDOList(list2) : null;
        List<JumpStartSettingsDto> list3 = this.settings;
        return new JumpStartBeginResponse(uKEntryDOList, uKPredictionDOList, list3 != null ? JumpStartSettingsDto.INSTANCE.toJSSettingsDOList(list3) : null);
    }
}
