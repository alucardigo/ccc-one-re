package com.cccis.cccone.p002domainobjects;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: Claim.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/domainobjects/WorkfileInsuranceLoss;", "", "<init>", "()V", "typeOfLoss", "", "getTypeOfLoss", "()Ljava/lang/String;", "lossDateTime", "Ljava/util/Date;", "getLossDateTime", "()Ljava/util/Date;", "lossCategory", "getLossCategory", "libCCCDomainObjects"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileInsuranceLoss {
    private final String lossCategory;
    private final Date lossDateTime;
    private final String typeOfLoss;

    public final String getTypeOfLoss() {
        return this.typeOfLoss;
    }

    public final Date getLossDateTime() {
        return this.lossDateTime;
    }

    public final String getLossCategory() {
        return this.lossCategory;
    }
}
