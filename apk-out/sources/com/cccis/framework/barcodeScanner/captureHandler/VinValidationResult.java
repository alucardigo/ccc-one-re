package com.cccis.framework.barcodeScanner.captureHandler;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OCRHandler.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/cccis/framework/barcodeScanner/captureHandler/VinValidationResult;", "", "vin", "", "didCorrectOCR", "", "<init>", "(Ljava/lang/String;Z)V", "getVin", "()Ljava/lang/String;", "getDidCorrectOCR", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VinValidationResult {
    private final boolean didCorrectOCR;
    private final String vin;

    public static /* synthetic */ VinValidationResult copy$default(VinValidationResult vinValidationResult, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vinValidationResult.vin;
        }
        if ((i & 2) != 0) {
            z = vinValidationResult.didCorrectOCR;
        }
        return vinValidationResult.copy(str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDidCorrectOCR() {
        return this.didCorrectOCR;
    }

    public final VinValidationResult copy(String vin, boolean didCorrectOCR) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        return new VinValidationResult(vin, didCorrectOCR);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VinValidationResult)) {
            return false;
        }
        VinValidationResult vinValidationResult = (VinValidationResult) other;
        return Intrinsics.areEqual(this.vin, vinValidationResult.vin) && this.didCorrectOCR == vinValidationResult.didCorrectOCR;
    }

    public int hashCode() {
        return (this.vin.hashCode() * 31) + Boolean.hashCode(this.didCorrectOCR);
    }

    public String toString() {
        return "VinValidationResult(vin=" + this.vin + ", didCorrectOCR=" + this.didCorrectOCR + ")";
    }

    public VinValidationResult(String vin, boolean z) {
        Intrinsics.checkNotNullParameter(vin, "vin");
        this.vin = vin;
        this.didCorrectOCR = z;
    }

    public final boolean getDidCorrectOCR() {
        return this.didCorrectOCR;
    }

    public final String getVin() {
        return this.vin;
    }
}
