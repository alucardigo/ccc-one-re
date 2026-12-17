package com.cccis.cccone.p002domainobjects.payroll;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PaysheetItemBase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u0082\u0001\u0003\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/domainobjects/payroll/PaysheetItemBase;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "payAmount", "", "getPayAmount", "()D", "setPayAmount", "(D)V", "isSelected", "", "()Z", "setSelected", "(Z)V", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetAssignmentItem;", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetModernTimecardItem;", "Lcom/cccis/cccone/domainobjects/payroll/PaysheetTimeCardItem;", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PaysheetItemBase {
    public /* synthetic */ PaysheetItemBase(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract Integer getId();

    public abstract double getPayAmount();

    public abstract boolean isSelected();

    public abstract void setId(Integer num);

    public abstract void setPayAmount(double d);

    public abstract void setSelected(boolean z);

    private PaysheetItemBase() {
    }
}
