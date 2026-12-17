package com.cccis.framework.barcodeScanner.errors;

import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScanValidationError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/cccis/framework/barcodeScanner/errors/VinScanValidationError;", "Lcom/cccis/framework/core/common/exceptions/CCCBusinessLogicException;", "errorType", "Lcom/cccis/framework/barcodeScanner/errors/VinValidationErrorType;", "vin", "", "barcodeText", "<init>", "(Lcom/cccis/framework/barcodeScanner/errors/VinValidationErrorType;Ljava/lang/String;Ljava/lang/String;)V", "getErrorType", "()Lcom/cccis/framework/barcodeScanner/errors/VinValidationErrorType;", "getVin", "()Ljava/lang/String;", "getBarcodeText", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScanValidationError extends CCCBusinessLogicException {
    private final String barcodeText;
    private final VinValidationErrorType errorType;
    private final String vin;

    public final String getBarcodeText() {
        return this.barcodeText;
    }

    public final VinValidationErrorType getErrorType() {
        return this.errorType;
    }

    public final String getVin() {
        return this.vin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinScanValidationError(VinValidationErrorType errorType, String vin, String barcodeText) {
        super(errorType + "\nvin:" + vin + "\nbarcodeData:" + barcodeText, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(barcodeText, "barcodeText");
        this.errorType = errorType;
        this.vin = vin;
        this.barcodeText = barcodeText;
    }
}
