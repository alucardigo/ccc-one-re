package com.cccis.cccone.p002domainobjects.estimating;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimatingWorkFileAttachment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\bG\b\u0086\b\u0018\u00002\u00020\u0001Bù\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0015\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b \u0010!J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0015HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0015HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\u0010\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00108J¶\u0002\u0010V\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010WJ\u0014\u0010X\u001a\u00020\u00032\b\u0010Y\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010Z\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010[\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010#R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010%R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010%R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010%R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010%R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010#R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010#R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010#R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010#R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0011\u0010\u001c\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010#R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010#R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u0011\u0010:\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b:\u0010#¨\u0006\\"}, d2 = {"Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "", "sendToInsurance", "", "guid", "", "isPhoto", "hasThumbnail", "originalFileName", "internalAttachmentTypeCode", "extension", "invoiceID", "creditMemoID", "customerPaymentID", "isThumbnailFound", "description", "notes", "isPrimary", "estimateVersion", "classification", "attachmentSizeKB", "", "createDate", "isEditable", "isDeletable", "isPublicval", "isSentExternallyval", "repairPhaseName", "displayIndex", "imageIsLoaded", "isExternalSendNecessary", "hasSignature", "<init>", "(ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZZZLjava/lang/String;IZZLjava/lang/Boolean;)V", "getSendToInsurance", "()Z", "getGuid", "()Ljava/lang/String;", "getHasThumbnail", "getOriginalFileName", "getInternalAttachmentTypeCode", "getExtension", "getInvoiceID", "getCreditMemoID", "getCustomerPaymentID", "getDescription", "getNotes", "getEstimateVersion", "getClassification", "getAttachmentSizeKB", "()I", "getCreateDate", "getRepairPhaseName", "getDisplayIndex", "getImageIsLoaded", "getHasSignature", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "isPdfDocument", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "(ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZZZLjava/lang/String;IZZLjava/lang/Boolean;)Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "equals", "other", "hashCode", "toString", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EstimatingWorkFileAttachment {
    private final int attachmentSizeKB;
    private final String classification;
    private final String createDate;
    private final String creditMemoID;
    private final String customerPaymentID;
    private final String description;
    private final int displayIndex;
    private final String estimateVersion;
    private final String extension;
    private final String guid;
    private final Boolean hasSignature;
    private final boolean hasThumbnail;
    private final boolean imageIsLoaded;
    private final String internalAttachmentTypeCode;
    private final String invoiceID;
    private final boolean isDeletable;
    private final boolean isEditable;
    private final boolean isExternalSendNecessary;
    private final boolean isPhoto;
    private final boolean isPrimary;
    private final boolean isPublicval;
    private final boolean isSentExternallyval;
    private final boolean isThumbnailFound;
    private final String notes;
    private final String originalFileName;
    private final String repairPhaseName;
    private final boolean sendToInsurance;

    public static /* synthetic */ EstimatingWorkFileAttachment copy$default(EstimatingWorkFileAttachment estimatingWorkFileAttachment, boolean z, String str, boolean z2, boolean z3, String str2, String str3, String str4, String str5, String str6, String str7, boolean z4, String str8, String str9, boolean z5, String str10, String str11, int i, String str12, boolean z6, boolean z7, boolean z8, boolean z9, String str13, int i2, boolean z10, boolean z11, Boolean bool, int i3, Object obj) {
        Boolean bool2;
        boolean z12;
        boolean z13 = (i3 & 1) != 0 ? estimatingWorkFileAttachment.sendToInsurance : z;
        String str14 = (i3 & 2) != 0 ? estimatingWorkFileAttachment.guid : str;
        boolean z14 = (i3 & 4) != 0 ? estimatingWorkFileAttachment.isPhoto : z2;
        boolean z15 = (i3 & 8) != 0 ? estimatingWorkFileAttachment.hasThumbnail : z3;
        String str15 = (i3 & 16) != 0 ? estimatingWorkFileAttachment.originalFileName : str2;
        String str16 = (i3 & 32) != 0 ? estimatingWorkFileAttachment.internalAttachmentTypeCode : str3;
        String str17 = (i3 & 64) != 0 ? estimatingWorkFileAttachment.extension : str4;
        String str18 = (i3 & 128) != 0 ? estimatingWorkFileAttachment.invoiceID : str5;
        String str19 = (i3 & 256) != 0 ? estimatingWorkFileAttachment.creditMemoID : str6;
        String str20 = (i3 & 512) != 0 ? estimatingWorkFileAttachment.customerPaymentID : str7;
        boolean z16 = (i3 & 1024) != 0 ? estimatingWorkFileAttachment.isThumbnailFound : z4;
        String str21 = (i3 & 2048) != 0 ? estimatingWorkFileAttachment.description : str8;
        String str22 = (i3 & 4096) != 0 ? estimatingWorkFileAttachment.notes : str9;
        boolean z17 = (i3 & 8192) != 0 ? estimatingWorkFileAttachment.isPrimary : z5;
        boolean z18 = z13;
        String str23 = (i3 & 16384) != 0 ? estimatingWorkFileAttachment.estimateVersion : str10;
        String str24 = (i3 & 32768) != 0 ? estimatingWorkFileAttachment.classification : str11;
        int i4 = (i3 & 65536) != 0 ? estimatingWorkFileAttachment.attachmentSizeKB : i;
        String str25 = (i3 & 131072) != 0 ? estimatingWorkFileAttachment.createDate : str12;
        boolean z19 = (i3 & 262144) != 0 ? estimatingWorkFileAttachment.isEditable : z6;
        boolean z20 = (i3 & 524288) != 0 ? estimatingWorkFileAttachment.isDeletable : z7;
        boolean z21 = (i3 & 1048576) != 0 ? estimatingWorkFileAttachment.isPublicval : z8;
        boolean z22 = (i3 & 2097152) != 0 ? estimatingWorkFileAttachment.isSentExternallyval : z9;
        String str26 = (i3 & 4194304) != 0 ? estimatingWorkFileAttachment.repairPhaseName : str13;
        int i5 = (i3 & 8388608) != 0 ? estimatingWorkFileAttachment.displayIndex : i2;
        boolean z23 = (i3 & 16777216) != 0 ? estimatingWorkFileAttachment.imageIsLoaded : z10;
        boolean z24 = (i3 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? estimatingWorkFileAttachment.isExternalSendNecessary : z11;
        if ((i3 & 67108864) != 0) {
            z12 = z24;
            bool2 = estimatingWorkFileAttachment.hasSignature;
        } else {
            bool2 = bool;
            z12 = z24;
        }
        return estimatingWorkFileAttachment.copy(z18, str14, z14, z15, str15, str16, str17, str18, str19, str20, z16, str21, str22, z17, str23, str24, i4, str25, z19, z20, z21, z22, str26, i5, z23, z12, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSendToInsurance() {
        return this.sendToInsurance;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCustomerPaymentID() {
        return this.customerPaymentID;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsThumbnailFound() {
        return this.isThumbnailFound;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getEstimateVersion() {
        return this.estimateVersion;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getClassification() {
        return this.classification;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getAttachmentSizeKB() {
        return this.attachmentSizeKB;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCreateDate() {
        return this.createDate;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getIsDeletable() {
        return this.isDeletable;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getIsPublicval() {
        return this.isPublicval;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getIsSentExternallyval() {
        return this.isSentExternallyval;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getDisplayIndex() {
        return this.displayIndex;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getImageIsLoaded() {
        return this.imageIsLoaded;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final boolean getIsExternalSendNecessary() {
        return this.isExternalSendNecessary;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getHasSignature() {
        return this.hasSignature;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsPhoto() {
        return this.isPhoto;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHasThumbnail() {
        return this.hasThumbnail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOriginalFileName() {
        return this.originalFileName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExtension() {
        return this.extension;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getInvoiceID() {
        return this.invoiceID;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCreditMemoID() {
        return this.creditMemoID;
    }

    public final EstimatingWorkFileAttachment copy(boolean sendToInsurance, String guid, boolean isPhoto, boolean hasThumbnail, String originalFileName, String internalAttachmentTypeCode, String extension, String invoiceID, String creditMemoID, String customerPaymentID, boolean isThumbnailFound, String description, String notes, boolean isPrimary, String estimateVersion, String classification, int attachmentSizeKB, String createDate, boolean isEditable, boolean isDeletable, boolean isPublicval, boolean isSentExternallyval, String repairPhaseName, int displayIndex, boolean imageIsLoaded, boolean isExternalSendNecessary, Boolean hasSignature) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        return new EstimatingWorkFileAttachment(sendToInsurance, guid, isPhoto, hasThumbnail, originalFileName, internalAttachmentTypeCode, extension, invoiceID, creditMemoID, customerPaymentID, isThumbnailFound, description, notes, isPrimary, estimateVersion, classification, attachmentSizeKB, createDate, isEditable, isDeletable, isPublicval, isSentExternallyval, repairPhaseName, displayIndex, imageIsLoaded, isExternalSendNecessary, hasSignature);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EstimatingWorkFileAttachment)) {
            return false;
        }
        EstimatingWorkFileAttachment estimatingWorkFileAttachment = (EstimatingWorkFileAttachment) other;
        return this.sendToInsurance == estimatingWorkFileAttachment.sendToInsurance && Intrinsics.areEqual(this.guid, estimatingWorkFileAttachment.guid) && this.isPhoto == estimatingWorkFileAttachment.isPhoto && this.hasThumbnail == estimatingWorkFileAttachment.hasThumbnail && Intrinsics.areEqual(this.originalFileName, estimatingWorkFileAttachment.originalFileName) && Intrinsics.areEqual(this.internalAttachmentTypeCode, estimatingWorkFileAttachment.internalAttachmentTypeCode) && Intrinsics.areEqual(this.extension, estimatingWorkFileAttachment.extension) && Intrinsics.areEqual(this.invoiceID, estimatingWorkFileAttachment.invoiceID) && Intrinsics.areEqual(this.creditMemoID, estimatingWorkFileAttachment.creditMemoID) && Intrinsics.areEqual(this.customerPaymentID, estimatingWorkFileAttachment.customerPaymentID) && this.isThumbnailFound == estimatingWorkFileAttachment.isThumbnailFound && Intrinsics.areEqual(this.description, estimatingWorkFileAttachment.description) && Intrinsics.areEqual(this.notes, estimatingWorkFileAttachment.notes) && this.isPrimary == estimatingWorkFileAttachment.isPrimary && Intrinsics.areEqual(this.estimateVersion, estimatingWorkFileAttachment.estimateVersion) && Intrinsics.areEqual(this.classification, estimatingWorkFileAttachment.classification) && this.attachmentSizeKB == estimatingWorkFileAttachment.attachmentSizeKB && Intrinsics.areEqual(this.createDate, estimatingWorkFileAttachment.createDate) && this.isEditable == estimatingWorkFileAttachment.isEditable && this.isDeletable == estimatingWorkFileAttachment.isDeletable && this.isPublicval == estimatingWorkFileAttachment.isPublicval && this.isSentExternallyval == estimatingWorkFileAttachment.isSentExternallyval && Intrinsics.areEqual(this.repairPhaseName, estimatingWorkFileAttachment.repairPhaseName) && this.displayIndex == estimatingWorkFileAttachment.displayIndex && this.imageIsLoaded == estimatingWorkFileAttachment.imageIsLoaded && this.isExternalSendNecessary == estimatingWorkFileAttachment.isExternalSendNecessary && Intrinsics.areEqual(this.hasSignature, estimatingWorkFileAttachment.hasSignature);
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.sendToInsurance) * 31) + this.guid.hashCode()) * 31) + Boolean.hashCode(this.isPhoto)) * 31) + Boolean.hashCode(this.hasThumbnail)) * 31;
        String str = this.originalFileName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.internalAttachmentTypeCode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.extension;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.invoiceID;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.creditMemoID;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.customerPaymentID;
        int iHashCode7 = (((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + Boolean.hashCode(this.isThumbnailFound)) * 31;
        String str7 = this.description;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.notes;
        int iHashCode9 = (((iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31) + Boolean.hashCode(this.isPrimary)) * 31;
        String str9 = this.estimateVersion;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.classification;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + Integer.hashCode(this.attachmentSizeKB)) * 31;
        String str11 = this.createDate;
        int iHashCode12 = (((((((((iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.isEditable)) * 31) + Boolean.hashCode(this.isDeletable)) * 31) + Boolean.hashCode(this.isPublicval)) * 31) + Boolean.hashCode(this.isSentExternallyval)) * 31;
        String str12 = this.repairPhaseName;
        int iHashCode13 = (((((((iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31) + Integer.hashCode(this.displayIndex)) * 31) + Boolean.hashCode(this.imageIsLoaded)) * 31) + Boolean.hashCode(this.isExternalSendNecessary)) * 31;
        Boolean bool = this.hasSignature;
        return iHashCode13 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "EstimatingWorkFileAttachment(sendToInsurance=" + this.sendToInsurance + ", guid=" + this.guid + ", isPhoto=" + this.isPhoto + ", hasThumbnail=" + this.hasThumbnail + ", originalFileName=" + this.originalFileName + ", internalAttachmentTypeCode=" + this.internalAttachmentTypeCode + ", extension=" + this.extension + ", invoiceID=" + this.invoiceID + ", creditMemoID=" + this.creditMemoID + ", customerPaymentID=" + this.customerPaymentID + ", isThumbnailFound=" + this.isThumbnailFound + ", description=" + this.description + ", notes=" + this.notes + ", isPrimary=" + this.isPrimary + ", estimateVersion=" + this.estimateVersion + ", classification=" + this.classification + ", attachmentSizeKB=" + this.attachmentSizeKB + ", createDate=" + this.createDate + ", isEditable=" + this.isEditable + ", isDeletable=" + this.isDeletable + ", isPublicval=" + this.isPublicval + ", isSentExternallyval=" + this.isSentExternallyval + ", repairPhaseName=" + this.repairPhaseName + ", displayIndex=" + this.displayIndex + ", imageIsLoaded=" + this.imageIsLoaded + ", isExternalSendNecessary=" + this.isExternalSendNecessary + ", hasSignature=" + this.hasSignature + ")";
    }

    public EstimatingWorkFileAttachment(boolean z, String guid, boolean z2, boolean z3, String str, String str2, String str3, String str4, String str5, String str6, boolean z4, String str7, String str8, boolean z5, String str9, String str10, int i, String str11, boolean z6, boolean z7, boolean z8, boolean z9, String str12, int i2, boolean z10, boolean z11, Boolean bool) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.sendToInsurance = z;
        this.guid = guid;
        this.isPhoto = z2;
        this.hasThumbnail = z3;
        this.originalFileName = str;
        this.internalAttachmentTypeCode = str2;
        this.extension = str3;
        this.invoiceID = str4;
        this.creditMemoID = str5;
        this.customerPaymentID = str6;
        this.isThumbnailFound = z4;
        this.description = str7;
        this.notes = str8;
        this.isPrimary = z5;
        this.estimateVersion = str9;
        this.classification = str10;
        this.attachmentSizeKB = i;
        this.createDate = str11;
        this.isEditable = z6;
        this.isDeletable = z7;
        this.isPublicval = z8;
        this.isSentExternallyval = z9;
        this.repairPhaseName = str12;
        this.displayIndex = i2;
        this.imageIsLoaded = z10;
        this.isExternalSendNecessary = z11;
        this.hasSignature = bool;
    }

    public final boolean getSendToInsurance() {
        return this.sendToInsurance;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final boolean isPhoto() {
        return this.isPhoto;
    }

    public final boolean getHasThumbnail() {
        return this.hasThumbnail;
    }

    public final String getOriginalFileName() {
        return this.originalFileName;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public final String getExtension() {
        return this.extension;
    }

    public final String getInvoiceID() {
        return this.invoiceID;
    }

    public final String getCreditMemoID() {
        return this.creditMemoID;
    }

    public final String getCustomerPaymentID() {
        return this.customerPaymentID;
    }

    public final boolean isThumbnailFound() {
        return this.isThumbnailFound;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    public final String getEstimateVersion() {
        return this.estimateVersion;
    }

    public final String getClassification() {
        return this.classification;
    }

    public final int getAttachmentSizeKB() {
        return this.attachmentSizeKB;
    }

    public final String getCreateDate() {
        return this.createDate;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    public final boolean isDeletable() {
        return this.isDeletable;
    }

    public final boolean isPublicval() {
        return this.isPublicval;
    }

    public final boolean isSentExternallyval() {
        return this.isSentExternallyval;
    }

    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    public final int getDisplayIndex() {
        return this.displayIndex;
    }

    public final boolean getImageIsLoaded() {
        return this.imageIsLoaded;
    }

    public final boolean isExternalSendNecessary() {
        return this.isExternalSendNecessary;
    }

    public final Boolean getHasSignature() {
        return this.hasSignature;
    }

    public final boolean isPdfDocument() {
        String str = this.extension;
        return str != null && StringExtensionsKt.equalsIgnoreCase(str, "pdf");
    }
}
