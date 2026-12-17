package com.cccis.cccone.views.workFile.areas.vehicle.analytics;

import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.areas.vehicle.ColorInputSource;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.ConditionRatingBar;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.DriveStatus;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.PointOfImpactOrdinal;
import com.cccis.cccone.views.workFile.areas.vehicle.viewModels.VehicleColorArea;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Tracking.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0005H\u0002\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0006H\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0007\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\b¨\u0006\t"}, d2 = {"action", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/VehicleColorArea;", "label", "Lcom/cccis/cccone/views/workFile/areas/vehicle/ColorInputSource;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PointOfImpactOrdinal;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/DriveStatus;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TrackingKt {

    /* JADX INFO: compiled from: Tracking.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[VehicleColorArea.values().length];
            try {
                iArr[VehicleColorArea.Interior.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VehicleColorArea.Exterior.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ColorInputSource.values().length];
            try {
                iArr2[ColorInputSource.Manual.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ColorInputSource.Picker.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ColorInputSource.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[PointOfImpactOrdinal.values().length];
            try {
                iArr3[PointOfImpactOrdinal.Primary.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[PointOfImpactOrdinal.Secondary.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[DriveStatus.values().length];
            try {
                iArr4[DriveStatus.DRIVABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[DriveStatus.NOT_DRIVABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[DriveStatus.UNSET.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[ConditionRatingBar.Rating.values().length];
            try {
                iArr5[ConditionRatingBar.Rating.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr5[ConditionRatingBar.Rating.FAIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr5[ConditionRatingBar.Rating.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[ConditionRatingBar.Rating.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[FuelLevelBar.FuelLevel.values().length];
            try {
                iArr6[FuelLevelBar.FuelLevel.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr6[FuelLevelBar.FuelLevel.LEVEL_25.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr6[FuelLevelBar.FuelLevel.LEVEL_50.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr6[FuelLevelBar.FuelLevel.LEVEL_75.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[FuelLevelBar.FuelLevel.FULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[FuelLevelBar.FuelLevel.UNSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String action(VehicleColorArea vehicleColorArea) {
        int i = WhenMappings.$EnumSwitchMapping$0[vehicleColorArea.ordinal()];
        if (i == 1) {
            return EventNames.EVENT_NAME_INTERIOR_COLOR_CHANGED;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return EventNames.EVENT_NAME_EXTERIOR_COLOR_CHANGED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String label(ColorInputSource colorInputSource) {
        int i = WhenMappings.$EnumSwitchMapping$1[colorInputSource.ordinal()];
        if (i == 1) {
            return "Manual";
        }
        if (i == 2) {
            return "Color Picker";
        }
        if (i == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String label(PointOfImpactOrdinal pointOfImpactOrdinal) {
        int i = WhenMappings.$EnumSwitchMapping$2[pointOfImpactOrdinal.ordinal()];
        if (i == 1) {
            return "Primary";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "Secondary";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String label(DriveStatus driveStatus) {
        int i = WhenMappings.$EnumSwitchMapping$3[driveStatus.ordinal()];
        if (i == 1) {
            return "Drivable";
        }
        if (i == 2) {
            return "Not Drivable";
        }
        if (i == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String label(ConditionRatingBar.Rating rating) {
        Intrinsics.checkNotNullParameter(rating, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$4[rating.ordinal()];
        if (i == 1) {
            return "Poor";
        }
        if (i == 2) {
            return "Fair";
        }
        if (i == 3) {
            return "Good";
        }
        if (i != 4) {
            return null;
        }
        return "Excellent";
    }

    public static final String label(FuelLevelBar.FuelLevel fuelLevel) {
        Intrinsics.checkNotNullParameter(fuelLevel, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$5[fuelLevel.ordinal()]) {
            case 1:
                return "Empty";
            case 2:
                return "One Fourth";
            case 3:
                return "Half";
            case 4:
                return "Three Fourths";
            case 5:
                return "Full";
            case 6:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
