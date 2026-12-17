package com.cccis.cccone.p002domainobjects;

import kotlin.Metadata;
import org.threeten.bp.ZonedDateTime;

/* JADX INFO: compiled from: Parts.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u001c\u0010\tR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u001e\u0010\u0007\"\u0004\b\u001f\u0010\tR\u001e\u0010 \u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b!\u0010\u0007\"\u0004\b\"\u0010\tR\u001e\u0010#\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b$\u0010\u0007\"\u0004\b%\u0010\t¨\u0006&"}, d2 = {"Lcom/cccis/cccone/domainobjects/PartLineItem;", "", "<init>", "()V", "estimateLineKey", "", "getEstimateLineKey", "()Ljava/lang/Integer;", "setEstimateLineKey", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "partNumber", "", "getPartNumber", "()Ljava/lang/String;", "setPartNumber", "(Ljava/lang/String;)V", "partDescription", "getPartDescription", "setPartDescription", "expectedDeliveryDate", "Lorg/threeten/bp/ZonedDateTime;", "getExpectedDeliveryDate", "()Lorg/threeten/bp/ZonedDateTime;", "setExpectedDeliveryDate", "(Lorg/threeten/bp/ZonedDateTime;)V", "orderQuantity", "getOrderQuantity", "setOrderQuantity", "recieveQuantity", "getRecieveQuantity", "setRecieveQuantity", "backorderStatus", "getBackorderStatus", "setBackorderStatus", "accountType", "getAccountType", "setAccountType", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartLineItem {
    private Integer accountType;
    private Integer backorderStatus;
    private Integer estimateLineKey;
    private ZonedDateTime expectedDeliveryDate;
    private Integer orderQuantity;
    private String partDescription;
    private String partNumber;
    private Integer recieveQuantity;

    public final Integer getEstimateLineKey() {
        return this.estimateLineKey;
    }

    public final void setEstimateLineKey(Integer num) {
        this.estimateLineKey = num;
    }

    public final String getPartNumber() {
        return this.partNumber;
    }

    public final void setPartNumber(String str) {
        this.partNumber = str;
    }

    public final String getPartDescription() {
        return this.partDescription;
    }

    public final void setPartDescription(String str) {
        this.partDescription = str;
    }

    public final ZonedDateTime getExpectedDeliveryDate() {
        return this.expectedDeliveryDate;
    }

    public final void setExpectedDeliveryDate(ZonedDateTime zonedDateTime) {
        this.expectedDeliveryDate = zonedDateTime;
    }

    public final Integer getOrderQuantity() {
        return this.orderQuantity;
    }

    public final void setOrderQuantity(Integer num) {
        this.orderQuantity = num;
    }

    public final Integer getRecieveQuantity() {
        return this.recieveQuantity;
    }

    public final void setRecieveQuantity(Integer num) {
        this.recieveQuantity = num;
    }

    public final Integer getBackorderStatus() {
        return this.backorderStatus;
    }

    public final void setBackorderStatus(Integer num) {
        this.backorderStatus = num;
    }

    public final Integer getAccountType() {
        return this.accountType;
    }

    public final void setAccountType(Integer num) {
        this.accountType = num;
    }
}
