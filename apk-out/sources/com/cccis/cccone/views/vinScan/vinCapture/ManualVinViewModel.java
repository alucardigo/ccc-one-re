package com.cccis.cccone.views.vinScan.vinCapture;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.vinDecode.VinDecodeRestApi;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualVinViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0096@¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u0013R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006%"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "vinDecodeRestApi", "Lcom/cccis/cccone/services/vinDecode/VinDecodeRestApi;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Lcom/cccis/cccone/services/vinDecode/VinDecodeRestApi;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "vin", "", "getVin", "()Ljava/lang/String;", "setVin", "(Ljava/lang/String;)V", "analyticsInfo", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;", "getAnalyticsInfo", "()Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;", "setAnalyticsInfo", "(Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;)V", "decodeVinAsync", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinDecodeResult;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "(Ljava/lang/String;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "vinLengthText", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManualVinViewModel extends VinScannerViewModel {
    public static final String VIN_CHARACTER_SET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final int VIN_LENGTH = 17;
    private ManualVinAnalyticsInfo analyticsInfo;
    private String vin;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualVinViewModel(VinDecodeRestApi vinDecodeRestApi, AppViewModel appViewModel, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        super(vinDecodeRestApi, appViewModel, analyticsService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil);
        Intrinsics.checkNotNullParameter(vinDecodeRestApi, "vinDecodeRestApi");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.vin = "";
    }

    public final String getVin() {
        return this.vin;
    }

    public final void setVin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vin = str;
    }

    public final ManualVinAnalyticsInfo getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    public final void setAnalyticsInfo(ManualVinAnalyticsInfo manualVinAnalyticsInfo) {
        this.analyticsInfo = manualVinAnalyticsInfo;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel
    public Object decodeVinAsync(String str, VinCaptureInfo vinCaptureInfo, Continuation<? super VinDecodeResult> continuation) {
        if (str.length() == 0) {
            return null;
        }
        return super.decodeVinAsync(str, vinCaptureInfo, continuation);
    }

    public final String vinLengthText() {
        return this.vin.length() + " Characters";
    }
}
