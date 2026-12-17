package com.cccis.cccone.rfmobilex.tlvaluation.service;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ITLValuationReportService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\fH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationReportService;", "", "cacheReport", "", "report", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOutputReport;", "vrNumber", "", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationOutputReport;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCachedReport", "", "type", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationReportType;", "(Ljava/lang/String;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/ValuationReportType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCachedReport", "", "generateReportCacheKey", "reportType", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITLValuationReportService {
    Object cacheReport(ValuationOutputReport valuationOutputReport, String str, Continuation<? super Unit> continuation) throws Exception;

    boolean clearCachedReport(String vrNumber, ValuationReportType type);

    String generateReportCacheKey(String vrNumber, ValuationReportType reportType);

    Object getCachedReport(String str, ValuationReportType valuationReportType, Continuation<? super byte[]> continuation);
}
