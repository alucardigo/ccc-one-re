package com.cccis.cccone.views.workFile.areas.totalLoss.result;

import com.cccis.cccone.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.views.custom.PendoAbstractRadioButton;

/* JADX INFO: compiled from: TotalLossResultViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0007\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0007"}, d2 = {"toTitle", "", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/result/TotalLossPrediction;", "toDrawableResource", "", "toAnalyticsLabel", "toTotalLossPrediction", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TotalLossResultViewModelKt {

    /* JADX INFO: compiled from: TotalLossResultViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TotalLossPrediction.values().length];
            try {
                iArr[TotalLossPrediction.REP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TotalLossPrediction.BTL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TotalLossPrediction.PTL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TotalLossPrediction.OTL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TotalLossPrediction.INV.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String toTitle(TotalLossPrediction totalLossPrediction) {
        Intrinsics.checkNotNullParameter(totalLossPrediction, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[totalLossPrediction.ordinal()];
        if (i == 1) {
            return "PREDICTED REPAIRABLE";
        }
        if (i == 2) {
            return "BORDERLINE TOTAL LOSS";
        }
        if (i == 3) {
            return "PROBABLE TOTAL LOSS";
        }
        if (i == 4) {
            return "PREDICTED TOTAL LOSS";
        }
        return "We're sorry.";
    }

    public static final int toDrawableResource(TotalLossPrediction totalLossPrediction) {
        Intrinsics.checkNotNullParameter(totalLossPrediction, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[totalLossPrediction.ordinal()];
        if (i == 1) {
            return R.drawable.total_loss_repairable;
        }
        if (i == 2 || i == 3) {
            return R.drawable.total_loss_probable;
        }
        if (i == 4) {
            return R.drawable.total_loss_obvious;
        }
        return R.drawable.total_loss_cloud_sad;
    }

    public static final String toAnalyticsLabel(TotalLossPrediction totalLossPrediction) {
        Intrinsics.checkNotNullParameter(totalLossPrediction, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[totalLossPrediction.ordinal()];
        if (i == 1) {
            return "repairable";
        }
        if (i == 2) {
            return "borderline";
        }
        if (i == 3) {
            return "probable";
        }
        if (i == 4) {
            return "predicted";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return PendoAbstractRadioButton.ICON_NONE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r1.equals("otl") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r1.equals("btl") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r1.equals("REP") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        return com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.REP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        if (r1.equals("PTL") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        return com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.PTL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
    
        if (r1.equals("OTL") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
    
        return com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.OTL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005b, code lost:
    
        if (r1.equals("BTL") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0060, code lost:
    
        return com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.BTL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r1.equals("rep") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r1.equals("ptl") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction toTotalLossPrediction(java.lang.String r1) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case 66106: goto L55;
                case 78599: goto L49;
                case 79560: goto L3d;
                case 81021: goto L31;
                case 97882: goto L28;
                case 110375: goto L1f;
                case 111336: goto L16;
                case 112797: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L61
        Ld:
            java.lang.String r0 = "rep"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L61
            goto L3a
        L16:
            java.lang.String r0 = "ptl"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L46
            goto L61
        L1f:
            java.lang.String r0 = "otl"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L52
            goto L61
        L28:
            java.lang.String r0 = "btl"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5e
            goto L61
        L31:
            java.lang.String r0 = "REP"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3a
            goto L61
        L3a:
            com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction r1 = com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.REP
            return r1
        L3d:
            java.lang.String r0 = "PTL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L46
            goto L61
        L46:
            com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction r1 = com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.PTL
            return r1
        L49:
            java.lang.String r0 = "OTL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L52
            goto L61
        L52:
            com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction r1 = com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.OTL
            return r1
        L55:
            java.lang.String r0 = "BTL"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5e
            goto L61
        L5e:
            com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction r1 = com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.BTL
            return r1
        L61:
            com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction r1 = com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction.INV
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossResultViewModelKt.toTotalLossPrediction(java.lang.String):com.cccis.cccone.views.workFile.areas.totalLoss.result.TotalLossPrediction");
    }
}
