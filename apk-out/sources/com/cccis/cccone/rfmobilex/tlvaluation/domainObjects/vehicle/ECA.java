package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ECA.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002./B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0001¢\u0006\u0002\b-R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011¨\u00060"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA;", "", "conditionCode", "", "rating", "", "ratingSource", "conditionNotes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getConditionCode", "()Ljava/lang/String;", "setConditionCode", "(Ljava/lang/String;)V", "getRating", "()Ljava/lang/Integer;", "setRating", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getRatingSource", "setRatingSource", "getConditionNotes", "setConditionNotes", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ECA {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String conditionCode;
    private String conditionNotes;
    private Integer rating;
    private String ratingSource;

    public ECA() {
        this((String) null, (Integer) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ECA copy$default(ECA eca, String str, Integer num, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eca.conditionCode;
        }
        if ((i & 2) != 0) {
            num = eca.rating;
        }
        if ((i & 4) != 0) {
            str2 = eca.ratingSource;
        }
        if ((i & 8) != 0) {
            str3 = eca.conditionNotes;
        }
        return eca.copy(str, num, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConditionCode() {
        return this.conditionCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRatingSource() {
        return this.ratingSource;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConditionNotes() {
        return this.conditionNotes;
    }

    public final ECA copy(String conditionCode, Integer rating, String ratingSource, String conditionNotes) {
        return new ECA(conditionCode, rating, ratingSource, conditionNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ECA)) {
            return false;
        }
        ECA eca = (ECA) other;
        return Intrinsics.areEqual(this.conditionCode, eca.conditionCode) && Intrinsics.areEqual(this.rating, eca.rating) && Intrinsics.areEqual(this.ratingSource, eca.ratingSource) && Intrinsics.areEqual(this.conditionNotes, eca.conditionNotes);
    }

    public int hashCode() {
        String str = this.conditionCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.rating;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.ratingSource;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.conditionNotes;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ECA(conditionCode=" + this.conditionCode + ", rating=" + this.rating + ", ratingSource=" + this.ratingSource + ", conditionNotes=" + this.conditionNotes + ")";
    }

    /* JADX INFO: compiled from: ECA.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/ECA;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ECA> serializer() {
            return ECA$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ECA(int i, String str, Integer num, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.conditionCode = null;
        } else {
            this.conditionCode = str;
        }
        if ((i & 2) == 0) {
            this.rating = null;
        } else {
            this.rating = num;
        }
        if ((i & 4) == 0) {
            this.ratingSource = null;
        } else {
            this.ratingSource = str2;
        }
        if ((i & 8) == 0) {
            this.conditionNotes = null;
        } else {
            this.conditionNotes = str3;
        }
    }

    public ECA(String str, Integer num, String str2, String str3) {
        this.conditionCode = str;
        this.rating = num;
        this.ratingSource = str2;
        this.conditionNotes = str3;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(ECA self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.conditionCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.conditionCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.rating != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, IntSerializer.INSTANCE, self.rating);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.ratingSource != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.ratingSource);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.conditionNotes == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.conditionNotes);
    }

    public /* synthetic */ ECA(String str, Integer num, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }

    public final String getConditionCode() {
        return this.conditionCode;
    }

    public final void setConditionCode(String str) {
        this.conditionCode = str;
    }

    public final Integer getRating() {
        return this.rating;
    }

    public final void setRating(Integer num) {
        this.rating = num;
    }

    public final String getRatingSource() {
        return this.ratingSource;
    }

    public final void setRatingSource(String str) {
        this.ratingSource = str;
    }

    public final String getConditionNotes() {
        return this.conditionNotes;
    }

    public final void setConditionNotes(String str) {
        this.conditionNotes = str;
    }
}
