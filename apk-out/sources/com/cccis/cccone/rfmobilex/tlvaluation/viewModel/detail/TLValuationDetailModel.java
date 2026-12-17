package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldProperty$$serializer;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: TLValuationDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 T2\u00020\u0001:\u0002STB³\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0010\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0007\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cBÏ\u0001\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\u001b\u0010!J\u0015\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0016H\u0000¢\u0006\u0002\b6J\t\u00107\u001a\u00020\u0003HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\t\u0010=\u001a\u00020\rHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0013\u0010@\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0007HÆ\u0003J\t\u0010A\u001a\u00020\u0016HÆ\u0003J\t\u0010B\u001a\u00020\u0016HÆ\u0003J\t\u0010C\u001a\u00020\u0016HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003JÇ\u0001\u0010F\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0012\b\u0002\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u0003HÆ\u0001J\u0014\u0010G\u001a\u00020\u00162\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010I\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010J\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020QH\u0001¢\u0006\u0002\bRR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010*R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010*R\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u001b\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0013j\u0002`\u00140\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010'R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010/R\u0011\u0010\u0017\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0018\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#¨\u0006U"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "", LinkHeader.Parameters.Title, "", "zipWhereGaraged", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "taxType", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossCalculationTaxType;", "taxRate", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "", "isLeasedVehicle", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;", "isThirdParty", "sendDeductibleAsAdjustment", "valuationRequestNotes", "specialInstructionsToCCC", "valuationUserId", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossIdResponse;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOfficeProfile;", "isCompleted", "", "showDisclaimer", "valuationDataExists", "disclaimer", "claimInfoName", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;ZZZLjava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;ZZZLjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getZipWhereGaraged", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getTaxType", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getTaxRate", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/ToggleSwitchFormFieldProperty;", "getSendDeductibleAsAdjustment", "getValuationRequestNotes", "getSpecialInstructionsToCCC", "getValuationUserId", "()Z", "getShowDisclaimer", "getValuationDataExists", "getDisclaimer", "getClaimInfoName", "updateReadOnly", "isReadOnly", "updateReadOnly$tlvaluation", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationDetailModel {
    private final String claimInfoName;
    private final String disclaimer;
    private final boolean isCompleted;
    private final ToggleSwitchFormFieldProperty isLeasedVehicle;
    private final ToggleSwitchFormFieldProperty isThirdParty;
    private final ToggleSwitchFormFieldProperty sendDeductibleAsAdjustment;
    private final boolean showDisclaimer;
    private final FormFieldProperty<String> specialInstructionsToCCC;
    private final NumericFormFieldProperty<Double> taxRate;
    private final DropDownFieldProperty<TotalLossCalculationTaxType> taxType;
    private final String title;
    private final boolean valuationDataExists;
    private final FormFieldProperty<String> valuationRequestNotes;
    private final DropDownFieldProperty<TotalLossIdResponse> valuationUserId;
    private final FormFieldProperty<String> zipWhereGaraged;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationDetailModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationDetailModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationDetailModel._childSerializers$_anonymous_$1();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationDetailModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationDetailModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationDetailModel._childSerializers$_anonymous_$4();
        }
    }), null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return DropDownFieldProperty.INSTANCE.serializer(TotalLossCalculationTaxType.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return NumericFormFieldProperty.INSTANCE.serializer(DoubleSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return DropDownFieldProperty.INSTANCE.serializer(TotalLossIdResponse$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TLValuationDetailModel copy$default(TLValuationDetailModel tLValuationDetailModel, String str, FormFieldProperty formFieldProperty, DropDownFieldProperty dropDownFieldProperty, NumericFormFieldProperty numericFormFieldProperty, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty2, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty3, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, DropDownFieldProperty dropDownFieldProperty2, boolean z, boolean z2, boolean z3, String str2, String str3, int i, Object obj) {
        return tLValuationDetailModel.copy((i & 1) != 0 ? tLValuationDetailModel.title : str, (i & 2) != 0 ? tLValuationDetailModel.zipWhereGaraged : formFieldProperty, (i & 4) != 0 ? tLValuationDetailModel.taxType : dropDownFieldProperty, (i & 8) != 0 ? tLValuationDetailModel.taxRate : numericFormFieldProperty, (i & 16) != 0 ? tLValuationDetailModel.isLeasedVehicle : toggleSwitchFormFieldProperty, (i & 32) != 0 ? tLValuationDetailModel.isThirdParty : toggleSwitchFormFieldProperty2, (i & 64) != 0 ? tLValuationDetailModel.sendDeductibleAsAdjustment : toggleSwitchFormFieldProperty3, (i & 128) != 0 ? tLValuationDetailModel.valuationRequestNotes : formFieldProperty2, (i & 256) != 0 ? tLValuationDetailModel.specialInstructionsToCCC : formFieldProperty3, (i & 512) != 0 ? tLValuationDetailModel.valuationUserId : dropDownFieldProperty2, (i & 1024) != 0 ? tLValuationDetailModel.isCompleted : z, (i & 2048) != 0 ? tLValuationDetailModel.showDisclaimer : z2, (i & 4096) != 0 ? tLValuationDetailModel.valuationDataExists : z3, (i & 8192) != 0 ? tLValuationDetailModel.disclaimer : str2, (i & 16384) != 0 ? tLValuationDetailModel.claimInfoName : str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final DropDownFieldProperty<TotalLossIdResponse> component10() {
        return this.valuationUserId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getShowDisclaimer() {
        return this.showDisclaimer;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getValuationDataExists() {
        return this.valuationDataExists;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getClaimInfoName() {
        return this.claimInfoName;
    }

    public final FormFieldProperty<String> component2() {
        return this.zipWhereGaraged;
    }

    public final DropDownFieldProperty<TotalLossCalculationTaxType> component3() {
        return this.taxType;
    }

    public final NumericFormFieldProperty<Double> component4() {
        return this.taxRate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ToggleSwitchFormFieldProperty getIsLeasedVehicle() {
        return this.isLeasedVehicle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ToggleSwitchFormFieldProperty getIsThirdParty() {
        return this.isThirdParty;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ToggleSwitchFormFieldProperty getSendDeductibleAsAdjustment() {
        return this.sendDeductibleAsAdjustment;
    }

    public final FormFieldProperty<String> component8() {
        return this.valuationRequestNotes;
    }

    public final FormFieldProperty<String> component9() {
        return this.specialInstructionsToCCC;
    }

    public final TLValuationDetailModel copy(String title, FormFieldProperty<String> zipWhereGaraged, DropDownFieldProperty<TotalLossCalculationTaxType> taxType, NumericFormFieldProperty<Double> taxRate, ToggleSwitchFormFieldProperty isLeasedVehicle, ToggleSwitchFormFieldProperty isThirdParty, ToggleSwitchFormFieldProperty sendDeductibleAsAdjustment, FormFieldProperty<String> valuationRequestNotes, FormFieldProperty<String> specialInstructionsToCCC, DropDownFieldProperty<TotalLossIdResponse> valuationUserId, boolean isCompleted, boolean showDisclaimer, boolean valuationDataExists, String disclaimer, String claimInfoName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(zipWhereGaraged, "zipWhereGaraged");
        Intrinsics.checkNotNullParameter(taxType, "taxType");
        Intrinsics.checkNotNullParameter(taxRate, "taxRate");
        Intrinsics.checkNotNullParameter(isLeasedVehicle, "isLeasedVehicle");
        Intrinsics.checkNotNullParameter(isThirdParty, "isThirdParty");
        Intrinsics.checkNotNullParameter(sendDeductibleAsAdjustment, "sendDeductibleAsAdjustment");
        Intrinsics.checkNotNullParameter(valuationRequestNotes, "valuationRequestNotes");
        Intrinsics.checkNotNullParameter(specialInstructionsToCCC, "specialInstructionsToCCC");
        Intrinsics.checkNotNullParameter(valuationUserId, "valuationUserId");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(claimInfoName, "claimInfoName");
        return new TLValuationDetailModel(title, zipWhereGaraged, taxType, taxRate, isLeasedVehicle, isThirdParty, sendDeductibleAsAdjustment, valuationRequestNotes, specialInstructionsToCCC, valuationUserId, isCompleted, showDisclaimer, valuationDataExists, disclaimer, claimInfoName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationDetailModel)) {
            return false;
        }
        TLValuationDetailModel tLValuationDetailModel = (TLValuationDetailModel) other;
        return Intrinsics.areEqual(this.title, tLValuationDetailModel.title) && Intrinsics.areEqual(this.zipWhereGaraged, tLValuationDetailModel.zipWhereGaraged) && Intrinsics.areEqual(this.taxType, tLValuationDetailModel.taxType) && Intrinsics.areEqual(this.taxRate, tLValuationDetailModel.taxRate) && Intrinsics.areEqual(this.isLeasedVehicle, tLValuationDetailModel.isLeasedVehicle) && Intrinsics.areEqual(this.isThirdParty, tLValuationDetailModel.isThirdParty) && Intrinsics.areEqual(this.sendDeductibleAsAdjustment, tLValuationDetailModel.sendDeductibleAsAdjustment) && Intrinsics.areEqual(this.valuationRequestNotes, tLValuationDetailModel.valuationRequestNotes) && Intrinsics.areEqual(this.specialInstructionsToCCC, tLValuationDetailModel.specialInstructionsToCCC) && Intrinsics.areEqual(this.valuationUserId, tLValuationDetailModel.valuationUserId) && this.isCompleted == tLValuationDetailModel.isCompleted && this.showDisclaimer == tLValuationDetailModel.showDisclaimer && this.valuationDataExists == tLValuationDetailModel.valuationDataExists && Intrinsics.areEqual(this.disclaimer, tLValuationDetailModel.disclaimer) && Intrinsics.areEqual(this.claimInfoName, tLValuationDetailModel.claimInfoName);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.title.hashCode() * 31) + this.zipWhereGaraged.hashCode()) * 31) + this.taxType.hashCode()) * 31) + this.taxRate.hashCode()) * 31) + this.isLeasedVehicle.hashCode()) * 31) + this.isThirdParty.hashCode()) * 31) + this.sendDeductibleAsAdjustment.hashCode()) * 31) + this.valuationRequestNotes.hashCode()) * 31) + this.specialInstructionsToCCC.hashCode()) * 31) + this.valuationUserId.hashCode()) * 31) + Boolean.hashCode(this.isCompleted)) * 31) + Boolean.hashCode(this.showDisclaimer)) * 31) + Boolean.hashCode(this.valuationDataExists)) * 31) + this.disclaimer.hashCode()) * 31) + this.claimInfoName.hashCode();
    }

    public String toString() {
        return "TLValuationDetailModel(title=" + this.title + ", zipWhereGaraged=" + this.zipWhereGaraged + ", taxType=" + this.taxType + ", taxRate=" + this.taxRate + ", isLeasedVehicle=" + this.isLeasedVehicle + ", isThirdParty=" + this.isThirdParty + ", sendDeductibleAsAdjustment=" + this.sendDeductibleAsAdjustment + ", valuationRequestNotes=" + this.valuationRequestNotes + ", specialInstructionsToCCC=" + this.specialInstructionsToCCC + ", valuationUserId=" + this.valuationUserId + ", isCompleted=" + this.isCompleted + ", showDisclaimer=" + this.showDisclaimer + ", valuationDataExists=" + this.valuationDataExists + ", disclaimer=" + this.disclaimer + ", claimInfoName=" + this.claimInfoName + ")";
    }

    /* JADX INFO: compiled from: TLValuationDetailModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationDetailModel> serializer() {
            return TLValuationDetailModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ TLValuationDetailModel(int i, String str, FormFieldProperty formFieldProperty, DropDownFieldProperty dropDownFieldProperty, NumericFormFieldProperty numericFormFieldProperty, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty2, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty3, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, DropDownFieldProperty dropDownFieldProperty2, boolean z, boolean z2, boolean z3, String str2, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        if (1022 != (i & 1022)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1022, TLValuationDetailModel$$serializer.INSTANCE.getDescriptor());
        }
        this.title = (i & 1) == 0 ? "Valuation Details" : str;
        this.zipWhereGaraged = formFieldProperty;
        this.taxType = dropDownFieldProperty;
        this.taxRate = numericFormFieldProperty;
        this.isLeasedVehicle = toggleSwitchFormFieldProperty;
        this.isThirdParty = toggleSwitchFormFieldProperty2;
        this.sendDeductibleAsAdjustment = toggleSwitchFormFieldProperty3;
        this.valuationRequestNotes = formFieldProperty2;
        this.specialInstructionsToCCC = formFieldProperty3;
        this.valuationUserId = dropDownFieldProperty2;
        if ((i & 1024) == 0) {
            this.isCompleted = false;
        } else {
            this.isCompleted = z;
        }
        if ((i & 2048) == 0) {
            this.showDisclaimer = false;
        } else {
            this.showDisclaimer = z2;
        }
        if ((i & 4096) == 0) {
            this.valuationDataExists = false;
        } else {
            this.valuationDataExists = z3;
        }
        this.disclaimer = (i & 8192) == 0 ? "Special instructions will prevent an instant valuation." : str2;
        this.claimInfoName = (i & 16384) == 0 ? "Insurance Company" : str3;
    }

    public TLValuationDetailModel(String title, FormFieldProperty<String> zipWhereGaraged, DropDownFieldProperty<TotalLossCalculationTaxType> taxType, NumericFormFieldProperty<Double> taxRate, ToggleSwitchFormFieldProperty isLeasedVehicle, ToggleSwitchFormFieldProperty isThirdParty, ToggleSwitchFormFieldProperty sendDeductibleAsAdjustment, FormFieldProperty<String> valuationRequestNotes, FormFieldProperty<String> specialInstructionsToCCC, DropDownFieldProperty<TotalLossIdResponse> valuationUserId, boolean z, boolean z2, boolean z3, String disclaimer, String claimInfoName) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(zipWhereGaraged, "zipWhereGaraged");
        Intrinsics.checkNotNullParameter(taxType, "taxType");
        Intrinsics.checkNotNullParameter(taxRate, "taxRate");
        Intrinsics.checkNotNullParameter(isLeasedVehicle, "isLeasedVehicle");
        Intrinsics.checkNotNullParameter(isThirdParty, "isThirdParty");
        Intrinsics.checkNotNullParameter(sendDeductibleAsAdjustment, "sendDeductibleAsAdjustment");
        Intrinsics.checkNotNullParameter(valuationRequestNotes, "valuationRequestNotes");
        Intrinsics.checkNotNullParameter(specialInstructionsToCCC, "specialInstructionsToCCC");
        Intrinsics.checkNotNullParameter(valuationUserId, "valuationUserId");
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        Intrinsics.checkNotNullParameter(claimInfoName, "claimInfoName");
        this.title = title;
        this.zipWhereGaraged = zipWhereGaraged;
        this.taxType = taxType;
        this.taxRate = taxRate;
        this.isLeasedVehicle = isLeasedVehicle;
        this.isThirdParty = isThirdParty;
        this.sendDeductibleAsAdjustment = sendDeductibleAsAdjustment;
        this.valuationRequestNotes = valuationRequestNotes;
        this.specialInstructionsToCCC = specialInstructionsToCCC;
        this.valuationUserId = valuationUserId;
        this.isCompleted = z;
        this.showDisclaimer = z2;
        this.valuationDataExists = z3;
        this.disclaimer = disclaimer;
        this.claimInfoName = claimInfoName;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.title, "Valuation Details")) {
            output.encodeStringElement(serialDesc, 0, self.title);
        }
        output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.zipWhereGaraged);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.taxType);
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.taxRate);
        output.encodeSerializableElement(serialDesc, 4, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, self.isLeasedVehicle);
        output.encodeSerializableElement(serialDesc, 5, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, self.isThirdParty);
        output.encodeSerializableElement(serialDesc, 6, ToggleSwitchFormFieldProperty$$serializer.INSTANCE, self.sendDeductibleAsAdjustment);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.valuationRequestNotes);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.specialInstructionsToCCC);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.valuationUserId);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.isCompleted) {
            output.encodeBooleanElement(serialDesc, 10, self.isCompleted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.showDisclaimer) {
            output.encodeBooleanElement(serialDesc, 11, self.showDisclaimer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.valuationDataExists) {
            output.encodeBooleanElement(serialDesc, 12, self.valuationDataExists);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.disclaimer, "Special instructions will prevent an instant valuation.")) {
            output.encodeStringElement(serialDesc, 13, self.disclaimer);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 14) && Intrinsics.areEqual(self.claimInfoName, "Insurance Company")) {
            return;
        }
        output.encodeStringElement(serialDesc, 14, self.claimInfoName);
    }

    public /* synthetic */ TLValuationDetailModel(String str, FormFieldProperty formFieldProperty, DropDownFieldProperty dropDownFieldProperty, NumericFormFieldProperty numericFormFieldProperty, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty2, ToggleSwitchFormFieldProperty toggleSwitchFormFieldProperty3, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, DropDownFieldProperty dropDownFieldProperty2, boolean z, boolean z2, boolean z3, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Valuation Details" : str, formFieldProperty, dropDownFieldProperty, numericFormFieldProperty, toggleSwitchFormFieldProperty, toggleSwitchFormFieldProperty2, toggleSwitchFormFieldProperty3, formFieldProperty2, formFieldProperty3, dropDownFieldProperty2, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? false : z2, (i & 4096) != 0 ? false : z3, (i & 8192) != 0 ? "Special instructions will prevent an instant valuation." : str2, (i & 16384) != 0 ? "Insurance Company" : str3);
    }

    public final String getTitle() {
        return this.title;
    }

    public final FormFieldProperty<String> getZipWhereGaraged() {
        return this.zipWhereGaraged;
    }

    public final DropDownFieldProperty<TotalLossCalculationTaxType> getTaxType() {
        return this.taxType;
    }

    public final NumericFormFieldProperty<Double> getTaxRate() {
        return this.taxRate;
    }

    public final ToggleSwitchFormFieldProperty isLeasedVehicle() {
        return this.isLeasedVehicle;
    }

    public final ToggleSwitchFormFieldProperty isThirdParty() {
        return this.isThirdParty;
    }

    public final ToggleSwitchFormFieldProperty getSendDeductibleAsAdjustment() {
        return this.sendDeductibleAsAdjustment;
    }

    public final FormFieldProperty<String> getValuationRequestNotes() {
        return this.valuationRequestNotes;
    }

    public final FormFieldProperty<String> getSpecialInstructionsToCCC() {
        return this.specialInstructionsToCCC;
    }

    public final DropDownFieldProperty<TotalLossIdResponse> getValuationUserId() {
        return this.valuationUserId;
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean getShowDisclaimer() {
        return this.showDisclaimer;
    }

    public final boolean getValuationDataExists() {
        return this.valuationDataExists;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final String getClaimInfoName() {
        return this.claimInfoName;
    }

    public final TLValuationDetailModel updateReadOnly$tlvaluation(boolean isReadOnly) {
        FormFieldProperty formFieldPropertyCopy$default = FormFieldProperty.copy$default(this.zipWhereGaraged, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null);
        DropDownFieldProperty dropDownFieldPropertyCopy$default = DropDownFieldProperty.copy$default(this.taxType, null, null, null, null, null, false, !isReadOnly, isReadOnly, false, false, null, 1855, null);
        NumericFormFieldProperty<Double> numericFormFieldProperty = this.taxRate;
        return copy$default(this, null, formFieldPropertyCopy$default, dropDownFieldPropertyCopy$default, numericFormFieldProperty.copy((31999 & 1) != 0 ? numericFormFieldProperty.id : null, (31999 & 2) != 0 ? numericFormFieldProperty.label : null, (31999 & 4) != 0 ? numericFormFieldProperty.value : null, (31999 & 8) != 0 ? numericFormFieldProperty.display : null, (31999 & 16) != 0 ? numericFormFieldProperty.placeholder : null, (31999 & 32) != 0 ? numericFormFieldProperty.isRequired : false, (31999 & 64) != 0 ? numericFormFieldProperty.minValue : null, (31999 & 128) != 0 ? numericFormFieldProperty.maxValue : null, (31999 & 256) != 0 ? numericFormFieldProperty.isEnabled : !isReadOnly, (31999 & 512) != 0 ? numericFormFieldProperty.isReadOnly : isReadOnly, (31999 & 1024) != 0 ? numericFormFieldProperty.isFocused : false, (31999 & 2048) != 0 ? numericFormFieldProperty.isVisible : false, (31999 & 4096) != 0 ? numericFormFieldProperty.validationError : null, (31999 & 8192) != 0 ? numericFormFieldProperty.valueModifiedDateTime : null, (31999 & 16384) != 0 ? numericFormFieldProperty.isMultiLine : false), ToggleSwitchFormFieldProperty.copy$default(this.isLeasedVehicle, null, null, false, !isReadOnly, isReadOnly, false, 39, null), ToggleSwitchFormFieldProperty.copy$default(this.isThirdParty, null, null, false, !isReadOnly, isReadOnly, false, 39, null), ToggleSwitchFormFieldProperty.copy$default(this.sendDeductibleAsAdjustment, null, null, false, !isReadOnly, isReadOnly, false, 39, null), FormFieldProperty.copy$default(this.valuationRequestNotes, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), FormFieldProperty.copy$default(this.specialInstructionsToCCC, null, null, null, null, null, false, null, null, null, !isReadOnly, isReadOnly, false, false, null, null, false, null, 129535, null), DropDownFieldProperty.copy$default(this.valuationUserId, null, null, null, null, null, false, !isReadOnly, isReadOnly, false, false, null, 1855, null), false, false, false, null, null, 31745, null);
    }
}
