package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.core.app.FrameMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ECACategoryVO.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234Bs\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u00065"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;", "", "ecaTypeCode", "", "ecaTypeDesc", "componentType", "refurbCode", "isTitle", "topRatingDescription", "secondRatingDescription", "thirdRatingDescription", "worstRatingDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEcaTypeCode", "()Ljava/lang/String;", "getEcaTypeDesc", "getComponentType", "getRefurbCode", "getTopRatingDescription", "getSecondRatingDescription", "getThirdRatingDescription", "getWorstRatingDescription", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class ECACategoryVO {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String componentType;
    private final String ecaTypeCode;
    private final String ecaTypeDesc;
    private final String isTitle;
    private final String refurbCode;
    private final String secondRatingDescription;
    private final String thirdRatingDescription;
    private final String topRatingDescription;
    private final String worstRatingDescription;

    public ECACategoryVO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, FrameMetricsAggregator.EVERY_DURATION, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ECACategoryVO copy$default(ECACategoryVO eCACategoryVO, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eCACategoryVO.ecaTypeCode;
        }
        if ((i & 2) != 0) {
            str2 = eCACategoryVO.ecaTypeDesc;
        }
        if ((i & 4) != 0) {
            str3 = eCACategoryVO.componentType;
        }
        if ((i & 8) != 0) {
            str4 = eCACategoryVO.refurbCode;
        }
        if ((i & 16) != 0) {
            str5 = eCACategoryVO.isTitle;
        }
        if ((i & 32) != 0) {
            str6 = eCACategoryVO.topRatingDescription;
        }
        if ((i & 64) != 0) {
            str7 = eCACategoryVO.secondRatingDescription;
        }
        if ((i & 128) != 0) {
            str8 = eCACategoryVO.thirdRatingDescription;
        }
        if ((i & 256) != 0) {
            str9 = eCACategoryVO.worstRatingDescription;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return eCACategoryVO.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEcaTypeCode() {
        return this.ecaTypeCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEcaTypeDesc() {
        return this.ecaTypeDesc;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRefurbCode() {
        return this.refurbCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIsTitle() {
        return this.isTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTopRatingDescription() {
        return this.topRatingDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondRatingDescription() {
        return this.secondRatingDescription;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getThirdRatingDescription() {
        return this.thirdRatingDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWorstRatingDescription() {
        return this.worstRatingDescription;
    }

    public final ECACategoryVO copy(String ecaTypeCode, String ecaTypeDesc, String componentType, String refurbCode, String isTitle, String topRatingDescription, String secondRatingDescription, String thirdRatingDescription, String worstRatingDescription) {
        return new ECACategoryVO(ecaTypeCode, ecaTypeDesc, componentType, refurbCode, isTitle, topRatingDescription, secondRatingDescription, thirdRatingDescription, worstRatingDescription);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ECACategoryVO)) {
            return false;
        }
        ECACategoryVO eCACategoryVO = (ECACategoryVO) other;
        return Intrinsics.areEqual(this.ecaTypeCode, eCACategoryVO.ecaTypeCode) && Intrinsics.areEqual(this.ecaTypeDesc, eCACategoryVO.ecaTypeDesc) && Intrinsics.areEqual(this.componentType, eCACategoryVO.componentType) && Intrinsics.areEqual(this.refurbCode, eCACategoryVO.refurbCode) && Intrinsics.areEqual(this.isTitle, eCACategoryVO.isTitle) && Intrinsics.areEqual(this.topRatingDescription, eCACategoryVO.topRatingDescription) && Intrinsics.areEqual(this.secondRatingDescription, eCACategoryVO.secondRatingDescription) && Intrinsics.areEqual(this.thirdRatingDescription, eCACategoryVO.thirdRatingDescription) && Intrinsics.areEqual(this.worstRatingDescription, eCACategoryVO.worstRatingDescription);
    }

    public int hashCode() {
        String str = this.ecaTypeCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ecaTypeDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.componentType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.refurbCode;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.isTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.topRatingDescription;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secondRatingDescription;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.thirdRatingDescription;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.worstRatingDescription;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "ECACategoryVO(ecaTypeCode=" + this.ecaTypeCode + ", ecaTypeDesc=" + this.ecaTypeDesc + ", componentType=" + this.componentType + ", refurbCode=" + this.refurbCode + ", isTitle=" + this.isTitle + ", topRatingDescription=" + this.topRatingDescription + ", secondRatingDescription=" + this.secondRatingDescription + ", thirdRatingDescription=" + this.thirdRatingDescription + ", worstRatingDescription=" + this.worstRatingDescription + ")";
    }

    /* JADX INFO: compiled from: ECACategoryVO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ECACategoryVO;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<ECACategoryVO> serializer() {
            return ECACategoryVO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ ECACategoryVO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.ecaTypeCode = null;
        } else {
            this.ecaTypeCode = str;
        }
        if ((i & 2) == 0) {
            this.ecaTypeDesc = null;
        } else {
            this.ecaTypeDesc = str2;
        }
        if ((i & 4) == 0) {
            this.componentType = null;
        } else {
            this.componentType = str3;
        }
        if ((i & 8) == 0) {
            this.refurbCode = null;
        } else {
            this.refurbCode = str4;
        }
        if ((i & 16) == 0) {
            this.isTitle = null;
        } else {
            this.isTitle = str5;
        }
        if ((i & 32) == 0) {
            this.topRatingDescription = null;
        } else {
            this.topRatingDescription = str6;
        }
        if ((i & 64) == 0) {
            this.secondRatingDescription = null;
        } else {
            this.secondRatingDescription = str7;
        }
        if ((i & 128) == 0) {
            this.thirdRatingDescription = null;
        } else {
            this.thirdRatingDescription = str8;
        }
        if ((i & 256) == 0) {
            this.worstRatingDescription = null;
        } else {
            this.worstRatingDescription = str9;
        }
    }

    public ECACategoryVO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.ecaTypeCode = str;
        this.ecaTypeDesc = str2;
        this.componentType = str3;
        this.refurbCode = str4;
        this.isTitle = str5;
        this.topRatingDescription = str6;
        this.secondRatingDescription = str7;
        this.thirdRatingDescription = str8;
        this.worstRatingDescription = str9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(ECACategoryVO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.ecaTypeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.ecaTypeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.ecaTypeDesc != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.ecaTypeDesc);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.componentType != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.componentType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.refurbCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.refurbCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.isTitle != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.isTitle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.topRatingDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.topRatingDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.secondRatingDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.secondRatingDescription);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.thirdRatingDescription != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.thirdRatingDescription);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && self.worstRatingDescription == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.worstRatingDescription);
    }

    public /* synthetic */ ECACategoryVO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
    }

    public final String getEcaTypeCode() {
        return this.ecaTypeCode;
    }

    public final String getEcaTypeDesc() {
        return this.ecaTypeDesc;
    }

    public final String getComponentType() {
        return this.componentType;
    }

    public final String getRefurbCode() {
        return this.refurbCode;
    }

    public final String isTitle() {
        return this.isTitle;
    }

    public final String getTopRatingDescription() {
        return this.topRatingDescription;
    }

    public final String getSecondRatingDescription() {
        return this.secondRatingDescription;
    }

    public final String getThirdRatingDescription() {
        return this.thirdRatingDescription;
    }

    public final String getWorstRatingDescription() {
        return this.worstRatingDescription;
    }
}
