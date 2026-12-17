package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.TLValuationRefurbishmentsModel$$serializer;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel$$serializer;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel;
import com.cccis.cccone.rfmobilx.feature.common.pdf.PDFModel$$serializer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: TLValuationRequestModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 S2\u00020\u0001:\u0002STB\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cB\u009d\u0001\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001b\u0010!J\u0006\u00108\u001a\u00020\nJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\u0011\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\t\u0010<\u001a\u00020\nHÆ\u0003J\t\u0010=\u001a\u00020\fHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010?\u001a\u00020\nHÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0011HÆ\u0003J\t\u0010B\u001a\u00020\u0014HÆ\u0003J\t\u0010C\u001a\u00020\u0016HÆ\u0003J\t\u0010D\u001a\u00020\u0018HÆ\u0003J\t\u0010E\u001a\u00020\u001aHÆ\u0003J\u0095\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0014\u0010G\u001a\u00020\u00112\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010I\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010J\u001a\u00020\nHÖ\u0081\u0004J%\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020QH\u0001¢\u0006\u0002\bRR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010/R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010/R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006U"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "", "workfileId", "", "pdfs", "", "Lcom/cccis/cccone/rfmobilx/feature/common/pdf/PDFModel;", "vehicleOwner", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel;", "requestNumber", "", NotificationCompat.CATEGORY_STATUS, "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;", "valuationDate", "Lkotlinx/datetime/LocalDateTime;", "valuationDateFormatted", "isSubmitButtonVisible", "", "isSubmitButtonEnabled", "claimInfo", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "valuationDetails", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "vehicleCondition", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "refurbishments", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "<init>", "(JLjava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;ZZLcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/util/List;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel;Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;Lkotlinx/datetime/LocalDateTime;Ljava/lang/String;ZZLcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWorkfileId", "()J", "getPdfs", "()Ljava/util/List;", "getVehicleOwner", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationVehicleOwnerModel;", "getRequestNumber", "()Ljava/lang/String;", "getStatus", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRequestStatus;", "getValuationDate", "()Lkotlinx/datetime/LocalDateTime;", "getValuationDateFormatted", "()Z", "getClaimInfo", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "getValuationDetails", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "getVehicleCondition", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/TLValuationConditionCategoryModel;", "getRefurbishments", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentsModel;", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "Companion", "$serializer", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationRequestModel {
    private final TLValuationClaimModel claimInfo;
    private final boolean isSubmitButtonEnabled;
    private final boolean isSubmitButtonVisible;
    private final List<PDFModel> pdfs;
    private final TLValuationRefurbishmentsModel refurbishments;
    private final String requestNumber;
    private final TLValuationRequestStatus status;
    private final LocalDateTime valuationDate;
    private final String valuationDateFormatted;
    private final TLValuationDetailModel valuationDetails;
    private final TLValuationConditionCategoryModel vehicleCondition;
    private final TLValuationVehicleOwnerModel vehicleOwner;
    private final long workfileId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRequestModel._childSerializers$_anonymous_();
        }
    }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRequestModel._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ArrayListSerializer(PDFModel$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return TLValuationRequestStatus.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TLValuationClaimModel getClaimInfo() {
        return this.claimInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TLValuationDetailModel getValuationDetails() {
        return this.valuationDetails;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TLValuationConditionCategoryModel getVehicleCondition() {
        return this.vehicleCondition;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TLValuationRefurbishmentsModel getRefurbishments() {
        return this.refurbishments;
    }

    public final List<PDFModel> component2() {
        return this.pdfs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TLValuationVehicleOwnerModel getVehicleOwner() {
        return this.vehicleOwner;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestNumber() {
        return this.requestNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TLValuationRequestStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LocalDateTime getValuationDate() {
        return this.valuationDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValuationDateFormatted() {
        return this.valuationDateFormatted;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsSubmitButtonEnabled() {
        return this.isSubmitButtonEnabled;
    }

    public final TLValuationRequestModel copy(long workfileId, List<PDFModel> pdfs, TLValuationVehicleOwnerModel vehicleOwner, String requestNumber, TLValuationRequestStatus status, LocalDateTime valuationDate, String valuationDateFormatted, boolean isSubmitButtonVisible, boolean isSubmitButtonEnabled, TLValuationClaimModel claimInfo, TLValuationDetailModel valuationDetails, TLValuationConditionCategoryModel vehicleCondition, TLValuationRefurbishmentsModel refurbishments) {
        Intrinsics.checkNotNullParameter(vehicleOwner, "vehicleOwner");
        Intrinsics.checkNotNullParameter(requestNumber, "requestNumber");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(valuationDateFormatted, "valuationDateFormatted");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(valuationDetails, "valuationDetails");
        Intrinsics.checkNotNullParameter(vehicleCondition, "vehicleCondition");
        Intrinsics.checkNotNullParameter(refurbishments, "refurbishments");
        return new TLValuationRequestModel(workfileId, pdfs, vehicleOwner, requestNumber, status, valuationDate, valuationDateFormatted, isSubmitButtonVisible, isSubmitButtonEnabled, claimInfo, valuationDetails, vehicleCondition, refurbishments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationRequestModel)) {
            return false;
        }
        TLValuationRequestModel tLValuationRequestModel = (TLValuationRequestModel) other;
        return this.workfileId == tLValuationRequestModel.workfileId && Intrinsics.areEqual(this.pdfs, tLValuationRequestModel.pdfs) && Intrinsics.areEqual(this.vehicleOwner, tLValuationRequestModel.vehicleOwner) && Intrinsics.areEqual(this.requestNumber, tLValuationRequestModel.requestNumber) && this.status == tLValuationRequestModel.status && Intrinsics.areEqual(this.valuationDate, tLValuationRequestModel.valuationDate) && Intrinsics.areEqual(this.valuationDateFormatted, tLValuationRequestModel.valuationDateFormatted) && this.isSubmitButtonVisible == tLValuationRequestModel.isSubmitButtonVisible && this.isSubmitButtonEnabled == tLValuationRequestModel.isSubmitButtonEnabled && Intrinsics.areEqual(this.claimInfo, tLValuationRequestModel.claimInfo) && Intrinsics.areEqual(this.valuationDetails, tLValuationRequestModel.valuationDetails) && Intrinsics.areEqual(this.vehicleCondition, tLValuationRequestModel.vehicleCondition) && Intrinsics.areEqual(this.refurbishments, tLValuationRequestModel.refurbishments);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.workfileId) * 31;
        List<PDFModel> list = this.pdfs;
        int iHashCode2 = (((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.vehicleOwner.hashCode()) * 31) + this.requestNumber.hashCode()) * 31) + this.status.hashCode()) * 31;
        LocalDateTime localDateTime = this.valuationDate;
        return ((((((((((((((iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + this.valuationDateFormatted.hashCode()) * 31) + Boolean.hashCode(this.isSubmitButtonVisible)) * 31) + Boolean.hashCode(this.isSubmitButtonEnabled)) * 31) + this.claimInfo.hashCode()) * 31) + this.valuationDetails.hashCode()) * 31) + this.vehicleCondition.hashCode()) * 31) + this.refurbishments.hashCode();
    }

    public String toString() {
        return "TLValuationRequestModel(workfileId=" + this.workfileId + ", pdfs=" + this.pdfs + ", vehicleOwner=" + this.vehicleOwner + ", requestNumber=" + this.requestNumber + ", status=" + this.status + ", valuationDate=" + this.valuationDate + ", valuationDateFormatted=" + this.valuationDateFormatted + ", isSubmitButtonVisible=" + this.isSubmitButtonVisible + ", isSubmitButtonEnabled=" + this.isSubmitButtonEnabled + ", claimInfo=" + this.claimInfo + ", valuationDetails=" + this.valuationDetails + ", vehicleCondition=" + this.vehicleCondition + ", refurbishments=" + this.refurbishments + ")";
    }

    public /* synthetic */ TLValuationRequestModel(int i, long j, List list, TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel, String str, TLValuationRequestStatus tLValuationRequestStatus, LocalDateTime localDateTime, String str2, boolean z, boolean z2, TLValuationClaimModel tLValuationClaimModel, TLValuationDetailModel tLValuationDetailModel, TLValuationConditionCategoryModel tLValuationConditionCategoryModel, TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel, SerializationConstructorMarker serializationConstructorMarker) {
        if (7685 != (i & 7685)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7685, TLValuationRequestModel$$serializer.INSTANCE.getDescriptor());
        }
        this.workfileId = j;
        if ((i & 2) == 0) {
            this.pdfs = null;
        } else {
            this.pdfs = list;
        }
        this.vehicleOwner = tLValuationVehicleOwnerModel;
        if ((i & 8) == 0) {
            this.requestNumber = "";
        } else {
            this.requestNumber = str;
        }
        if ((i & 16) == 0) {
            this.status = TLValuationRequestStatus.NotSubmitted;
        } else {
            this.status = tLValuationRequestStatus;
        }
        if ((i & 32) == 0) {
            this.valuationDate = null;
        } else {
            this.valuationDate = localDateTime;
        }
        if ((i & 64) == 0) {
            this.valuationDateFormatted = "-";
        } else {
            this.valuationDateFormatted = str2;
        }
        if ((i & 128) == 0) {
            this.isSubmitButtonVisible = true;
        } else {
            this.isSubmitButtonVisible = z;
        }
        if ((i & 256) == 0) {
            this.isSubmitButtonEnabled = false;
        } else {
            this.isSubmitButtonEnabled = z2;
        }
        this.claimInfo = tLValuationClaimModel;
        this.valuationDetails = tLValuationDetailModel;
        this.vehicleCondition = tLValuationConditionCategoryModel;
        this.refurbishments = tLValuationRefurbishmentsModel;
    }

    public TLValuationRequestModel(long j, List<PDFModel> list, TLValuationVehicleOwnerModel vehicleOwner, String requestNumber, TLValuationRequestStatus status, LocalDateTime localDateTime, String valuationDateFormatted, boolean z, boolean z2, TLValuationClaimModel claimInfo, TLValuationDetailModel valuationDetails, TLValuationConditionCategoryModel vehicleCondition, TLValuationRefurbishmentsModel refurbishments) {
        Intrinsics.checkNotNullParameter(vehicleOwner, "vehicleOwner");
        Intrinsics.checkNotNullParameter(requestNumber, "requestNumber");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(valuationDateFormatted, "valuationDateFormatted");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(valuationDetails, "valuationDetails");
        Intrinsics.checkNotNullParameter(vehicleCondition, "vehicleCondition");
        Intrinsics.checkNotNullParameter(refurbishments, "refurbishments");
        this.workfileId = j;
        this.pdfs = list;
        this.vehicleOwner = vehicleOwner;
        this.requestNumber = requestNumber;
        this.status = status;
        this.valuationDate = localDateTime;
        this.valuationDateFormatted = valuationDateFormatted;
        this.isSubmitButtonVisible = z;
        this.isSubmitButtonEnabled = z2;
        this.claimInfo = claimInfo;
        this.valuationDetails = valuationDetails;
        this.vehicleCondition = vehicleCondition;
        this.refurbishments = refurbishments;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationRequestModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.workfileId);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.pdfs != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.pdfs);
        }
        output.encodeSerializableElement(serialDesc, 2, TLValuationVehicleOwnerModel$$serializer.INSTANCE, self.vehicleOwner);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.requestNumber, "")) {
            output.encodeStringElement(serialDesc, 3, self.requestNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.status != TLValuationRequestStatus.NotSubmitted) {
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.status);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.valuationDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LocalDateTimeSerializer.INSTANCE, self.valuationDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.valuationDateFormatted, "-")) {
            output.encodeStringElement(serialDesc, 6, self.valuationDateFormatted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !self.isSubmitButtonVisible) {
            output.encodeBooleanElement(serialDesc, 7, self.isSubmitButtonVisible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.isSubmitButtonEnabled) {
            output.encodeBooleanElement(serialDesc, 8, self.isSubmitButtonEnabled);
        }
        output.encodeSerializableElement(serialDesc, 9, TLValuationClaimModel$$serializer.INSTANCE, self.claimInfo);
        output.encodeSerializableElement(serialDesc, 10, TLValuationDetailModel$$serializer.INSTANCE, self.valuationDetails);
        output.encodeSerializableElement(serialDesc, 11, TLValuationConditionCategoryModel$$serializer.INSTANCE, self.vehicleCondition);
        output.encodeSerializableElement(serialDesc, 12, TLValuationRefurbishmentsModel$$serializer.INSTANCE, self.refurbishments);
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final List<PDFModel> getPdfs() {
        return this.pdfs;
    }

    public final TLValuationVehicleOwnerModel getVehicleOwner() {
        return this.vehicleOwner;
    }

    public /* synthetic */ TLValuationRequestModel(long j, List list, TLValuationVehicleOwnerModel tLValuationVehicleOwnerModel, String str, TLValuationRequestStatus tLValuationRequestStatus, LocalDateTime localDateTime, String str2, boolean z, boolean z2, TLValuationClaimModel tLValuationClaimModel, TLValuationDetailModel tLValuationDetailModel, TLValuationConditionCategoryModel tLValuationConditionCategoryModel, TLValuationRefurbishmentsModel tLValuationRefurbishmentsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : list, tLValuationVehicleOwnerModel, (i & 8) != 0 ? "" : str, (i & 16) != 0 ? TLValuationRequestStatus.NotSubmitted : tLValuationRequestStatus, (i & 32) != 0 ? null : localDateTime, (i & 64) != 0 ? "-" : str2, (i & 128) != 0 ? true : z, (i & 256) != 0 ? false : z2, tLValuationClaimModel, tLValuationDetailModel, tLValuationConditionCategoryModel, tLValuationRefurbishmentsModel);
    }

    public final String getRequestNumber() {
        return this.requestNumber;
    }

    public final TLValuationRequestStatus getStatus() {
        return this.status;
    }

    public final LocalDateTime getValuationDate() {
        return this.valuationDate;
    }

    public final String getValuationDateFormatted() {
        return this.valuationDateFormatted;
    }

    public final boolean isSubmitButtonVisible() {
        return this.isSubmitButtonVisible;
    }

    public final boolean isSubmitButtonEnabled() {
        return this.isSubmitButtonEnabled;
    }

    public final TLValuationClaimModel getClaimInfo() {
        return this.claimInfo;
    }

    public final TLValuationDetailModel getValuationDetails() {
        return this.valuationDetails;
    }

    public final TLValuationConditionCategoryModel getVehicleCondition() {
        return this.vehicleCondition;
    }

    public final TLValuationRefurbishmentsModel getRefurbishments() {
        return this.refurbishments;
    }

    public final String toJson() {
        Json.Companion companion = Json.INSTANCE;
        companion.getSerializersModule();
        return companion.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: TLValuationRequestModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestModel;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationRequestModel> serializer() {
            return TLValuationRequestModel$$serializer.INSTANCE;
        }

        public final TLValuationRequestModel fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion companion = Json.INSTANCE;
            companion.getSerializersModule();
            return (TLValuationRequestModel) companion.decodeFromString(TLValuationRequestModel.INSTANCE.serializer(), json);
        }
    }
}
