package com.cccis.cccone.views.vinScan.common;

import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"toAnalyticsLabel", "", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "wf", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BaseVinScanStepViewControllerKt {

    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VinScannerMode.values().length];
            try {
                iArr[VinScannerMode.AddVehicle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VinScannerMode.CheckIn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toAnalyticsLabel(VinScannerMode vinScannerMode, WorkFile workFile) {
        Intrinsics.checkNotNullParameter(vinScannerMode, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[vinScannerMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return "Opportunity";
        }
        if ((workFile != null ? workFile.stage : null) == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT) {
            return "assignment";
        }
        return "add_vin";
    }
}
