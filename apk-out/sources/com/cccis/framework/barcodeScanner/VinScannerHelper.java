package com.cccis.framework.barcodeScanner;

import com.cccis.cccone.constants.Strings;
import com.cccis.framework.barcodeScanner.captureHandler.DataCaptureSource;
import com.cccis.framework.barcodeScanner.captureHandler.VinScanDecodeResult;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.android.DecodeResult;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes7.dex */
public class VinScannerHelper {
    public static boolean isOCRVinScanResult(DecodeResult decodeResult) {
        return (decodeResult instanceof VinScanDecodeResult) && ((VinScanDecodeResult) decodeResult).getCaptureSource() == DataCaptureSource.OCR;
    }

    public static String getVinFromResult(DecodeResult decodeResult) {
        if (decodeResult instanceof VinBarcodeDecodeResult) {
            return ((VinBarcodeDecodeResult) decodeResult).vin;
        }
        if (decodeResult instanceof VinScanDecodeResult) {
            return ((VinScanDecodeResult) decodeResult).vin;
        }
        return decodeResult.text;
    }

    public static String analyticsLabel(BarcodeFormat barcodeFormat) {
        if (barcodeFormat == null) {
            return AbstractJsonLexerKt.NULL;
        }
        switch (AnonymousClass1.$SwitchMap$com$google$zxing$BarcodeFormat[barcodeFormat.ordinal()]) {
            case 1:
                return "Code 39";
            case 2:
                return "Code 128";
            case 3:
                return "QR Code";
            case 4:
                return "Data Matrix";
            case 5:
                return "UPC E";
            case 6:
                return "UPC A";
            case 7:
                return "EAN 8";
            case 8:
                return "EAN 13";
            case 9:
                return "ITF";
            default:
                return Strings.UNKNOWN_STRING;
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.barcodeScanner.VinScannerHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$zxing$BarcodeFormat;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            $SwitchMap$com$google$zxing$BarcodeFormat = iArr;
            try {
                iArr[BarcodeFormat.CODE_39.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.CODE_128.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.QR_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.DATA_MATRIX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.UPC_E.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.UPC_A.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.EAN_8.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.EAN_13.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$zxing$BarcodeFormat[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }
}
