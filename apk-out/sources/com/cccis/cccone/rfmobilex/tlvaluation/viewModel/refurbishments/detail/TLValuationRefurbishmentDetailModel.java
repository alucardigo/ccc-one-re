package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel$$serializer;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError$$serializer;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0002KLB¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aBÃ\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\n\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\r\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001eJ\u0006\u00100\u001a\u00020\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\nHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\rHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\rHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0017HÆ\u0003J¹\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0014\u0010?\u001a\u00020\u00052\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010A\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010B\u001a\u00020\u0003HÖ\u0081\u0004J%\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020IH\u0001¢\u0006\u0002\bJR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010!R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010!R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.¨\u0006M"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "", "refurbishmentId", "", "isNew", "", "isReadOnly", "claimInfo", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "refurbishmentCategory", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", FirebaseAnalytics.Param.PRICE, "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "", "refurbishmentType", "mileage", "numberOfTires", "", "refurbishmentDate", "Lkotlinx/datetime/LocalDateTime;", "refurbishmentDescription", "instantValuationWarning", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "restoredVehiclePriceWarning", "<init>", "(Ljava/lang/String;ZZLcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZZLcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRefurbishmentId", "()Ljava/lang/String;", "()Z", "getClaimInfo", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;", "getRefurbishmentCategory", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/DropDownFieldProperty;", "getPrice", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "getRefurbishmentType", "getMileage", "getNumberOfTires", "getRefurbishmentDate", "getRefurbishmentDescription", "getInstantValuationWarning", "()Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldValidationError;", "getRestoredVehiclePriceWarning", "toJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "Companion", "$serializer", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class TLValuationRefurbishmentDetailModel {
    private final TLValuationClaimModel claimInfo;
    private final FormFieldValidationError instantValuationWarning;
    private final boolean isNew;
    private final boolean isReadOnly;
    private final FormFieldProperty<Integer> mileage;
    private final FormFieldProperty<Short> numberOfTires;
    private final FormFieldProperty<Integer> price;
    private final DropDownFieldProperty<TLValuationRefurbishmentCategory> refurbishmentCategory;
    private final FormFieldProperty<LocalDateTime> refurbishmentDate;
    private final FormFieldProperty<String> refurbishmentDescription;
    private final String refurbishmentId;
    private final DropDownFieldProperty<Integer> refurbishmentType;
    private final FormFieldValidationError restoredVehiclePriceWarning;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_$0();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_$1();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_$2();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_$3();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_$4();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TLValuationRefurbishmentDetailModel._childSerializers$_anonymous_$5();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return DropDownFieldProperty.INSTANCE.serializer(TLValuationRefurbishmentCategory.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return FormFieldProperty.INSTANCE.serializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return DropDownFieldProperty.INSTANCE.serializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return FormFieldProperty.INSTANCE.serializer(IntSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return FormFieldProperty.INSTANCE.serializer(ShortSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return FormFieldProperty.INSTANCE.serializer(LocalDateTimeSerializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return FormFieldProperty.INSTANCE.serializer(StringSerializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TLValuationRefurbishmentDetailModel copy$default(TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel, String str, boolean z, boolean z2, TLValuationClaimModel tLValuationClaimModel, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty, DropDownFieldProperty dropDownFieldProperty2, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldValidationError formFieldValidationError, FormFieldValidationError formFieldValidationError2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tLValuationRefurbishmentDetailModel.refurbishmentId;
        }
        return tLValuationRefurbishmentDetailModel.copy(str, (i & 2) != 0 ? tLValuationRefurbishmentDetailModel.isNew : z, (i & 4) != 0 ? tLValuationRefurbishmentDetailModel.isReadOnly : z2, (i & 8) != 0 ? tLValuationRefurbishmentDetailModel.claimInfo : tLValuationClaimModel, (i & 16) != 0 ? tLValuationRefurbishmentDetailModel.refurbishmentCategory : dropDownFieldProperty, (i & 32) != 0 ? tLValuationRefurbishmentDetailModel.price : formFieldProperty, (i & 64) != 0 ? tLValuationRefurbishmentDetailModel.refurbishmentType : dropDownFieldProperty2, (i & 128) != 0 ? tLValuationRefurbishmentDetailModel.mileage : formFieldProperty2, (i & 256) != 0 ? tLValuationRefurbishmentDetailModel.numberOfTires : formFieldProperty3, (i & 512) != 0 ? tLValuationRefurbishmentDetailModel.refurbishmentDate : formFieldProperty4, (i & 1024) != 0 ? tLValuationRefurbishmentDetailModel.refurbishmentDescription : formFieldProperty5, (i & 2048) != 0 ? tLValuationRefurbishmentDetailModel.instantValuationWarning : formFieldValidationError, (i & 4096) != 0 ? tLValuationRefurbishmentDetailModel.restoredVehiclePriceWarning : formFieldValidationError2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRefurbishmentId() {
        return this.refurbishmentId;
    }

    public final FormFieldProperty<LocalDateTime> component10() {
        return this.refurbishmentDate;
    }

    public final FormFieldProperty<String> component11() {
        return this.refurbishmentDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final FormFieldValidationError getInstantValuationWarning() {
        return this.instantValuationWarning;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FormFieldValidationError getRestoredVehiclePriceWarning() {
        return this.restoredVehiclePriceWarning;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsNew() {
        return this.isNew;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsReadOnly() {
        return this.isReadOnly;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TLValuationClaimModel getClaimInfo() {
        return this.claimInfo;
    }

    public final DropDownFieldProperty<TLValuationRefurbishmentCategory> component5() {
        return this.refurbishmentCategory;
    }

    public final FormFieldProperty<Integer> component6() {
        return this.price;
    }

    public final DropDownFieldProperty<Integer> component7() {
        return this.refurbishmentType;
    }

    public final FormFieldProperty<Integer> component8() {
        return this.mileage;
    }

    public final FormFieldProperty<Short> component9() {
        return this.numberOfTires;
    }

    public final TLValuationRefurbishmentDetailModel copy(String refurbishmentId, boolean isNew, boolean isReadOnly, TLValuationClaimModel claimInfo, DropDownFieldProperty<TLValuationRefurbishmentCategory> refurbishmentCategory, FormFieldProperty<Integer> price, DropDownFieldProperty<Integer> refurbishmentType, FormFieldProperty<Integer> mileage, FormFieldProperty<Short> numberOfTires, FormFieldProperty<LocalDateTime> refurbishmentDate, FormFieldProperty<String> refurbishmentDescription, FormFieldValidationError instantValuationWarning, FormFieldValidationError restoredVehiclePriceWarning) {
        Intrinsics.checkNotNullParameter(refurbishmentId, "refurbishmentId");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(refurbishmentCategory, "refurbishmentCategory");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(refurbishmentType, "refurbishmentType");
        Intrinsics.checkNotNullParameter(mileage, "mileage");
        Intrinsics.checkNotNullParameter(numberOfTires, "numberOfTires");
        Intrinsics.checkNotNullParameter(refurbishmentDate, "refurbishmentDate");
        Intrinsics.checkNotNullParameter(refurbishmentDescription, "refurbishmentDescription");
        return new TLValuationRefurbishmentDetailModel(refurbishmentId, isNew, isReadOnly, claimInfo, refurbishmentCategory, price, refurbishmentType, mileage, numberOfTires, refurbishmentDate, refurbishmentDescription, instantValuationWarning, restoredVehiclePriceWarning);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TLValuationRefurbishmentDetailModel)) {
            return false;
        }
        TLValuationRefurbishmentDetailModel tLValuationRefurbishmentDetailModel = (TLValuationRefurbishmentDetailModel) other;
        return Intrinsics.areEqual(this.refurbishmentId, tLValuationRefurbishmentDetailModel.refurbishmentId) && this.isNew == tLValuationRefurbishmentDetailModel.isNew && this.isReadOnly == tLValuationRefurbishmentDetailModel.isReadOnly && Intrinsics.areEqual(this.claimInfo, tLValuationRefurbishmentDetailModel.claimInfo) && Intrinsics.areEqual(this.refurbishmentCategory, tLValuationRefurbishmentDetailModel.refurbishmentCategory) && Intrinsics.areEqual(this.price, tLValuationRefurbishmentDetailModel.price) && Intrinsics.areEqual(this.refurbishmentType, tLValuationRefurbishmentDetailModel.refurbishmentType) && Intrinsics.areEqual(this.mileage, tLValuationRefurbishmentDetailModel.mileage) && Intrinsics.areEqual(this.numberOfTires, tLValuationRefurbishmentDetailModel.numberOfTires) && Intrinsics.areEqual(this.refurbishmentDate, tLValuationRefurbishmentDetailModel.refurbishmentDate) && Intrinsics.areEqual(this.refurbishmentDescription, tLValuationRefurbishmentDetailModel.refurbishmentDescription) && Intrinsics.areEqual(this.instantValuationWarning, tLValuationRefurbishmentDetailModel.instantValuationWarning) && Intrinsics.areEqual(this.restoredVehiclePriceWarning, tLValuationRefurbishmentDetailModel.restoredVehiclePriceWarning);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((this.refurbishmentId.hashCode() * 31) + Boolean.hashCode(this.isNew)) * 31) + Boolean.hashCode(this.isReadOnly)) * 31) + this.claimInfo.hashCode()) * 31) + this.refurbishmentCategory.hashCode()) * 31) + this.price.hashCode()) * 31) + this.refurbishmentType.hashCode()) * 31) + this.mileage.hashCode()) * 31) + this.numberOfTires.hashCode()) * 31) + this.refurbishmentDate.hashCode()) * 31) + this.refurbishmentDescription.hashCode()) * 31;
        FormFieldValidationError formFieldValidationError = this.instantValuationWarning;
        int iHashCode2 = (iHashCode + (formFieldValidationError == null ? 0 : formFieldValidationError.hashCode())) * 31;
        FormFieldValidationError formFieldValidationError2 = this.restoredVehiclePriceWarning;
        return iHashCode2 + (formFieldValidationError2 != null ? formFieldValidationError2.hashCode() : 0);
    }

    public String toString() {
        return "TLValuationRefurbishmentDetailModel(refurbishmentId=" + this.refurbishmentId + ", isNew=" + this.isNew + ", isReadOnly=" + this.isReadOnly + ", claimInfo=" + this.claimInfo + ", refurbishmentCategory=" + this.refurbishmentCategory + ", price=" + this.price + ", refurbishmentType=" + this.refurbishmentType + ", mileage=" + this.mileage + ", numberOfTires=" + this.numberOfTires + ", refurbishmentDate=" + this.refurbishmentDate + ", refurbishmentDescription=" + this.refurbishmentDescription + ", instantValuationWarning=" + this.instantValuationWarning + ", restoredVehiclePriceWarning=" + this.restoredVehiclePriceWarning + ")";
    }

    public /* synthetic */ TLValuationRefurbishmentDetailModel(int i, String str, boolean z, boolean z2, TLValuationClaimModel tLValuationClaimModel, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty, DropDownFieldProperty dropDownFieldProperty2, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldValidationError formFieldValidationError, FormFieldValidationError formFieldValidationError2, SerializationConstructorMarker serializationConstructorMarker) {
        if (2047 != (i & 2047)) {
            PluginExceptionsKt.throwMissingFieldException(i, 2047, TLValuationRefurbishmentDetailModel$$serializer.INSTANCE.getDescriptor());
        }
        this.refurbishmentId = str;
        this.isNew = z;
        this.isReadOnly = z2;
        this.claimInfo = tLValuationClaimModel;
        this.refurbishmentCategory = dropDownFieldProperty;
        this.price = formFieldProperty;
        this.refurbishmentType = dropDownFieldProperty2;
        this.mileage = formFieldProperty2;
        this.numberOfTires = formFieldProperty3;
        this.refurbishmentDate = formFieldProperty4;
        this.refurbishmentDescription = formFieldProperty5;
        if ((i & 2048) == 0) {
            this.instantValuationWarning = null;
        } else {
            this.instantValuationWarning = formFieldValidationError;
        }
        if ((i & 4096) == 0) {
            this.restoredVehiclePriceWarning = null;
        } else {
            this.restoredVehiclePriceWarning = formFieldValidationError2;
        }
    }

    public TLValuationRefurbishmentDetailModel(String refurbishmentId, boolean z, boolean z2, TLValuationClaimModel claimInfo, DropDownFieldProperty<TLValuationRefurbishmentCategory> refurbishmentCategory, FormFieldProperty<Integer> price, DropDownFieldProperty<Integer> refurbishmentType, FormFieldProperty<Integer> mileage, FormFieldProperty<Short> numberOfTires, FormFieldProperty<LocalDateTime> refurbishmentDate, FormFieldProperty<String> refurbishmentDescription, FormFieldValidationError formFieldValidationError, FormFieldValidationError formFieldValidationError2) {
        Intrinsics.checkNotNullParameter(refurbishmentId, "refurbishmentId");
        Intrinsics.checkNotNullParameter(claimInfo, "claimInfo");
        Intrinsics.checkNotNullParameter(refurbishmentCategory, "refurbishmentCategory");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(refurbishmentType, "refurbishmentType");
        Intrinsics.checkNotNullParameter(mileage, "mileage");
        Intrinsics.checkNotNullParameter(numberOfTires, "numberOfTires");
        Intrinsics.checkNotNullParameter(refurbishmentDate, "refurbishmentDate");
        Intrinsics.checkNotNullParameter(refurbishmentDescription, "refurbishmentDescription");
        this.refurbishmentId = refurbishmentId;
        this.isNew = z;
        this.isReadOnly = z2;
        this.claimInfo = claimInfo;
        this.refurbishmentCategory = refurbishmentCategory;
        this.price = price;
        this.refurbishmentType = refurbishmentType;
        this.mileage = mileage;
        this.numberOfTires = numberOfTires;
        this.refurbishmentDate = refurbishmentDate;
        this.refurbishmentDescription = refurbishmentDescription;
        this.instantValuationWarning = formFieldValidationError;
        this.restoredVehiclePriceWarning = formFieldValidationError2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(TLValuationRefurbishmentDetailModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.refurbishmentId);
        output.encodeBooleanElement(serialDesc, 1, self.isNew);
        output.encodeBooleanElement(serialDesc, 2, self.isReadOnly);
        output.encodeSerializableElement(serialDesc, 3, TLValuationClaimModel$$serializer.INSTANCE, self.claimInfo);
        output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.refurbishmentCategory);
        output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.price);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.refurbishmentType);
        output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.mileage);
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.numberOfTires);
        output.encodeSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.refurbishmentDate);
        output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.refurbishmentDescription);
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.instantValuationWarning != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, FormFieldValidationError$$serializer.INSTANCE, self.instantValuationWarning);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 12) && self.restoredVehiclePriceWarning == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 12, FormFieldValidationError$$serializer.INSTANCE, self.restoredVehiclePriceWarning);
    }

    public /* synthetic */ TLValuationRefurbishmentDetailModel(String str, boolean z, boolean z2, TLValuationClaimModel tLValuationClaimModel, DropDownFieldProperty dropDownFieldProperty, FormFieldProperty formFieldProperty, DropDownFieldProperty dropDownFieldProperty2, FormFieldProperty formFieldProperty2, FormFieldProperty formFieldProperty3, FormFieldProperty formFieldProperty4, FormFieldProperty formFieldProperty5, FormFieldValidationError formFieldValidationError, FormFieldValidationError formFieldValidationError2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, z2, tLValuationClaimModel, dropDownFieldProperty, formFieldProperty, dropDownFieldProperty2, formFieldProperty2, formFieldProperty3, formFieldProperty4, formFieldProperty5, (i & 2048) != 0 ? null : formFieldValidationError, (i & 4096) != 0 ? null : formFieldValidationError2);
    }

    public final String getRefurbishmentId() {
        return this.refurbishmentId;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final boolean isReadOnly() {
        return this.isReadOnly;
    }

    public final TLValuationClaimModel getClaimInfo() {
        return this.claimInfo;
    }

    public final DropDownFieldProperty<TLValuationRefurbishmentCategory> getRefurbishmentCategory() {
        return this.refurbishmentCategory;
    }

    public final FormFieldProperty<Integer> getPrice() {
        return this.price;
    }

    public final DropDownFieldProperty<Integer> getRefurbishmentType() {
        return this.refurbishmentType;
    }

    public final FormFieldProperty<Integer> getMileage() {
        return this.mileage;
    }

    public final FormFieldProperty<Short> getNumberOfTires() {
        return this.numberOfTires;
    }

    public final FormFieldProperty<LocalDateTime> getRefurbishmentDate() {
        return this.refurbishmentDate;
    }

    public final FormFieldProperty<String> getRefurbishmentDescription() {
        return this.refurbishmentDescription;
    }

    public final FormFieldValidationError getInstantValuationWarning() {
        return this.instantValuationWarning;
    }

    public final FormFieldValidationError getRestoredVehiclePriceWarning() {
        return this.restoredVehiclePriceWarning;
    }

    /* JADX INFO: compiled from: TLValuationRefurbishmentDetailModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;", "jsonString", "", "serializer", "Lkotlinx/serialization/KSerializer;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<TLValuationRefurbishmentDetailModel> serializer() {
            return TLValuationRefurbishmentDetailModel$$serializer.INSTANCE;
        }

        public final TLValuationRefurbishmentDetailModel fromJson(String jsonString) {
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            return (TLValuationRefurbishmentDetailModel) JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TLValuationRefurbishmentDetailModel.Companion.fromJson$lambda$0((JsonBuilder) obj);
                }
            }, 1, null).decodeFromString(serializer(), jsonString);
        }

        static final Unit fromJson$lambda$0(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            return Unit.INSTANCE;
        }
    }

    public final String toJson() {
        return JsonKt.Json$default(null, new Function1() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationRefurbishmentDetailModel.toJson$lambda$0((JsonBuilder) obj);
            }
        }, 1, null).encodeToString(INSTANCE.serializer(), this);
    }

    static final Unit toJson$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }
}
