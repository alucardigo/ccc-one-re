package com.cccis.cccone.domainObjects.rfcloud.diagnostics;

import com.cccis.cccone.constants.Strings;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanPhase.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u0001¨\u0006\u0004"}, d2 = {"toScanPhase", "Lcom/cccis/cccone/domainObjects/rfcloud/diagnostics/ScanPhase;", "", "getPhaseName", "domainObjects"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ScanPhaseKt {

    /* JADX INFO: compiled from: ScanPhase.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScanPhase.values().length];
            try {
                iArr[ScanPhase.PreRepair.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScanPhase.InProcess.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScanPhase.PostRepair.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScanPhase.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScanPhase.UnsupportedType.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ScanPhase toScanPhase(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return ScanPhase.INSTANCE.tryParse(str);
    }

    public static final String getPhaseName(ScanPhase scanPhase) {
        int i = scanPhase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[scanPhase.ordinal()];
        if (i == -1) {
            return Strings.UNKNOWN_STRING;
        }
        if (i == 1) {
            return "Pre-repair";
        }
        if (i == 2) {
            return "In-process";
        }
        if (i == 3) {
            return "Post-repair";
        }
        if (i == 4 || i == 5) {
            return Strings.UNKNOWN_STRING;
        }
        throw new NoWhenBranchMatchedException();
    }
}
