package com.cccis.cccone.services.timecard;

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
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeCardServiceRouter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J8\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J&\u0010!\u001a\u00020\"2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%J&\u0010&\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010(J\u001e\u0010)\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,H\u0096@¢\u0006\u0002\u0010-J(\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010(J\u001e\u00100\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u00103R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u00064"}, d2 = {"Lcom/cccis/cccone/services/timecard/TimeCardServiceRouter;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "real", "mock", "isMockEnabled", "Lkotlin/Function0;", "", "<init>", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;Lkotlin/jvm/functions/Function0;)V", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "getActive", "()Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/ITimeCardService;", "getTimeCardForWorker", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetTimeCardResponse;", "workerId", "", "userId", "repairFacilityId", "dateTime", "", "(IIILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPunchCategories", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardPunchCategoryResponse;", "punchCategoryType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;", "timeCardId", "", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchCategoryType;IILjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchIn", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInResponse;", "command", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchInCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "punchOut", "", "timecardPunchId", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;", "(IJLcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchOutCommand;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRepairEligibility", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/RepairEligibilityResponse;", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchRepairOrders", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchResponse;", "request", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;", "(ILcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/ROSearchRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGeofenceSettings", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/GetGeofenceSettingsByWorkerResponse;", "getTimeCard", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/TimecardResponse;", "timecardId", "(IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TimeCardServiceRouter implements ITimeCardService {
    public static final int $stable = 8;
    private final Function0<Boolean> isMockEnabled;
    private final ITimeCardService mock;
    private final ITimeCardService real;

    public TimeCardServiceRouter(ITimeCardService real, ITimeCardService mock, Function0<Boolean> isMockEnabled) {
        Intrinsics.checkNotNullParameter(real, "real");
        Intrinsics.checkNotNullParameter(mock, "mock");
        Intrinsics.checkNotNullParameter(isMockEnabled, "isMockEnabled");
        this.real = real;
        this.mock = mock;
        this.isMockEnabled = isMockEnabled;
    }

    private final ITimeCardService getActive() {
        return this.isMockEnabled.invoke().booleanValue() ? this.mock : this.real;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getTimeCardForWorker(int i, int i2, int i3, String str, Continuation<? super GetTimeCardResponse> continuation) {
        return getActive().getTimeCardForWorker(i, i2, i3, str, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getPunchCategories(int i, PunchCategoryType punchCategoryType, int i2, int i3, Long l, Continuation<? super TimecardPunchCategoryResponse> continuation) {
        return getActive().getPunchCategories(i, punchCategoryType, i2, i3, l, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object punchIn(int i, PunchInCommand punchInCommand, Continuation<? super PunchInResponse> continuation) {
        return getActive().punchIn(i, punchInCommand, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object punchOut(int i, long j, PunchOutCommand punchOutCommand, Continuation<? super Unit> continuation) throws Exception {
        Object objPunchOut = getActive().punchOut(i, j, punchOutCommand, continuation);
        return objPunchOut == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPunchOut : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getRepairEligibility(int i, int i2, int i3, Continuation<? super RepairEligibilityResponse> continuation) {
        return getActive().getRepairEligibility(i, i2, i3, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object searchRepairOrders(int i, ROSearchRequest rOSearchRequest, Continuation<? super ROSearchResponse> continuation) {
        return getActive().searchRepairOrders(i, rOSearchRequest, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getGeofenceSettings(int i, int i2, int i3, Continuation<? super GetGeofenceSettingsByWorkerResponse> continuation) {
        return getActive().getGeofenceSettings(i, i2, i3, continuation);
    }

    @Override // com.cccis.cccone.rfmobilex.timemanagement.timecards.service.ITimeCardService
    public Object getTimeCard(int i, long j, Continuation<? super TimecardResponse> continuation) {
        return getActive().getTimeCard(i, j, continuation);
    }
}
