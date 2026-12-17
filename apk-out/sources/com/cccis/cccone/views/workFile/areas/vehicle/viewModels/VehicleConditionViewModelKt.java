package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.p002domainobjects.VehicleCondition;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.ConditionRatingBar;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleConditionViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0002*\u0004\u0018\u00010\u0001¨\u0006\u0004"}, d2 = {"toCondition", "Lcom/cccis/cccone/domainobjects/VehicleCondition;", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/ConditionRatingBar$Rating;", "toRating", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehicleConditionViewModelKt {

    /* JADX INFO: compiled from: VehicleConditionViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ConditionRatingBar.Rating.values().length];
            try {
                iArr[ConditionRatingBar.Rating.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConditionRatingBar.Rating.FAIR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConditionRatingBar.Rating.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConditionRatingBar.Rating.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConditionRatingBar.Rating.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VehicleCondition.values().length];
            try {
                iArr2[VehicleCondition.VEHICLE_CONDITION_EXCELLENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VehicleCondition.VEHICLE_CONDITION_GOOD.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VehicleCondition.VEHICLE_CONDITION_FAIR.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VehicleCondition.VEHICLE_CONDITION_POOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final VehicleCondition toCondition(ConditionRatingBar.Rating rating) {
        Intrinsics.checkNotNullParameter(rating, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[rating.ordinal()];
        if (i == 1) {
            return VehicleCondition.VEHICLE_CONDITION_POOR;
        }
        if (i == 2) {
            return VehicleCondition.VEHICLE_CONDITION_FAIR;
        }
        if (i == 3) {
            return VehicleCondition.VEHICLE_CONDITION_GOOD;
        }
        if (i == 4) {
            return VehicleCondition.VEHICLE_CONDITION_EXCELLENT;
        }
        if (i == 5) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final ConditionRatingBar.Rating toRating(VehicleCondition vehicleCondition) {
        int i = vehicleCondition == null ? -1 : WhenMappings.$EnumSwitchMapping$1[vehicleCondition.ordinal()];
        if (i == -1) {
            return ConditionRatingBar.Rating.NONE;
        }
        if (i == 1) {
            return ConditionRatingBar.Rating.EXCELLENT;
        }
        if (i == 2) {
            return ConditionRatingBar.Rating.GOOD;
        }
        if (i == 3) {
            return ConditionRatingBar.Rating.FAIR;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return ConditionRatingBar.Rating.POOR;
    }
}
