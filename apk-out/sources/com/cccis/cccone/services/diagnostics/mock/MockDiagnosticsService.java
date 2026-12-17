package com.cccis.cccone.services.diagnostics.mock;

import android.content.res.AssetManager;
import com.cccis.cccone.diagnostics.service.IDiagnosticsService;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticSearchResult;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanRecentResponse;
import com.cccis.cccone.domainObjects.rfcloud.diagnostics.DiagnosticsScanReport;
import com.cccis.cccone.views.diagnostic.history.report.DiagnosticScanReportActivity;
import com.cccis.framework.core.common.exceptions.CCCJsonDeserializationException;
import com.cccis.framework.core.common.io.IOUtil;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MockDiagnosticsService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JD\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/diagnostics/mock/MockDiagnosticsService;", "Lcom/cccis/cccone/diagnostics/service/IDiagnosticsService;", "assetManager", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "getDiagnosticsScansAsync", "", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticSearchResult;", "repairerId", "", "phaseFlag", "typeFlag", "assignedToUser", "", "searchTerms", "", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDiagnosticsScanReportAsync", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/DiagnosticsScanReport;", DiagnosticScanReportActivity.reportIdKey, "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReportName", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockDiagnosticsService implements IDiagnosticsService {
    public static final int $stable = 8;
    private final AssetManager assetManager;

    public MockDiagnosticsService(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.assetManager = assetManager;
    }

    @Override // com.cccis.cccone.diagnostics.service.IDiagnosticsService
    public Object getDiagnosticsScansAsync(int i, Integer num, Integer num2, Boolean bool, String str, Continuation<? super List<DiagnosticSearchResult>> continuation) throws IOException {
        InputStream inputStreamOpen = this.assetManager.open("diagnosticsScans.json");
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str2 = new String(bytesFromStream, charsetDefaultCharset);
            if (str2.length() > 0) {
                try {
                    List<DiagnosticSearchResult> searchResults = ((DiagnosticsScanRecentResponse) new Gson().fromJson(str2, DiagnosticsScanRecentResponse.class)).getSearchResults();
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return searchResults;
                } catch (JsonSyntaxException e) {
                    throw new CCCJsonDeserializationException(str2, DiagnosticSearchResult.class, e);
                }
            }
            throw new Exception("Unable to read mock diagnostics scan results json");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    @Override // com.cccis.cccone.diagnostics.service.IDiagnosticsService
    public Object getDiagnosticsScanReportAsync(int i, Continuation<? super DiagnosticsScanReport> continuation) throws IOException {
        InputStream inputStreamOpen = this.assetManager.open(getReportName(i));
        try {
            byte[] bytesFromStream = IOUtil.getBytesFromStream(inputStreamOpen);
            Intrinsics.checkNotNullExpressionValue(bytesFromStream, "getBytesFromStream(...)");
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            String str = new String(bytesFromStream, charsetDefaultCharset);
            if (str.length() > 0) {
                try {
                    Object objDeserialize = new JsonSerializer().deserialize(str, (Class<Object>) DiagnosticsScanReport.class);
                    Intrinsics.checkNotNull(objDeserialize);
                    DiagnosticsScanReport diagnosticsScanReport = (DiagnosticsScanReport) objDeserialize;
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    return diagnosticsScanReport;
                } catch (JsonSyntaxException e) {
                    throw new CCCJsonDeserializationException(str, DiagnosticsScanReport.class, e);
                }
            }
            throw new Exception("Unable to read mock diagnostics scan report json");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(inputStreamOpen, th);
                throw th2;
            }
        }
    }

    private final String getReportName(int reportId) {
        return "diagnosticsScanReport" + reportId + ".json";
    }
}
