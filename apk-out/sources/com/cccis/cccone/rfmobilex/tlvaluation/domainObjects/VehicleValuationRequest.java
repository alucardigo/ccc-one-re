package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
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
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: VehicleValuationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 s2\u00020\u0001:\u0002rsB»\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\b\u0012\b\b\u0002\u0010\u001f\u001a\u00020\b\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\b\u0012\b\b\u0002\u0010\"\u001a\u00020\b\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010%B\u0095\u0002\b\u0010\u0012\u0006\u0010&\u001a\u00020\u0015\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\b\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\u0006\u0010\u001a\u001a\u00020\b\u0012\u0006\u0010\u001b\u001a\u00020\b\u0012\u0006\u0010\u001c\u001a\u00020\b\u0012\u0006\u0010\u001d\u001a\u00020\b\u0012\u0006\u0010\u001e\u001a\u00020\b\u0012\u0006\u0010\u001f\u001a\u00020\b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010!\u001a\u00020\b\u0012\u0006\u0010\"\u001a\u00020\b\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010'\u001a\u0004\u0018\u00010(¢\u0006\u0004\b$\u0010)J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010K\u001a\u00020\bHÆ\u0003J\t\u0010L\u001a\u00020\bHÆ\u0003J\t\u0010M\u001a\u00020\bHÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010U\u001a\u00020\bHÆ\u0003J\t\u0010V\u001a\u00020\u0015HÆ\u0003J\t\u0010W\u001a\u00020\bHÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\t\u0010Y\u001a\u00020\bHÆ\u0003J\t\u0010Z\u001a\u00020\bHÆ\u0003J\t\u0010[\u001a\u00020\bHÆ\u0003J\t\u0010\\\u001a\u00020\bHÆ\u0003J\t\u0010]\u001a\u00020\bHÆ\u0003J\t\u0010^\u001a\u00020\bHÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\t\u0010`\u001a\u00020\bHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010b\u001a\u00020\bHÆ\u0003J\t\u0010c\u001a\u00020\bHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J½\u0002\u0010e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\b2\b\b\u0002\u0010\u001f\u001a\u00020\b2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\b2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010f\u001a\u00020\b2\b\u0010g\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010h\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010i\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020\u00002\u0006\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020pH\u0001¢\u0006\u0002\bqR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010/R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010/R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010/R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010-R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\u0016\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010/R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010/R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010/R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010/R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010/R\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010/R\u0011\u0010\u001c\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010/R\u0011\u0010\u001d\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b@\u0010/R\u0011\u0010\u001e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010/R\u0011\u0010\u001f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010/R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010-R\u0011\u0010!\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010/R\u0011\u0010\"\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bC\u0010/R\u0013\u0010#\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u0011\u0010E\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bE\u0010/R\u0013\u0010F\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\bG\u00109¨\u0006t"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "", "userProfile", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "zip", "", "salvageName", "isPriceTrends", "", "priceTrendsSpecified", "isVehicleHistory", "vehicleHistorySpecified", "isRecallInfo", "recallInfoSpecified", "instructions", "quickCommNoteText", "vehValNumber", "vehValDate", "Lkotlinx/datetime/LocalDateTime;", "vehValDateSpecified", "valueResponseIndicator", "", "responseIndicatorSpecified", "isSubmitted", "submittedSpecified", "isLeasedVehicle", "leasedVehicleSpecified", "isThirdParty", "isSendWFforTL", "sendWFforTLSpecified", "isSendDeductible", "sendDeductibleSpecified", "userTax", "isUserTaxOverride", "userTaxOverrideSpecified", "valuationUniqueReferenceId", "<init>", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;Ljava/lang/String;Ljava/lang/String;ZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;ZIZZZZZZZZZZLjava/lang/String;ZZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;Ljava/lang/String;Ljava/lang/String;ZZZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;ZIZZZZZZZZZZLjava/lang/String;ZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUserProfile", "()Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TotalLossUserProfile;", "getZip", "()Ljava/lang/String;", "getSalvageName", "()Z", "getPriceTrendsSpecified", "getVehicleHistorySpecified", "getRecallInfoSpecified", "getInstructions", "getQuickCommNoteText", "getVehValNumber", "getVehValDate$annotations", "()V", "getVehValDate", "()Lkotlinx/datetime/LocalDateTime;", "getVehValDateSpecified", "getValueResponseIndicator", "()I", "getResponseIndicatorSpecified", "getSubmittedSpecified", "getLeasedVehicleSpecified", "getSendWFforTLSpecified", "getSendDeductibleSpecified", "getUserTax", "getUserTaxOverrideSpecified", "getValuationUniqueReferenceId", "isValued", "vehicleValuedDate", "getVehicleValuedDate", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$tlvaluation", "$serializer", "Companion", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class VehicleValuationRequest {
    private final String instructions;
    private final boolean isLeasedVehicle;
    private final boolean isPriceTrends;
    private final boolean isRecallInfo;
    private final boolean isSendDeductible;
    private final boolean isSendWFforTL;
    private final boolean isSubmitted;
    private final boolean isThirdParty;
    private final boolean isUserTaxOverride;
    private final boolean isVehicleHistory;
    private final boolean leasedVehicleSpecified;
    private final boolean priceTrendsSpecified;
    private final String quickCommNoteText;
    private final boolean recallInfoSpecified;
    private final boolean responseIndicatorSpecified;
    private final String salvageName;
    private final boolean sendDeductibleSpecified;
    private final boolean sendWFforTLSpecified;
    private final boolean submittedSpecified;
    private final TotalLossUserProfile userProfile;
    private final String userTax;
    private final boolean userTaxOverrideSpecified;
    private final String valuationUniqueReferenceId;
    private final int valueResponseIndicator;
    private final LocalDateTime vehValDate;
    private final boolean vehValDateSpecified;
    private final String vehValNumber;
    private final boolean vehicleHistorySpecified;
    private final String zip;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VehicleValuationRequest._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    public VehicleValuationRequest() {
        this((TotalLossUserProfile) null, (String) null, (String) null, false, false, false, false, false, false, (String) null, (String) null, (String) null, (LocalDateTime) null, false, 0, false, false, false, false, false, false, false, false, false, false, (String) null, false, false, (String) null, 536870911, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    public static /* synthetic */ VehicleValuationRequest copy$default(VehicleValuationRequest vehicleValuationRequest, TotalLossUserProfile totalLossUserProfile, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, LocalDateTime localDateTime, boolean z7, int i, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str6, boolean z18, boolean z19, String str7, int i2, Object obj) {
        String str8;
        boolean z20;
        TotalLossUserProfile totalLossUserProfile2 = (i2 & 1) != 0 ? vehicleValuationRequest.userProfile : totalLossUserProfile;
        String str9 = (i2 & 2) != 0 ? vehicleValuationRequest.zip : str;
        String str10 = (i2 & 4) != 0 ? vehicleValuationRequest.salvageName : str2;
        boolean z21 = (i2 & 8) != 0 ? vehicleValuationRequest.isPriceTrends : z;
        boolean z22 = (i2 & 16) != 0 ? vehicleValuationRequest.priceTrendsSpecified : z2;
        boolean z23 = (i2 & 32) != 0 ? vehicleValuationRequest.isVehicleHistory : z3;
        boolean z24 = (i2 & 64) != 0 ? vehicleValuationRequest.vehicleHistorySpecified : z4;
        boolean z25 = (i2 & 128) != 0 ? vehicleValuationRequest.isRecallInfo : z5;
        boolean z26 = (i2 & 256) != 0 ? vehicleValuationRequest.recallInfoSpecified : z6;
        String str11 = (i2 & 512) != 0 ? vehicleValuationRequest.instructions : str3;
        String str12 = (i2 & 1024) != 0 ? vehicleValuationRequest.quickCommNoteText : str4;
        String str13 = (i2 & 2048) != 0 ? vehicleValuationRequest.vehValNumber : str5;
        LocalDateTime localDateTime2 = (i2 & 4096) != 0 ? vehicleValuationRequest.vehValDate : localDateTime;
        boolean z27 = (i2 & 8192) != 0 ? vehicleValuationRequest.vehValDateSpecified : z7;
        TotalLossUserProfile totalLossUserProfile3 = totalLossUserProfile2;
        int i3 = (i2 & 16384) != 0 ? vehicleValuationRequest.valueResponseIndicator : i;
        boolean z28 = (i2 & 32768) != 0 ? vehicleValuationRequest.responseIndicatorSpecified : z8;
        boolean z29 = (i2 & 65536) != 0 ? vehicleValuationRequest.isSubmitted : z9;
        boolean z30 = (i2 & 131072) != 0 ? vehicleValuationRequest.submittedSpecified : z10;
        boolean z31 = (i2 & 262144) != 0 ? vehicleValuationRequest.isLeasedVehicle : z11;
        boolean z32 = (i2 & 524288) != 0 ? vehicleValuationRequest.leasedVehicleSpecified : z12;
        boolean z33 = (i2 & 1048576) != 0 ? vehicleValuationRequest.isThirdParty : z13;
        boolean z34 = (i2 & 2097152) != 0 ? vehicleValuationRequest.isSendWFforTL : z14;
        boolean z35 = (i2 & 4194304) != 0 ? vehicleValuationRequest.sendWFforTLSpecified : z15;
        boolean z36 = (i2 & 8388608) != 0 ? vehicleValuationRequest.isSendDeductible : z16;
        boolean z37 = (i2 & 16777216) != 0 ? vehicleValuationRequest.sendDeductibleSpecified : z17;
        String str14 = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? vehicleValuationRequest.userTax : str6;
        boolean z38 = (i2 & 67108864) != 0 ? vehicleValuationRequest.isUserTaxOverride : z18;
        boolean z39 = (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? vehicleValuationRequest.userTaxOverrideSpecified : z19;
        if ((i2 & 268435456) != 0) {
            z20 = z39;
            str8 = vehicleValuationRequest.valuationUniqueReferenceId;
        } else {
            str8 = str7;
            z20 = z39;
        }
        return vehicleValuationRequest.copy(totalLossUserProfile3, str9, str10, z21, z22, z23, z24, z25, z26, str11, str12, str13, localDateTime2, z27, i3, z28, z29, z30, z31, z32, z33, z34, z35, z36, z37, str14, z38, z20, str8);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getVehValDate$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TotalLossUserProfile getUserProfile() {
        return this.userProfile;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getQuickCommNoteText() {
        return this.quickCommNoteText;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getVehValNumber() {
        return this.vehValNumber;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LocalDateTime getVehValDate() {
        return this.vehValDate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getVehValDateSpecified() {
        return this.vehValDateSpecified;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getValueResponseIndicator() {
        return this.valueResponseIndicator;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getResponseIndicatorSpecified() {
        return this.responseIndicatorSpecified;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getIsSubmitted() {
        return this.isSubmitted;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getSubmittedSpecified() {
        return this.submittedSpecified;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsLeasedVehicle() {
        return this.isLeasedVehicle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getZip() {
        return this.zip;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getLeasedVehicleSpecified() {
        return this.leasedVehicleSpecified;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsThirdParty() {
        return this.isThirdParty;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsSendWFforTL() {
        return this.isSendWFforTL;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getSendWFforTLSpecified() {
        return this.sendWFforTLSpecified;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getIsSendDeductible() {
        return this.isSendDeductible;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getSendDeductibleSpecified() {
        return this.sendDeductibleSpecified;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getUserTax() {
        return this.userTax;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getIsUserTaxOverride() {
        return this.isUserTaxOverride;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getUserTaxOverrideSpecified() {
        return this.userTaxOverrideSpecified;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getValuationUniqueReferenceId() {
        return this.valuationUniqueReferenceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSalvageName() {
        return this.salvageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPriceTrends() {
        return this.isPriceTrends;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getPriceTrendsSpecified() {
        return this.priceTrendsSpecified;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVehicleHistory() {
        return this.isVehicleHistory;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getVehicleHistorySpecified() {
        return this.vehicleHistorySpecified;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsRecallInfo() {
        return this.isRecallInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getRecallInfoSpecified() {
        return this.recallInfoSpecified;
    }

    public final VehicleValuationRequest copy(TotalLossUserProfile userProfile, String zip, String salvageName, boolean isPriceTrends, boolean priceTrendsSpecified, boolean isVehicleHistory, boolean vehicleHistorySpecified, boolean isRecallInfo, boolean recallInfoSpecified, String instructions, String quickCommNoteText, String vehValNumber, LocalDateTime vehValDate, boolean vehValDateSpecified, int valueResponseIndicator, boolean responseIndicatorSpecified, boolean isSubmitted, boolean submittedSpecified, boolean isLeasedVehicle, boolean leasedVehicleSpecified, boolean isThirdParty, boolean isSendWFforTL, boolean sendWFforTLSpecified, boolean isSendDeductible, boolean sendDeductibleSpecified, String userTax, boolean isUserTaxOverride, boolean userTaxOverrideSpecified, String valuationUniqueReferenceId) {
        return new VehicleValuationRequest(userProfile, zip, salvageName, isPriceTrends, priceTrendsSpecified, isVehicleHistory, vehicleHistorySpecified, isRecallInfo, recallInfoSpecified, instructions, quickCommNoteText, vehValNumber, vehValDate, vehValDateSpecified, valueResponseIndicator, responseIndicatorSpecified, isSubmitted, submittedSpecified, isLeasedVehicle, leasedVehicleSpecified, isThirdParty, isSendWFforTL, sendWFforTLSpecified, isSendDeductible, sendDeductibleSpecified, userTax, isUserTaxOverride, userTaxOverrideSpecified, valuationUniqueReferenceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleValuationRequest)) {
            return false;
        }
        VehicleValuationRequest vehicleValuationRequest = (VehicleValuationRequest) other;
        return Intrinsics.areEqual(this.userProfile, vehicleValuationRequest.userProfile) && Intrinsics.areEqual(this.zip, vehicleValuationRequest.zip) && Intrinsics.areEqual(this.salvageName, vehicleValuationRequest.salvageName) && this.isPriceTrends == vehicleValuationRequest.isPriceTrends && this.priceTrendsSpecified == vehicleValuationRequest.priceTrendsSpecified && this.isVehicleHistory == vehicleValuationRequest.isVehicleHistory && this.vehicleHistorySpecified == vehicleValuationRequest.vehicleHistorySpecified && this.isRecallInfo == vehicleValuationRequest.isRecallInfo && this.recallInfoSpecified == vehicleValuationRequest.recallInfoSpecified && Intrinsics.areEqual(this.instructions, vehicleValuationRequest.instructions) && Intrinsics.areEqual(this.quickCommNoteText, vehicleValuationRequest.quickCommNoteText) && Intrinsics.areEqual(this.vehValNumber, vehicleValuationRequest.vehValNumber) && Intrinsics.areEqual(this.vehValDate, vehicleValuationRequest.vehValDate) && this.vehValDateSpecified == vehicleValuationRequest.vehValDateSpecified && this.valueResponseIndicator == vehicleValuationRequest.valueResponseIndicator && this.responseIndicatorSpecified == vehicleValuationRequest.responseIndicatorSpecified && this.isSubmitted == vehicleValuationRequest.isSubmitted && this.submittedSpecified == vehicleValuationRequest.submittedSpecified && this.isLeasedVehicle == vehicleValuationRequest.isLeasedVehicle && this.leasedVehicleSpecified == vehicleValuationRequest.leasedVehicleSpecified && this.isThirdParty == vehicleValuationRequest.isThirdParty && this.isSendWFforTL == vehicleValuationRequest.isSendWFforTL && this.sendWFforTLSpecified == vehicleValuationRequest.sendWFforTLSpecified && this.isSendDeductible == vehicleValuationRequest.isSendDeductible && this.sendDeductibleSpecified == vehicleValuationRequest.sendDeductibleSpecified && Intrinsics.areEqual(this.userTax, vehicleValuationRequest.userTax) && this.isUserTaxOverride == vehicleValuationRequest.isUserTaxOverride && this.userTaxOverrideSpecified == vehicleValuationRequest.userTaxOverrideSpecified && Intrinsics.areEqual(this.valuationUniqueReferenceId, vehicleValuationRequest.valuationUniqueReferenceId);
    }

    public int hashCode() {
        TotalLossUserProfile totalLossUserProfile = this.userProfile;
        int iHashCode = (totalLossUserProfile == null ? 0 : totalLossUserProfile.hashCode()) * 31;
        String str = this.zip;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.salvageName;
        int iHashCode3 = (((((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isPriceTrends)) * 31) + Boolean.hashCode(this.priceTrendsSpecified)) * 31) + Boolean.hashCode(this.isVehicleHistory)) * 31) + Boolean.hashCode(this.vehicleHistorySpecified)) * 31) + Boolean.hashCode(this.isRecallInfo)) * 31) + Boolean.hashCode(this.recallInfoSpecified)) * 31;
        String str3 = this.instructions;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.quickCommNoteText;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.vehValNumber;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LocalDateTime localDateTime = this.vehValDate;
        int iHashCode7 = (((((((((((((((((((((((((iHashCode6 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31) + Boolean.hashCode(this.vehValDateSpecified)) * 31) + Integer.hashCode(this.valueResponseIndicator)) * 31) + Boolean.hashCode(this.responseIndicatorSpecified)) * 31) + Boolean.hashCode(this.isSubmitted)) * 31) + Boolean.hashCode(this.submittedSpecified)) * 31) + Boolean.hashCode(this.isLeasedVehicle)) * 31) + Boolean.hashCode(this.leasedVehicleSpecified)) * 31) + Boolean.hashCode(this.isThirdParty)) * 31) + Boolean.hashCode(this.isSendWFforTL)) * 31) + Boolean.hashCode(this.sendWFforTLSpecified)) * 31) + Boolean.hashCode(this.isSendDeductible)) * 31) + Boolean.hashCode(this.sendDeductibleSpecified)) * 31;
        String str6 = this.userTax;
        int iHashCode8 = (((((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isUserTaxOverride)) * 31) + Boolean.hashCode(this.userTaxOverrideSpecified)) * 31;
        String str7 = this.valuationUniqueReferenceId;
        return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "VehicleValuationRequest(userProfile=" + this.userProfile + ", zip=" + this.zip + ", salvageName=" + this.salvageName + ", isPriceTrends=" + this.isPriceTrends + ", priceTrendsSpecified=" + this.priceTrendsSpecified + ", isVehicleHistory=" + this.isVehicleHistory + ", vehicleHistorySpecified=" + this.vehicleHistorySpecified + ", isRecallInfo=" + this.isRecallInfo + ", recallInfoSpecified=" + this.recallInfoSpecified + ", instructions=" + this.instructions + ", quickCommNoteText=" + this.quickCommNoteText + ", vehValNumber=" + this.vehValNumber + ", vehValDate=" + this.vehValDate + ", vehValDateSpecified=" + this.vehValDateSpecified + ", valueResponseIndicator=" + this.valueResponseIndicator + ", responseIndicatorSpecified=" + this.responseIndicatorSpecified + ", isSubmitted=" + this.isSubmitted + ", submittedSpecified=" + this.submittedSpecified + ", isLeasedVehicle=" + this.isLeasedVehicle + ", leasedVehicleSpecified=" + this.leasedVehicleSpecified + ", isThirdParty=" + this.isThirdParty + ", isSendWFforTL=" + this.isSendWFforTL + ", sendWFforTLSpecified=" + this.sendWFforTLSpecified + ", isSendDeductible=" + this.isSendDeductible + ", sendDeductibleSpecified=" + this.sendDeductibleSpecified + ", userTax=" + this.userTax + ", isUserTaxOverride=" + this.isUserTaxOverride + ", userTaxOverrideSpecified=" + this.userTaxOverrideSpecified + ", valuationUniqueReferenceId=" + this.valuationUniqueReferenceId + ")";
    }

    /* JADX INFO: compiled from: VehicleValuationRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<VehicleValuationRequest> serializer() {
            return VehicleValuationRequest$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VehicleValuationRequest(int i, TotalLossUserProfile totalLossUserProfile, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, LocalDateTime localDateTime, boolean z7, int i2, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str6, boolean z18, boolean z19, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.userProfile = null;
        } else {
            this.userProfile = totalLossUserProfile;
        }
        if ((i & 2) == 0) {
            this.zip = null;
        } else {
            this.zip = str;
        }
        if ((i & 4) == 0) {
            this.salvageName = null;
        } else {
            this.salvageName = str2;
        }
        if ((i & 8) == 0) {
            this.isPriceTrends = false;
        } else {
            this.isPriceTrends = z;
        }
        if ((i & 16) == 0) {
            this.priceTrendsSpecified = false;
        } else {
            this.priceTrendsSpecified = z2;
        }
        if ((i & 32) == 0) {
            this.isVehicleHistory = false;
        } else {
            this.isVehicleHistory = z3;
        }
        if ((i & 64) == 0) {
            this.vehicleHistorySpecified = false;
        } else {
            this.vehicleHistorySpecified = z4;
        }
        if ((i & 128) == 0) {
            this.isRecallInfo = false;
        } else {
            this.isRecallInfo = z5;
        }
        if ((i & 256) == 0) {
            this.recallInfoSpecified = false;
        } else {
            this.recallInfoSpecified = z6;
        }
        if ((i & 512) == 0) {
            this.instructions = null;
        } else {
            this.instructions = str3;
        }
        if ((i & 1024) == 0) {
            this.quickCommNoteText = null;
        } else {
            this.quickCommNoteText = str4;
        }
        if ((i & 2048) == 0) {
            this.vehValNumber = null;
        } else {
            this.vehValNumber = str5;
        }
        if ((i & 4096) == 0) {
            this.vehValDate = null;
        } else {
            this.vehValDate = localDateTime;
        }
        if ((i & 8192) == 0) {
            this.vehValDateSpecified = false;
        } else {
            this.vehValDateSpecified = z7;
        }
        if ((i & 16384) == 0) {
            this.valueResponseIndicator = 0;
        } else {
            this.valueResponseIndicator = i2;
        }
        if ((32768 & i) == 0) {
            this.responseIndicatorSpecified = false;
        } else {
            this.responseIndicatorSpecified = z8;
        }
        if ((65536 & i) == 0) {
            this.isSubmitted = false;
        } else {
            this.isSubmitted = z9;
        }
        if ((131072 & i) == 0) {
            this.submittedSpecified = false;
        } else {
            this.submittedSpecified = z10;
        }
        if ((262144 & i) == 0) {
            this.isLeasedVehicle = false;
        } else {
            this.isLeasedVehicle = z11;
        }
        if ((524288 & i) == 0) {
            this.leasedVehicleSpecified = false;
        } else {
            this.leasedVehicleSpecified = z12;
        }
        if ((1048576 & i) == 0) {
            this.isThirdParty = false;
        } else {
            this.isThirdParty = z13;
        }
        if ((2097152 & i) == 0) {
            this.isSendWFforTL = false;
        } else {
            this.isSendWFforTL = z14;
        }
        if ((4194304 & i) == 0) {
            this.sendWFforTLSpecified = false;
        } else {
            this.sendWFforTLSpecified = z15;
        }
        if ((8388608 & i) == 0) {
            this.isSendDeductible = false;
        } else {
            this.isSendDeductible = z16;
        }
        if ((16777216 & i) == 0) {
            this.sendDeductibleSpecified = false;
        } else {
            this.sendDeductibleSpecified = z17;
        }
        if ((33554432 & i) == 0) {
            this.userTax = null;
        } else {
            this.userTax = str6;
        }
        if ((67108864 & i) == 0) {
            this.isUserTaxOverride = false;
        } else {
            this.isUserTaxOverride = z18;
        }
        if ((134217728 & i) == 0) {
            this.userTaxOverrideSpecified = false;
        } else {
            this.userTaxOverrideSpecified = z19;
        }
        if ((i & 268435456) == 0) {
            this.valuationUniqueReferenceId = null;
        } else {
            this.valuationUniqueReferenceId = str7;
        }
    }

    public VehicleValuationRequest(TotalLossUserProfile totalLossUserProfile, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, LocalDateTime localDateTime, boolean z7, int i, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str6, boolean z18, boolean z19, String str7) {
        this.userProfile = totalLossUserProfile;
        this.zip = str;
        this.salvageName = str2;
        this.isPriceTrends = z;
        this.priceTrendsSpecified = z2;
        this.isVehicleHistory = z3;
        this.vehicleHistorySpecified = z4;
        this.isRecallInfo = z5;
        this.recallInfoSpecified = z6;
        this.instructions = str3;
        this.quickCommNoteText = str4;
        this.vehValNumber = str5;
        this.vehValDate = localDateTime;
        this.vehValDateSpecified = z7;
        this.valueResponseIndicator = i;
        this.responseIndicatorSpecified = z8;
        this.isSubmitted = z9;
        this.submittedSpecified = z10;
        this.isLeasedVehicle = z11;
        this.leasedVehicleSpecified = z12;
        this.isThirdParty = z13;
        this.isSendWFforTL = z14;
        this.sendWFforTLSpecified = z15;
        this.isSendDeductible = z16;
        this.sendDeductibleSpecified = z17;
        this.userTax = str6;
        this.isUserTaxOverride = z18;
        this.userTaxOverrideSpecified = z19;
        this.valuationUniqueReferenceId = str7;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$tlvaluation(VehicleValuationRequest self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.userProfile != null) {
            output.encodeNullableSerializableElement(serialDesc, 0, TotalLossUserProfile$$serializer.INSTANCE, self.userProfile);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.zip != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.zip);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.salvageName != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.salvageName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isPriceTrends) {
            output.encodeBooleanElement(serialDesc, 3, self.isPriceTrends);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.priceTrendsSpecified) {
            output.encodeBooleanElement(serialDesc, 4, self.priceTrendsSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.isVehicleHistory) {
            output.encodeBooleanElement(serialDesc, 5, self.isVehicleHistory);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.vehicleHistorySpecified) {
            output.encodeBooleanElement(serialDesc, 6, self.vehicleHistorySpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.isRecallInfo) {
            output.encodeBooleanElement(serialDesc, 7, self.isRecallInfo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.recallInfoSpecified) {
            output.encodeBooleanElement(serialDesc, 8, self.recallInfoSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.instructions != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, StringSerializer.INSTANCE, self.instructions);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.quickCommNoteText != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.quickCommNoteText);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.vehValNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.vehValNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.vehValDate != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.vehValDate);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.vehValDateSpecified) {
            output.encodeBooleanElement(serialDesc, 13, self.vehValDateSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.valueResponseIndicator != 0) {
            output.encodeIntElement(serialDesc, 14, self.valueResponseIndicator);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.responseIndicatorSpecified) {
            output.encodeBooleanElement(serialDesc, 15, self.responseIndicatorSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.isSubmitted) {
            output.encodeBooleanElement(serialDesc, 16, self.isSubmitted);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.submittedSpecified) {
            output.encodeBooleanElement(serialDesc, 17, self.submittedSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.isLeasedVehicle) {
            output.encodeBooleanElement(serialDesc, 18, self.isLeasedVehicle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.leasedVehicleSpecified) {
            output.encodeBooleanElement(serialDesc, 19, self.leasedVehicleSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.isThirdParty) {
            output.encodeBooleanElement(serialDesc, 20, self.isThirdParty);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.isSendWFforTL) {
            output.encodeBooleanElement(serialDesc, 21, self.isSendWFforTL);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.sendWFforTLSpecified) {
            output.encodeBooleanElement(serialDesc, 22, self.sendWFforTLSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.isSendDeductible) {
            output.encodeBooleanElement(serialDesc, 23, self.isSendDeductible);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.sendDeductibleSpecified) {
            output.encodeBooleanElement(serialDesc, 24, self.sendDeductibleSpecified);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.userTax != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, StringSerializer.INSTANCE, self.userTax);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.isUserTaxOverride) {
            output.encodeBooleanElement(serialDesc, 26, self.isUserTaxOverride);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.userTaxOverrideSpecified) {
            output.encodeBooleanElement(serialDesc, 27, self.userTaxOverrideSpecified);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 28) && self.valuationUniqueReferenceId == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 28, StringSerializer.INSTANCE, self.valuationUniqueReferenceId);
    }

    public /* synthetic */ VehicleValuationRequest(TotalLossUserProfile totalLossUserProfile, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, String str4, String str5, LocalDateTime localDateTime, boolean z7, int i, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, String str6, boolean z18, boolean z19, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : totalLossUserProfile, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3, (i2 & 64) != 0 ? false : z4, (i2 & 128) != 0 ? false : z5, (i2 & 256) != 0 ? false : z6, (i2 & 512) != 0 ? null : str3, (i2 & 1024) != 0 ? null : str4, (i2 & 2048) != 0 ? null : str5, (i2 & 4096) != 0 ? null : localDateTime, (i2 & 8192) != 0 ? false : z7, (i2 & 16384) != 0 ? 0 : i, (i2 & 32768) != 0 ? false : z8, (i2 & 65536) != 0 ? false : z9, (i2 & 131072) != 0 ? false : z10, (i2 & 262144) != 0 ? false : z11, (i2 & 524288) != 0 ? false : z12, (i2 & 1048576) != 0 ? false : z13, (i2 & 2097152) != 0 ? false : z14, (i2 & 4194304) != 0 ? false : z15, (i2 & 8388608) != 0 ? false : z16, (i2 & 16777216) != 0 ? false : z17, (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? null : str6, (i2 & 67108864) != 0 ? false : z18, (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? false : z19, (i2 & 268435456) != 0 ? null : str7);
    }

    public final TotalLossUserProfile getUserProfile() {
        return this.userProfile;
    }

    public final String getZip() {
        return this.zip;
    }

    public final String getSalvageName() {
        return this.salvageName;
    }

    public final boolean isPriceTrends() {
        return this.isPriceTrends;
    }

    public final boolean getPriceTrendsSpecified() {
        return this.priceTrendsSpecified;
    }

    public final boolean isVehicleHistory() {
        return this.isVehicleHistory;
    }

    public final boolean getVehicleHistorySpecified() {
        return this.vehicleHistorySpecified;
    }

    public final boolean isRecallInfo() {
        return this.isRecallInfo;
    }

    public final boolean getRecallInfoSpecified() {
        return this.recallInfoSpecified;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final String getQuickCommNoteText() {
        return this.quickCommNoteText;
    }

    public final String getVehValNumber() {
        return this.vehValNumber;
    }

    public final LocalDateTime getVehValDate() {
        return this.vehValDate;
    }

    public final boolean getVehValDateSpecified() {
        return this.vehValDateSpecified;
    }

    public final int getValueResponseIndicator() {
        return this.valueResponseIndicator;
    }

    public final boolean getResponseIndicatorSpecified() {
        return this.responseIndicatorSpecified;
    }

    public final boolean isSubmitted() {
        return this.isSubmitted;
    }

    public final boolean getSubmittedSpecified() {
        return this.submittedSpecified;
    }

    public final boolean isLeasedVehicle() {
        return this.isLeasedVehicle;
    }

    public final boolean getLeasedVehicleSpecified() {
        return this.leasedVehicleSpecified;
    }

    public final boolean isThirdParty() {
        return this.isThirdParty;
    }

    public final boolean isSendWFforTL() {
        return this.isSendWFforTL;
    }

    public final boolean getSendWFforTLSpecified() {
        return this.sendWFforTLSpecified;
    }

    public final boolean isSendDeductible() {
        return this.isSendDeductible;
    }

    public final boolean getSendDeductibleSpecified() {
        return this.sendDeductibleSpecified;
    }

    public final String getUserTax() {
        return this.userTax;
    }

    public final boolean isUserTaxOverride() {
        return this.isUserTaxOverride;
    }

    public final boolean getUserTaxOverrideSpecified() {
        return this.userTaxOverrideSpecified;
    }

    public final String getValuationUniqueReferenceId() {
        return this.valuationUniqueReferenceId;
    }

    public final boolean isValued() {
        return (getVehicleValuedDate() == null || this.vehValNumber == null) ? false : true;
    }

    public final LocalDateTime getVehicleValuedDate() {
        LocalDateTime localDateTime = this.vehValDate;
        if (localDateTime == null || !VehicleValuationRequestKt.isMinDate(localDateTime)) {
            return this.vehValDate;
        }
        return null;
    }
}
