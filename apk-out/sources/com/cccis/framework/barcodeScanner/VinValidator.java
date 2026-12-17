package com.cccis.framework.barcodeScanner;

import com.cccis.framework.barcodeScanner.errors.VinScanValidationError;
import com.cccis.framework.barcodeScanner.errors.VinValidationErrorType;
import com.google.firebase.messaging.Constants;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VinValidator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinValidator;", "", "<init>", "()V", "Companion", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinValidator {
    public static final String ValidVinCharacters = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String ValidVinYearCodes = "ABCDEFGHJKLMNPRSTVWXY123456789";
    public static final int VinLength = 17;
    public static final int VinVehicleYearZeroBasedIndex = 9;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Pattern validCharactersPatterns = Pattern.compile("[A-Z0-9]+");

    /* JADX INFO: compiled from: VinValidator.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052+\u0010\u000e\u001a'\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000b0\u000fj\b\u0012\u0004\u0012\u00020\u0005`\u00132%\u0010\u0014\u001a!\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u000fj\u0002`\u0017J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/cccis/framework/barcodeScanner/VinValidator$Companion;", "", "<init>", "()V", "ValidVinCharacters", "", "VinLength", "", "VinVehicleYearZeroBasedIndex", "ValidVinYearCodes", "validate", "", "vin", "barcodeText", "onSuccess", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "Lcom/cccis/framework/core/common/callbacks/OnSuccess;", "onError", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/framework/core/common/callbacks/OnError;", "checkDigitValid", "", "validCharactersPatterns", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "getValidCharactersPatterns", "()Ljava/util/regex/Pattern;", "checkValidCharacters", "checkValidVehicleYear", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void validate(String vin, String barcodeText, Function1<? super String, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
            Intrinsics.checkNotNullParameter(vin, "vin");
            Intrinsics.checkNotNullParameter(barcodeText, "barcodeText");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            if (vin.length() < 17) {
                onError.invoke(new VinScanValidationError(VinValidationErrorType.LessThan17Characters, vin, barcodeText));
                return;
            }
            if (!checkValidCharacters(vin)) {
                onError.invoke(new VinScanValidationError(VinValidationErrorType.InvalidCharacters, vin, barcodeText));
                return;
            }
            if (!checkDigitValid(vin)) {
                onError.invoke(new VinScanValidationError(VinValidationErrorType.CheckDigitFailed, vin, barcodeText));
            } else if (!checkValidVehicleYear(vin)) {
                onError.invoke(new VinScanValidationError(VinValidationErrorType.InvalidVehicleYear, vin, barcodeText));
            } else {
                onSuccess.invoke(vin);
            }
        }

        private final boolean checkDigitValid(String vin) {
            if (vin.length() == 17) {
                return CheckDigitUtil.INSTANCE.verifyVIN(vin);
            }
            return true;
        }

        public final Pattern getValidCharactersPatterns() {
            return VinValidator.validCharactersPatterns;
        }

        private final boolean checkValidCharacters(String vin) {
            return getValidCharactersPatterns().matcher(vin).matches();
        }

        private final boolean checkValidVehicleYear(String vin) {
            if (vin.length() != 17) {
                return true;
            }
            return StringsKt.contains$default((CharSequence) VinValidator.ValidVinYearCodes, vin.charAt(9), false, 2, (Object) null);
        }
    }
}
