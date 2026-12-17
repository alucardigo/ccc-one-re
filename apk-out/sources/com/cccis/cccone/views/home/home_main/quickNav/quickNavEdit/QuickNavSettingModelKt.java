package com.cccis.cccone.views.home.home_main.quickNav.quickNavEdit;

import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.NavigationTarget;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QuickNavSettingModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"iconInfoForType", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/IconInfo;", "type", "Lcom/cccis/cccone/views/home/home_main/quickNav/quickNavEdit/QuickNavSettingType;", "homescreenIconSizeFor", "Landroidx/compose/ui/unit/Dp;", TypedValues.AttributesType.S_TARGET, "Lcom/cccis/cccone/app/ui/NavigationTarget;", "(Lcom/cccis/cccone/app/ui/NavigationTarget;)F", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class QuickNavSettingModelKt {

    /* JADX INFO: compiled from: QuickNavSettingModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QuickNavSettingType.values().length];
            try {
                iArr[QuickNavSettingType.Scan.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickNavSettingType.FastID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuickNavSettingType.KPIs.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuickNavSettingType.Diagnostics.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuickNavSettingType.MyPay.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuickNavSettingType.Invoices.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[NavigationTarget.values().length];
            try {
                iArr2[NavigationTarget.VIN_SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[NavigationTarget.FAST_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[NavigationTarget.KPIs.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[NavigationTarget.DIAGNOSTICS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[NavigationTarget.INVOICES.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final IconInfo iconInfoForType(QuickNavSettingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                return new IconInfo(R.drawable.diag_quicknav_ic_vinscan, Dp.m9424constructorimpl(18.0f), Dp.m9424constructorimpl(18.0f), null);
            case 2:
                return new IconInfo(R.drawable.diag_quicknav_ic_fastid, Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(13.0f), null);
            case 3:
                return new IconInfo(R.drawable.diag_quicknav_ic_kpi, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(15.0f), null);
            case 4:
                return new IconInfo(R.drawable.diag_quicknav_ic_diagnostics, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(15.0f), null);
            case 5:
                return new IconInfo(R.drawable.ic_quick_mypay, Dp.m9424constructorimpl(14.0f), Dp.m9424constructorimpl(14.0f), null);
            case 6:
                return new IconInfo(R.drawable.ic_quick_invoice, Dp.m9424constructorimpl(14.0f), Dp.m9424constructorimpl(14.0f), null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final float homescreenIconSizeFor(NavigationTarget target) {
        Intrinsics.checkNotNullParameter(target, "target");
        int i = WhenMappings.$EnumSwitchMapping$1[target.ordinal()];
        if (i == 1) {
            return Dp.m9424constructorimpl(25.0f);
        }
        if (i == 2) {
            return Dp.m9424constructorimpl(19.0f);
        }
        if (i == 3) {
            return Dp.m9424constructorimpl(17.0f);
        }
        if (i == 4) {
            return Dp.m9424constructorimpl(20.5f);
        }
        if (i == 5) {
            return Dp.m9424constructorimpl(25.0f);
        }
        return Dp.m9424constructorimpl(24.0f);
    }
}
