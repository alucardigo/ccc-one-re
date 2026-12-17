package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.CustomerVisitStageType;
import com.cccis.cccone.domainObjects.rfcloud.repairOrder.CustomerVisitStageTypeSerializer;
import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.xrfmobile.core.serialization.ISODateTimeWithOffsetSerializer;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: DiagnosticScanReport.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b~\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 Ê\u00012\u00020\u0001:\u0004Ê\u0001Ë\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bõ\u0003\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0010\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010,\u001a\u0004\u0018\u00010-\u0012\b\u0010.\u001a\u0004\u0018\u00010/\u0012\b\u00100\u001a\u0004\u0018\u00010\u0010\u0012\b\u00101\u001a\u0004\u0018\u00010\u0010\u0012\b\u00102\u001a\u0004\u0018\u00010\u0010\u0012\b\u00103\u001a\u0004\u0018\u00010\u0010\u0012\b\u00104\u001a\u0004\u0018\u00010\u0010\u0012\b\u00105\u001a\u0004\u0018\u00010\u0010\u0012\b\u00106\u001a\u0004\u0018\u00010\u0010\u0012\b\u00107\u001a\u0004\u0018\u00010\u0010\u0012\b\u00108\u001a\u0004\u0018\u00010\u0010\u0012\b\u00109\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010=\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010?\u001a\u0004\u0018\u00010@¢\u0006\u0004\b\u0002\u0010AJ\u0007\u0010¹\u0001\u001a\u00020\u0010J-\u0010Â\u0001\u001a\u00030Ã\u00012\u0007\u0010Ä\u0001\u001a\u00020\u00002\b\u0010Å\u0001\u001a\u00030Æ\u00012\b\u0010Ç\u0001\u001a\u00030È\u0001H\u0001¢\u0006\u0003\bÉ\u0001R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER&\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bF\u0010\u0003\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR&\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bK\u0010\u0003\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010R\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010C\"\u0004\b]\u0010ER\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010C\"\u0004\b_\u0010ER\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010C\"\u0004\ba\u0010ER\u001a\u0010\u0014\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010C\"\u0004\bc\u0010ER\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010Y\"\u0004\be\u0010[R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bf\u0010T\"\u0004\bg\u0010VR\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bl\u0010T\"\u0004\bm\u0010VR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010Y\"\u0004\bo\u0010[R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bp\u0010T\"\u0004\bq\u0010VR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010W\u001a\u0004\bv\u0010T\"\u0004\bw\u0010VR\u001c\u0010 \u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010Y\"\u0004\by\u0010[R\u001c\u0010!\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010Y\"\u0004\b{\u0010[R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010Y\"\u0004\b}\u0010[R!\u0010#\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0013\n\u0003\u0010\u0082\u0001\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010$\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010Y\"\u0005\b\u0084\u0001\u0010[R\u001e\u0010%\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010Y\"\u0005\b\u0086\u0001\u0010[R\u001e\u0010&\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010Y\"\u0005\b\u0088\u0001\u0010[R\u001e\u0010'\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010Y\"\u0005\b\u008a\u0001\u0010[R\u001e\u0010(\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010Y\"\u0005\b\u008c\u0001\u0010[R\u001e\u0010)\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010Y\"\u0005\b\u008e\u0001\u0010[R\u001e\u0010*\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010Y\"\u0005\b\u0090\u0001\u0010[R\u001e\u0010+\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010Y\"\u0005\b\u0092\u0001\u0010[R \u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001e\u00100\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010Y\"\u0005\b\u009c\u0001\u0010[R\u001e\u00101\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010Y\"\u0005\b\u009e\u0001\u0010[R\u001e\u00102\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010Y\"\u0005\b \u0001\u0010[R\u001e\u00103\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010Y\"\u0005\b¢\u0001\u0010[R\u001e\u00104\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010Y\"\u0005\b¤\u0001\u0010[R\u001e\u00105\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010Y\"\u0005\b¦\u0001\u0010[R\u001e\u00106\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b§\u0001\u0010Y\"\u0005\b¨\u0001\u0010[R\u001e\u00107\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b©\u0001\u0010Y\"\u0005\bª\u0001\u0010[R\u001e\u00108\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b«\u0001\u0010Y\"\u0005\b¬\u0001\u0010[R\u001e\u00109\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010Y\"\u0005\b®\u0001\u0010[R\u001e\u0010:\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¯\u0001\u0010Y\"\u0005\b°\u0001\u0010[R\u001e\u0010;\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b±\u0001\u0010Y\"\u0005\b²\u0001\u0010[R\u001e\u0010<\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0001\u0010Y\"\u0005\b´\u0001\u0010[R\u001e\u0010=\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bµ\u0001\u0010Y\"\u0005\b¶\u0001\u0010[R\u001e\u0010>\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b·\u0001\u0010Y\"\u0005\b¸\u0001\u0010[R\u0013\u0010º\u0001\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\b»\u0001\u0010YR\u0013\u0010¼\u0001\u001a\u00020\u00108F¢\u0006\u0007\u001a\u0005\b½\u0001\u0010YR\u0015\u0010¾\u0001\u001a\u00030¿\u00018F¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Ì\u0001"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "", "<init>", "()V", "seen0", "", "seen1", "id", "scanStartDateTime", "Lkotlinx/datetime/LocalDateTime;", "scanCompleteDateTime", "airbagsDeployed", "", "odometer", "", "odometerUnit", "", "modulesWithResponse", "modulesWithNoResponse", "totalModules", "codesReturned", "diagnosticsProviderName", "diagnosticsProviderId", "modules", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanModule;", "workfileID", "repairOrderNumber", "customerVisitID", "customerVisitStage", "Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;", "serviceWriterUserID", "estimatorName", "jobNumber", "attachmentGuid", "rfTimezoneID", "vehicleYear", "vehicleMake", "vehicleModel", "vehicleBodyStyle", "vehicleEngine", "vehicleExteriorColor", "vin", "cccOneRef", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "scanType", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "requestedBy", "requestorComments", "providerTransactionReference", "deviceID", "deviceName", "deviceVersion", "deviceFirmware", "technicianName", "contactNumber", "licenseNumber", "scanTechnicianNotes", "scanTechnicianRecommendations", "snapshotData", "warranty", "disclaimer", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIILkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()I", "setId", "(I)V", "getScanStartDateTime$annotations", "getScanStartDateTime", "()Lkotlinx/datetime/LocalDateTime;", "setScanStartDateTime", "(Lkotlinx/datetime/LocalDateTime;)V", "getScanCompleteDateTime$annotations", "getScanCompleteDateTime", "setScanCompleteDateTime", "getAirbagsDeployed", "()Ljava/lang/Boolean;", "setAirbagsDeployed", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOdometer", "()Ljava/lang/Long;", "setOdometer", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getOdometerUnit", "()Ljava/lang/String;", "setOdometerUnit", "(Ljava/lang/String;)V", "getModulesWithResponse", "setModulesWithResponse", "getModulesWithNoResponse", "setModulesWithNoResponse", "getTotalModules", "setTotalModules", "getCodesReturned", "setCodesReturned", "getDiagnosticsProviderName", "setDiagnosticsProviderName", "getDiagnosticsProviderId", "setDiagnosticsProviderId", "getModules", "()Ljava/util/List;", "setModules", "(Ljava/util/List;)V", "getWorkfileID", "setWorkfileID", "getRepairOrderNumber", "setRepairOrderNumber", "getCustomerVisitID", "setCustomerVisitID", "getCustomerVisitStage", "()Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;", "setCustomerVisitStage", "(Lcom/cccis/cccone/domainObjects/rfcloud/repairOrder/CustomerVisitStageType;)V", "getServiceWriterUserID", "setServiceWriterUserID", "getEstimatorName", "setEstimatorName", "getJobNumber", "setJobNumber", "getAttachmentGuid", "setAttachmentGuid", "getRfTimezoneID", "()Ljava/lang/Integer;", "setRfTimezoneID", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getVehicleYear", "setVehicleYear", "getVehicleMake", "setVehicleMake", "getVehicleModel", "setVehicleModel", "getVehicleBodyStyle", "setVehicleBodyStyle", "getVehicleEngine", "setVehicleEngine", "getVehicleExteriorColor", "setVehicleExteriorColor", "getVin", "setVin", "getCccOneRef", "setCccOneRef", "getPhase", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "setPhase", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;)V", "getScanType", "()Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "setScanType", "(Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;)V", "getRequestedBy", "setRequestedBy", "getRequestorComments", "setRequestorComments", "getProviderTransactionReference", "setProviderTransactionReference", "getDeviceID", "setDeviceID", "getDeviceName", "setDeviceName", "getDeviceVersion", "setDeviceVersion", "getDeviceFirmware", "setDeviceFirmware", "getTechnicianName", "setTechnicianName", "getContactNumber", "setContactNumber", "getLicenseNumber", "setLicenseNumber", "getScanTechnicianNotes", "setScanTechnicianNotes", "getScanTechnicianRecommendations", "setScanTechnicianRecommendations", "getSnapshotData", "setSnapshotData", "getWarranty", "setWarranty", "getDisclaimer", "setDisclaimer", "toJson", "scanTitle", "getScanTitle", "vehicleDisplayText", "getVehicleDisplayText", "vehicleInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "getVehicleInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$domainObjects", "Companion", "$serializer", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final class DiagnosticsScanReport {
    private Boolean airbagsDeployed;
    private String attachmentGuid;
    private String cccOneRef;
    private int codesReturned;
    private String contactNumber;
    private Long customerVisitID;
    private CustomerVisitStageType customerVisitStage;
    private String deviceFirmware;
    private String deviceID;
    private String deviceName;
    private String deviceVersion;
    private Long diagnosticsProviderId;
    private String diagnosticsProviderName;
    private String disclaimer;
    private String estimatorName;
    private int id;
    private String jobNumber;
    private String licenseNumber;
    private List<DiagnosticsScanModule> modules;
    private int modulesWithNoResponse;
    private int modulesWithResponse;
    private Long odometer;
    private String odometerUnit;
    private ScanPhase phase;
    private String providerTransactionReference;
    private String repairOrderNumber;
    private String requestedBy;
    private String requestorComments;
    private Integer rfTimezoneID;
    private LocalDateTime scanCompleteDateTime;
    private LocalDateTime scanStartDateTime;
    private String scanTechnicianNotes;
    private String scanTechnicianRecommendations;
    private ScanType scanType;
    private Long serviceWriterUserID;
    private String snapshotData;
    private String technicianName;
    private int totalModules;
    private String vehicleBodyStyle;
    private String vehicleEngine;
    private String vehicleExteriorColor;
    private String vehicleMake;
    private String vehicleModel;
    private String vehicleYear;
    private String vin;
    private String warranty;
    private Long workfileID;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticsScanReport._childSerializers$_anonymous_();
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticsScanReport._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DiagnosticsScanReport._childSerializers$_anonymous_$1();
        }
    }), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ISODateTimeWithOffsetSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(DiagnosticsScanModule$$serializer.INSTANCE);
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getScanCompleteDateTime$annotations() {
    }

    @Serializable(with = ISODateTimeWithOffsetSerializer.class)
    public static /* synthetic */ void getScanStartDateTime$annotations() {
    }

    public DiagnosticsScanReport() {
    }

    public /* synthetic */ DiagnosticsScanReport(int i, int i2, int i3, LocalDateTime localDateTime, LocalDateTime localDateTime2, Boolean bool, Long l, String str, int i4, int i5, int i6, int i7, String str2, Long l2, List list, Long l3, String str3, Long l4, CustomerVisitStageType customerVisitStageType, Long l5, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, ScanPhase scanPhase, ScanType scanType, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = 0;
        } else {
            this.id = i3;
        }
        if ((i & 2) == 0) {
            this.scanStartDateTime = null;
        } else {
            this.scanStartDateTime = localDateTime;
        }
        if ((i & 4) == 0) {
            this.scanCompleteDateTime = null;
        } else {
            this.scanCompleteDateTime = localDateTime2;
        }
        if ((i & 8) == 0) {
            this.airbagsDeployed = null;
        } else {
            this.airbagsDeployed = bool;
        }
        if ((i & 16) == 0) {
            this.odometer = null;
        } else {
            this.odometer = l;
        }
        if ((i & 32) == 0) {
            this.odometerUnit = null;
        } else {
            this.odometerUnit = str;
        }
        if ((i & 64) == 0) {
            this.modulesWithResponse = 0;
        } else {
            this.modulesWithResponse = i4;
        }
        if ((i & 128) == 0) {
            this.modulesWithNoResponse = 0;
        } else {
            this.modulesWithNoResponse = i5;
        }
        if ((i & 256) == 0) {
            this.totalModules = 0;
        } else {
            this.totalModules = i6;
        }
        if ((i & 512) == 0) {
            this.codesReturned = 0;
        } else {
            this.codesReturned = i7;
        }
        if ((i & 1024) == 0) {
            this.diagnosticsProviderName = null;
        } else {
            this.diagnosticsProviderName = str2;
        }
        if ((i & 2048) == 0) {
            this.diagnosticsProviderId = null;
        } else {
            this.diagnosticsProviderId = l2;
        }
        if ((i & 4096) == 0) {
            this.modules = null;
        } else {
            this.modules = list;
        }
        if ((i & 8192) == 0) {
            this.workfileID = null;
        } else {
            this.workfileID = l3;
        }
        if ((i & 16384) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str3;
        }
        if ((32768 & i) == 0) {
            this.customerVisitID = null;
        } else {
            this.customerVisitID = l4;
        }
        if ((65536 & i) == 0) {
            this.customerVisitStage = null;
        } else {
            this.customerVisitStage = customerVisitStageType;
        }
        if ((131072 & i) == 0) {
            this.serviceWriterUserID = null;
        } else {
            this.serviceWriterUserID = l5;
        }
        if ((262144 & i) == 0) {
            this.estimatorName = null;
        } else {
            this.estimatorName = str4;
        }
        if ((524288 & i) == 0) {
            this.jobNumber = null;
        } else {
            this.jobNumber = str5;
        }
        if ((1048576 & i) == 0) {
            this.attachmentGuid = null;
        } else {
            this.attachmentGuid = str6;
        }
        if ((2097152 & i) == 0) {
            this.rfTimezoneID = null;
        } else {
            this.rfTimezoneID = num;
        }
        if ((4194304 & i) == 0) {
            this.vehicleYear = null;
        } else {
            this.vehicleYear = str7;
        }
        if ((8388608 & i) == 0) {
            this.vehicleMake = null;
        } else {
            this.vehicleMake = str8;
        }
        if ((16777216 & i) == 0) {
            this.vehicleModel = null;
        } else {
            this.vehicleModel = str9;
        }
        if ((33554432 & i) == 0) {
            this.vehicleBodyStyle = null;
        } else {
            this.vehicleBodyStyle = str10;
        }
        if ((67108864 & i) == 0) {
            this.vehicleEngine = null;
        } else {
            this.vehicleEngine = str11;
        }
        if ((134217728 & i) == 0) {
            this.vehicleExteriorColor = null;
        } else {
            this.vehicleExteriorColor = str12;
        }
        if ((268435456 & i) == 0) {
            this.vin = null;
        } else {
            this.vin = str13;
        }
        if ((536870912 & i) == 0) {
            this.cccOneRef = null;
        } else {
            this.cccOneRef = str14;
        }
        if ((1073741824 & i) == 0) {
            this.phase = null;
        } else {
            this.phase = scanPhase;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.scanType = null;
        } else {
            this.scanType = scanType;
        }
        if ((i2 & 1) == 0) {
            this.requestedBy = null;
        } else {
            this.requestedBy = str15;
        }
        if ((i2 & 2) == 0) {
            this.requestorComments = null;
        } else {
            this.requestorComments = str16;
        }
        if ((i2 & 4) == 0) {
            this.providerTransactionReference = null;
        } else {
            this.providerTransactionReference = str17;
        }
        if ((i2 & 8) == 0) {
            this.deviceID = null;
        } else {
            this.deviceID = str18;
        }
        if ((i2 & 16) == 0) {
            this.deviceName = null;
        } else {
            this.deviceName = str19;
        }
        if ((i2 & 32) == 0) {
            this.deviceVersion = null;
        } else {
            this.deviceVersion = str20;
        }
        if ((i2 & 64) == 0) {
            this.deviceFirmware = null;
        } else {
            this.deviceFirmware = str21;
        }
        if ((i2 & 128) == 0) {
            this.technicianName = null;
        } else {
            this.technicianName = str22;
        }
        if ((i2 & 256) == 0) {
            this.contactNumber = null;
        } else {
            this.contactNumber = str23;
        }
        if ((i2 & 512) == 0) {
            this.licenseNumber = null;
        } else {
            this.licenseNumber = str24;
        }
        if ((i2 & 1024) == 0) {
            this.scanTechnicianNotes = null;
        } else {
            this.scanTechnicianNotes = str25;
        }
        if ((i2 & 2048) == 0) {
            this.scanTechnicianRecommendations = null;
        } else {
            this.scanTechnicianRecommendations = str26;
        }
        if ((i2 & 4096) == 0) {
            this.snapshotData = null;
        } else {
            this.snapshotData = str27;
        }
        if ((i2 & 8192) == 0) {
            this.warranty = null;
        } else {
            this.warranty = str28;
        }
        if ((i2 & 16384) == 0) {
            this.disclaimer = null;
        } else {
            this.disclaimer = str29;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$domainObjects(DiagnosticsScanReport self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.id != 0) {
            output.encodeIntElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.scanStartDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.scanStartDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.scanCompleteDateTime != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.scanCompleteDateTime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.airbagsDeployed != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, BooleanSerializer.INSTANCE, self.airbagsDeployed);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.odometer != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.odometer);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.odometerUnit != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.odometerUnit);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.modulesWithResponse != 0) {
            output.encodeIntElement(serialDesc, 6, self.modulesWithResponse);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.modulesWithNoResponse != 0) {
            output.encodeIntElement(serialDesc, 7, self.modulesWithNoResponse);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.totalModules != 0) {
            output.encodeIntElement(serialDesc, 8, self.totalModules);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.codesReturned != 0) {
            output.encodeIntElement(serialDesc, 9, self.codesReturned);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.diagnosticsProviderName != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.diagnosticsProviderName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.diagnosticsProviderId != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, LongSerializer.INSTANCE, self.diagnosticsProviderId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.modules != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, lazyArr[12].getValue(), self.modules);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.workfileID != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, LongSerializer.INSTANCE, self.workfileID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.customerVisitID != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, LongSerializer.INSTANCE, self.customerVisitID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.customerVisitStage != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, CustomerVisitStageTypeSerializer.INSTANCE, self.customerVisitStage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.serviceWriterUserID != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, LongSerializer.INSTANCE, self.serviceWriterUserID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.estimatorName != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, StringSerializer.INSTANCE, self.estimatorName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.jobNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.jobNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.attachmentGuid != null) {
            output.encodeNullableSerializableElement(serialDesc, 20, StringSerializer.INSTANCE, self.attachmentGuid);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.rfTimezoneID != null) {
            output.encodeNullableSerializableElement(serialDesc, 21, IntSerializer.INSTANCE, self.rfTimezoneID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.vehicleYear != null) {
            output.encodeNullableSerializableElement(serialDesc, 22, StringSerializer.INSTANCE, self.vehicleYear);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.vehicleMake != null) {
            output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.vehicleMake);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || self.vehicleModel != null) {
            output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.vehicleModel);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.vehicleBodyStyle != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, StringSerializer.INSTANCE, self.vehicleBodyStyle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.vehicleEngine != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.vehicleEngine);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 27) || self.vehicleExteriorColor != null) {
            output.encodeNullableSerializableElement(serialDesc, 27, StringSerializer.INSTANCE, self.vehicleExteriorColor);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 28) || self.vin != null) {
            output.encodeNullableSerializableElement(serialDesc, 28, StringSerializer.INSTANCE, self.vin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 29) || self.cccOneRef != null) {
            output.encodeNullableSerializableElement(serialDesc, 29, StringSerializer.INSTANCE, self.cccOneRef);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 30) || self.phase != null) {
            output.encodeNullableSerializableElement(serialDesc, 30, ScanPhaseSerializer.INSTANCE, self.phase);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 31) || self.scanType != null) {
            output.encodeNullableSerializableElement(serialDesc, 31, ScanTypeSerializer.INSTANCE, self.scanType);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 32) || self.requestedBy != null) {
            output.encodeNullableSerializableElement(serialDesc, 32, StringSerializer.INSTANCE, self.requestedBy);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 33) || self.requestorComments != null) {
            output.encodeNullableSerializableElement(serialDesc, 33, StringSerializer.INSTANCE, self.requestorComments);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 34) || self.providerTransactionReference != null) {
            output.encodeNullableSerializableElement(serialDesc, 34, StringSerializer.INSTANCE, self.providerTransactionReference);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 35) || self.deviceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 35, StringSerializer.INSTANCE, self.deviceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 36) || self.deviceName != null) {
            output.encodeNullableSerializableElement(serialDesc, 36, StringSerializer.INSTANCE, self.deviceName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 37) || self.deviceVersion != null) {
            output.encodeNullableSerializableElement(serialDesc, 37, StringSerializer.INSTANCE, self.deviceVersion);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 38) || self.deviceFirmware != null) {
            output.encodeNullableSerializableElement(serialDesc, 38, StringSerializer.INSTANCE, self.deviceFirmware);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 39) || self.technicianName != null) {
            output.encodeNullableSerializableElement(serialDesc, 39, StringSerializer.INSTANCE, self.technicianName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 40) || self.contactNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 40, StringSerializer.INSTANCE, self.contactNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 41) || self.licenseNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 41, StringSerializer.INSTANCE, self.licenseNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 42) || self.scanTechnicianNotes != null) {
            output.encodeNullableSerializableElement(serialDesc, 42, StringSerializer.INSTANCE, self.scanTechnicianNotes);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 43) || self.scanTechnicianRecommendations != null) {
            output.encodeNullableSerializableElement(serialDesc, 43, StringSerializer.INSTANCE, self.scanTechnicianRecommendations);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 44) || self.snapshotData != null) {
            output.encodeNullableSerializableElement(serialDesc, 44, StringSerializer.INSTANCE, self.snapshotData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 45) || self.warranty != null) {
            output.encodeNullableSerializableElement(serialDesc, 45, StringSerializer.INSTANCE, self.warranty);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 46) && self.disclaimer == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 46, StringSerializer.INSTANCE, self.disclaimer);
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final LocalDateTime getScanStartDateTime() {
        return this.scanStartDateTime;
    }

    public final void setScanStartDateTime(LocalDateTime localDateTime) {
        this.scanStartDateTime = localDateTime;
    }

    public final LocalDateTime getScanCompleteDateTime() {
        return this.scanCompleteDateTime;
    }

    public final void setScanCompleteDateTime(LocalDateTime localDateTime) {
        this.scanCompleteDateTime = localDateTime;
    }

    public final Boolean getAirbagsDeployed() {
        return this.airbagsDeployed;
    }

    public final void setAirbagsDeployed(Boolean bool) {
        this.airbagsDeployed = bool;
    }

    public final Long getOdometer() {
        return this.odometer;
    }

    public final void setOdometer(Long l) {
        this.odometer = l;
    }

    public final String getOdometerUnit() {
        return this.odometerUnit;
    }

    public final void setOdometerUnit(String str) {
        this.odometerUnit = str;
    }

    public final int getModulesWithResponse() {
        return this.modulesWithResponse;
    }

    public final void setModulesWithResponse(int i) {
        this.modulesWithResponse = i;
    }

    public final int getModulesWithNoResponse() {
        return this.modulesWithNoResponse;
    }

    public final void setModulesWithNoResponse(int i) {
        this.modulesWithNoResponse = i;
    }

    public final int getTotalModules() {
        return this.totalModules;
    }

    public final void setTotalModules(int i) {
        this.totalModules = i;
    }

    public final int getCodesReturned() {
        return this.codesReturned;
    }

    public final void setCodesReturned(int i) {
        this.codesReturned = i;
    }

    public final String getDiagnosticsProviderName() {
        return this.diagnosticsProviderName;
    }

    public final void setDiagnosticsProviderName(String str) {
        this.diagnosticsProviderName = str;
    }

    public final Long getDiagnosticsProviderId() {
        return this.diagnosticsProviderId;
    }

    public final void setDiagnosticsProviderId(Long l) {
        this.diagnosticsProviderId = l;
    }

    public final List<DiagnosticsScanModule> getModules() {
        return this.modules;
    }

    public final void setModules(List<DiagnosticsScanModule> list) {
        this.modules = list;
    }

    public final Long getWorkfileID() {
        return this.workfileID;
    }

    public final void setWorkfileID(Long l) {
        this.workfileID = l;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final void setRepairOrderNumber(String str) {
        this.repairOrderNumber = str;
    }

    public final Long getCustomerVisitID() {
        return this.customerVisitID;
    }

    public final void setCustomerVisitID(Long l) {
        this.customerVisitID = l;
    }

    public final CustomerVisitStageType getCustomerVisitStage() {
        return this.customerVisitStage;
    }

    public final void setCustomerVisitStage(CustomerVisitStageType customerVisitStageType) {
        this.customerVisitStage = customerVisitStageType;
    }

    public final Long getServiceWriterUserID() {
        return this.serviceWriterUserID;
    }

    public final void setServiceWriterUserID(Long l) {
        this.serviceWriterUserID = l;
    }

    public final String getEstimatorName() {
        return this.estimatorName;
    }

    public final void setEstimatorName(String str) {
        this.estimatorName = str;
    }

    public final String getJobNumber() {
        return this.jobNumber;
    }

    public final void setJobNumber(String str) {
        this.jobNumber = str;
    }

    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    public final void setAttachmentGuid(String str) {
        this.attachmentGuid = str;
    }

    public final Integer getRfTimezoneID() {
        return this.rfTimezoneID;
    }

    public final void setRfTimezoneID(Integer num) {
        this.rfTimezoneID = num;
    }

    public final String getVehicleYear() {
        return this.vehicleYear;
    }

    public final void setVehicleYear(String str) {
        this.vehicleYear = str;
    }

    public final String getVehicleMake() {
        return this.vehicleMake;
    }

    public final void setVehicleMake(String str) {
        this.vehicleMake = str;
    }

    public final String getVehicleModel() {
        return this.vehicleModel;
    }

    public final void setVehicleModel(String str) {
        this.vehicleModel = str;
    }

    public final String getVehicleBodyStyle() {
        return this.vehicleBodyStyle;
    }

    public final void setVehicleBodyStyle(String str) {
        this.vehicleBodyStyle = str;
    }

    public final String getVehicleEngine() {
        return this.vehicleEngine;
    }

    public final void setVehicleEngine(String str) {
        this.vehicleEngine = str;
    }

    public final String getVehicleExteriorColor() {
        return this.vehicleExteriorColor;
    }

    public final void setVehicleExteriorColor(String str) {
        this.vehicleExteriorColor = str;
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        this.vin = str;
    }

    public final String getCccOneRef() {
        return this.cccOneRef;
    }

    public final void setCccOneRef(String str) {
        this.cccOneRef = str;
    }

    public final ScanPhase getPhase() {
        return this.phase;
    }

    public final void setPhase(ScanPhase scanPhase) {
        this.phase = scanPhase;
    }

    public final ScanType getScanType() {
        return this.scanType;
    }

    public final void setScanType(ScanType scanType) {
        this.scanType = scanType;
    }

    public final String getRequestedBy() {
        return this.requestedBy;
    }

    public final void setRequestedBy(String str) {
        this.requestedBy = str;
    }

    public final String getRequestorComments() {
        return this.requestorComments;
    }

    public final void setRequestorComments(String str) {
        this.requestorComments = str;
    }

    public final String getProviderTransactionReference() {
        return this.providerTransactionReference;
    }

    public final void setProviderTransactionReference(String str) {
        this.providerTransactionReference = str;
    }

    public final String getDeviceID() {
        return this.deviceID;
    }

    public final void setDeviceID(String str) {
        this.deviceID = str;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final void setDeviceName(String str) {
        this.deviceName = str;
    }

    public final String getDeviceVersion() {
        return this.deviceVersion;
    }

    public final void setDeviceVersion(String str) {
        this.deviceVersion = str;
    }

    public final String getDeviceFirmware() {
        return this.deviceFirmware;
    }

    public final void setDeviceFirmware(String str) {
        this.deviceFirmware = str;
    }

    public final String getTechnicianName() {
        return this.technicianName;
    }

    public final void setTechnicianName(String str) {
        this.technicianName = str;
    }

    public final String getContactNumber() {
        return this.contactNumber;
    }

    public final void setContactNumber(String str) {
        this.contactNumber = str;
    }

    public final String getLicenseNumber() {
        return this.licenseNumber;
    }

    public final void setLicenseNumber(String str) {
        this.licenseNumber = str;
    }

    public final String getScanTechnicianNotes() {
        return this.scanTechnicianNotes;
    }

    public final void setScanTechnicianNotes(String str) {
        this.scanTechnicianNotes = str;
    }

    public final String getScanTechnicianRecommendations() {
        return this.scanTechnicianRecommendations;
    }

    public final void setScanTechnicianRecommendations(String str) {
        this.scanTechnicianRecommendations = str;
    }

    public final String getSnapshotData() {
        return this.snapshotData;
    }

    public final void setSnapshotData(String str) {
        this.snapshotData = str;
    }

    public final String getWarranty() {
        return this.warranty;
    }

    public final void setWarranty(String str) {
        this.warranty = str;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public final String toJson() {
        Json.Companion r0 = Json.INSTANCE;
        r0.getSerializersModule();
        return r0.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: DiagnosticScanReport.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport$Companion;", "", "<init>", "()V", "fromJson", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", "json", "", "serializer", "Lkotlinx/serialization/KSerializer;", "domainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DiagnosticsScanReport> serializer() {
            return DiagnosticsScanReport$$serializer.INSTANCE;
        }

        public final DiagnosticsScanReport fromJson(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            Json.Companion r1 = Json.INSTANCE;
            r1.getSerializersModule();
            return (DiagnosticsScanReport) r1.decodeFromString(DiagnosticsScanReport.INSTANCE.serializer(), json);
        }
    }

    public final String getScanTitle() {
        String typeName;
        ScanPhase scanPhase = this.phase;
        String lowerCase = null;
        String phaseName = scanPhase != null ? ScanPhaseKt.getPhaseName(scanPhase) : null;
        ScanType scanType = this.scanType;
        if (scanType != null && (typeName = ScanTypeKt.getTypeName(scanType)) != null) {
            lowerCase = typeName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        return phaseName + (ServerSentEventKt.SPACE + lowerCase);
    }

    public final String getVehicleDisplayText() {
        String str = this.vehicleYear;
        String str2 = "";
        if (str != null) {
            str2 = "" + str + ServerSentEventKt.SPACE;
        }
        String str3 = this.vehicleMake;
        if (str3 != null) {
            str2 = ((Object) str2) + str3 + ServerSentEventKt.SPACE;
        }
        String str4 = this.vehicleModel;
        if (str4 != null) {
            str2 = ((Object) str2) + str4;
        }
        return StringsKt.trim((CharSequence) str2).toString();
    }

    public final Vehicle getVehicleInfo() {
        Integer intOrNull;
        Vehicle vehicle = new Vehicle((String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (String) null, -1, 255, (DefaultConstructorMarker) null);
        vehicle.setVin(this.vin);
        vehicle.setCccRefID(this.cccOneRef);
        vehicle.setModelName(this.vehicleModel);
        vehicle.setMakeCode(this.vehicleMake);
        vehicle.setEngineName(this.vehicleEngine);
        vehicle.setBodyStyleName(this.vehicleBodyStyle);
        vehicle.setExteriorColor(this.vehicleExteriorColor);
        String str = this.vehicleYear;
        if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            vehicle.setYear(Integer.valueOf(intOrNull.intValue()));
        }
        return vehicle;
    }
}
