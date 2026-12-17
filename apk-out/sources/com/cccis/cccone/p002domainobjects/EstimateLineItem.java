package com.cccis.cccone.p002domainobjects;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: compiled from: Estimate.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\tR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R\u001e\u0010*\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b*\u0010\u001c\"\u0004\b+\u0010\u001eR\u001e\u0010,\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010\u001eR\u001e\u0010.\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b/\u0010\r\"\u0004\b0\u0010\u000fR\u001e\u00101\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR\u001e\u00103\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b3\u0010\u001c\"\u0004\b4\u0010\u001eR\u001e\u00105\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR\u001e\u00107\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010\u001eR\u001c\u00109\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\tR\u001e\u0010<\u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b=\u0010#\"\u0004\b>\u0010%R\u001e\u0010?\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001e\u0010F\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bG\u0010B\"\u0004\bH\u0010DR\u001e\u0010I\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bJ\u0010B\"\u0004\bK\u0010DR\u001e\u0010L\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\bL\u0010\u001c\"\u0004\bM\u0010\u001eR\u001e\u0010N\u001a\u0004\u0018\u00010@X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bO\u0010B\"\u0004\bP\u0010DR\u001c\u0010Q\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0007\"\u0004\bS\u0010\tR\u001c\u0010T\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0007\"\u0004\bV\u0010\tR\u001c\u0010W\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010\tR\u001c\u0010Z\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010\tR\u001e\u0010]\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b^\u0010\u001c\"\u0004\b_\u0010\u001e¨\u0006`"}, d2 = {"Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "", "<init>", "()V", "description", "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", FirebaseAnalytics.Param.QUANTITY, "", "getQuantity", "()Ljava/lang/Long;", "setQuantity", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "estimateLineItemID", "getEstimateLineItemID", "setEstimateLineItemID", "modifiedSupplementNumber", "getModifiedSupplementNumber", "setModifiedSupplementNumber", "lineItemType", "getLineItemType", "setLineItemType", "isDescriptionModified", "", "()Ljava/lang/Boolean;", "setDescriptionModified", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "paintHours", "", "getPaintHours", "()Ljava/lang/Double;", "setPaintHours", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "extPrice", "getExtPrice", "setExtPrice", "isExtPriceModified", "setExtPriceModified", "isPriceIncluded", "setPriceIncluded", "lineNumber", "getLineNumber", "setLineNumber", "isLaborModified", "setLaborModified", "isLaborIncluded", "setLaborIncluded", "isPaintModified", "setPaintModified", "isPaintIncluded", "setPaintIncluded", "lineNotes", "getLineNotes", "setLineNotes", "laborHours", "getLaborHours", "setLaborHours", "estimateLineNumber", "", "getEstimateLineNumber", "()Ljava/lang/Integer;", "setEstimateLineNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "estimateLineGroup", "getEstimateLineGroup", "setEstimateLineGroup", "estimateLineKey", "getEstimateLineKey", "setEstimateLineKey", "isPartCodeLine", "setPartCodeLine", "lineType", "getLineType", "setLineType", "operation", "getOperation", "setOperation", "partType", "getPartType", "setPartType", "partNumber", "getPartNumber", "setPartNumber", "altPartNumber", "getAltPartNumber", "setAltPartNumber", "notOrderable", "getNotOrderable", "setNotOrderable", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimateLineItem {
    private String altPartNumber;
    private String description;
    private Integer estimateLineGroup;
    private Long estimateLineItemID;
    private Integer estimateLineKey;
    private Integer estimateLineNumber;
    private Double extPrice;
    private Boolean isDescriptionModified;
    private Boolean isExtPriceModified;
    private Boolean isLaborIncluded;
    private Boolean isLaborModified;
    private Boolean isPaintIncluded;
    private Boolean isPaintModified;
    private Boolean isPartCodeLine;
    private Boolean isPriceIncluded;
    private Double laborHours;
    private String lineItemType;
    private String lineNotes;
    private Long lineNumber;
    private Integer lineType;
    private String modifiedSupplementNumber;
    private Boolean notOrderable;
    private String operation;
    private Double paintHours;
    private String partNumber;
    private String partType;
    private Long quantity;

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final Long getQuantity() {
        return this.quantity;
    }

    public final void setQuantity(Long l) {
        this.quantity = l;
    }

    public final Long getEstimateLineItemID() {
        return this.estimateLineItemID;
    }

    public final void setEstimateLineItemID(Long l) {
        this.estimateLineItemID = l;
    }

    public final String getModifiedSupplementNumber() {
        return this.modifiedSupplementNumber;
    }

    public final void setModifiedSupplementNumber(String str) {
        this.modifiedSupplementNumber = str;
    }

    public final String getLineItemType() {
        return this.lineItemType;
    }

    public final void setLineItemType(String str) {
        this.lineItemType = str;
    }

    /* JADX INFO: renamed from: isDescriptionModified, reason: from getter */
    public final Boolean getIsDescriptionModified() {
        return this.isDescriptionModified;
    }

    public final void setDescriptionModified(Boolean bool) {
        this.isDescriptionModified = bool;
    }

    public final Double getPaintHours() {
        return this.paintHours;
    }

    public final void setPaintHours(Double d) {
        this.paintHours = d;
    }

    public final Double getExtPrice() {
        return this.extPrice;
    }

    public final void setExtPrice(Double d) {
        this.extPrice = d;
    }

    /* JADX INFO: renamed from: isExtPriceModified, reason: from getter */
    public final Boolean getIsExtPriceModified() {
        return this.isExtPriceModified;
    }

    public final void setExtPriceModified(Boolean bool) {
        this.isExtPriceModified = bool;
    }

    /* JADX INFO: renamed from: isPriceIncluded, reason: from getter */
    public final Boolean getIsPriceIncluded() {
        return this.isPriceIncluded;
    }

    public final void setPriceIncluded(Boolean bool) {
        this.isPriceIncluded = bool;
    }

    public final Long getLineNumber() {
        return this.lineNumber;
    }

    public final void setLineNumber(Long l) {
        this.lineNumber = l;
    }

    /* JADX INFO: renamed from: isLaborModified, reason: from getter */
    public final Boolean getIsLaborModified() {
        return this.isLaborModified;
    }

    public final void setLaborModified(Boolean bool) {
        this.isLaborModified = bool;
    }

    /* JADX INFO: renamed from: isLaborIncluded, reason: from getter */
    public final Boolean getIsLaborIncluded() {
        return this.isLaborIncluded;
    }

    public final void setLaborIncluded(Boolean bool) {
        this.isLaborIncluded = bool;
    }

    /* JADX INFO: renamed from: isPaintModified, reason: from getter */
    public final Boolean getIsPaintModified() {
        return this.isPaintModified;
    }

    public final void setPaintModified(Boolean bool) {
        this.isPaintModified = bool;
    }

    /* JADX INFO: renamed from: isPaintIncluded, reason: from getter */
    public final Boolean getIsPaintIncluded() {
        return this.isPaintIncluded;
    }

    public final void setPaintIncluded(Boolean bool) {
        this.isPaintIncluded = bool;
    }

    public final String getLineNotes() {
        return this.lineNotes;
    }

    public final void setLineNotes(String str) {
        this.lineNotes = str;
    }

    public final Double getLaborHours() {
        return this.laborHours;
    }

    public final void setLaborHours(Double d) {
        this.laborHours = d;
    }

    public final Integer getEstimateLineNumber() {
        return this.estimateLineNumber;
    }

    public final void setEstimateLineNumber(Integer num) {
        this.estimateLineNumber = num;
    }

    public final Integer getEstimateLineGroup() {
        return this.estimateLineGroup;
    }

    public final void setEstimateLineGroup(Integer num) {
        this.estimateLineGroup = num;
    }

    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    public final void setEstimateLineKey(Integer num) {
        this.estimateLineKey = num;
    }

    /* JADX INFO: renamed from: isPartCodeLine, reason: from getter */
    public final Boolean getIsPartCodeLine() {
        return this.isPartCodeLine;
    }

    public final void setPartCodeLine(Boolean bool) {
        this.isPartCodeLine = bool;
    }

    public final Integer getLineType() {
        return this.lineType;
    }

    public final void setLineType(Integer num) {
        this.lineType = num;
    }

    public final String getOperation() {
        return this.operation;
    }

    public final void setOperation(String str) {
        this.operation = str;
    }

    public final String getPartType() {
        return this.partType;
    }

    public final void setPartType(String str) {
        this.partType = str;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final void setPartNumber(String str) {
        this.partNumber = str;
    }

    public final String getAltPartNumber() {
        return this.altPartNumber;
    }

    public final void setAltPartNumber(String str) {
        this.altPartNumber = str;
    }

    public final Boolean getNotOrderable() {
        return this.notOrderable;
    }

    public final void setNotOrderable(Boolean bool) {
        this.notOrderable = bool;
    }
}
