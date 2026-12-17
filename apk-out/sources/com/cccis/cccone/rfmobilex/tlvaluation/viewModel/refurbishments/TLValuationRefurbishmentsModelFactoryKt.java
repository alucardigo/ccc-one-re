package com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments;

import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbEngineType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbInteriorType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossRefurbPaintType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.vehicle.Refurb;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: TLValuationRefurbishmentsModelFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¨\u0006\u0007"}, d2 = {"toModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/TLValuationRefurbishmentModel;", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/vehicle/Refurb;", "isDefault", "", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/TLValuationRefurbishmentCategory;", "refurb", "tlvaluation"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentsModelFactoryKt {

    /* JADX INFO: compiled from: TLValuationRefurbishmentsModelFactory.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TLValuationRefurbishmentCategory.values().length];
            try {
                iArr[TLValuationRefurbishmentCategory.RebuiltTransmission.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.RebuiltEngine.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.NewTires.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.NewPaint.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.SpecialWheels.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.MaintenanceItems.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.CamperShell.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.CarpetKit.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.GrillGuard.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.SuspensionLift.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.ReconditionedInterior.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.AfterFactoryOption1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.AfterFactoryOption2.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.AfterFactoryOption3.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.AfterFactoryOption4.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.AfterFactoryOption5.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.AfterFactoryOption6.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[TLValuationRefurbishmentCategory.RestoredVehicle.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final TLValuationRefurbishmentModel toModel(Refurb refurb) {
        String string;
        Intrinsics.checkNotNullParameter(refurb, "<this>");
        TLValuationRefurbishmentCategory tLValuationRefurbishmentCategoryFromRawValue = TLValuationRefurbishmentCategory.INSTANCE.fromRawValue(refurb.getCode());
        if (tLValuationRefurbishmentCategoryFromRawValue == null) {
            tLValuationRefurbishmentCategoryFromRawValue = TLValuationRefurbishmentCategory.INSTANCE.fromDescription(refurb.getCategory());
        }
        TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory = tLValuationRefurbishmentCategoryFromRawValue;
        boolean zIsDefault = tLValuationRefurbishmentCategory != null ? isDefault(tLValuationRefurbishmentCategory, refurb) : true;
        Integer restorePrice = tLValuationRefurbishmentCategory == TLValuationRefurbishmentCategory.RestoredVehicle ? refurb.getRestorePrice() : refurb.getPurchasePrice();
        if (tLValuationRefurbishmentCategory == null || (string = tLValuationRefurbishmentCategory.getRawValue()) == null) {
            string = Uuid.INSTANCE.random().toString();
        }
        String str = string;
        TotalLossRefurbEngineType fuel = refurb.getFuel();
        TotalLossRefurbPaintType paintType = refurb.getPaintType();
        TotalLossRefurbInteriorType interiorType = refurb.getInteriorType();
        Integer mileage = refurb.getMileage();
        Integer numTires = refurb.getNumTires();
        return new TLValuationRefurbishmentModel(str, false, tLValuationRefurbishmentCategory, fuel, interiorType, paintType, restorePrice, refurb.getPurchaseDate(), refurb.getDateSet(), numTires != null ? Short.valueOf((short) numTires.intValue()) : null, mileage, refurb.getAfOption(), zIsDefault, 2, null);
    }

    public static final boolean isDefault(TLValuationRefurbishmentCategory tLValuationRefurbishmentCategory, Refurb refurb) {
        Intrinsics.checkNotNullParameter(tLValuationRefurbishmentCategory, "<this>");
        Intrinsics.checkNotNullParameter(refurb, "refurb");
        switch (WhenMappings.$EnumSwitchMapping$0[tLValuationRefurbishmentCategory.ordinal()]) {
            case 1:
                return refurb.getPurchasePrice() == null && refurb.getMileage() == null;
            case 2:
                return refurb.getPurchasePrice() == null && refurb.getMileage() == null && (refurb.getFuel() == null || refurb.getFuel() == TotalLossRefurbEngineType.FuelNone);
            case 3:
                return refurb.getPurchasePrice() == null && refurb.getNumTires() == null;
            case 4:
                return refurb.getPurchasePrice() == null && (refurb.getPaintType() == null || refurb.getPaintType() == TotalLossRefurbPaintType.None);
            case 5:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null;
            case 6:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null;
            case 7:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null;
            case 8:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null;
            case 9:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null;
            case 10:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null;
            case 11:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null && (refurb.getInteriorType() == null || refurb.getInteriorType() == TotalLossRefurbInteriorType.None);
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return refurb.getPurchasePrice() == null && refurb.getPurchaseDate() == null && refurb.getAfOption() == null;
            case 18:
                return refurb.getRestorePrice() == null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
