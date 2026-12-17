package com.cccis.cccone.rfmobilex.parts.partScanner.model;

import com.cccis.cccone.rfmobilex.parts.partScanner.searchResult.PartScanSearchResultViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: ScannedPartModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003J\t\u0010-\u001a\u00020\u000fHÆ\u0003J\u0084\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010/J\u0014\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!¨\u00067"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", "", "id", "", "createdDateTime", "Lkotlinx/datetime/LocalDateTime;", "repairOrderID", "", "repairOrderNumber", "invoiceID", "invoiceExtractID", "invoiceNumber", "partNumber", "partDescription", "unitListPrice", "", "unitCost", "<init>", "(Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)V", "getId", "()Ljava/lang/String;", "getCreatedDateTime", "()Lkotlinx/datetime/LocalDateTime;", "getRepairOrderID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRepairOrderNumber", "getInvoiceID", "getInvoiceExtractID", "getInvoiceNumber", "getPartNumber", "getPartDescription", "getUnitListPrice", "()D", "getUnitCost", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lkotlinx/datetime/LocalDateTime;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DD)Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", "equals", "", "other", "hashCode", "", "toString", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScannedPartModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final LocalDateTime createdDateTime;
    private final String id;
    private final Long invoiceExtractID;
    private final Long invoiceID;
    private final String invoiceNumber;
    private final String partDescription;
    private final String partNumber;
    private final Long repairOrderID;
    private final String repairOrderNumber;
    private final double unitCost;
    private final double unitListPrice;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    public final ScannedPartModel copy(String id, LocalDateTime createdDateTime, Long repairOrderID, String repairOrderNumber, Long invoiceID, Long invoiceExtractID, String invoiceNumber, String partNumber, String partDescription, double unitListPrice, double unitCost) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        return new ScannedPartModel(id, createdDateTime, repairOrderID, repairOrderNumber, invoiceID, invoiceExtractID, invoiceNumber, partNumber, partDescription, unitListPrice, unitCost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScannedPartModel)) {
            return false;
        }
        ScannedPartModel scannedPartModel = (ScannedPartModel) other;
        return Intrinsics.areEqual(this.id, scannedPartModel.id) && Intrinsics.areEqual(this.createdDateTime, scannedPartModel.createdDateTime) && Intrinsics.areEqual(this.repairOrderID, scannedPartModel.repairOrderID) && Intrinsics.areEqual(this.repairOrderNumber, scannedPartModel.repairOrderNumber) && Intrinsics.areEqual(this.invoiceID, scannedPartModel.invoiceID) && Intrinsics.areEqual(this.invoiceExtractID, scannedPartModel.invoiceExtractID) && Intrinsics.areEqual(this.invoiceNumber, scannedPartModel.invoiceNumber) && Intrinsics.areEqual(this.partNumber, scannedPartModel.partNumber) && Intrinsics.areEqual(this.partDescription, scannedPartModel.partDescription) && Double.compare(this.unitListPrice, scannedPartModel.unitListPrice) == 0 && Double.compare(this.unitCost, scannedPartModel.unitCost) == 0;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.createdDateTime.hashCode()) * 31;
        Long l = this.repairOrderID;
        int iHashCode2 = (((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.repairOrderNumber.hashCode()) * 31;
        Long l2 = this.invoiceID;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.invoiceExtractID;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.invoiceNumber;
        return ((((((((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost);
    }

    public String toString() {
        return "ScannedPartModel(id=" + this.id + ", createdDateTime=" + this.createdDateTime + ", repairOrderID=" + this.repairOrderID + ", repairOrderNumber=" + this.repairOrderNumber + ", invoiceID=" + this.invoiceID + ", invoiceExtractID=" + this.invoiceExtractID + ", invoiceNumber=" + this.invoiceNumber + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ")";
    }

    public ScannedPartModel(String id, LocalDateTime createdDateTime, Long l, String repairOrderNumber, Long l2, Long l3, String str, String partNumber, String partDescription, double d, double d2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(repairOrderNumber, "repairOrderNumber");
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        this.id = id;
        this.createdDateTime = createdDateTime;
        this.repairOrderID = l;
        this.repairOrderNumber = repairOrderNumber;
        this.invoiceID = l2;
        this.invoiceExtractID = l3;
        this.invoiceNumber = str;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.unitListPrice = d;
        this.unitCost = d2;
    }

    public /* synthetic */ ScannedPartModel(String str, LocalDateTime localDateTime, Long l, String str2, Long l2, Long l3, String str3, String str4, String str5, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Uuid.INSTANCE.random().toString() : str, localDateTime, (i & 4) != 0 ? null : l, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : str3, str4, str5, (i & 512) != 0 ? 0.0d : d, (i & 1024) != 0 ? 0.0d : d2);
    }

    public final String getId() {
        return this.id;
    }

    public final LocalDateTime getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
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

    /* JADX INFO: compiled from: ScannedPartModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel$Companion;", "", "<init>", "()V", "fromInvoicePartScanSearchResult", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/model/ScannedPartModel;", "searchResult", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/searchResult/PartScanSearchResultViewModel;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ScannedPartModel fromInvoicePartScanSearchResult(PartScanSearchResultViewModel searchResult) {
            Intrinsics.checkNotNullParameter(searchResult, "searchResult");
            LocalDateTime modifiedDateTime = searchResult.getModifiedDateTime();
            String roNumber = searchResult.getRoNumber();
            Long longOrNull = roNumber != null ? StringsKt.toLongOrNull(roNumber) : null;
            String roNumber2 = searchResult.getRoNumber();
            if (roNumber2 == null) {
                roNumber2 = "";
            }
            return new ScannedPartModel(null, modifiedDateTime, longOrNull, roNumber2, searchResult.getInvoiceId(), searchResult.getInvoiceExtractId(), searchResult.getInvoiceNumber(), searchResult.getPartNumber(), searchResult.getPartDescription(), searchResult.getUnitListPrice(), searchResult.getUnitCost(), 1, null);
        }
    }
}
