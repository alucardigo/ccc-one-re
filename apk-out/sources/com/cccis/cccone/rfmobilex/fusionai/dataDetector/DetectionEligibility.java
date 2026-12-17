package com.cccis.cccone.rfmobilex.fusionai.dataDetector;

import com.cccis.cccone.domainObjects.rfcloud.vehicle.Vehicle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DetectionEligibility.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectionEligibility;", "", "<init>", "()V", "isEligible", "", "kind", "Lcom/cccis/cccone/rfmobilex/fusionai/dataDetector/DetectorKind;", "vehicle", "Lcom/cccis/cccone/domainObjects/rfcloud/vehicle/Vehicle;", "fusionai"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DetectionEligibility {
    public static final DetectionEligibility INSTANCE = new DetectionEligibility();

    /* JADX INFO: compiled from: DetectionEligibility.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetectorKind.values().length];
            try {
                iArr[DetectorKind.ODOMETER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetectorKind.LICENSE_PLATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetectorKind.FUEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DetectionEligibility() {
    }

    public final boolean isEligible(DetectorKind kind, Vehicle vehicle) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i == 1) {
            return (vehicle != null ? vehicle.getMileageIn() : null) == null;
        }
        if (i == 2) {
            CharSequence charSequence = (CharSequence) (vehicle != null ? vehicle.getLicensePlateNumber() : null);
            return charSequence == null || StringsKt.isBlank(charSequence);
        }
        if (i == 3) {
            return (vehicle != null ? vehicle.getFuelLevel() : null) == null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
