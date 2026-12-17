package com.cccis.cccone.rfmobilex.parts.partScanner.searchResult;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects.InvoicePartScanSearchResult;
import com.cccis.cccone.rfmobilex.parts.partScanner.model.ScannedPartModel;
import com.cccis.cccone.xrfmobile.common.CCCSharedViewModelBase;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* JADX INFO: compiled from: PartScanSearchResultViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 k2\u00020\u0001:\u0001kBá\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010<\u001a\u00020=J\f\u0010L\u001a\u00020\u0007*\u00020\u0007H\u0002J\u0010\u0010M\u001a\u0004\u0018\u00010NH\u0086@¢\u0006\u0002\u0010OJ\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u0010\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010S\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010T\u001a\u00020\u0007HÆ\u0003J\t\u0010U\u001a\u00020\u0007HÆ\u0003J\t\u0010V\u001a\u00020\u000bHÆ\u0003J\t\u0010W\u001a\u00020\u000bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010a\u001a\u00020\u0018HÆ\u0003J\u0010\u0010b\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u00108J\t\u0010c\u001a\u00020\u001cHÆ\u0003Jð\u0001\u0010d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cHÆ\u0001¢\u0006\u0002\u0010eJ\u0014\u0010f\u001a\u00020\u00182\b\u0010g\u001a\u0004\u0018\u00010hHÖ\u0083\u0004J\n\u0010i\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010j\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010&R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b2\u0010&R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u00106R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010>\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b?\u0010&R\u0011\u0010@\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bA\u0010&R\u0013\u0010B\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\bC\u0010&R\u0011\u0010D\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bE\u0010&R\u001b\u0010F\u001a\u00020G8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bH\u0010I¨\u0006l"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultViewModel;", "Lcom/cccis/cccone/xrfmobile/common/CCCSharedViewModelBase;", "workfileId", "", "invoiceId", "invoiceExtractId", "invoiceNumber", "", "partNumber", "partDescription", "unitListPrice", "", "unitCost", "primaryPhotoGuid", "serviceWriterName", "ownerFirstName", "ownerLastName", "companyName", "hatNumber", "roNumber", "vehicleInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "vin", "isIndividual", "", "serviceWriterWorkerID", "", "modifiedDateTime", "Lkotlinx/datetime/LocalDateTime;", "<init>", "(JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;ZLjava/lang/Integer;Lkotlinx/datetime/LocalDateTime;)V", "getWorkfileId", "()J", "getInvoiceId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceExtractId", "getInvoiceNumber", "()Ljava/lang/String;", "getPartNumber", "getPartDescription", "getUnitListPrice", "()D", "getUnitCost", "getPrimaryPhotoGuid", "getServiceWriterName", "getOwnerFirstName", "getOwnerLastName", "getCompanyName", "getHatNumber", "getRoNumber", "getVehicleInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "getVin", "()Z", "getServiceWriterWorkerID", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getModifiedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "toScannedPartModel", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", "truncatedRONumber", "getTruncatedRONumber", "ownerDisplayName", "getOwnerDisplayName", "vehicleDisplay", "getVehicleDisplay", "estimatorInitials", "getEstimatorInitials", "attachmentService", "Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/xrfmobile/services/attachment/IAttachmentService;", "attachmentService$delegate", "Lkotlin/Lazy;", "getServiceWriterInitials", "downloadPhoto", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;Ljava/lang/String;ZLjava/lang/Integer;Lkotlinx/datetime/LocalDateTime;)Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultViewModel;", "equals", "other", "", "hashCode", "toString", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PartScanSearchResultViewModel extends CCCSharedViewModelBase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: attachmentService$delegate, reason: from kotlin metadata */
    private final Lazy attachmentService;
    private final String companyName;
    private final String hatNumber;
    private final Long invoiceExtractId;
    private final Long invoiceId;
    private final String invoiceNumber;
    private final boolean isIndividual;
    private final LocalDateTime modifiedDateTime;
    private final String ownerFirstName;
    private final String ownerLastName;
    private final String partDescription;
    private final String partNumber;
    private final String primaryPhotoGuid;
    private final String roNumber;
    private final String serviceWriterName;
    private final Integer serviceWriterWorkerID;
    private final double unitCost;
    private final double unitListPrice;
    private final Vehicle vehicleInfo;
    private final String vin;
    private final long workfileId;

    public static /* synthetic */ PartScanSearchResultViewModel copy$default(PartScanSearchResultViewModel partScanSearchResultViewModel, long j, Long l, Long l2, String str, String str2, String str3, double d, double d2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Vehicle vehicle, String str11, boolean z, Integer num, LocalDateTime localDateTime, int i, Object obj) {
        LocalDateTime localDateTime2;
        Integer num2;
        long j2 = (i & 1) != 0 ? partScanSearchResultViewModel.workfileId : j;
        Long l3 = (i & 2) != 0 ? partScanSearchResultViewModel.invoiceId : l;
        Long l4 = (i & 4) != 0 ? partScanSearchResultViewModel.invoiceExtractId : l2;
        String str12 = (i & 8) != 0 ? partScanSearchResultViewModel.invoiceNumber : str;
        String str13 = (i & 16) != 0 ? partScanSearchResultViewModel.partNumber : str2;
        String str14 = (i & 32) != 0 ? partScanSearchResultViewModel.partDescription : str3;
        double d3 = (i & 64) != 0 ? partScanSearchResultViewModel.unitListPrice : d;
        double d4 = (i & 128) != 0 ? partScanSearchResultViewModel.unitCost : d2;
        String str15 = (i & 256) != 0 ? partScanSearchResultViewModel.primaryPhotoGuid : str4;
        String str16 = (i & 512) != 0 ? partScanSearchResultViewModel.serviceWriterName : str5;
        String str17 = (i & 1024) != 0 ? partScanSearchResultViewModel.ownerFirstName : str6;
        long j3 = j2;
        String str18 = (i & 2048) != 0 ? partScanSearchResultViewModel.ownerLastName : str7;
        String str19 = (i & 4096) != 0 ? partScanSearchResultViewModel.companyName : str8;
        String str20 = str18;
        String str21 = (i & 8192) != 0 ? partScanSearchResultViewModel.hatNumber : str9;
        String str22 = (i & 16384) != 0 ? partScanSearchResultViewModel.roNumber : str10;
        Vehicle vehicle2 = (i & 32768) != 0 ? partScanSearchResultViewModel.vehicleInfo : vehicle;
        String str23 = (i & 65536) != 0 ? partScanSearchResultViewModel.vin : str11;
        boolean z2 = (i & 131072) != 0 ? partScanSearchResultViewModel.isIndividual : z;
        Integer num3 = (i & 262144) != 0 ? partScanSearchResultViewModel.serviceWriterWorkerID : num;
        if ((i & 524288) != 0) {
            num2 = num3;
            localDateTime2 = partScanSearchResultViewModel.modifiedDateTime;
        } else {
            localDateTime2 = localDateTime;
            num2 = num3;
        }
        return partScanSearchResultViewModel.copy(j3, l3, l4, str12, str13, str14, d3, d4, str15, str16, str17, str20, str19, str21, str22, vehicle2, str23, z2, num2, localDateTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getWorkfileId() {
        return this.workfileId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getServiceWriterName() {
        return this.serviceWriterName;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOwnerFirstName() {
        return this.ownerFirstName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOwnerLastName() {
        return this.ownerLastName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getHatNumber() {
        return this.hatNumber;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRoNumber() {
        return this.roNumber;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsIndividual() {
        return this.isIndividual;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Integer getServiceWriterWorkerID() {
        return this.serviceWriterWorkerID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getInvoiceId() {
        return this.invoiceId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final PartScanSearchResultViewModel copy(long workfileId, Long invoiceId, Long invoiceExtractId, String invoiceNumber, String partNumber, String partDescription, double unitListPrice, double unitCost, String primaryPhotoGuid, String serviceWriterName, String ownerFirstName, String ownerLastName, String companyName, String hatNumber, String roNumber, Vehicle vehicleInfo, String vin, boolean isIndividual, Integer serviceWriterWorkerID, LocalDateTime modifiedDateTime) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        return new PartScanSearchResultViewModel(workfileId, invoiceId, invoiceExtractId, invoiceNumber, partNumber, partDescription, unitListPrice, unitCost, primaryPhotoGuid, serviceWriterName, ownerFirstName, ownerLastName, companyName, hatNumber, roNumber, vehicleInfo, vin, isIndividual, serviceWriterWorkerID, modifiedDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartScanSearchResultViewModel)) {
            return false;
        }
        PartScanSearchResultViewModel partScanSearchResultViewModel = (PartScanSearchResultViewModel) other;
        return this.workfileId == partScanSearchResultViewModel.workfileId && Intrinsics.areEqual(this.invoiceId, partScanSearchResultViewModel.invoiceId) && Intrinsics.areEqual(this.invoiceExtractId, partScanSearchResultViewModel.invoiceExtractId) && Intrinsics.areEqual(this.invoiceNumber, partScanSearchResultViewModel.invoiceNumber) && Intrinsics.areEqual(this.partNumber, partScanSearchResultViewModel.partNumber) && Intrinsics.areEqual(this.partDescription, partScanSearchResultViewModel.partDescription) && Double.compare(this.unitListPrice, partScanSearchResultViewModel.unitListPrice) == 0 && Double.compare(this.unitCost, partScanSearchResultViewModel.unitCost) == 0 && Intrinsics.areEqual(this.primaryPhotoGuid, partScanSearchResultViewModel.primaryPhotoGuid) && Intrinsics.areEqual(this.serviceWriterName, partScanSearchResultViewModel.serviceWriterName) && Intrinsics.areEqual(this.ownerFirstName, partScanSearchResultViewModel.ownerFirstName) && Intrinsics.areEqual(this.ownerLastName, partScanSearchResultViewModel.ownerLastName) && Intrinsics.areEqual(this.companyName, partScanSearchResultViewModel.companyName) && Intrinsics.areEqual(this.hatNumber, partScanSearchResultViewModel.hatNumber) && Intrinsics.areEqual(this.roNumber, partScanSearchResultViewModel.roNumber) && Intrinsics.areEqual(this.vehicleInfo, partScanSearchResultViewModel.vehicleInfo) && Intrinsics.areEqual(this.vin, partScanSearchResultViewModel.vin) && this.isIndividual == partScanSearchResultViewModel.isIndividual && Intrinsics.areEqual(this.serviceWriterWorkerID, partScanSearchResultViewModel.serviceWriterWorkerID) && Intrinsics.areEqual(this.modifiedDateTime, partScanSearchResultViewModel.modifiedDateTime);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.workfileId) * 31;
        Long l = this.invoiceId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.invoiceExtractId;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.invoiceNumber;
        int iHashCode4 = (((((((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31;
        String str2 = this.primaryPhotoGuid;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceWriterName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ownerFirstName;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ownerLastName;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.companyName;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.hatNumber;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.roNumber;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Vehicle vehicle = this.vehicleInfo;
        int iHashCode12 = (iHashCode11 + (vehicle == null ? 0 : vehicle.hashCode())) * 31;
        String str9 = this.vin;
        int iHashCode13 = (((iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31) + Boolean.hashCode(this.isIndividual)) * 31;
        Integer num = this.serviceWriterWorkerID;
        return ((iHashCode13 + (num != null ? num.hashCode() : 0)) * 31) + this.modifiedDateTime.hashCode();
    }

    public String toString() {
        return "PartScanSearchResultViewModel(workfileId=" + this.workfileId + ", invoiceId=" + this.invoiceId + ", invoiceExtractId=" + this.invoiceExtractId + ", invoiceNumber=" + this.invoiceNumber + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ", serviceWriterName=" + this.serviceWriterName + ", ownerFirstName=" + this.ownerFirstName + ", ownerLastName=" + this.ownerLastName + ", companyName=" + this.companyName + ", hatNumber=" + this.hatNumber + ", roNumber=" + this.roNumber + ", vehicleInfo=" + this.vehicleInfo + ", vin=" + this.vin + ", isIndividual=" + this.isIndividual + ", serviceWriterWorkerID=" + this.serviceWriterWorkerID + ", modifiedDateTime=" + this.modifiedDateTime + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PartScanSearchResultViewModel(long j, Long l, Long l2, String str, String partNumber, String partDescription, double d, double d2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Vehicle vehicle, String str9, boolean z, Integer num, LocalDateTime modifiedDateTime) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        Intrinsics.checkNotNullParameter(modifiedDateTime, "modifiedDateTime");
        this.workfileId = j;
        this.invoiceId = l;
        this.invoiceExtractId = l2;
        this.invoiceNumber = str;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.primaryPhotoGuid = str2;
        this.serviceWriterName = str3;
        this.ownerFirstName = str4;
        this.ownerLastName = str5;
        this.companyName = str6;
        this.hatNumber = str7;
        this.roNumber = str8;
        this.vehicleInfo = vehicle;
        this.vin = str9;
        this.isIndividual = z;
        this.serviceWriterWorkerID = num;
        this.modifiedDateTime = modifiedDateTime;
        final PartScanSearchResultViewModel partScanSearchResultViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.attachmentService = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<IAttachmentService>() { // from class: com.cccis.cccone.rfmobilex.parts.partScanner.searchResult.PartScanSearchResultViewModel$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r3v2, types: [com.cccis.cccone.xrfmobile.services.attachment.IAttachmentService, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final IAttachmentService invoke() {
                Scope rootScope;
                KoinComponent koinComponent = partScanSearchResultViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(IAttachmentService.class), qualifier2, function0);
            }
        });
    }

    public /* synthetic */ PartScanSearchResultViewModel(long j, Long l, Long l2, String str, String str2, String str3, double d, double d2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Vehicle vehicle, String str11, boolean z, Integer num, LocalDateTime localDateTime, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, (i & 8) != 0 ? null : str, str2, str3, (i & 64) != 0 ? 0.0d : d, (i & 128) != 0 ? 0.0d : d2, (i & 256) != 0 ? null : str4, (i & 512) != 0 ? null : str5, (i & 1024) != 0 ? null : str6, (i & 2048) != 0 ? null : str7, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : str10, (32768 & i) != 0 ? null : vehicle, (65536 & i) != 0 ? null : str11, (131072 & i) != 0 ? true : z, (i & 262144) != 0 ? null : num, localDateTime);
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final Long getInvoiceId() {
        return this.invoiceId;
    }

    public final Long getInvoiceExtractId() {
        return this.invoiceExtractId;
    }

    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final double getUnitCost() {
        return this.unitCost;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    public final String getServiceWriterName() {
        return this.serviceWriterName;
    }

    public final String getOwnerFirstName() {
        return this.ownerFirstName;
    }

    public final String getOwnerLastName() {
        return this.ownerLastName;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final String getHatNumber() {
        return this.hatNumber;
    }

    public final String getRoNumber() {
        return this.roNumber;
    }

    public final Vehicle getVehicleInfo() {
        return this.vehicleInfo;
    }

    public final String getVin() {
        return this.vin;
    }

    public final boolean isIndividual() {
        return this.isIndividual;
    }

    public final Integer getServiceWriterWorkerID() {
        return this.serviceWriterWorkerID;
    }

    public final LocalDateTime getModifiedDateTime() {
        return this.modifiedDateTime;
    }

    public final ScannedPartModel toScannedPartModel() {
        return ScannedPartModel.INSTANCE.fromInvoicePartScanSearchResult(this);
    }

    /* JADX INFO: compiled from: PartScanSearchResultViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultViewModel$Companion;", "", "<init>", "()V", "fromModel", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultViewModel;", "result", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final PartScanSearchResultViewModel fromModel(InvoicePartScanSearchResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            Long invoiceID = result.getInvoiceID();
            long jLongValue = invoiceID != null ? invoiceID.longValue() : 0L;
            Long invoiceExtractID = result.getInvoiceExtractID();
            String invoiceNumber = result.getInvoiceNumber();
            if (invoiceNumber == null) {
                invoiceNumber = "";
            }
            String str = invoiceNumber;
            String primaryPhotoGuid = result.getPrimaryPhotoGuid();
            String repairOrderNumber = result.getRepairOrderNumber();
            String partDescription = result.getPartDescription();
            String partNumber = result.getPartNumber();
            double unitCost = result.getUnitCost();
            double unitListPrice = result.getUnitListPrice();
            String vin = result.getVin();
            Short year = result.getYear();
            return new PartScanSearchResultViewModel(0L, Long.valueOf(jLongValue), invoiceExtractID, str, partNumber, partDescription, unitListPrice, unitCost, primaryPhotoGuid, null, null, null, null, null, repairOrderNumber, new Vehicle((String) null, vin, (String) null, year != null ? Integer.valueOf(year.shortValue()) : null, result.getMakeName(), result.getMakeCode(), result.getModelName(), (String) null, (String) null, result.getBodyStyleName(), (String) null, result.getEngineName(), (String) null, false, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (String) null, (LocalDateTime) null, (LocalDateTime) null, (String) null, -2683, 255, (DefaultConstructorMarker) null), result.getVin(), false, 0 == true ? 1 : 0, DateTime_ExtKt.now(LocalDateTime.INSTANCE), 409088, null);
        }
    }

    public final String getTruncatedRONumber() {
        String str = this.roNumber;
        if (str == null || str.length() <= 8) {
            return null;
        }
        String strSubstring = str.substring(str.length() - 8);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "..." + strSubstring;
    }

    public final String getOwnerDisplayName() {
        if (this.isIndividual) {
            String str = this.ownerFirstName;
            if (str == null) {
                str = "";
            }
            String str2 = this.ownerLastName;
            return str + ServerSentEventKt.SPACE + (str2 != null ? str2 : "");
        }
        String str3 = this.companyName;
        return str3 == null ? "" : str3;
    }

    public final String getVehicleDisplay() {
        Vehicle vehicle = this.vehicleInfo;
        if (vehicle != null) {
            return vehicle.getVehicleDescription();
        }
        return null;
    }

    public final String getEstimatorInitials() {
        String str = this.serviceWriterName;
        String serviceWriterInitials = str != null ? getServiceWriterInitials(str) : null;
        return serviceWriterInitials == null ? "" : serviceWriterInitials;
    }

    public final IAttachmentService getAttachmentService() {
        return (IAttachmentService) this.attachmentService.getValue();
    }

    private final String getServiceWriterInitials(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{ServerSentEventKt.SPACE}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        if (size <= 1) {
            if (size == 1) {
                String str2 = (String) listSplit$default.get(0);
                if (str2.length() > 0) {
                    return String.valueOf(str2.charAt(0));
                }
            }
            return "";
        }
        String str3 = (String) listSplit$default.get(0);
        String str4 = (String) listSplit$default.get(1);
        return (str3.length() > 0 ? String.valueOf(str3.charAt(0)) : "") + ServerSentEventKt.SPACE + (str4.length() > 0 ? String.valueOf(str4.charAt(0)) : "");
    }

    public final Object downloadPhoto(Continuation<? super byte[]> continuation) throws Exception {
        String str = this.primaryPhotoGuid;
        if (str != null) {
            return getAttachmentService().downloadBitmap(str, true, continuation);
        }
        return null;
    }
}
