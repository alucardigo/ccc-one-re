package com.cccis.framework.barcodeScanner.errors;

import com.cccis.cccone.constants.Strings;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: VinDecodeError.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/cccis/framework/barcodeScanner/errors/VinDecodeErrorType;", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", Strings.UNKNOWN_STRING, "InvalidEngineCode", "VinCheckDigitDoesNotMatch", "InvalidCheckDigitAndEngineCode", "VinContainsImproperCharacters", "VinZeroLength", "VinLessThan17Characters", "NoMatchesFound", "InvalidMakeCodeForVinPattern", "InvalidMakeCode", "ModelNotInTable", "ModelYearBad", "YearConflicts", "GrayMarket", "Companion", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VinDecodeErrorType {
    Unknown("Unknown Decode Error"),
    InvalidEngineCode("Invalid engine code."),
    VinCheckDigitDoesNotMatch("VIN check digit does not match."),
    InvalidCheckDigitAndEngineCode("Invalid check digit and engine code."),
    VinContainsImproperCharacters("VIN contains improper characters."),
    VinZeroLength("VIN has zero length."),
    VinLessThan17Characters("VIN length less than 17 characters."),
    NoMatchesFound("VIN does not match any valid pattern."),
    InvalidMakeCodeForVinPattern("Make code not valid for VIN pattern."),
    InvalidMakeCode("Recognized VIN, inappropriate vehicle make."),
    ModelNotInTable("Series/model key not in table."),
    ModelYearBad("Series/model key in table, model year bad."),
    YearConflicts("VIN model year and input model year conflict."),
    GrayMarket("VIN not in US standard format (Gray Market).");

    private final String errorMessage;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<VinDecodeErrorType> getEntries() {
        return $ENTRIES;
    }

    VinDecodeErrorType(String str) {
        this.errorMessage = str;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: compiled from: VinDecodeError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/cccis/framework/barcodeScanner/errors/VinDecodeErrorType$Companion;", "", "<init>", "()V", "createFromErrorMessage", "Lcom/cccis/framework/barcodeScanner/errors/VinDecodeErrorType;", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, "", "FrameworkBarcodeScanner"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VinDecodeErrorType createFromErrorMessage(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.InvalidEngineCode.getErrorMessage())) {
                return VinDecodeErrorType.InvalidEngineCode;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.VinCheckDigitDoesNotMatch.getErrorMessage())) {
                return VinDecodeErrorType.VinCheckDigitDoesNotMatch;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.InvalidCheckDigitAndEngineCode.getErrorMessage())) {
                return VinDecodeErrorType.InvalidCheckDigitAndEngineCode;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.VinContainsImproperCharacters.getErrorMessage())) {
                return VinDecodeErrorType.VinContainsImproperCharacters;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.VinZeroLength.getErrorMessage())) {
                return VinDecodeErrorType.VinZeroLength;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.VinLessThan17Characters.getErrorMessage())) {
                return VinDecodeErrorType.VinLessThan17Characters;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.NoMatchesFound.getErrorMessage())) {
                return VinDecodeErrorType.NoMatchesFound;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.InvalidMakeCodeForVinPattern.getErrorMessage())) {
                return VinDecodeErrorType.InvalidMakeCodeForVinPattern;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.InvalidMakeCode.getErrorMessage())) {
                return VinDecodeErrorType.InvalidMakeCode;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.ModelNotInTable.getErrorMessage())) {
                return VinDecodeErrorType.ModelNotInTable;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.ModelYearBad.getErrorMessage())) {
                return VinDecodeErrorType.ModelYearBad;
            }
            if (Intrinsics.areEqual(errorMessage, VinDecodeErrorType.YearConflicts.getErrorMessage())) {
                return VinDecodeErrorType.YearConflicts;
            }
            return Intrinsics.areEqual(errorMessage, VinDecodeErrorType.GrayMarket.getErrorMessage()) ? VinDecodeErrorType.GrayMarket : VinDecodeErrorType.Unknown;
        }
    }
}
