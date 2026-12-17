package com.cccis.cccone.xrfmobile.app.domainObject;

import com.cccis.cccone.domainObjects.rfcloud.claim.WorkfileInsuranceLoss;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileInsuranceLoss+Ext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSharedWorkfileInsuranceLoss", "Lcom/cccis/cccone/domainObjects/rfcloud/claim/WorkfileInsuranceLoss;", "Lcom/cccis/cccone/domainobjects/WorkfileInsuranceLoss;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class WorkfileInsuranceLoss_ExtKt {
    public static final WorkfileInsuranceLoss toSharedWorkfileInsuranceLoss(com.cccis.cccone.p002domainobjects.WorkfileInsuranceLoss workfileInsuranceLoss) {
        Intrinsics.checkNotNullParameter(workfileInsuranceLoss, "<this>");
        String typeOfLoss = workfileInsuranceLoss.getTypeOfLoss();
        String lossCategory = workfileInsuranceLoss.getLossCategory();
        Date lossDateTime = workfileInsuranceLoss.getLossDateTime();
        return new WorkfileInsuranceLoss(typeOfLoss, lossDateTime != null ? WorkfileSearchServiceWrapperKt.toLocalDateTime(lossDateTime) : null, lossCategory);
    }
}
