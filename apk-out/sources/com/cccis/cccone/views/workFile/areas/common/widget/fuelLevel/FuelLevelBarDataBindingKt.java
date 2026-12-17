package com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel;

import androidx.databinding.BindingAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FuelLevelBarDataBinding.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007\u001a\u0016\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007\u001a\u0016\u0010\b\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007\u001a\u0011\u0010\t\u001a\u00020\u0007*\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000b\u001a\n\u0010\f\u001a\u00020\n*\u00020\u0007\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"setOnFuelChangedListener", "", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/OnFuelBarChangeListener;", "setBarFuelLevel", "fuelLevel", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "setListener", "toFuelLevel", "", "(Ljava/lang/Integer;)Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "toInt", "(Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;)Ljava/lang/Integer;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FuelLevelBarDataBindingKt {

    /* JADX INFO: compiled from: FuelLevelBarDataBinding.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FuelLevelBar.FuelLevel.values().length];
            try {
                iArr[FuelLevelBar.FuelLevel.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FuelLevelBar.FuelLevel.LEVEL_25.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FuelLevelBar.FuelLevel.LEVEL_50.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FuelLevelBar.FuelLevel.LEVEL_75.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FuelLevelBar.FuelLevel.FULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FuelLevelBar.FuelLevel.UNSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @BindingAdapter({"onFuelBarValueChanged"})
    public static final void setOnFuelChangedListener(FuelLevelBar fuelLevelBar, OnFuelBarChangeListener onFuelBarChangeListener) {
        Intrinsics.checkNotNullParameter(fuelLevelBar, "<this>");
        fuelLevelBar.setOnFuelBarChangeListener(onFuelBarChangeListener);
    }

    @BindingAdapter({"fuelLevel"})
    public static final void setBarFuelLevel(FuelLevelBar fuelLevelBar, FuelLevelBar.FuelLevel fuelLevel) {
        Intrinsics.checkNotNullParameter(fuelLevelBar, "<this>");
        if (fuelLevel == null) {
            fuelLevel = FuelLevelBar.FuelLevel.UNSET;
        }
        fuelLevelBar.setFuelLevel(fuelLevel);
    }

    @BindingAdapter({ServiceSpecificExtraArgs.CastExtraArgs.LISTENER})
    public static final void setListener(FuelLevelBar fuelLevelBar, OnFuelBarChangeListener onFuelBarChangeListener) {
        Intrinsics.checkNotNullParameter(fuelLevelBar, "<this>");
        fuelLevelBar.setOnFuelBarChangeListener(onFuelBarChangeListener);
    }

    public static final FuelLevelBar.FuelLevel toFuelLevel(Integer num) {
        if (num == null) {
            return FuelLevelBar.FuelLevel.UNSET;
        }
        int iIntValue = num.intValue();
        if (iIntValue >= 0 && iIntValue < 25) {
            return FuelLevelBar.FuelLevel.EMPTY;
        }
        int iIntValue2 = num.intValue();
        if (25 <= iIntValue2 && iIntValue2 < 50) {
            return FuelLevelBar.FuelLevel.LEVEL_25;
        }
        int iIntValue3 = num.intValue();
        if (50 <= iIntValue3 && iIntValue3 < 75) {
            return FuelLevelBar.FuelLevel.LEVEL_50;
        }
        int iIntValue4 = num.intValue();
        if (75 <= iIntValue4 && iIntValue4 < 100) {
            return FuelLevelBar.FuelLevel.LEVEL_75;
        }
        if (num.intValue() == 100) {
            return FuelLevelBar.FuelLevel.FULL;
        }
        throw new IllegalArgumentException();
    }

    public static final int toInt(FuelLevelBar.FuelLevel fuelLevel) {
        Intrinsics.checkNotNullParameter(fuelLevel, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[fuelLevel.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 25;
        }
        if (i == 3) {
            return 50;
        }
        if (i == 4) {
            return 75;
        }
        if (i == 5) {
            return 100;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: toInt, reason: collision with other method in class */
    public static final Integer m11313toInt(FuelLevelBar.FuelLevel fuelLevel) {
        int i = fuelLevel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fuelLevel.ordinal()];
        if (i == -1 || i == 6) {
            return null;
        }
        return Integer.valueOf(toInt(fuelLevel));
    }
}
