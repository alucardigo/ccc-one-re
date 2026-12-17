package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: SearchConditionsDetailResponse.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002HIB±\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015B«\u0001\b\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0014\u0010\u001aJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010:\u001a\u00020\u0013HÆ\u0003J³\u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0014\u0010<\u001a\u00020\u00132\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010>\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010?\u001a\u00020\bHÖ\u0081\u0004J%\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0001¢\u0006\u0002\bGR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006J"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "", "singleConditionAdjustment", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;", "overAllConditionAdjustment", "listofConditionItems", "", "conditionRatingDisplay", "", "topRatingDisplayCode", "topRatingDisplayName", "secondRatingDisplayCode", "secondRatingDisplayName", "thirdRatingDisplayCode", "thirdRatingDisplayName", "worstRatingDisplayCode", "worstRatingDisplayName", "mandatoryComments", "showConditionDescriptor", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSingleConditionAdjustment", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLMDisplayComponent;", "getOverAllConditionAdjustment", "getListofConditionItems", "()Ljava/util/List;", "getConditionRatingDisplay", "()Ljava/lang/String;", "getTopRatingDisplayCode", "getTopRatingDisplayName", "getSecondRatingDisplayCode", "getSecondRatingDisplayName", "getThirdRatingDisplayCode", "getThirdRatingDisplayName", "getWorstRatingDisplayCode", "getWorstRatingDisplayName", "getMandatoryComments", "getShowConditionDescriptor", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class SearchConditionsDetailResponse {
    private final String conditionRatingDisplay;
    private final List<TLMDisplayComponent> listofConditionItems;
    private final String mandatoryComments;
    private final TLMDisplayComponent overAllConditionAdjustment;
    private final String secondRatingDisplayCode;
    private final String secondRatingDisplayName;
    private final boolean showConditionDescriptor;
    private final TLMDisplayComponent singleConditionAdjustment;
    private final String thirdRatingDisplayCode;
    private final String thirdRatingDisplayName;
    private final String topRatingDisplayCode;
    private final String topRatingDisplayName;
    private final String worstRatingDisplayCode;
    private final String worstRatingDisplayName;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.SearchConditionsDetailResponse$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SearchConditionsDetailResponse._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null, null, null};

    public SearchConditionsDetailResponse() {
        this((TLMDisplayComponent) null, (TLMDisplayComponent) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, 16383, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(TLMDisplayComponent$$serializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TLMDisplayComponent getSingleConditionAdjustment() {
        return this.singleConditionAdjustment;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getThirdRatingDisplayName() {
        return this.thirdRatingDisplayName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getWorstRatingDisplayCode() {
        return this.worstRatingDisplayCode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getWorstRatingDisplayName() {
        return this.worstRatingDisplayName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getMandatoryComments() {
        return this.mandatoryComments;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getShowConditionDescriptor() {
        return this.showConditionDescriptor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TLMDisplayComponent getOverAllConditionAdjustment() {
        return this.overAllConditionAdjustment;
    }

    public final List<TLMDisplayComponent> component3() {
        return this.listofConditionItems;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConditionRatingDisplay() {
        return this.conditionRatingDisplay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTopRatingDisplayCode() {
        return this.topRatingDisplayCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTopRatingDisplayName() {
        return this.topRatingDisplayName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondRatingDisplayCode() {
        return this.secondRatingDisplayCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSecondRatingDisplayName() {
        return this.secondRatingDisplayName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getThirdRatingDisplayCode() {
        return this.thirdRatingDisplayCode;
    }

    public final SearchConditionsDetailResponse copy(TLMDisplayComponent singleConditionAdjustment, TLMDisplayComponent overAllConditionAdjustment, List<TLMDisplayComponent> listofConditionItems, String conditionRatingDisplay, String topRatingDisplayCode, String topRatingDisplayName, String secondRatingDisplayCode, String secondRatingDisplayName, String thirdRatingDisplayCode, String thirdRatingDisplayName, String worstRatingDisplayCode, String worstRatingDisplayName, String mandatoryComments, boolean showConditionDescriptor) {
        Intrinsics.checkNotNullParameter(listofConditionItems, "listofConditionItems");
        return new SearchConditionsDetailResponse(singleConditionAdjustment, overAllConditionAdjustment, listofConditionItems, conditionRatingDisplay, topRatingDisplayCode, topRatingDisplayName, secondRatingDisplayCode, secondRatingDisplayName, thirdRatingDisplayCode, thirdRatingDisplayName, worstRatingDisplayCode, worstRatingDisplayName, mandatoryComments, showConditionDescriptor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchConditionsDetailResponse)) {
            return false;
        }
        SearchConditionsDetailResponse searchConditionsDetailResponse = (SearchConditionsDetailResponse) other;
        return Intrinsics.areEqual(this.singleConditionAdjustment, searchConditionsDetailResponse.singleConditionAdjustment) && Intrinsics.areEqual(this.overAllConditionAdjustment, searchConditionsDetailResponse.overAllConditionAdjustment) && Intrinsics.areEqual(this.listofConditionItems, searchConditionsDetailResponse.listofConditionItems) && Intrinsics.areEqual(this.conditionRatingDisplay, searchConditionsDetailResponse.conditionRatingDisplay) && Intrinsics.areEqual(this.topRatingDisplayCode, searchConditionsDetailResponse.topRatingDisplayCode) && Intrinsics.areEqual(this.topRatingDisplayName, searchConditionsDetailResponse.topRatingDisplayName) && Intrinsics.areEqual(this.secondRatingDisplayCode, searchConditionsDetailResponse.secondRatingDisplayCode) && Intrinsics.areEqual(this.secondRatingDisplayName, searchConditionsDetailResponse.secondRatingDisplayName) && Intrinsics.areEqual(this.thirdRatingDisplayCode, searchConditionsDetailResponse.thirdRatingDisplayCode) && Intrinsics.areEqual(this.thirdRatingDisplayName, searchConditionsDetailResponse.thirdRatingDisplayName) && Intrinsics.areEqual(this.worstRatingDisplayCode, searchConditionsDetailResponse.worstRatingDisplayCode) && Intrinsics.areEqual(this.worstRatingDisplayName, searchConditionsDetailResponse.worstRatingDisplayName) && Intrinsics.areEqual(this.mandatoryComments, searchConditionsDetailResponse.mandatoryComments) && this.showConditionDescriptor == searchConditionsDetailResponse.showConditionDescriptor;
    }

    public int hashCode() {
        TLMDisplayComponent tLMDisplayComponent = this.singleConditionAdjustment;
        int iHashCode = (tLMDisplayComponent == null ? 0 : tLMDisplayComponent.hashCode()) * 31;
        TLMDisplayComponent tLMDisplayComponent2 = this.overAllConditionAdjustment;
        int iHashCode2 = (((iHashCode + (tLMDisplayComponent2 == null ? 0 : tLMDisplayComponent2.hashCode())) * 31) + this.listofConditionItems.hashCode()) * 31;
        String str = this.conditionRatingDisplay;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.topRatingDisplayCode;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.topRatingDisplayName;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secondRatingDisplayCode;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondRatingDisplayName;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.thirdRatingDisplayCode;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.thirdRatingDisplayName;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.worstRatingDisplayCode;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.worstRatingDisplayName;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.mandatoryComments;
        return ((iHashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31) + Boolean.hashCode(this.showConditionDescriptor);
    }

    public String toString() {
        return "SearchConditionsDetailResponse(singleConditionAdjustment=" + this.singleConditionAdjustment + ", overAllConditionAdjustment=" + this.overAllConditionAdjustment + ", listofConditionItems=" + this.listofConditionItems + ", conditionRatingDisplay=" + this.conditionRatingDisplay + ", topRatingDisplayCode=" + this.topRatingDisplayCode + ", topRatingDisplayName=" + this.topRatingDisplayName + ", secondRatingDisplayCode=" + this.secondRatingDisplayCode + ", secondRatingDisplayName=" + this.secondRatingDisplayName + ", thirdRatingDisplayCode=" + this.thirdRatingDisplayCode + ", thirdRatingDisplayName=" + this.thirdRatingDisplayName + ", worstRatingDisplayCode=" + this.worstRatingDisplayCode + ", worstRatingDisplayName=" + this.worstRatingDisplayName + ", mandatoryComments=" + this.mandatoryComments + ", showConditionDescriptor=" + this.showConditionDescriptor + ")";
    }

    /* JADX INFO: compiled from: SearchConditionsDetailResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/SearchConditionsDetailResponse;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<SearchConditionsDetailResponse> serializer() {
            return SearchConditionsDetailResponse$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SearchConditionsDetailResponse(int i, TLMDisplayComponent tLMDisplayComponent, TLMDisplayComponent tLMDisplayComponent2, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.singleConditionAdjustment = null;
        } else {
            this.singleConditionAdjustment = tLMDisplayComponent;
        }
        if ((i & 2) == 0) {
            this.overAllConditionAdjustment = null;
        } else {
            this.overAllConditionAdjustment = tLMDisplayComponent2;
        }
        if ((i & 4) == 0) {
            this.listofConditionItems = CollectionsKt.emptyList();
        } else {
            this.listofConditionItems = list;
        }
        if ((i & 8) == 0) {
            this.conditionRatingDisplay = null;
        } else {
            this.conditionRatingDisplay = str;
        }
        if ((i & 16) == 0) {
            this.topRatingDisplayCode = null;
        } else {
            this.topRatingDisplayCode = str2;
        }
        if ((i & 32) == 0) {
            this.topRatingDisplayName = null;
        } else {
            this.topRatingDisplayName = str3;
        }
        if ((i & 64) == 0) {
            this.secondRatingDisplayCode = null;
        } else {
            this.secondRatingDisplayCode = str4;
        }
        if ((i & 128) == 0) {
            this.secondRatingDisplayName = null;
        } else {
            this.secondRatingDisplayName = str5;
        }
        if ((i & 256) == 0) {
            this.thirdRatingDisplayCode = null;
        } else {
            this.thirdRatingDisplayCode = str6;
        }
        if ((i & 512) == 0) {
            this.thirdRatingDisplayName = null;
        } else {
            this.thirdRatingDisplayName = str7;
        }
        if ((i & 1024) == 0) {
            this.worstRatingDisplayCode = null;
        } else {
            this.worstRatingDisplayCode = str8;
        }
        if ((i & 2048) == 0) {
            this.worstRatingDisplayName = null;
        } else {
            this.worstRatingDisplayName = str9;
        }
        if ((i & 4096) == 0) {
            this.mandatoryComments = null;
        } else {
            this.mandatoryComments = str10;
        }
        this.showConditionDescriptor = (i & 8192) == 0 ? false : z;
    }

    public SearchConditionsDetailResponse(TLMDisplayComponent tLMDisplayComponent, TLMDisplayComponent tLMDisplayComponent2, List<TLMDisplayComponent> listofConditionItems, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z) {
        Intrinsics.checkNotNullParameter(listofConditionItems, "listofConditionItems");
        this.singleConditionAdjustment = tLMDisplayComponent;
        this.overAllConditionAdjustment = tLMDisplayComponent2;
        this.listofConditionItems = listofConditionItems;
        this.conditionRatingDisplay = str;
        this.topRatingDisplayCode = str2;
        this.topRatingDisplayName = str3;
        this.secondRatingDisplayCode = str4;
        this.secondRatingDisplayName = str5;
        this.thirdRatingDisplayCode = str6;
        this.thirdRatingDisplayName = str7;
        this.worstRatingDisplayCode = str8;
        this.worstRatingDisplayName = str9;
        this.mandatoryComments = str10;
        this.showConditionDescriptor = z;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(SearchConditionsDetailResponse self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.singleConditionAdjustment != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, TLMDisplayComponent$$serializer.INSTANCE, self.singleConditionAdjustment);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.overAllConditionAdjustment != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, TLMDisplayComponent$$serializer.INSTANCE, self.overAllConditionAdjustment);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.listofConditionItems, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.listofConditionItems);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.conditionRatingDisplay != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.conditionRatingDisplay);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.topRatingDisplayCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.topRatingDisplayCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.topRatingDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.topRatingDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.secondRatingDisplayCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.secondRatingDisplayCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.secondRatingDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.secondRatingDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.thirdRatingDisplayCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.thirdRatingDisplayCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.thirdRatingDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.thirdRatingDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.worstRatingDisplayCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.worstRatingDisplayCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.worstRatingDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.worstRatingDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.mandatoryComments != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.mandatoryComments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.showConditionDescriptor) {
            output.encodeBooleanElement(serialDesc, 13, self.showConditionDescriptor);
        }
    }

    public final TLMDisplayComponent getSingleConditionAdjustment() {
        return this.singleConditionAdjustment;
    }

    public final TLMDisplayComponent getOverAllConditionAdjustment() {
        return this.overAllConditionAdjustment;
    }

    public /* synthetic */ SearchConditionsDetailResponse(TLMDisplayComponent tLMDisplayComponent, TLMDisplayComponent tLMDisplayComponent2, List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : tLMDisplayComponent, (i & 2) != 0 ? null : tLMDisplayComponent2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) == 0 ? str10 : null, (i & 8192) != 0 ? false : z);
    }

    public final List<TLMDisplayComponent> getListofConditionItems() {
        return this.listofConditionItems;
    }

    public final String getConditionRatingDisplay() {
        return this.conditionRatingDisplay;
    }

    public final String getTopRatingDisplayCode() {
        return this.topRatingDisplayCode;
    }

    public final String getTopRatingDisplayName() {
        return this.topRatingDisplayName;
    }

    public final String getSecondRatingDisplayCode() {
        return this.secondRatingDisplayCode;
    }

    public final String getSecondRatingDisplayName() {
        return this.secondRatingDisplayName;
    }

    public final String getThirdRatingDisplayCode() {
        return this.thirdRatingDisplayCode;
    }

    public final String getThirdRatingDisplayName() {
        return this.thirdRatingDisplayName;
    }

    public final String getWorstRatingDisplayCode() {
        return this.worstRatingDisplayCode;
    }

    public final String getWorstRatingDisplayName() {
        return this.worstRatingDisplayName;
    }

    public final String getMandatoryComments() {
        return this.mandatoryComments;
    }

    public final boolean getShowConditionDescriptor() {
        return this.showConditionDescriptor;
    }
}
