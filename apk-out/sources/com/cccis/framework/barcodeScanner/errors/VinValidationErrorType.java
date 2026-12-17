package com.cccis.framework.barcodeScanner.errors;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VinScanValidationError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u00020\tH\u0096\u0080\u0004j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\n"}, d2 = {"Lcom/cccis/framework/barcodeScanner/errors/VinValidationErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "LessThan17Characters", "InvalidCharacters", "CheckDigitFailed", "InvalidVehicleYear", "toString", "", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VinValidationErrorType {
    LessThan17Characters,
    InvalidCharacters,
    CheckDigitFailed,
    InvalidVehicleYear;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: VinScanValidationError.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VinValidationErrorType.values().length];
            try {
                iArr[VinValidationErrorType.LessThan17Characters.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VinValidationErrorType.InvalidCharacters.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VinValidationErrorType.CheckDigitFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VinValidationErrorType.InvalidVehicleYear.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<VinValidationErrorType> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "VIN contains less than 17 characters";
        }
        if (i == 2) {
            return "VIN contains invalid characters";
        }
        if (i == 3) {
            return "CheckDigit verification failed";
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return "VIN vehicle year is invalid";
    }
}
