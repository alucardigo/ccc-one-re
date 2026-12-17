package com.cccis.cccone.rfmobilex.timemanagement.timecards.service;

import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetGeofenceSettingsByWorkerResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.GetTimeCardResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchCategoryType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchInResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchOutCommand;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchRequest;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.ROSearchResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.RepairEligibilityResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardPunchCategoryResponse;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.TimecardResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ITimeCardService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ:\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u001aH¦@¢\u0006\u0002\u0010\u001bJ&\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H¦@¢\u0006\u0002\u0010#J(\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u001eJ\u001e\u0010&\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010)¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "", "getTimeCardForWorker", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "workerId", "", "userId", "repairFacilityId", "dateTime", "", "(IIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPunchCategories", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategoryResponse;", "punchCategoryType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;", "timeCardId", "", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;IILjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "command", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchOut", "", "timecardPunchId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "(IJLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRepairEligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchRepairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResponse;", "request", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "getTimeCard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timecardId", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITimeCardService {
    Object getGeofenceSettings(int i, int i2, int i3, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) throws Exception;

    Object getPunchCategories(int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, Continuation<? super TimecardPunchCategoryResponse> continuation) throws Exception;

    Object getRepairEligibility(int i, int i2, int i3, Continuation<? super RepairEligibilityResponse> continuation) throws Exception;

    Object getTimeCard(int i, long j, Continuation<? super TimecardResponse> continuation) throws Exception;

    Object getTimeCardForWorker(int i, int i2, int i3, String str, Continuation<? super GetTimeCardResponse> continuation) throws Exception;

    Object punchIn(int i, PunchInCommand punchInCommand, Continuation<? super PunchInResponse> continuation) throws Exception;

    Object punchOut(int i, long j, PunchOutCommand punchOutCommand, Continuation<? super Unit> continuation) throws Exception;

    Object searchRepairOrders(int i, ROSearchRequest rOSearchRequest, Continuation<? super ROSearchResponse> continuation) throws Exception;

    /* JADX INFO: compiled from: ITimeCardService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getPunchCategories$default(ITimeCardService iTimeCardService, int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, Continuation continuation, int i4, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPunchCategories");
        }
        if ((i4 & 16) != 0) {
            l = null;
        }
        return iTimeCardService.getPunchCategories(i, punchCategoryType, i2, i3, l, continuation);
    }
}
