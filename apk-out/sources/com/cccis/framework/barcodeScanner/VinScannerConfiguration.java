package com.cccis.framework.barcodeScanner;

import com.google.zxing.BarcodeFormat;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VinScannerConfiguration.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinScannerConfiguration;", "", "<init>", "()V", "Companion", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScannerConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final double ManualVinSelectionThreshHold = 5.0d;
    public static final byte MaxCaptureTimeSecForFrameTracking = 8;
    public static final int MaxVinCaptureTimeInterval = 20;

    /* JADX INFO: compiled from: VinScannerConfiguration.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinScannerConfiguration$Companion;", "", "<init>", "()V", "MaxVinCaptureTimeInterval", "", "MaxCaptureTimeSecForFrameTracking", "", "ManualVinSelectionThreshHold", "", "getSupportedBarcodeFormats", "", "Lcom/google/zxing/BarcodeFormat;", "captureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: VinScannerConfiguration.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VinCaptureMode.values().length];
                try {
                    iArr[VinCaptureMode.BarCode.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VinCaptureMode.QRCode.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<BarcodeFormat> getSupportedBarcodeFormats(VinCaptureMode captureMode) {
            int i = captureMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[captureMode.ordinal()];
            if (i != 1) {
                return i != 2 ? CollectionsKt.emptyList() : CollectionsKt.listOf((Object[]) new BarcodeFormat[]{BarcodeFormat.DATA_MATRIX, BarcodeFormat.QR_CODE});
            }
            return CollectionsKt.listOf((Object[]) new BarcodeFormat[]{BarcodeFormat.CODE_39, BarcodeFormat.CODE_128});
        }
    }
}
