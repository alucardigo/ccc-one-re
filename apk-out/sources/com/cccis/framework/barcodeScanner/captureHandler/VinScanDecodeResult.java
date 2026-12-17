package com.cccis.framework.barcodeScanner.captureHandler;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.android.DecodeResult;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VinScanDecodeResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\f\u0010\u0016\u001a\u00020\u0003*\u00020\u0003H\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult;", "Lcom/google/zxing/client/android/DecodeResult;", "text", "", "barcodeImage", "Landroid/graphics/Bitmap;", "barcodeFormat", "Lcom/google/zxing/BarcodeFormat;", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "didCorrectOCR", "", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;Lcom/google/zxing/BarcodeFormat;Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;Z)V", "getCaptureSource", "()Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "getDidCorrectOCR", "()Z", "vin", "extractVin", "cleanVin", "vinString", "toCleanVin", "Factory", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScanDecodeResult extends DecodeResult {

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DataCaptureSource captureSource;
    private final boolean didCorrectOCR;
    public final String vin;

    /* JADX INFO: compiled from: VinScanDecodeResult.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            try {
                iArr[BarcodeFormat.QR_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinScanDecodeResult(String text, Bitmap bitmap, BarcodeFormat barcodeFormat, DataCaptureSource captureSource, boolean z) {
        super(text, barcodeFormat, bitmap);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(captureSource, "captureSource");
        this.captureSource = captureSource;
        this.didCorrectOCR = z;
        this.vin = toCleanVin((barcodeFormat == null ? -1 : WhenMappings.$EnumSwitchMapping$0[barcodeFormat.ordinal()]) == 1 ? extractVin(text) : text);
    }

    public /* synthetic */ VinScanDecodeResult(String str, Bitmap bitmap, BarcodeFormat barcodeFormat, DataCaptureSource dataCaptureSource, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, bitmap, barcodeFormat, dataCaptureSource, (i & 16) != 0 ? false : z);
    }

    public final DataCaptureSource getCaptureSource() {
        return this.captureSource;
    }

    public final boolean getDidCorrectOCR() {
        return this.didCorrectOCR;
    }

    /* JADX INFO: renamed from: com.cccis.framework.barcodeScanner.captureHandler.VinScanDecodeResult$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VinScanDecodeResult.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/framework/barcodeScanner/captureHandler/VinScanDecodeResult;", "result", "captureSource", "Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "didCorrectOCR", "", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.cccis.framework.barcodeScanner.captureHandler.VinScanDecodeResult$Factory$WhenMappings */
        /* JADX INFO: compiled from: VinScanDecodeResult.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DataCaptureSource.values().length];
                try {
                    iArr[DataCaptureSource.BarcodeReader.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DataCaptureSource.OCR.ordinal()] = 2;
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

        public final VinScanDecodeResult createInstance(Object result, DataCaptureSource captureSource, boolean didCorrectOCR) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(captureSource, "captureSource");
            int i = WhenMappings.$EnumSwitchMapping$0[captureSource.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!(result instanceof OCRResult)) {
                    return null;
                }
                OCRResult oCRResult = (OCRResult) result;
                return new VinScanDecodeResult(oCRResult.getText(), oCRResult.getImage(), null, captureSource, didCorrectOCR);
            }
            if (!(result instanceof DecodeResult)) {
                return null;
            }
            DecodeResult decodeResult = (DecodeResult) result;
            String text = decodeResult.text;
            Intrinsics.checkNotNullExpressionValue(text, "text");
            return new VinScanDecodeResult(text, decodeResult.barcodeImage, decodeResult.barcodeFormat, captureSource, false, 16, null);
        }
    }

    private final String extractVin(String text) {
        List listSplit$default = StringsKt.split$default((CharSequence) text, new String[]{","}, false, 0, 6, (Object) null);
        return !listSplit$default.isEmpty() ? (String) listSplit$default.get(0) : text;
    }

    private final String cleanVin(String vinString) {
        String string = StringsKt.trim((CharSequence) vinString).toString();
        if (string.length() <= 1) {
            return string;
        }
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (!StringsKt.startsWith$default(upperCase, "I", false, 2, (Object) null)) {
            return string;
        }
        String strSubstring = string.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final String toCleanVin(String str) {
        return cleanVin(str);
    }
}
