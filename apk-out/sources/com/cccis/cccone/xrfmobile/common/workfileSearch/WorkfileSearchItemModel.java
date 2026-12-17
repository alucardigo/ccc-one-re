package com.cccis.cccone.xrfmobile.common.workfileSearch;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.domainObjects.rfcloud.workfileSearch.WorkfileSearchResult;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.serializers.LocalDateTimeSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: WorkfileSearchItemModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bJ\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 {2\u00020\u0001:\u0002{|BÇ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b%\u0010&BÁ\u0002\b\u0010\u0012\u0006\u0010'\u001a\u00020\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010 \u001a\u0004\u0018\u00010!\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010#\u001a\u0004\u0018\u00010\r\u0012\b\u0010$\u001a\u0004\u0018\u00010\r\u0012\b\u0010(\u001a\u0004\u0018\u00010)¢\u0006\u0004\b%\u0010*J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\rHÆ\u0003J\t\u0010X\u001a\u00020\u000fHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010_\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010`\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010!HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010!HÆ\u0003J\u0010\u0010k\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010MJ\u0010\u0010l\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010MJâ\u0002\u0010m\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010nJ\u0014\u0010o\u001a\u00020\r2\b\u0010p\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010q\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010r\u001a\u00020\u0005HÖ\u0081\u0004J%\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020\u00002\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020yH\u0001¢\u0006\u0002\bzR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010.R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010.R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010.R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010.R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010.R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u00105R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010.R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010.R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010.R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010.R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010.R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010.R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010.R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bD\u0010.R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010.R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bF\u0010.R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010.R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bH\u0010.R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bI\u0010.R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\bL\u0010KR\u0015\u0010#\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010N\u001a\u0004\b#\u0010MR\u0015\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010N\u001a\u0004\b$\u0010M¨\u0006}"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;", "", "id", "", "ownerName", "", "jobNumber", "firstName", "lastNameOrCompany", "truncatedJobNumber", "vehicleDetails", "estimatorInitials", "isEstimator", "", "workerId", "", "primaryPhotoGuid", "rawJobNumber", "repairOrderNumber", "lastName", "companyName", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "vehicleYear", "vehicleMakeName", "vehicleModelName", "vehicleMakeCode", "vehicleModelCode", "vehicleVin", "vehicleLicensePlateNumber", "insuranceClaimNumber", "insuranceCompanyName", "serviceWriterDisplayName", "vehicleInDateTime", "Lkotlinx/datetime/LocalDateTime;", "vehicleOutDateTime", "isVehicleIn", "isVehicleOut", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()J", "getOwnerName", "()Ljava/lang/String;", "getJobNumber", "getFirstName", "getLastNameOrCompany", "getTruncatedJobNumber", "getVehicleDetails", "getEstimatorInitials", "()Z", "getWorkerId", "()I", "getPrimaryPhotoGuid", "getRawJobNumber", "getRepairOrderNumber", "getLastName", "getCompanyName", "getPhoneNumber", "getVehicleYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVehicleMakeName", "getVehicleModelName", "getVehicleMakeCode", "getVehicleModelCode", "getVehicleVin", "getVehicleLicensePlateNumber", "getInsuranceClaimNumber", "getInsuranceCompanyName", "getServiceWriterDisplayName", "getVehicleInDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getVehicleOutDateTime", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$common", "Companion", "$serializer", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class WorkfileSearchItemModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String companyName;
    private final String estimatorInitials;
    private final String firstName;
    private final long id;
    private final String insuranceClaimNumber;
    private final String insuranceCompanyName;
    private final boolean isEstimator;
    private final Boolean isVehicleIn;
    private final Boolean isVehicleOut;
    private final String jobNumber;
    private final String lastName;
    private final String lastNameOrCompany;
    private final String ownerName;
    private final String phoneNumber;
    private final String primaryPhotoGuid;
    private final String rawJobNumber;
    private final String repairOrderNumber;
    private final String serviceWriterDisplayName;
    private final String truncatedJobNumber;
    private final String vehicleDetails;
    private final LocalDateTime vehicleInDateTime;
    private final String vehicleLicensePlateNumber;
    private final String vehicleMakeCode;
    private final String vehicleMakeName;
    private final String vehicleModelCode;
    private final String vehicleModelName;
    private final LocalDateTime vehicleOutDateTime;
    private final String vehicleVin;
    private final Integer vehicleYear;
    private final int workerId;

    public static /* synthetic */ WorkfileSearchItemModel copy$default(WorkfileSearchItemModel workfileSearchItemModel, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, String str8, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Boolean bool2, int i2, Object obj) {
        Boolean bool3;
        Boolean bool4;
        long j2 = (i2 & 1) != 0 ? workfileSearchItemModel.id : j;
        String str23 = (i2 & 2) != 0 ? workfileSearchItemModel.ownerName : str;
        String str24 = (i2 & 4) != 0 ? workfileSearchItemModel.jobNumber : str2;
        String str25 = (i2 & 8) != 0 ? workfileSearchItemModel.firstName : str3;
        String str26 = (i2 & 16) != 0 ? workfileSearchItemModel.lastNameOrCompany : str4;
        String str27 = (i2 & 32) != 0 ? workfileSearchItemModel.truncatedJobNumber : str5;
        String str28 = (i2 & 64) != 0 ? workfileSearchItemModel.vehicleDetails : str6;
        String str29 = (i2 & 128) != 0 ? workfileSearchItemModel.estimatorInitials : str7;
        boolean z2 = (i2 & 256) != 0 ? workfileSearchItemModel.isEstimator : z;
        int i3 = (i2 & 512) != 0 ? workfileSearchItemModel.workerId : i;
        String str30 = (i2 & 1024) != 0 ? workfileSearchItemModel.primaryPhotoGuid : str8;
        String str31 = (i2 & 2048) != 0 ? workfileSearchItemModel.rawJobNumber : str9;
        String str32 = (i2 & 4096) != 0 ? workfileSearchItemModel.repairOrderNumber : str10;
        long j3 = j2;
        String str33 = (i2 & 8192) != 0 ? workfileSearchItemModel.lastName : str11;
        String str34 = (i2 & 16384) != 0 ? workfileSearchItemModel.companyName : str12;
        String str35 = (i2 & 32768) != 0 ? workfileSearchItemModel.phoneNumber : str13;
        Integer num2 = (i2 & 65536) != 0 ? workfileSearchItemModel.vehicleYear : num;
        String str36 = (i2 & 131072) != 0 ? workfileSearchItemModel.vehicleMakeName : str14;
        String str37 = (i2 & 262144) != 0 ? workfileSearchItemModel.vehicleModelName : str15;
        String str38 = (i2 & 524288) != 0 ? workfileSearchItemModel.vehicleMakeCode : str16;
        String str39 = (i2 & 1048576) != 0 ? workfileSearchItemModel.vehicleModelCode : str17;
        String str40 = (i2 & 2097152) != 0 ? workfileSearchItemModel.vehicleVin : str18;
        String str41 = (i2 & 4194304) != 0 ? workfileSearchItemModel.vehicleLicensePlateNumber : str19;
        String str42 = (i2 & 8388608) != 0 ? workfileSearchItemModel.insuranceClaimNumber : str20;
        String str43 = (i2 & 16777216) != 0 ? workfileSearchItemModel.insuranceCompanyName : str21;
        String str44 = (i2 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? workfileSearchItemModel.serviceWriterDisplayName : str22;
        LocalDateTime localDateTime3 = (i2 & 67108864) != 0 ? workfileSearchItemModel.vehicleInDateTime : localDateTime;
        LocalDateTime localDateTime4 = (i2 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? workfileSearchItemModel.vehicleOutDateTime : localDateTime2;
        Boolean bool5 = (i2 & 268435456) != 0 ? workfileSearchItemModel.isVehicleIn : bool;
        if ((i2 & GroupFlagsKt.HasMovableContentFlag) != 0) {
            bool4 = bool5;
            bool3 = workfileSearchItemModel.isVehicleOut;
        } else {
            bool3 = bool2;
            bool4 = bool5;
        }
        return workfileSearchItemModel.copy(j3, str23, str24, str25, str26, str27, str28, str29, z2, i3, str30, str31, str32, str33, str34, str35, num2, str36, str37, str38, str39, str40, str41, str42, str43, str44, localDateTime3, localDateTime4, bool4, bool3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getWorkerId() {
        return this.workerId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRawJobNumber() {
        return this.rawJobNumber;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getVehicleYear() {
        return this.vehicleYear;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getVehicleMakeName() {
        return this.vehicleMakeName;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getVehicleModelName() {
        return this.vehicleModelName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getVehicleMakeCode() {
        return this.vehicleMakeCode;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getVehicleModelCode() {
        return this.vehicleModelCode;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getVehicleLicensePlateNumber() {
        return this.vehicleLicensePlateNumber;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getInsuranceClaimNumber() {
        return this.insuranceClaimNumber;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final LocalDateTime getVehicleInDateTime() {
        return this.vehicleInDateTime;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final LocalDateTime getVehicleOutDateTime() {
        return this.vehicleOutDateTime;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsVehicleIn() {
        return this.isVehicleIn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJobNumber() {
        return this.jobNumber;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Boolean getIsVehicleOut() {
        return this.isVehicleOut;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLastNameOrCompany() {
        return this.lastNameOrCompany;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTruncatedJobNumber() {
        return this.truncatedJobNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEstimatorInitials() {
        return this.estimatorInitials;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsEstimator() {
        return this.isEstimator;
    }

    public final WorkfileSearchItemModel copy(long id, String ownerName, String jobNumber, String firstName, String lastNameOrCompany, String truncatedJobNumber, String vehicleDetails, String estimatorInitials, boolean isEstimator, int workerId, String primaryPhotoGuid, String rawJobNumber, String repairOrderNumber, String lastName, String companyName, String phoneNumber, Integer vehicleYear, String vehicleMakeName, String vehicleModelName, String vehicleMakeCode, String vehicleModelCode, String vehicleVin, String vehicleLicensePlateNumber, String insuranceClaimNumber, String insuranceCompanyName, String serviceWriterDisplayName, LocalDateTime vehicleInDateTime, LocalDateTime vehicleOutDateTime, Boolean isVehicleIn, Boolean isVehicleOut) {
        Intrinsics.checkNotNullParameter(ownerName, "ownerName");
        Intrinsics.checkNotNullParameter(jobNumber, "jobNumber");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastNameOrCompany, "lastNameOrCompany");
        Intrinsics.checkNotNullParameter(truncatedJobNumber, "truncatedJobNumber");
        Intrinsics.checkNotNullParameter(vehicleDetails, "vehicleDetails");
        Intrinsics.checkNotNullParameter(estimatorInitials, "estimatorInitials");
        return new WorkfileSearchItemModel(id, ownerName, jobNumber, firstName, lastNameOrCompany, truncatedJobNumber, vehicleDetails, estimatorInitials, isEstimator, workerId, primaryPhotoGuid, rawJobNumber, repairOrderNumber, lastName, companyName, phoneNumber, vehicleYear, vehicleMakeName, vehicleModelName, vehicleMakeCode, vehicleModelCode, vehicleVin, vehicleLicensePlateNumber, insuranceClaimNumber, insuranceCompanyName, serviceWriterDisplayName, vehicleInDateTime, vehicleOutDateTime, isVehicleIn, isVehicleOut);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileSearchItemModel)) {
            return false;
        }
        WorkfileSearchItemModel workfileSearchItemModel = (WorkfileSearchItemModel) other;
        return this.id == workfileSearchItemModel.id && Intrinsics.areEqual(this.ownerName, workfileSearchItemModel.ownerName) && Intrinsics.areEqual(this.jobNumber, workfileSearchItemModel.jobNumber) && Intrinsics.areEqual(this.firstName, workfileSearchItemModel.firstName) && Intrinsics.areEqual(this.lastNameOrCompany, workfileSearchItemModel.lastNameOrCompany) && Intrinsics.areEqual(this.truncatedJobNumber, workfileSearchItemModel.truncatedJobNumber) && Intrinsics.areEqual(this.vehicleDetails, workfileSearchItemModel.vehicleDetails) && Intrinsics.areEqual(this.estimatorInitials, workfileSearchItemModel.estimatorInitials) && this.isEstimator == workfileSearchItemModel.isEstimator && this.workerId == workfileSearchItemModel.workerId && Intrinsics.areEqual(this.primaryPhotoGuid, workfileSearchItemModel.primaryPhotoGuid) && Intrinsics.areEqual(this.rawJobNumber, workfileSearchItemModel.rawJobNumber) && Intrinsics.areEqual(this.repairOrderNumber, workfileSearchItemModel.repairOrderNumber) && Intrinsics.areEqual(this.lastName, workfileSearchItemModel.lastName) && Intrinsics.areEqual(this.companyName, workfileSearchItemModel.companyName) && Intrinsics.areEqual(this.phoneNumber, workfileSearchItemModel.phoneNumber) && Intrinsics.areEqual(this.vehicleYear, workfileSearchItemModel.vehicleYear) && Intrinsics.areEqual(this.vehicleMakeName, workfileSearchItemModel.vehicleMakeName) && Intrinsics.areEqual(this.vehicleModelName, workfileSearchItemModel.vehicleModelName) && Intrinsics.areEqual(this.vehicleMakeCode, workfileSearchItemModel.vehicleMakeCode) && Intrinsics.areEqual(this.vehicleModelCode, workfileSearchItemModel.vehicleModelCode) && Intrinsics.areEqual(this.vehicleVin, workfileSearchItemModel.vehicleVin) && Intrinsics.areEqual(this.vehicleLicensePlateNumber, workfileSearchItemModel.vehicleLicensePlateNumber) && Intrinsics.areEqual(this.insuranceClaimNumber, workfileSearchItemModel.insuranceClaimNumber) && Intrinsics.areEqual(this.insuranceCompanyName, workfileSearchItemModel.insuranceCompanyName) && Intrinsics.areEqual(this.serviceWriterDisplayName, workfileSearchItemModel.serviceWriterDisplayName) && Intrinsics.areEqual(this.vehicleInDateTime, workfileSearchItemModel.vehicleInDateTime) && Intrinsics.areEqual(this.vehicleOutDateTime, workfileSearchItemModel.vehicleOutDateTime) && Intrinsics.areEqual(this.isVehicleIn, workfileSearchItemModel.isVehicleIn) && Intrinsics.areEqual(this.isVehicleOut, workfileSearchItemModel.isVehicleOut);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Long.hashCode(this.id) * 31) + this.ownerName.hashCode()) * 31) + this.jobNumber.hashCode()) * 31) + this.firstName.hashCode()) * 31) + this.lastNameOrCompany.hashCode()) * 31) + this.truncatedJobNumber.hashCode()) * 31) + this.vehicleDetails.hashCode()) * 31) + this.estimatorInitials.hashCode()) * 31) + Boolean.hashCode(this.isEstimator)) * 31) + Integer.hashCode(this.workerId)) * 31;
        String str = this.primaryPhotoGuid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rawJobNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.repairOrderNumber;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lastName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.companyName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.phoneNumber;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.vehicleYear;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.vehicleMakeName;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vehicleModelName;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vehicleMakeCode;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.vehicleModelCode;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.vehicleVin;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.vehicleLicensePlateNumber;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.insuranceClaimNumber;
        int iHashCode15 = (iHashCode14 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.insuranceCompanyName;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.serviceWriterDisplayName;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        LocalDateTime localDateTime = this.vehicleInDateTime;
        int iHashCode18 = (iHashCode17 + (localDateTime == null ? 0 : localDateTime.hashCode())) * 31;
        LocalDateTime localDateTime2 = this.vehicleOutDateTime;
        int iHashCode19 = (iHashCode18 + (localDateTime2 == null ? 0 : localDateTime2.hashCode())) * 31;
        Boolean bool = this.isVehicleIn;
        int iHashCode20 = (iHashCode19 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isVehicleOut;
        return iHashCode20 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileSearchItemModel(id=" + this.id + ", ownerName=" + this.ownerName + ", jobNumber=" + this.jobNumber + ", firstName=" + this.firstName + ", lastNameOrCompany=" + this.lastNameOrCompany + ", truncatedJobNumber=" + this.truncatedJobNumber + ", vehicleDetails=" + this.vehicleDetails + ", estimatorInitials=" + this.estimatorInitials + ", isEstimator=" + this.isEstimator + ", workerId=" + this.workerId + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", rawJobNumber=" + this.rawJobNumber + ", repairOrderNumber=" + this.repairOrderNumber + ", lastName=" + this.lastName + ", companyName=" + this.companyName + ", phoneNumber=" + this.phoneNumber + ", vehicleYear=" + this.vehicleYear + ", vehicleMakeName=" + this.vehicleMakeName + ", vehicleModelName=" + this.vehicleModelName + ", vehicleMakeCode=" + this.vehicleMakeCode + ", vehicleModelCode=" + this.vehicleModelCode + ", vehicleVin=" + this.vehicleVin + ", vehicleLicensePlateNumber=" + this.vehicleLicensePlateNumber + ", insuranceClaimNumber=" + this.insuranceClaimNumber + ", insuranceCompanyName=" + this.insuranceCompanyName + ", serviceWriterDisplayName=" + this.serviceWriterDisplayName + ", vehicleInDateTime=" + this.vehicleInDateTime + ", vehicleOutDateTime=" + this.vehicleOutDateTime + ", isVehicleIn=" + this.isVehicleIn + ", isVehicleOut=" + this.isVehicleOut + ")";
    }

    public /* synthetic */ WorkfileSearchItemModel(int i, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i2, String str8, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Boolean bool2, SerializationConstructorMarker serializationConstructorMarker) {
        if (1023 != (i & 1023)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1023, WorkfileSearchItemModel$$serializer.INSTANCE.getDescriptor());
        }
        this.id = j;
        this.ownerName = str;
        this.jobNumber = str2;
        this.firstName = str3;
        this.lastNameOrCompany = str4;
        this.truncatedJobNumber = str5;
        this.vehicleDetails = str6;
        this.estimatorInitials = str7;
        this.isEstimator = z;
        this.workerId = i2;
        if ((i & 1024) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str8;
        }
        if ((i & 2048) == 0) {
            this.rawJobNumber = null;
        } else {
            this.rawJobNumber = str9;
        }
        if ((i & 4096) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str10;
        }
        if ((i & 8192) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str11;
        }
        if ((i & 16384) == 0) {
            this.companyName = null;
        } else {
            this.companyName = str12;
        }
        if ((32768 & i) == 0) {
            this.phoneNumber = null;
        } else {
            this.phoneNumber = str13;
        }
        if ((65536 & i) == 0) {
            this.vehicleYear = null;
        } else {
            this.vehicleYear = num;
        }
        if ((131072 & i) == 0) {
            this.vehicleMakeName = null;
        } else {
            this.vehicleMakeName = str14;
        }
        if ((262144 & i) == 0) {
            this.vehicleModelName = null;
        } else {
            this.vehicleModelName = str15;
        }
        if ((524288 & i) == 0) {
            this.vehicleMakeCode = null;
        } else {
            this.vehicleMakeCode = str16;
        }
        if ((1048576 & i) == 0) {
            this.vehicleModelCode = null;
        } else {
            this.vehicleModelCode = str17;
        }
        if ((2097152 & i) == 0) {
            this.vehicleVin = null;
        } else {
            this.vehicleVin = str18;
        }
        if ((4194304 & i) == 0) {
            this.vehicleLicensePlateNumber = null;
        } else {
            this.vehicleLicensePlateNumber = str19;
        }
        if ((8388608 & i) == 0) {
            this.insuranceClaimNumber = null;
        } else {
            this.insuranceClaimNumber = str20;
        }
        if ((16777216 & i) == 0) {
            this.insuranceCompanyName = null;
        } else {
            this.insuranceCompanyName = str21;
        }
        if ((33554432 & i) == 0) {
            this.serviceWriterDisplayName = null;
        } else {
            this.serviceWriterDisplayName = str22;
        }
        if ((67108864 & i) == 0) {
            this.vehicleInDateTime = null;
        } else {
            this.vehicleInDateTime = localDateTime;
        }
        if ((134217728 & i) == 0) {
            this.vehicleOutDateTime = null;
        } else {
            this.vehicleOutDateTime = localDateTime2;
        }
        if ((268435456 & i) == 0) {
            this.isVehicleIn = null;
        } else {
            this.isVehicleIn = bool;
        }
        if ((i & GroupFlagsKt.HasMovableContentFlag) == 0) {
            this.isVehicleOut = null;
        } else {
            this.isVehicleOut = bool2;
        }
    }

    public WorkfileSearchItemModel(long j, String ownerName, String jobNumber, String firstName, String lastNameOrCompany, String truncatedJobNumber, String vehicleDetails, String estimatorInitials, boolean z, int i, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(ownerName, "ownerName");
        Intrinsics.checkNotNullParameter(jobNumber, "jobNumber");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastNameOrCompany, "lastNameOrCompany");
        Intrinsics.checkNotNullParameter(truncatedJobNumber, "truncatedJobNumber");
        Intrinsics.checkNotNullParameter(vehicleDetails, "vehicleDetails");
        Intrinsics.checkNotNullParameter(estimatorInitials, "estimatorInitials");
        this.id = j;
        this.ownerName = ownerName;
        this.jobNumber = jobNumber;
        this.firstName = firstName;
        this.lastNameOrCompany = lastNameOrCompany;
        this.truncatedJobNumber = truncatedJobNumber;
        this.vehicleDetails = vehicleDetails;
        this.estimatorInitials = estimatorInitials;
        this.isEstimator = z;
        this.workerId = i;
        this.primaryPhotoGuid = str;
        this.rawJobNumber = str2;
        this.repairOrderNumber = str3;
        this.lastName = str4;
        this.companyName = str5;
        this.phoneNumber = str6;
        this.vehicleYear = num;
        this.vehicleMakeName = str7;
        this.vehicleModelName = str8;
        this.vehicleMakeCode = str9;
        this.vehicleModelCode = str10;
        this.vehicleVin = str11;
        this.vehicleLicensePlateNumber = str12;
        this.insuranceClaimNumber = str13;
        this.insuranceCompanyName = str14;
        this.serviceWriterDisplayName = str15;
        this.vehicleInDateTime = localDateTime;
        this.vehicleOutDateTime = localDateTime2;
        this.isVehicleIn = bool;
        this.isVehicleOut = bool2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$common(WorkfileSearchItemModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeLongElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.ownerName);
        output.encodeStringElement(serialDesc, 2, self.jobNumber);
        output.encodeStringElement(serialDesc, 3, self.firstName);
        output.encodeStringElement(serialDesc, 4, self.lastNameOrCompany);
        output.encodeStringElement(serialDesc, 5, self.truncatedJobNumber);
        output.encodeStringElement(serialDesc, 6, self.vehicleDetails);
        output.encodeStringElement(serialDesc, 7, self.estimatorInitials);
        output.encodeBooleanElement(serialDesc, 8, self.isEstimator);
        output.encodeIntElement(serialDesc, 9, self.workerId);
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.primaryPhotoGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.primaryPhotoGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.rawJobNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.rawJobNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.lastName != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.lastName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.companyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.companyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.phoneNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.phoneNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.vehicleYear != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, IntSerializer.INSTANCE, self.vehicleYear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.vehicleMakeName != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.vehicleMakeName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.vehicleModelName != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, StringSerializer.INSTANCE, self.vehicleModelName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.vehicleMakeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.vehicleMakeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.vehicleModelCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.vehicleModelCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.vehicleVin != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, StringSerializer.INSTANCE, self.vehicleVin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.vehicleLicensePlateNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 22, StringSerializer.INSTANCE, self.vehicleLicensePlateNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.insuranceClaimNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.insuranceClaimNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.insuranceCompanyName != null) {
            output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.insuranceCompanyName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.serviceWriterDisplayName != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, StringSerializer.INSTANCE, self.serviceWriterDisplayName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.vehicleInDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, LocalDateTimeSerializer.INSTANCE, self.vehicleInDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.vehicleOutDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 27, LocalDateTimeSerializer.INSTANCE, self.vehicleOutDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.isVehicleIn != null) {
            output.encodeNullableSerializableElement(serialDesc, 28, BooleanSerializer.INSTANCE, self.isVehicleIn);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 29) && self.isVehicleOut == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 29, BooleanSerializer.INSTANCE, self.isVehicleOut);
    }

    public /* synthetic */ WorkfileSearchItemModel(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, int i, String str8, String str9, String str10, String str11, String str12, String str13, Integer num, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Boolean bool2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, str3, str4, str5, str6, str7, z, i, (i2 & 1024) != 0 ? null : str8, (i2 & 2048) != 0 ? null : str9, (i2 & 4096) != 0 ? null : str10, (i2 & 8192) != 0 ? null : str11, (i2 & 16384) != 0 ? null : str12, (32768 & i2) != 0 ? null : str13, (65536 & i2) != 0 ? null : num, (131072 & i2) != 0 ? null : str14, (262144 & i2) != 0 ? null : str15, (524288 & i2) != 0 ? null : str16, (1048576 & i2) != 0 ? null : str17, (2097152 & i2) != 0 ? null : str18, (4194304 & i2) != 0 ? null : str19, (8388608 & i2) != 0 ? null : str20, (16777216 & i2) != 0 ? null : str21, (33554432 & i2) != 0 ? null : str22, (67108864 & i2) != 0 ? null : localDateTime, (134217728 & i2) != 0 ? null : localDateTime2, (268435456 & i2) != 0 ? null : bool, (i2 & GroupFlagsKt.HasMovableContentFlag) != 0 ? null : bool2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getOwnerName() {
        return this.ownerName;
    }

    public final String getJobNumber() {
        return this.jobNumber;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastNameOrCompany() {
        return this.lastNameOrCompany;
    }

    public final String getTruncatedJobNumber() {
        return this.truncatedJobNumber;
    }

    public final String getVehicleDetails() {
        return this.vehicleDetails;
    }

    public final String getEstimatorInitials() {
        return this.estimatorInitials;
    }

    public final boolean isEstimator() {
        return this.isEstimator;
    }

    public final int getWorkerId() {
        return this.workerId;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final String getRawJobNumber() {
        return this.rawJobNumber;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final Integer getVehicleYear() {
        return this.vehicleYear;
    }

    public final String getVehicleMakeName() {
        return this.vehicleMakeName;
    }

    public final String getVehicleModelName() {
        return this.vehicleModelName;
    }

    public final String getVehicleMakeCode() {
        return this.vehicleMakeCode;
    }

    public final String getVehicleModelCode() {
        return this.vehicleModelCode;
    }

    public final String getVehicleVin() {
        return this.vehicleVin;
    }

    public final String getVehicleLicensePlateNumber() {
        return this.vehicleLicensePlateNumber;
    }

    public final String getInsuranceClaimNumber() {
        return this.insuranceClaimNumber;
    }

    public final String getInsuranceCompanyName() {
        return this.insuranceCompanyName;
    }

    public final String getServiceWriterDisplayName() {
        return this.serviceWriterDisplayName;
    }

    public final LocalDateTime getVehicleInDateTime() {
        return this.vehicleInDateTime;
    }

    public final LocalDateTime getVehicleOutDateTime() {
        return this.vehicleOutDateTime;
    }

    public final Boolean isVehicleIn() {
        return this.isVehicleIn;
    }

    public final Boolean isVehicleOut() {
        return this.isVehicleOut;
    }

    /* JADX INFO: compiled from: WorkfileSearchItemModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u0014\u0010\u0014\u001a\u00020\r*\u00020\r2\u0006\u0010\u0015\u001a\u00020\tH\u0002J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel$Companion;", "", "<init>", "()V", "fromWorkfileSearchResult", "Lcom/cccis/cccone/xrfmobile/common/workfileSearch/WorkfileSearchItemModel;", "result", "Lcom/cccis/cccone/domainObjects/rfcloud/workfileSearch/WorkfileSearchResult;", "workerId", "", "isEstimatingOnly", "", "formatOwnerName", "", "firstName", "lastName", "parseEstimatorInitials", "name", "truncateJobNumber", "value", "ellipseAt", "maxLength", "serializer", "Lkotlinx/serialization/KSerializer;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<WorkfileSearchItemModel> serializer() {
            return WorkfileSearchItemModel$$serializer.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x008b  */
        /* JADX WARN: Code duplicated, block: B:41:0x0090  */
        /* JADX WARN: Code duplicated, block: B:44:0x0094  */
        /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:48:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:53:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
        /* JADX WARN: Code duplicated, block: B:56:0x00da  */
        /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
        /* JADX WARN: Code duplicated, block: B:59:0x00e5  */
        /* JADX WARN: Code duplicated, block: B:60:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:63:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
        public final WorkfileSearchItemModel fromWorkfileSearchResult(WorkfileSearchResult result, int workerId, boolean isEstimatingOnly) {
            String strEllipseAt;
            String repairOrderNumber;
            int i;
            Vehicle vehicleInfo;
            String vehicleDescription;
            Integer year;
            String makeName;
            String modelName;
            String makeCode;
            String modelCode;
            String vin;
            Intrinsics.checkNotNullParameter(result, "result");
            String firstName = result.getFirstName();
            String str = firstName == null ? "" : firstName;
            String lastName = result.getLastName();
            if (lastName == null) {
                lastName = "";
            }
            String companyName = result.getCompanyName();
            if (companyName == null) {
                companyName = "";
            }
            if (result.getIsIndividual()) {
                strEllipseAt = formatOwnerName(str, lastName);
            } else {
                strEllipseAt = ellipseAt(StringsKt.trim((CharSequence) companyName).toString(), 20);
            }
            String str2 = strEllipseAt;
            String str3 = result.getIsIndividual() ? lastName : companyName;
            String str4 = (!isEstimatingOnly ? (repairOrderNumber = result.getRepairOrderNumber()) == null : (repairOrderNumber = result.getJobNumber()) == null) ? repairOrderNumber : "";
            String serviceWriterDisplayName = result.getServiceWriterDisplayName();
            if (serviceWriterDisplayName == null) {
                serviceWriterDisplayName = "";
            }
            String estimatorInitials = parseEstimatorInitials(serviceWriterDisplayName);
            Integer serviceWriterWorkerID = result.getServiceWriterWorkerID();
            if (serviceWriterWorkerID != null) {
                i = workerId;
                boolean z = serviceWriterWorkerID.intValue() == i;
                boolean z2 = z;
                vehicleInfo = result.getVehicleInfo();
                long id = result.getId();
                String strTruncateJobNumber = truncateJobNumber(str4);
                if (vehicleInfo != null) {
                    vehicleDescription = vehicleInfo.getVehicleDescription();
                } else {
                    vehicleDescription = null;
                }
                String string = StringsKt.trim((CharSequence) (vehicleDescription != null ? vehicleDescription : "")).toString();
                String primaryPhotoGuid = result.getPrimaryPhotoGuid();
                String jobNumber = result.getJobNumber();
                String repairOrderNumber2 = result.getRepairOrderNumber();
                String lastName2 = result.getLastName();
                String companyName2 = result.getCompanyName();
                String phoneNumber = result.getPhoneNumber();
                if (vehicleInfo != null) {
                    year = vehicleInfo.getYear();
                } else {
                    year = null;
                }
                if (vehicleInfo != null) {
                    makeName = vehicleInfo.getMakeName();
                } else {
                    makeName = null;
                }
                if (vehicleInfo != null) {
                    modelName = vehicleInfo.getModelName();
                } else {
                    modelName = null;
                }
                if (vehicleInfo != null) {
                    makeCode = vehicleInfo.getMakeCode();
                } else {
                    makeCode = null;
                }
                if (vehicleInfo != null) {
                    modelCode = vehicleInfo.getModelCode();
                } else {
                    modelCode = null;
                }
                if (vehicleInfo != null) {
                    vin = vehicleInfo.getVin();
                } else {
                    vin = null;
                }
                return new WorkfileSearchItemModel(id, str2, str4, str, str3, strTruncateJobNumber, string, estimatorInitials, z2, i, primaryPhotoGuid, jobNumber, repairOrderNumber2, lastName2, companyName2, phoneNumber, year, makeName, modelName, makeCode, modelCode, vin, vehicleInfo != null ? vehicleInfo.getLicensePlateNumber() : null, result.getInsuranceClaimNumber(), result.getInsuranceCompanyName(), result.getServiceWriterDisplayName(), result.getVehicleInDateTime(), result.getVehicleOutDateTime(), result.getIsVehicleIn(), result.getIsVehicleOut());
            }
            i = workerId;
            boolean z3 = z;
            vehicleInfo = result.getVehicleInfo();
            long id2 = result.getId();
            String strTruncateJobNumber2 = truncateJobNumber(str4);
            if (vehicleInfo != null) {
                vehicleDescription = vehicleInfo.getVehicleDescription();
            } else {
                vehicleDescription = null;
            }
            String string2 = StringsKt.trim((CharSequence) (vehicleDescription != null ? vehicleDescription : "")).toString();
            String primaryPhotoGuid2 = result.getPrimaryPhotoGuid();
            String jobNumber2 = result.getJobNumber();
            String repairOrderNumber3 = result.getRepairOrderNumber();
            String lastName3 = result.getLastName();
            String companyName3 = result.getCompanyName();
            String phoneNumber2 = result.getPhoneNumber();
            if (vehicleInfo != null) {
                year = vehicleInfo.getYear();
            } else {
                year = null;
            }
            if (vehicleInfo != null) {
                makeName = vehicleInfo.getMakeName();
            } else {
                makeName = null;
            }
            if (vehicleInfo != null) {
                modelName = vehicleInfo.getModelName();
            } else {
                modelName = null;
            }
            if (vehicleInfo != null) {
                makeCode = vehicleInfo.getMakeCode();
            } else {
                makeCode = null;
            }
            if (vehicleInfo != null) {
                modelCode = vehicleInfo.getModelCode();
            } else {
                modelCode = null;
            }
            if (vehicleInfo != null) {
                vin = vehicleInfo.getVin();
            } else {
                vin = null;
            }
            return new WorkfileSearchItemModel(id2, str2, str4, str, str3, strTruncateJobNumber2, string2, estimatorInitials, z3, i, primaryPhotoGuid2, jobNumber2, repairOrderNumber3, lastName3, companyName3, phoneNumber2, year, makeName, modelName, makeCode, modelCode, vin, vehicleInfo != null ? vehicleInfo.getLicensePlateNumber() : null, result.getInsuranceClaimNumber(), result.getInsuranceCompanyName(), result.getServiceWriterDisplayName(), result.getVehicleInDateTime(), result.getVehicleOutDateTime(), result.getIsVehicleIn(), result.getIsVehicleOut());
        }

        private final String formatOwnerName(String firstName, String lastName) {
            String str;
            if (firstName.length() > 0) {
                str = firstName.charAt(0) + ".";
            } else {
                str = "";
            }
            if ((firstName + ServerSentEventKt.SPACE + lastName).length() > 20) {
                firstName = str;
            }
            return ellipseAt(StringsKt.trim((CharSequence) (firstName + ServerSentEventKt.SPACE + lastName)).toString(), 20);
        }

        private final String parseEstimatorInitials(String name) {
            Character orNull;
            String strValueOf;
            String strValueOf2;
            String strValueOf3;
            String str = name;
            String str2 = "";
            if (StringsKt.isBlank(str)) {
                return "";
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null);
            if (listSplit$default.size() <= 1) {
                return (listSplit$default.size() != 1 || (orNull = StringsKt.getOrNull((CharSequence) listSplit$default.get(0), 0)) == null || (strValueOf = String.valueOf(orNull.charValue())) == null) ? "" : strValueOf;
            }
            Character orNull2 = StringsKt.getOrNull((CharSequence) listSplit$default.get(0), 0);
            if (orNull2 == null || (strValueOf2 = String.valueOf(orNull2.charValue())) == null) {
                strValueOf2 = "";
            }
            Character orNull3 = StringsKt.getOrNull((CharSequence) listSplit$default.get(1), 0);
            if (orNull3 != null && (strValueOf3 = String.valueOf(orNull3.charValue())) != null) {
                str2 = strValueOf3;
            }
            return strValueOf2 + str2;
        }

        private final String truncateJobNumber(String value) {
            if (StringsKt.isBlank(value)) {
                return "";
            }
            if (value.length() <= 8) {
                return value;
            }
            return "..." + StringsKt.takeLast(value, 8);
        }

        private final String ellipseAt(String str, int i) {
            if (str.length() <= i) {
                return str;
            }
            return StringsKt.take(str, i) + "...";
        }
    }
}
