package com.cccis.cccone.rfmobilex.tlvaluation.domainObjects;

import kotlin.Metadata;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: VehicleValuationRequest.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"isMinDate", "", "Lkotlinx/datetime/LocalDateTime;", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleValuationRequestKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isMinDate(LocalDateTime localDateTime) {
        return localDateTime.getYear() == 1 && localDateTime.getMonthNumber() == 1 && localDateTime.getDayOfMonth() == 1 && localDateTime.getHour() == 0 && localDateTime.getMinute() == 0 && localDateTime.getSecond() == 0;
    }
}
