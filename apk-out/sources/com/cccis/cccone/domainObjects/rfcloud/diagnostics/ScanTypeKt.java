package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.constants.Strings;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u0001¨\u0006\u0004"}, d2 = {"toScanType", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanType;", "", "getTypeName", "domainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ScanTypeKt {

    /* JADX INFO: compiled from: ScanType.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanType.values().length];
            try {
                iArr[ScanType.Diagnostic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanType.Calibration.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanType.ClearCodes.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScanType.Programming.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScanType.Adas.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScanType.UnsupportedType.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ScanType toScanType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return ScanType.INSTANCE.tryParse(str);
    }

    public static final String getTypeName(ScanType scanType) {
        switch (scanType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[scanType.ordinal()]) {
            case -1:
                return Strings.UNKNOWN_STRING;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return "Scan";
            case 2:
                return "Calibration";
            case 3:
                return "Clear";
            case 4:
                return "Programming";
            case 5:
                return "Adas";
            case 6:
                return Strings.UNKNOWN_STRING;
        }
    }
}
