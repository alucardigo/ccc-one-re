package com.cccis.cccone.views.vinScan.vinCapture;

import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.core.android.device.DeviceOrientation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ManualVinCaptureInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinCaptureInfo;", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vin", "", "analyticsInfo", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;", "<init>", "(Ljava/lang/String;Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;)V", "getAnalyticsInfo", "()Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinAnalyticsInfo;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManualVinCaptureInfo extends VinCaptureInfo {
    public static final int $stable = 8;
    private final ManualVinAnalyticsInfo analyticsInfo;

    public /* synthetic */ ManualVinCaptureInfo(String str, ManualVinAnalyticsInfo manualVinAnalyticsInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : manualVinAnalyticsInfo);
    }

    public final ManualVinAnalyticsInfo getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualVinCaptureInfo(String vin, ManualVinAnalyticsInfo manualVinAnalyticsInfo) {
        super(vin, null, null, VinCaptureMode.Manual, null, DeviceOrientation.Unknown, null);
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.analyticsInfo = manualVinAnalyticsInfo;
    }
}
