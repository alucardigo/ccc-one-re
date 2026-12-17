package com.cccis.cccone.services.workfile;

import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanRecentResponse;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: compiled from: DiagnosticScanRestApi.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JN\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\fH§@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/workfile/DiagnosticScanRestApi;", "", "getScansAsync", "Lcom/cccis/framework/core/common/objectmodel/ApiResult;", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanRecentResponse;", "repairFacilityId", "", "phaseFlags", "typeFlags", "assignedToUser", "", "searchTerms", "", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getScanAsync", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", DiagnosticScanReportActivity.reportIdKey, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DiagnosticScanRestApi {
    @GET("api/rfmobile/scans/{reportId}")
    Object getScanAsync(@Path(DiagnosticScanReportActivity.reportIdKey) int i, Continuation<? super ApiResult<DiagnosticsScanReport>> continuation);

    @GET("api/rfmobile/scans")
    Object getScansAsync(@Query("repairFacilityID") int i, @Query("phaseFlags") Integer num, @Query("typeFlags") Integer num2, @Query("assignedToUser") Boolean bool, @Query("searchTerms") String str, Continuation<? super ApiResult<DiagnosticsScanRecentResponse>> continuation);
}
