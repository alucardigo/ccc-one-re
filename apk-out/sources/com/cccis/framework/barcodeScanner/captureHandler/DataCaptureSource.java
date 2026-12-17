package com.cccis.framework.barcodeScanner.captureHandler;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VinScannerHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u00020\u0007H\u0096\u0080\u0004j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/DataCaptureSource;", "", "<init>", "(Ljava/lang/String;I)V", "BarcodeReader", "OCR", "toString", "", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DataCaptureSource {
    BarcodeReader,
    OCR;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: VinScannerHandler.kt */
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

    public static EnumEntries<DataCaptureSource> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "Barcode Reader";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "OCR";
    }
}
