package com.cccis.framework.barcodeScanner.errors;

import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: VinDecodeError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\nJ\n\u0010\u0015\u001a\u00020\u0003H\u0096\u0080\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/cccis/framework/barcodeScanner/errors/VinDecodeError;", "Lcom/cccis/framework/core/common/exceptions/CCCBusinessLogicException;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "vin", "barcodeData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "innerException", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "getVin", "getBarcodeData", "setBarcodeData", "(Ljava/lang/String;)V", "errorType", "Lcom/cccis/framework/barcodeScanner/errors/VinDecodeErrorType;", "getErrorType", "()Lcom/cccis/framework/barcodeScanner/errors/VinDecodeErrorType;", "toString", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinDecodeError extends CCCBusinessLogicException {
    private String barcodeData;
    private final String errorMessage;
    private final VinDecodeErrorType errorType;
    private final String vin;

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getVin() {
        return this.vin;
    }

    public final String getBarcodeData() {
        return this.barcodeData;
    }

    public final void setBarcodeData(String str) {
        this.barcodeData = str;
    }

    public final VinDecodeErrorType getErrorType() {
        return this.errorType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinDecodeError(String str, String vin, String str2) {
        super(str, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.errorMessage = str;
        this.vin = vin;
        this.barcodeData = str2;
        this.errorType = VinDecodeErrorType.INSTANCE.createFromErrorMessage(str == null ? "" : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinDecodeError(String str, String vin, String str2, Throwable innerException) {
        super(str, innerException, 0, 4, null);
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(innerException, "innerException");
        this.errorMessage = str;
        this.vin = vin;
        this.barcodeData = str2;
        this.errorType = VinDecodeErrorType.INSTANCE.createFromErrorMessage(str == null ? "" : str);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.errorType.getErrorMessage() + "\nvin:" + this.vin + "\nbarcodeData:" + this.barcodeData;
    }
}
