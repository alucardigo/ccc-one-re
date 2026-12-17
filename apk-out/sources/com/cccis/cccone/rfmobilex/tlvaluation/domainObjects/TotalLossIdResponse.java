package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.core.view.InputDeviceCompat;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TotalLossIdResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 W2\u00020\u0001:\u0002VWBÅ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019B¿\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0018\u0010\u001eJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010*J\t\u0010@\u001a\u00020\u000fHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\rHÆ\u0003J\t\u0010D\u001a\u00020\rHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010F\u001a\u00020\rHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÐ\u0001\u0010H\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010IJ\u0014\u0010J\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010L\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010M\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0001¢\u0006\u0002\bUR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010 R\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u00100R\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010 ¨\u0006X"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "", "totalLossId", "", "productType", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;", "officeShortName", "optionSuperGroupCars", "optionSuperGroupTrucks", "taxCalcType", "conditionFlag", "refurbishmentsFlag", "conditionDescFlag", "", "conditionCommentFlag", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionCommentsType;", "ecaCategoryType", "ecaRatingType", "isDefault", "returnValuation", "lastUpdated", "Lkotlinx/datetime/LocalDateTime;", "isActive", "notes", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionCommentsType;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/datetime/LocalDateTime;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionCommentsType;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/datetime/LocalDateTime;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTotalLossId", "()Ljava/lang/String;", "getProductType", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;", "getOfficeShortName", "getOptionSuperGroupCars", "getOptionSuperGroupTrucks", "getTaxCalcType", "getConditionFlag", "getRefurbishmentsFlag", "getConditionDescFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getConditionCommentFlag", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionCommentsType;", "getEcaCategoryType", "getEcaRatingType", "()Z", "getReturnValuation", "getLastUpdated$annotations", "()V", "getLastUpdated", "()Lkotlinx/datetime/LocalDateTime;", "getNotes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/CompanyProfileValuationClaimType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossConditionCommentsType;Ljava/lang/String;Ljava/lang/String;ZZLkotlinx/datetime/LocalDateTime;ZLjava/lang/String;)Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TotalLossIdResponse {
    private final TotalLossConditionCommentsType conditionCommentFlag;
    private final Boolean conditionDescFlag;
    private final String conditionFlag;
    private final String ecaCategoryType;
    private final String ecaRatingType;
    private final boolean isActive;
    private final boolean isDefault;
    private final LocalDateTime lastUpdated;
    private final String notes;
    private final String officeShortName;
    private final String optionSuperGroupCars;
    private final String optionSuperGroupTrucks;
    private final CompanyProfileValuationClaimType productType;
    private final String refurbishmentsFlag;
    private final boolean returnValuation;
    private final String taxCalcType;
    private final String totalLossId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossIdResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossIdResponse._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TotalLossIdResponse._childSerializers$_anonymous_$1();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return CompanyProfileValuationClaimType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return TotalLossConditionCommentsType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ TotalLossIdResponse copy$default(TotalLossIdResponse totalLossIdResponse, String str, CompanyProfileValuationClaimType companyProfileValuationClaimType, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, TotalLossConditionCommentsType totalLossConditionCommentsType, String str8, String str9, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, String str10, int i, Object obj) {
        String str11;
        boolean z4;
        String str12 = (i & 1) != 0 ? totalLossIdResponse.totalLossId : str;
        CompanyProfileValuationClaimType companyProfileValuationClaimType2 = (i & 2) != 0 ? totalLossIdResponse.productType : companyProfileValuationClaimType;
        String str13 = (i & 4) != 0 ? totalLossIdResponse.officeShortName : str2;
        String str14 = (i & 8) != 0 ? totalLossIdResponse.optionSuperGroupCars : str3;
        String str15 = (i & 16) != 0 ? totalLossIdResponse.optionSuperGroupTrucks : str4;
        String str16 = (i & 32) != 0 ? totalLossIdResponse.taxCalcType : str5;
        String str17 = (i & 64) != 0 ? totalLossIdResponse.conditionFlag : str6;
        String str18 = (i & 128) != 0 ? totalLossIdResponse.refurbishmentsFlag : str7;
        Boolean bool2 = (i & 256) != 0 ? totalLossIdResponse.conditionDescFlag : bool;
        TotalLossConditionCommentsType totalLossConditionCommentsType2 = (i & 512) != 0 ? totalLossIdResponse.conditionCommentFlag : totalLossConditionCommentsType;
        String str19 = (i & 1024) != 0 ? totalLossIdResponse.ecaCategoryType : str8;
        String str20 = (i & 2048) != 0 ? totalLossIdResponse.ecaRatingType : str9;
        boolean z5 = (i & 4096) != 0 ? totalLossIdResponse.isDefault : z;
        boolean z6 = (i & 8192) != 0 ? totalLossIdResponse.returnValuation : z2;
        String str21 = str12;
        LocalDateTime localDateTime2 = (i & 16384) != 0 ? totalLossIdResponse.lastUpdated : localDateTime;
        boolean z7 = (i & 32768) != 0 ? totalLossIdResponse.isActive : z3;
        if ((i & 65536) != 0) {
            z4 = z7;
            str11 = totalLossIdResponse.notes;
        } else {
            str11 = str10;
            z4 = z7;
        }
        return totalLossIdResponse.copy(str21, companyProfileValuationClaimType2, str13, str14, str15, str16, str17, str18, bool2, totalLossConditionCommentsType2, str19, str20, z5, z6, localDateTime2, z4, str11);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getLastUpdated$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotalLossId() {
        return this.totalLossId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TotalLossConditionCommentsType getConditionCommentFlag() {
        return this.conditionCommentFlag;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getEcaCategoryType() {
        return this.ecaCategoryType;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEcaRatingType() {
        return this.ecaRatingType;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getReturnValuation() {
        return this.returnValuation;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final LocalDateTime getLastUpdated() {
        return this.lastUpdated;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CompanyProfileValuationClaimType getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfficeShortName() {
        return this.officeShortName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOptionSuperGroupCars() {
        return this.optionSuperGroupCars;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOptionSuperGroupTrucks() {
        return this.optionSuperGroupTrucks;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTaxCalcType() {
        return this.taxCalcType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getConditionFlag() {
        return this.conditionFlag;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRefurbishmentsFlag() {
        return this.refurbishmentsFlag;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getConditionDescFlag() {
        return this.conditionDescFlag;
    }

    public final TotalLossIdResponse copy(String totalLossId, CompanyProfileValuationClaimType productType, String officeShortName, String optionSuperGroupCars, String optionSuperGroupTrucks, String taxCalcType, String conditionFlag, String refurbishmentsFlag, Boolean conditionDescFlag, TotalLossConditionCommentsType conditionCommentFlag, String ecaCategoryType, String ecaRatingType, boolean isDefault, boolean returnValuation, LocalDateTime lastUpdated, boolean isActive, String notes) {
        Intrinsics.checkNotNullParameter(totalLossId, "totalLossId");
        Intrinsics.checkNotNullParameter(conditionCommentFlag, "conditionCommentFlag");
        return new TotalLossIdResponse(totalLossId, productType, officeShortName, optionSuperGroupCars, optionSuperGroupTrucks, taxCalcType, conditionFlag, refurbishmentsFlag, conditionDescFlag, conditionCommentFlag, ecaCategoryType, ecaRatingType, isDefault, returnValuation, lastUpdated, isActive, notes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TotalLossIdResponse)) {
            return false;
        }
        TotalLossIdResponse totalLossIdResponse = (TotalLossIdResponse) other;
        return Intrinsics.areEqual(this.totalLossId, totalLossIdResponse.totalLossId) && this.productType == totalLossIdResponse.productType && Intrinsics.areEqual(this.officeShortName, totalLossIdResponse.officeShortName) && Intrinsics.areEqual(this.optionSuperGroupCars, totalLossIdResponse.optionSuperGroupCars) && Intrinsics.areEqual(this.optionSuperGroupTrucks, totalLossIdResponse.optionSuperGroupTrucks) && Intrinsics.areEqual(this.taxCalcType, totalLossIdResponse.taxCalcType) && Intrinsics.areEqual(this.conditionFlag, totalLossIdResponse.conditionFlag) && Intrinsics.areEqual(this.refurbishmentsFlag, totalLossIdResponse.refurbishmentsFlag) && Intrinsics.areEqual(this.conditionDescFlag, totalLossIdResponse.conditionDescFlag) && this.conditionCommentFlag == totalLossIdResponse.conditionCommentFlag && Intrinsics.areEqual(this.ecaCategoryType, totalLossIdResponse.ecaCategoryType) && Intrinsics.areEqual(this.ecaRatingType, totalLossIdResponse.ecaRatingType) && this.isDefault == totalLossIdResponse.isDefault && this.returnValuation == totalLossIdResponse.returnValuation && Intrinsics.areEqual(this.lastUpdated, totalLossIdResponse.lastUpdated) && this.isActive == totalLossIdResponse.isActive && Intrinsics.areEqual(this.notes, totalLossIdResponse.notes);
    }

    public int hashCode() {
        int iHashCode = this.totalLossId.hashCode() * 31;
        CompanyProfileValuationClaimType companyProfileValuationClaimType = this.productType;
        int iHashCode2 = (iHashCode + (companyProfileValuationClaimType == null ? 0 : companyProfileValuationClaimType.hashCode())) * 31;
        String str = this.officeShortName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.optionSuperGroupCars;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.optionSuperGroupTrucks;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.taxCalcType;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.conditionFlag;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.refurbishmentsFlag;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.conditionDescFlag;
        int iHashCode9 = (((iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31) + this.conditionCommentFlag.hashCode()) * 31;
        String str7 = this.ecaCategoryType;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ecaRatingType;
        int iHashCode11 = (((((iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.isDefault)) * 31) + Boolean.hashCode(this.returnValuation)) * 31;
        LocalDateTime localDateTime = this.lastUpdated;
        int iHashCode12 = (((iHashCode11 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + Boolean.hashCode(this.isActive)) * 31;
        String str9 = this.notes;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "TotalLossIdResponse(totalLossId=" + this.totalLossId + ", productType=" + this.productType + ", officeShortName=" + this.officeShortName + ", optionSuperGroupCars=" + this.optionSuperGroupCars + ", optionSuperGroupTrucks=" + this.optionSuperGroupTrucks + ", taxCalcType=" + this.taxCalcType + ", conditionFlag=" + this.conditionFlag + ", refurbishmentsFlag=" + this.refurbishmentsFlag + ", conditionDescFlag=" + this.conditionDescFlag + ", conditionCommentFlag=" + this.conditionCommentFlag + ", ecaCategoryType=" + this.ecaCategoryType + ", ecaRatingType=" + this.ecaRatingType + ", isDefault=" + this.isDefault + ", returnValuation=" + this.returnValuation + ", lastUpdated=" + this.lastUpdated + ", isActive=" + this.isActive + ", notes=" + this.notes + ")";
    }

    /* JADX INFO: compiled from: TotalLossIdResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TotalLossIdResponse> serializer() {
            return TotalLossIdResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TotalLossIdResponse(int i, String str, CompanyProfileValuationClaimType companyProfileValuationClaimType, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, TotalLossConditionCommentsType totalLossConditionCommentsType, String str8, String str9, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, String str10, SerializationConstructorMarker serializationConstructorMarker) {
        if (513 != (i & InputDeviceCompat.SOURCE_DPAD)) {
            PluginExceptionsKt.throwMissingFieldException(i, InputDeviceCompat.SOURCE_DPAD, TotalLossIdResponse$$serializer.INSTANCE.getDescriptor());
        }
        this.totalLossId = str;
        if ((i & 2) == 0) {
            this.productType = null;
        } else {
            this.productType = companyProfileValuationClaimType;
        }
        if ((i & 4) == 0) {
            this.officeShortName = null;
        } else {
            this.officeShortName = str2;
        }
        if ((i & 8) == 0) {
            this.optionSuperGroupCars = null;
        } else {
            this.optionSuperGroupCars = str3;
        }
        if ((i & 16) == 0) {
            this.optionSuperGroupTrucks = null;
        } else {
            this.optionSuperGroupTrucks = str4;
        }
        if ((i & 32) == 0) {
            this.taxCalcType = null;
        } else {
            this.taxCalcType = str5;
        }
        if ((i & 64) == 0) {
            this.conditionFlag = null;
        } else {
            this.conditionFlag = str6;
        }
        if ((i & 128) == 0) {
            this.refurbishmentsFlag = null;
        } else {
            this.refurbishmentsFlag = str7;
        }
        if ((i & 256) == 0) {
            this.conditionDescFlag = null;
        } else {
            this.conditionDescFlag = bool;
        }
        this.conditionCommentFlag = totalLossConditionCommentsType;
        if ((i & 1024) == 0) {
            this.ecaCategoryType = null;
        } else {
            this.ecaCategoryType = str8;
        }
        if ((i & 2048) == 0) {
            this.ecaRatingType = null;
        } else {
            this.ecaRatingType = str9;
        }
        if ((i & 4096) == 0) {
            this.isDefault = false;
        } else {
            this.isDefault = z;
        }
        if ((i & 8192) == 0) {
            this.returnValuation = false;
        } else {
            this.returnValuation = z2;
        }
        if ((i & 16384) == 0) {
            this.lastUpdated = null;
        } else {
            this.lastUpdated = localDateTime;
        }
        if ((32768 & i) == 0) {
            this.isActive = false;
        } else {
            this.isActive = z3;
        }
        if ((i & 65536) == 0) {
            this.notes = null;
        } else {
            this.notes = str10;
        }
    }

    public TotalLossIdResponse(String totalLossId, CompanyProfileValuationClaimType companyProfileValuationClaimType, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, TotalLossConditionCommentsType conditionCommentFlag, String str7, String str8, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, String str9) {
        Intrinsics.checkNotNullParameter(totalLossId, "totalLossId");
        Intrinsics.checkNotNullParameter(conditionCommentFlag, "conditionCommentFlag");
        this.totalLossId = totalLossId;
        this.productType = companyProfileValuationClaimType;
        this.officeShortName = str;
        this.optionSuperGroupCars = str2;
        this.optionSuperGroupTrucks = str3;
        this.taxCalcType = str4;
        this.conditionFlag = str5;
        this.refurbishmentsFlag = str6;
        this.conditionDescFlag = bool;
        this.conditionCommentFlag = conditionCommentFlag;
        this.ecaCategoryType = str7;
        this.ecaRatingType = str8;
        this.isDefault = z;
        this.returnValuation = z2;
        this.lastUpdated = localDateTime;
        this.isActive = z3;
        this.notes = str9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TotalLossIdResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.totalLossId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.productType != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.productType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.officeShortName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.officeShortName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.optionSuperGroupCars != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.optionSuperGroupCars);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.optionSuperGroupTrucks != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.optionSuperGroupTrucks);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.taxCalcType != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.taxCalcType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.conditionFlag != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.conditionFlag);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.refurbishmentsFlag != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.refurbishmentsFlag);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.conditionDescFlag != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, BooleanSerializer.INSTANCE, self.conditionDescFlag);
        }
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.conditionCommentFlag);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.ecaCategoryType != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.ecaCategoryType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.ecaRatingType != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.ecaRatingType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.isDefault) {
            output.encodeBooleanElement(serialDesc, 12, self.isDefault);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.returnValuation) {
            output.encodeBooleanElement(serialDesc, 13, self.returnValuation);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.lastUpdated != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, lazyArr[14].getValue(), self.lastUpdated);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.isActive) {
            output.encodeBooleanElement(serialDesc, 15, self.isActive);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 16) && self.notes == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.notes);
    }

    public /* synthetic */ TotalLossIdResponse(String str, CompanyProfileValuationClaimType companyProfileValuationClaimType, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, TotalLossConditionCommentsType totalLossConditionCommentsType, String str8, String str9, boolean z, boolean z2, LocalDateTime localDateTime, boolean z3, String str10, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : companyProfileValuationClaimType, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : bool, totalLossConditionCommentsType, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? false : z2, (i & 16384) != 0 ? null : localDateTime, (32768 & i) != 0 ? false : z3, (i & 65536) != 0 ? null : str10);
    }

    public final String getTotalLossId() {
        return this.totalLossId;
    }

    public final CompanyProfileValuationClaimType getProductType() {
        return this.productType;
    }

    public final String getOfficeShortName() {
        return this.officeShortName;
    }

    public final String getOptionSuperGroupCars() {
        return this.optionSuperGroupCars;
    }

    public final String getOptionSuperGroupTrucks() {
        return this.optionSuperGroupTrucks;
    }

    public final String getTaxCalcType() {
        return this.taxCalcType;
    }

    public final String getConditionFlag() {
        return this.conditionFlag;
    }

    public final String getRefurbishmentsFlag() {
        return this.refurbishmentsFlag;
    }

    public final Boolean getConditionDescFlag() {
        return this.conditionDescFlag;
    }

    public final TotalLossConditionCommentsType getConditionCommentFlag() {
        return this.conditionCommentFlag;
    }

    public final String getEcaCategoryType() {
        return this.ecaCategoryType;
    }

    public final String getEcaRatingType() {
        return this.ecaRatingType;
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public final boolean getReturnValuation() {
        return this.returnValuation;
    }

    public final LocalDateTime getLastUpdated() {
        return this.lastUpdated;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final String getNotes() {
        return this.notes;
    }
}
