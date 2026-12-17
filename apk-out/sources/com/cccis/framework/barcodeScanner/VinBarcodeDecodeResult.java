package com.cccis.framework.barcodeScanner;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.android.DecodeResult;

/* JADX INFO: loaded from: classes7.dex */
public class VinBarcodeDecodeResult extends DecodeResult {
    public final String vin;

    public VinBarcodeDecodeResult(String str, BarcodeFormat barcodeFormat) {
        super(str, barcodeFormat);
        if (barcodeFormat == BarcodeFormat.QR_CODE) {
            this.vin = cleanVin(extractVin(str));
        } else {
            this.vin = cleanVin(str);
        }
    }

    public String extractVin(String str) {
        String[] strArrSplit = str.split(",");
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    private String cleanVin(String str) {
        String strTrim = str.trim();
        return (strTrim.length() <= 1 || !strTrim.toUpperCase().startsWith("I")) ? strTrim : strTrim.substring(1);
    }
}
