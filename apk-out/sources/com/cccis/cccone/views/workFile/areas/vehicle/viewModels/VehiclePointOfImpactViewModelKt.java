package com.cccis.cccone.views.workFile.areas.vehicle.viewModels;

import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabels;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.ClaimOfficePoiLabelsKt;
import com.cccis.cccone.views.workFile.areas.vehicle.claimOffice.PoiEntry;
import com.cccis.cccone.views.workFile.areas.vehicle.controls.PointOfImpactIndicator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehiclePointOfImpactViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\n\u001a\u0004\u0018\u00010\u000b*\u0004\u0018\u00010\u00052\b\b\u0001\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002\u001a\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u0005\u001a\n\u0010\u0011\u001a\u00020\u0005*\u00020\u0002\"\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"viewPoiList", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "[Lcom/cccis/cccone/views/workFile/areas/vehicle/controls/PointOfImpactIndicator;", "domainPoiList", "Lcom/cccis/cccone/domainobjects/PointOfImpact;", "[Lcom/cccis/cccone/domainobjects/PointOfImpact;", "stockPoiEntries", "", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/PoiEntry;", "toSelection", "Lcom/cccis/cccone/views/workFile/areas/vehicle/viewModels/PoiSelection;", "colorRes", "", "labels", "Lcom/cccis/cccone/views/workFile/areas/vehicle/claimOffice/ClaimOfficePoiLabels;", "toIndicator", "toPoi", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class VehiclePointOfImpactViewModelKt {
    private static final PointOfImpact[] domainPoiList;
    private static final List<PoiEntry> stockPoiEntries;
    private static final PointOfImpactIndicator[] viewPoiList = PointOfImpactIndicator.values();

    /* JADX INFO: compiled from: VehiclePointOfImpactViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PointOfImpact.values().length];
            try {
                iArr[PointOfImpact.POI1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointOfImpact.POI2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PointOfImpact.POI3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PointOfImpact.POI4.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PointOfImpact.POI5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PointOfImpact.POI6.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PointOfImpact.POI7.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PointOfImpact.POI8.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[PointOfImpact.POI9.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[PointOfImpact.POI10.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[PointOfImpact.POI11.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[PointOfImpact.POI12.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[PointOfImpact.POI13.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PointOfImpactIndicator.values().length];
            try {
                iArr2[PointOfImpactIndicator.FrontRight.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[PointOfImpactIndicator.PillarRight.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[PointOfImpactIndicator.SideRight.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[PointOfImpactIndicator.QPRight.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[PointOfImpactIndicator.RearRight.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[PointOfImpactIndicator.Rear.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[PointOfImpactIndicator.RearLeft.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[PointOfImpactIndicator.QPLeft.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[PointOfImpactIndicator.SideLeft.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[PointOfImpactIndicator.PillarLeft.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[PointOfImpactIndicator.FrontLeft.ordinal()] = 11;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[PointOfImpactIndicator.Front.ordinal()] = 12;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[PointOfImpactIndicator.Roof.ordinal()] = 13;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        PointOfImpact[] pointOfImpactArrValues = PointOfImpact.values();
        domainPoiList = pointOfImpactArrValues;
        ArrayList arrayList = new ArrayList(pointOfImpactArrValues.length);
        for (PointOfImpact pointOfImpact : pointOfImpactArrValues) {
            String string = pointOfImpact.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(new PoiEntry(pointOfImpact, string));
        }
        stockPoiEntries = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PoiSelection toSelection(PointOfImpact pointOfImpact, int i, ClaimOfficePoiLabels claimOfficePoiLabels) {
        if (pointOfImpact != null) {
            return pointOfImpact == PointOfImpact.POI0 ? new PoiSelection(i, "", toIndicator(pointOfImpact)) : new PoiSelection(i, ClaimOfficePoiLabelsKt.labelOf(claimOfficePoiLabels, pointOfImpact), toIndicator(pointOfImpact));
        }
        return null;
    }

    public static final PointOfImpactIndicator toIndicator(PointOfImpact pointOfImpact) {
        switch (pointOfImpact == null ? -1 : WhenMappings.$EnumSwitchMapping$0[pointOfImpact.ordinal()]) {
            case 1:
                return PointOfImpactIndicator.FrontRight;
            case 2:
                return PointOfImpactIndicator.PillarRight;
            case 3:
                return PointOfImpactIndicator.SideRight;
            case 4:
                return PointOfImpactIndicator.QPRight;
            case 5:
                return PointOfImpactIndicator.RearRight;
            case 6:
                return PointOfImpactIndicator.Rear;
            case 7:
                return PointOfImpactIndicator.RearLeft;
            case 8:
                return PointOfImpactIndicator.QPLeft;
            case 9:
                return PointOfImpactIndicator.SideLeft;
            case 10:
                return PointOfImpactIndicator.PillarLeft;
            case 11:
                return PointOfImpactIndicator.FrontLeft;
            case 12:
                return PointOfImpactIndicator.Front;
            case 13:
                return PointOfImpactIndicator.Roof;
            default:
                return null;
        }
    }

    public static final PointOfImpact toPoi(PointOfImpactIndicator pointOfImpactIndicator) {
        Intrinsics.checkNotNullParameter(pointOfImpactIndicator, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[pointOfImpactIndicator.ordinal()]) {
            case 1:
                return PointOfImpact.POI1;
            case 2:
                return PointOfImpact.POI2;
            case 3:
                return PointOfImpact.POI3;
            case 4:
                return PointOfImpact.POI4;
            case 5:
                return PointOfImpact.POI5;
            case 6:
                return PointOfImpact.POI6;
            case 7:
                return PointOfImpact.POI7;
            case 8:
                return PointOfImpact.POI8;
            case 9:
                return PointOfImpact.POI9;
            case 10:
                return PointOfImpact.POI10;
            case 11:
                return PointOfImpact.POI11;
            case 12:
                return PointOfImpact.POI12;
            case 13:
                return PointOfImpact.POI13;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
