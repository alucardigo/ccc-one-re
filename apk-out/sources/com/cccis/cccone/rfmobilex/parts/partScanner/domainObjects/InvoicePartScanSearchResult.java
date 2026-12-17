package com.cccis.cccone.rfmobilex.parts.partScanner.domainObjects;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: InvoicePartScanSearchResult.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002_`Bã\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cBÛ\u0001\b\u0010\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001b\u0010 J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u0010\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010A\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010B\u001a\u00020\nHÆ\u0003J\t\u0010C\u001a\u00020\nHÆ\u0003J\t\u0010D\u001a\u00020\u000eHÆ\u0003J\t\u0010E\u001a\u00020\u000eHÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u00104J\u000b\u0010J\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\nHÆ\u0003Jò\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010QJ\u0014\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010U\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010V\u001a\u00020\nHÖ\u0081\u0004J%\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020]H\u0001¢\u0006\u0002\b^R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010%\u001a\u0004\b'\u0010$R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010%\u001a\u0004\b(\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b7\u0010*R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010*R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b9\u0010*R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b:\u0010*R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b;\u0010*¨\u0006a"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "", "repairFacilityID", "", "repairOrderID", "", "invoiceID", "invoiceExtractID", "vendorID", "invoiceNumber", "", "partNumber", "partDescription", "unitListPrice", "", "unitCost", "accountID", "repairOrderNumber", "vin", "year", "", "makeCode", "makeName", "modelName", "bodyStyleName", "engineName", "primaryPhotoGuid", "<init>", "(ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDILjava/lang/String;Ljava/lang/String;Ljava/lang/Short;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDILjava/lang/String;Ljava/lang/String;Ljava/lang/Short;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRepairFacilityID", "()I", "getRepairOrderID", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInvoiceID", "getInvoiceExtractID", "getVendorID", "getInvoiceNumber", "()Ljava/lang/String;", "getPartNumber", "getPartDescription", "getUnitListPrice", "()D", "getUnitCost", "getAccountID", "getRepairOrderNumber", "getVin", "getYear", "()Ljava/lang/Short;", "Ljava/lang/Short;", "getMakeCode", "getMakeName", "getModelName", "getBodyStyleName", "getEngineName", "getPrimaryPhotoGuid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDILjava/lang/String;Ljava/lang/String;Ljava/lang/Short;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$parts", "$serializer", "Companion", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Serializable
public final /* data */ class InvoicePartScanSearchResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int accountID;
    private final String bodyStyleName;
    private final String engineName;
    private final Long invoiceExtractID;
    private final Long invoiceID;
    private final String invoiceNumber;
    private final String makeCode;
    private final String makeName;
    private final String modelName;
    private final String partDescription;
    private final String partNumber;
    private final String primaryPhotoGuid;
    private final int repairFacilityID;
    private final Long repairOrderID;
    private final String repairOrderNumber;
    private final double unitCost;
    private final double unitListPrice;
    private final Long vendorID;
    private final String vin;
    private final Short year;

    public static /* synthetic */ InvoicePartScanSearchResult copy$default(InvoicePartScanSearchResult invoicePartScanSearchResult, int i, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, double d, double d2, int i2, String str4, String str5, Short sh, String str6, String str7, String str8, String str9, String str10, String str11, int i3, Object obj) {
        String str12;
        String str13;
        int i4 = (i3 & 1) != 0 ? invoicePartScanSearchResult.repairFacilityID : i;
        Long l5 = (i3 & 2) != 0 ? invoicePartScanSearchResult.repairOrderID : l;
        Long l6 = (i3 & 4) != 0 ? invoicePartScanSearchResult.invoiceID : l2;
        Long l7 = (i3 & 8) != 0 ? invoicePartScanSearchResult.invoiceExtractID : l3;
        Long l8 = (i3 & 16) != 0 ? invoicePartScanSearchResult.vendorID : l4;
        String str14 = (i3 & 32) != 0 ? invoicePartScanSearchResult.invoiceNumber : str;
        String str15 = (i3 & 64) != 0 ? invoicePartScanSearchResult.partNumber : str2;
        String str16 = (i3 & 128) != 0 ? invoicePartScanSearchResult.partDescription : str3;
        double d3 = (i3 & 256) != 0 ? invoicePartScanSearchResult.unitListPrice : d;
        double d4 = (i3 & 512) != 0 ? invoicePartScanSearchResult.unitCost : d2;
        int i5 = (i3 & 1024) != 0 ? invoicePartScanSearchResult.accountID : i2;
        String str17 = (i3 & 2048) != 0 ? invoicePartScanSearchResult.repairOrderNumber : str4;
        int i6 = i4;
        String str18 = (i3 & 4096) != 0 ? invoicePartScanSearchResult.vin : str5;
        Short sh2 = (i3 & 8192) != 0 ? invoicePartScanSearchResult.year : sh;
        String str19 = (i3 & 16384) != 0 ? invoicePartScanSearchResult.makeCode : str6;
        String str20 = (i3 & 32768) != 0 ? invoicePartScanSearchResult.makeName : str7;
        String str21 = (i3 & 65536) != 0 ? invoicePartScanSearchResult.modelName : str8;
        String str22 = (i3 & 131072) != 0 ? invoicePartScanSearchResult.bodyStyleName : str9;
        String str23 = (i3 & 262144) != 0 ? invoicePartScanSearchResult.engineName : str10;
        if ((i3 & 524288) != 0) {
            str13 = str23;
            str12 = invoicePartScanSearchResult.primaryPhotoGuid;
        } else {
            str12 = str11;
            str13 = str23;
        }
        return invoicePartScanSearchResult.copy(i6, l5, l6, l7, l8, str14, str15, str16, d3, d4, i5, str17, str18, sh2, str19, str20, str21, str22, str13, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final double getUnitCost() {
        return this.unitCost;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAccountID() {
        return this.accountID;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Short getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getMakeCode() {
        return this.makeCode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getMakeName() {
        return this.makeName;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getEngineName() {
        return this.engineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getVendorID() {
        return this.vendorID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInvoiceNumber() {
        return this.invoiceNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPartNumber() {
        return this.partNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPartDescription() {
        return this.partDescription;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final double getUnitListPrice() {
        return this.unitListPrice;
    }

    public final InvoicePartScanSearchResult copy(int repairFacilityID, Long repairOrderID, Long invoiceID, Long invoiceExtractID, Long vendorID, String invoiceNumber, String partNumber, String partDescription, double unitListPrice, double unitCost, int accountID, String repairOrderNumber, String vin, Short year, String makeCode, String makeName, String modelName, String bodyStyleName, String engineName, String primaryPhotoGuid) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        return new InvoicePartScanSearchResult(repairFacilityID, repairOrderID, invoiceID, invoiceExtractID, vendorID, invoiceNumber, partNumber, partDescription, unitListPrice, unitCost, accountID, repairOrderNumber, vin, year, makeCode, makeName, modelName, bodyStyleName, engineName, primaryPhotoGuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoicePartScanSearchResult)) {
            return false;
        }
        InvoicePartScanSearchResult invoicePartScanSearchResult = (InvoicePartScanSearchResult) other;
        return this.repairFacilityID == invoicePartScanSearchResult.repairFacilityID && Intrinsics.areEqual(this.repairOrderID, invoicePartScanSearchResult.repairOrderID) && Intrinsics.areEqual(this.invoiceID, invoicePartScanSearchResult.invoiceID) && Intrinsics.areEqual(this.invoiceExtractID, invoicePartScanSearchResult.invoiceExtractID) && Intrinsics.areEqual(this.vendorID, invoicePartScanSearchResult.vendorID) && Intrinsics.areEqual(this.invoiceNumber, invoicePartScanSearchResult.invoiceNumber) && Intrinsics.areEqual(this.partNumber, invoicePartScanSearchResult.partNumber) && Intrinsics.areEqual(this.partDescription, invoicePartScanSearchResult.partDescription) && Double.compare(this.unitListPrice, invoicePartScanSearchResult.unitListPrice) == 0 && Double.compare(this.unitCost, invoicePartScanSearchResult.unitCost) == 0 && this.accountID == invoicePartScanSearchResult.accountID && Intrinsics.areEqual(this.repairOrderNumber, invoicePartScanSearchResult.repairOrderNumber) && Intrinsics.areEqual(this.vin, invoicePartScanSearchResult.vin) && Intrinsics.areEqual(this.year, invoicePartScanSearchResult.year) && Intrinsics.areEqual(this.makeCode, invoicePartScanSearchResult.makeCode) && Intrinsics.areEqual(this.makeName, invoicePartScanSearchResult.makeName) && Intrinsics.areEqual(this.modelName, invoicePartScanSearchResult.modelName) && Intrinsics.areEqual(this.bodyStyleName, invoicePartScanSearchResult.bodyStyleName) && Intrinsics.areEqual(this.engineName, invoicePartScanSearchResult.engineName) && Intrinsics.areEqual(this.primaryPhotoGuid, invoicePartScanSearchResult.primaryPhotoGuid);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.repairFacilityID) * 31;
        Long l = this.repairOrderID;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.invoiceID;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.invoiceExtractID;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.vendorID;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.invoiceNumber;
        int iHashCode6 = (((((((((((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + this.partNumber.hashCode()) * 31) + this.partDescription.hashCode()) * 31) + Double.hashCode(this.unitListPrice)) * 31) + Double.hashCode(this.unitCost)) * 31) + Integer.hashCode(this.accountID)) * 31;
        String str2 = this.repairOrderNumber;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vin;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Short sh = this.year;
        int iHashCode9 = (iHashCode8 + (sh == null ? 0 : sh.hashCode())) * 31;
        String str4 = this.makeCode;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.makeName;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.modelName;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bodyStyleName;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.engineName;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.primaryPhotoGuid;
        return iHashCode14 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "InvoicePartScanSearchResult(repairFacilityID=" + this.repairFacilityID + ", repairOrderID=" + this.repairOrderID + ", invoiceID=" + this.invoiceID + ", invoiceExtractID=" + this.invoiceExtractID + ", vendorID=" + this.vendorID + ", invoiceNumber=" + this.invoiceNumber + ", partNumber=" + this.partNumber + ", partDescription=" + this.partDescription + ", unitListPrice=" + this.unitListPrice + ", unitCost=" + this.unitCost + ", accountID=" + this.accountID + ", repairOrderNumber=" + this.repairOrderNumber + ", vin=" + this.vin + ", year=" + this.year + ", makeCode=" + this.makeCode + ", makeName=" + this.makeName + ", modelName=" + this.modelName + ", bodyStyleName=" + this.bodyStyleName + ", engineName=" + this.engineName + ", primaryPhotoGuid=" + this.primaryPhotoGuid + ")";
    }

    /* JADX INFO: compiled from: InvoicePartScanSearchResult.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/cccis/cccone/rfmobilex/parts/partScanner/domainObjects/InvoicePartScanSearchResult;", "parts"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<InvoicePartScanSearchResult> serializer() {
            return InvoicePartScanSearchResult$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoicePartScanSearchResult(int i, int i2, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, double d, double d2, int i3, String str4, String str5, Short sh, String str6, String str7, String str8, String str9, String str10, String str11, SerializationConstructorMarker serializationConstructorMarker) {
        if (1217 != (i & 1217)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1217, InvoicePartScanSearchResult$$serializer.INSTANCE.getDescriptor());
        }
        this.repairFacilityID = i2;
        if ((i & 2) == 0) {
            this.repairOrderID = null;
        } else {
            this.repairOrderID = l;
        }
        if ((i & 4) == 0) {
            this.invoiceID = null;
        } else {
            this.invoiceID = l2;
        }
        if ((i & 8) == 0) {
            this.invoiceExtractID = null;
        } else {
            this.invoiceExtractID = l3;
        }
        if ((i & 16) == 0) {
            this.vendorID = null;
        } else {
            this.vendorID = l4;
        }
        if ((i & 32) == 0) {
            this.invoiceNumber = null;
        } else {
            this.invoiceNumber = str;
        }
        this.partNumber = str2;
        this.partDescription = str3;
        if ((i & 256) == 0) {
            this.unitListPrice = 0.0d;
        } else {
            this.unitListPrice = d;
        }
        if ((i & 512) == 0) {
            this.unitCost = 0.0d;
        } else {
            this.unitCost = d2;
        }
        this.accountID = i3;
        if ((i & 2048) == 0) {
            this.repairOrderNumber = null;
        } else {
            this.repairOrderNumber = str4;
        }
        if ((i & 4096) == 0) {
            this.vin = null;
        } else {
            this.vin = str5;
        }
        if ((i & 8192) == 0) {
            this.year = null;
        } else {
            this.year = sh;
        }
        if ((i & 16384) == 0) {
            this.makeCode = null;
        } else {
            this.makeCode = str6;
        }
        if ((32768 & i) == 0) {
            this.makeName = null;
        } else {
            this.makeName = str7;
        }
        if ((65536 & i) == 0) {
            this.modelName = null;
        } else {
            this.modelName = str8;
        }
        if ((131072 & i) == 0) {
            this.bodyStyleName = null;
        } else {
            this.bodyStyleName = str9;
        }
        if ((262144 & i) == 0) {
            this.engineName = null;
        } else {
            this.engineName = str10;
        }
        if ((i & 524288) == 0) {
            this.primaryPhotoGuid = null;
        } else {
            this.primaryPhotoGuid = str11;
        }
    }

    public InvoicePartScanSearchResult(int i, Long l, Long l2, Long l3, Long l4, String str, String partNumber, String partDescription, double d, double d2, int i2, String str2, String str3, Short sh, String str4, String str5, String str6, String str7, String str8, String str9) {
        Intrinsics.checkNotNullParameter(partNumber, "partNumber");
        Intrinsics.checkNotNullParameter(partDescription, "partDescription");
        this.repairFacilityID = i;
        this.repairOrderID = l;
        this.invoiceID = l2;
        this.invoiceExtractID = l3;
        this.vendorID = l4;
        this.invoiceNumber = str;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.unitListPrice = d;
        this.unitCost = d2;
        this.accountID = i2;
        this.repairOrderNumber = str2;
        this.vin = str3;
        this.year = sh;
        this.makeCode = str4;
        this.makeName = str5;
        this.modelName = str6;
        this.bodyStyleName = str7;
        this.engineName = str8;
        this.primaryPhotoGuid = str9;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$parts(InvoicePartScanSearchResult self, CompositeEncoder output, SerialDescriptor serialDesc) {
        output.encodeIntElement(serialDesc, 0, self.repairFacilityID);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.repairOrderID != null) {
            output.encodeNullableSerializableElement(serialDesc, 1, LongSerializer.INSTANCE, self.repairOrderID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.invoiceID != null) {
            output.encodeNullableSerializableElement(serialDesc, 2, LongSerializer.INSTANCE, self.invoiceID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.invoiceExtractID != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.invoiceExtractID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.vendorID != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, LongSerializer.INSTANCE, self.vendorID);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.invoiceNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.invoiceNumber);
        }
        output.encodeStringElement(serialDesc, 6, self.partNumber);
        output.encodeStringElement(serialDesc, 7, self.partDescription);
        if (output.shouldEncodeElementDefault(serialDesc, 8) || Double.compare(self.unitListPrice, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 8, self.unitListPrice);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || Double.compare(self.unitCost, 0.0d) != 0) {
            output.encodeDoubleElement(serialDesc, 9, self.unitCost);
        }
        output.encodeIntElement(serialDesc, 10, self.accountID);
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.repairOrderNumber != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.repairOrderNumber);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.vin != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.vin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.year != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, ShortSerializer.INSTANCE, self.year);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.makeCode != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, StringSerializer.INSTANCE, self.makeCode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.makeName != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, StringSerializer.INSTANCE, self.makeName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.modelName != null) {
            output.encodeNullableSerializableElement(serialDesc, 16, StringSerializer.INSTANCE, self.modelName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.bodyStyleName != null) {
            output.encodeNullableSerializableElement(serialDesc, 17, StringSerializer.INSTANCE, self.bodyStyleName);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.engineName != null) {
            output.encodeNullableSerializableElement(serialDesc, 18, StringSerializer.INSTANCE, self.engineName);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 19) && self.primaryPhotoGuid == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 19, StringSerializer.INSTANCE, self.primaryPhotoGuid);
    }

    public /* synthetic */ InvoicePartScanSearchResult(int i, Long l, Long l2, Long l3, Long l4, String str, String str2, String str3, double d, double d2, int i2, String str4, String str5, Short sh, String str6, String str7, String str8, String str9, String str10, String str11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? null : l, (i3 & 4) != 0 ? null : l2, (i3 & 8) != 0 ? null : l3, (i3 & 16) != 0 ? null : l4, (i3 & 32) != 0 ? null : str, str2, str3, (i3 & 256) != 0 ? 0.0d : d, (i3 & 512) != 0 ? 0.0d : d2, i2, (i3 & 2048) != 0 ? null : str4, (i3 & 4096) != 0 ? null : str5, (i3 & 8192) != 0 ? null : sh, (i3 & 16384) != 0 ? null : str6, (32768 & i3) != 0 ? null : str7, (65536 & i3) != 0 ? null : str8, (131072 & i3) != 0 ? null : str9, (262144 & i3) != 0 ? null : str10, (i3 & 524288) != 0 ? null : str11);
    }

    public final int getRepairFacilityID() {
        return this.repairFacilityID;
    }

    public final Long getRepairOrderID() {
        return this.repairOrderID;
    }

    public final Long getInvoiceID() {
        return this.invoiceID;
    }

    public final Long getInvoiceExtractID() {
        return this.invoiceExtractID;
    }

    public final Long getVendorID() {
        return this.vendorID;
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

    public final int getAccountID() {
        return this.accountID;
    }

    public final String getRepairOrderNumber() {
        return this.repairOrderNumber;
    }

    public final String getVin() {
        return this.vin;
    }

    public final Short getYear() {
        return this.year;
    }

    public final String getMakeCode() {
        return this.makeCode;
    }

    public final String getMakeName() {
        return this.makeName;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getBodyStyleName() {
        return this.bodyStyleName;
    }

    public final String getEngineName() {
        return this.engineName;
    }

    public final String getPrimaryPhotoGuid() {
        return this.primaryPhotoGuid;
    }
}
