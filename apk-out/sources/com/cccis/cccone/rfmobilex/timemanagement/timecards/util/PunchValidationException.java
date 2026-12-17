package com.cccis.cccone.rfmobilex.timemanagement.timecards.util;

import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PunchValidationUtil.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u0004\u0018\u00010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationException;", "Lcom/cccis/cccone/xrfmobile/core/exceptions/CCCException;", "reason", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationFailureReason;", "message", "", "innerEx", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationFailureReason;Ljava/lang/String;Ljava/lang/Throwable;)V", "getReason", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationFailureReason;", "toErrorModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationErrorModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PunchValidationException extends CCCException {
    private final PunchValidationFailureReason reason;

    /* JADX INFO: compiled from: PunchValidationUtil.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PunchValidationFailureReason.values().length];
            try {
                iArr[PunchValidationFailureReason.OutOfGeofenceArea.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PunchValidationFailureReason.OutsideProductionHours.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PunchValidationFailureReason.LocationAccessError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PunchValidationFailureReason.NoProductionHoursAvailable.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PunchValidationException(PunchValidationFailureReason reason, String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(message, "message");
        this.reason = reason;
    }

    public /* synthetic */ PunchValidationException(PunchValidationFailureReason punchValidationFailureReason, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(punchValidationFailureReason, str, (i & 4) != 0 ? null : th);
    }

    public final PunchValidationFailureReason getReason() {
        return this.reason;
    }

    public final PunchValidationErrorModel toErrorModel() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.reason.ordinal()];
        if (i == 1) {
            return new PunchValidationErrorModel("OUTSIDE GEOFENCE", "Move into the approved work area to punch.", "REFRESH", this.reason);
        }
        if (i == 2) {
            return new PunchValidationErrorModel("OUTSIDE WORK HOURS", "Punching is unavailable at this time.", "OK", this.reason);
        }
        if (i == 3) {
            return new PunchValidationErrorModel("LOCATION DISABLED", "Turn on Location Access in device settings to punch.", "SETUP LOCATION ACCESS", this.reason);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return new PunchValidationErrorModel("NO PRODUCTION HOURS", "Production hours are not configured for shop location.", "OK", this.reason);
    }
}
