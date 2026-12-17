package com.cccis.cccone.rfmobilex.timemanagement.timecards.service;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimeCardBadRequestResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.PunchErrorReason;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TimeCardService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"openTimecardPreviousDayKeyword", "", "overnightStateFrom", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/OvernightState;", "response", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimeCardBadRequestResponse;", "classifyPunchRejection", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/PunchErrorReason;", "errorJson", "timemanagement"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeCardServiceKt {
    public static final String openTimecardPreviousDayKeyword = "has an open timecard from the previous day";

    public static final OvernightState overnightStateFrom(TimeCardBadRequestResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.anyMessage(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardServiceKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeCardServiceKt.overnightStateFrom$lambda$0((String) obj));
            }
        })) {
            return OvernightState.WithinWindow;
        }
        if (response.anyMessage(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardServiceKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeCardServiceKt.overnightStateFrom$lambda$1((String) obj));
            }
        })) {
            return OvernightState.NeedsClockOut;
        }
        return OvernightState.None;
    }

    static final boolean overnightStateFrom$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        return StringsKt.contains((CharSequence) str, (CharSequence) openTimecardPreviousDayKeyword, true) && StringsKt.contains((CharSequence) str, (CharSequence) "within", true) && StringsKt.contains((CharSequence) str, (CharSequence) "window", true);
    }

    static final boolean overnightStateFrom$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        return StringsKt.contains((CharSequence) str, (CharSequence) openTimecardPreviousDayKeyword, true) && !StringsKt.contains((CharSequence) str, (CharSequence) "window", true);
    }

    public static final PunchErrorReason classifyPunchRejection(String str) {
        TimeCardBadRequestResponse timeCardBadRequestResponseFromJson;
        if (str == null || (timeCardBadRequestResponseFromJson = TimeCardBadRequestResponse.INSTANCE.fromJson(str)) == null) {
            return PunchErrorReason.GenericError;
        }
        if (timeCardBadRequestResponseFromJson.containsError("outside allowed datetime range")) {
            return PunchErrorReason.ClockSkew;
        }
        if (timeCardBadRequestResponseFromJson.containsError("more than 1 day after")) {
            return PunchErrorReason.PunchOutTooLate;
        }
        if (timeCardBadRequestResponseFromJson.containsError("must be after")) {
            return PunchErrorReason.PunchOutBeforePunchIn;
        }
        if (timeCardBadRequestResponseFromJson.containsError("already punched out")) {
            return PunchErrorReason.AlreadyPunchedOut;
        }
        if (timeCardBadRequestResponseFromJson.anyMessage(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardServiceKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeCardServiceKt.classifyPunchRejection$lambda$0((String) obj));
            }
        })) {
            return PunchErrorReason.NotesWithoutReason;
        }
        if (timeCardBadRequestResponseFromJson.containsError("category setting")) {
            return PunchErrorReason.CategoryRequiredForPunchType;
        }
        if (timeCardBadRequestResponseFromJson.containsError("same date as timecard")) {
            return PunchErrorReason.PunchNotOnTimecardDay;
        }
        if (timeCardBadRequestResponseFromJson.containsError("timecard already exists")) {
            return PunchErrorReason.TimecardAlreadyExists;
        }
        if (timeCardBadRequestResponseFromJson.anyMessage(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardServiceKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeCardServiceKt.classifyPunchRejection$lambda$1((String) obj));
            }
        })) {
            return PunchErrorReason.OverlappingPunchOtherFacility;
        }
        if (timeCardBadRequestResponseFromJson.containsError("overlap")) {
            return PunchErrorReason.OverlappingPunch;
        }
        if (timeCardBadRequestResponseFromJson.containsError("a manager must close this punch")) {
            return PunchErrorReason.OvernightWindowExpired;
        }
        if (timeCardBadRequestResponseFromJson.containsError(openTimecardPreviousDayKeyword) || timeCardBadRequestResponseFromJson.containsError("punch out before punching in")) {
            return PunchErrorReason.OpenPunchFromPreviousDay;
        }
        if (timeCardBadRequestResponseFromJson.containsError("outside production hours")) {
            return PunchErrorReason.OutsideProductionHours;
        }
        if (timeCardBadRequestResponseFromJson.anyMessage(new Function1() { // from class: com.cccis.cccone.rfmobilex.timemanagement.timecards.service.TimeCardServiceKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TimeCardServiceKt.classifyPunchRejection$lambda$2((String) obj));
            }
        })) {
            return PunchErrorReason.WorkerOutsideGeofence;
        }
        return PunchErrorReason.GenericError;
    }

    static final boolean classifyPunchRejection$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        return StringsKt.contains((CharSequence) str, (CharSequence) "notes", true) && StringsKt.contains((CharSequence) str, (CharSequence) "reason", true);
    }

    static final boolean classifyPunchRejection$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it;
        return StringsKt.contains((CharSequence) str, (CharSequence) "overlap", true) && StringsKt.contains((CharSequence) str, (CharSequence) "repair facility", true);
    }

    static final boolean classifyPunchRejection$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains((CharSequence) it, (CharSequence) "geofence", true);
    }
}
