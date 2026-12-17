package com.cccis.cccone.rfmobilex.tlvaluation.util;

import androidx.core.app.NotificationCompat;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.GetValuationRequestStatusResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRequestStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossStatus;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationOutputReport;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationReportType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.ValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationRequest;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.VehicleValuationResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationReportService;
import com.cccis.cccone.rfmobilex.tlvaluation.service.ITLValuationService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;
import kotlinx.datetime.LocalDateTime;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: ValuationRequestStatusUpdater.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/cccis/cccone/rfmobilex/tlvaluation/util/ValuationRequestStatusUpdater;", "Lorg/koin/core/component/KoinComponent;", "<init>", "()V", "updateStatusIfValued", "Lcom/cccis/cccone/rfmobilex/tlvaluation/util/UpdateStatusIfValuedResult;", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;", "vehicleValuationRequest", "Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/service/ITLValuationService;Lcom/cccis/cccone/rfmobilex/tlvaluation/domainObjects/VehicleValuationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tlvaluation"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ValuationRequestStatusUpdater implements KoinComponent {
    public static final ValuationRequestStatusUpdater INSTANCE = new ValuationRequestStatusUpdater();

    /* JADX INFO: renamed from: com.cccis.cccone.rfmobilex.tlvaluation.util.ValuationRequestStatusUpdater$updateStatusIfValued$1, reason: invalid class name */
    /* JADX INFO: compiled from: ValuationRequestStatusUpdater.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.rfmobilex.tlvaluation.util.ValuationRequestStatusUpdater", f = "ValuationRequestStatusUpdater.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {47, 54, 57, 77}, m = "updateStatusIfValued", n = {NotificationCompat.CATEGORY_SERVICE, "vehicleValuationRequest", "updatedRequest", NotificationCompat.CATEGORY_STATUS, "reports", "vrNumber", "valuationUniqueReferenceId", NotificationCompat.CATEGORY_SERVICE, "vehicleValuationRequest", "updatedRequest", NotificationCompat.CATEGORY_STATUS, "reports", "vrNumber", "valuationUniqueReferenceId", "latestVRStatus", "reportService", NotificationCompat.CATEGORY_SERVICE, "vehicleValuationRequest", "updatedRequest", NotificationCompat.CATEGORY_STATUS, "reports", "vrNumber", "valuationUniqueReferenceId", "latestVRStatus", "reportService", NotificationCompat.CATEGORY_SERVICE, "vehicleValuationRequest", "updatedRequest", NotificationCompat.CATEGORY_STATUS, "reports", "vrNumber", "valuationUniqueReferenceId", "latestVRStatus"}, nl = {50, 55, 58, 93}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ValuationRequestStatusUpdater.this.updateStatusIfValued(null, null, this);
        }
    }

    private ValuationRequestStatusUpdater() {
    }

    @Override // org.koin.core.component.KoinComponent
    public /* bridge */ Koin getKoin() {
        return super.getKoin();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x020a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object updateStatusIfValued(ITLValuationService iTLValuationService, VehicleValuationRequest vehicleValuationRequest, Continuation<? super UpdateStatusIfValuedResult> continuation) {
        AnonymousClass1 anonymousClass1;
        TLValuationRequestStatus tLValuationRequestStatus;
        ArrayList arrayList;
        ITLValuationService iTLValuationService2;
        String str;
        VehicleValuationRequest vehicleValuationRequest2;
        String str2;
        VehicleValuationRequest vehicleValuationRequest3;
        GetValuationRequestStatusResponse getValuationRequestStatusResponse;
        VehicleValuationRequest vehicleValuationRequest4;
        TLValuationRequestStatus tLValuationRequestStatus2;
        Scope rootScope;
        ITLValuationReportService iTLValuationReportService;
        String str3;
        GetValuationRequestStatusResponse getValuationRequestStatusResponse2;
        List list;
        String str4;
        byte[] bArr;
        GetValuationRequestStatusResponse getValuationRequestStatusResponse3;
        TLValuationRequestStatus tLValuationRequestStatus3;
        VehicleValuationRequest vehicleValuationRequest5;
        VehicleValuationRequest vehicleValuationRequest6;
        ITLValuationService iTLValuationService3;
        String strDecodeToString;
        List list2;
        VehicleValuationRequest vehicleValuationRequest7;
        TLValuationRequestStatus tLValuationRequestStatus4;
        byte[] bArr2;
        String strDecodeToString2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object cachedReport = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        String str5 = null;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(cachedReport);
            tLValuationRequestStatus = vehicleValuationRequest.isSubmitted() ? TLValuationRequestStatus.Submitted : TLValuationRequestStatus.NotSubmitted;
            arrayList = new ArrayList();
            if (vehicleValuationRequest.isSubmitted() || vehicleValuationRequest.isValued()) {
                String vehValNumber = vehicleValuationRequest.getVehValNumber();
                if (vehValNumber == null) {
                    throw new IllegalStateException("VRNumber cannot be null if submitted");
                }
                String valuationUniqueReferenceId = vehicleValuationRequest.getValuationUniqueReferenceId();
                if (valuationUniqueReferenceId == null) {
                    throw new IllegalStateException("valuationUniqueReferenceId cannot be null if submitted");
                }
                anonymousClass1.L$0 = iTLValuationService;
                anonymousClass1.L$1 = vehicleValuationRequest;
                anonymousClass1.L$2 = vehicleValuationRequest;
                anonymousClass1.L$3 = tLValuationRequestStatus;
                anonymousClass1.L$4 = arrayList;
                anonymousClass1.L$5 = vehValNumber;
                anonymousClass1.L$6 = valuationUniqueReferenceId;
                anonymousClass1.label = 1;
                Object valuationRequestStatus = iTLValuationService.getValuationRequestStatus(vehValNumber, anonymousClass1);
                if (valuationRequestStatus != coroutine_suspended) {
                    iTLValuationService2 = iTLValuationService;
                    str = valuationUniqueReferenceId;
                    vehicleValuationRequest2 = vehicleValuationRequest;
                    str2 = vehValNumber;
                    cachedReport = valuationRequestStatus;
                    vehicleValuationRequest3 = vehicleValuationRequest2;
                }
                return coroutine_suspended;
            }
            vehicleValuationRequest2 = vehicleValuationRequest;
            return new UpdateStatusIfValuedResult(str5, vehicleValuationRequest2, tLValuationRequestStatus, arrayList);
        }
        if (i == 1) {
            str = (String) anonymousClass1.L$6;
            str2 = (String) anonymousClass1.L$5;
            arrayList = (List) anonymousClass1.L$4;
            tLValuationRequestStatus = (TLValuationRequestStatus) anonymousClass1.L$3;
            vehicleValuationRequest2 = (VehicleValuationRequest) anonymousClass1.L$2;
            vehicleValuationRequest3 = (VehicleValuationRequest) anonymousClass1.L$1;
            iTLValuationService2 = (ITLValuationService) anonymousClass1.L$0;
            ResultKt.throwOnFailure(cachedReport);
        } else {
            if (i == 2) {
                iTLValuationReportService = (ITLValuationReportService) anonymousClass1.L$8;
                getValuationRequestStatusResponse2 = (GetValuationRequestStatusResponse) anonymousClass1.L$7;
                str3 = (String) anonymousClass1.L$6;
                str4 = (String) anonymousClass1.L$5;
                list = (List) anonymousClass1.L$4;
                tLValuationRequestStatus2 = (TLValuationRequestStatus) anonymousClass1.L$3;
                vehicleValuationRequest2 = (VehicleValuationRequest) anonymousClass1.L$2;
                vehicleValuationRequest3 = (VehicleValuationRequest) anonymousClass1.L$1;
                iTLValuationService2 = (ITLValuationService) anonymousClass1.L$0;
                ResultKt.throwOnFailure(cachedReport);
                bArr = (byte[]) cachedReport;
                if (bArr != null && (strDecodeToString = StringsKt.decodeToString(bArr)) != null) {
                    Boxing.boxBoolean(list.add(new ValuationOutputReport(strDecodeToString, ValuationReportType.MarketValuationReport.getType())));
                }
                ValuationReportType valuationReportType = ValuationReportType.MarketValuationSummary;
                anonymousClass1.L$0 = iTLValuationService2;
                anonymousClass1.L$1 = vehicleValuationRequest3;
                anonymousClass1.L$2 = vehicleValuationRequest2;
                anonymousClass1.L$3 = tLValuationRequestStatus2;
                anonymousClass1.L$4 = list;
                anonymousClass1.L$5 = str4;
                anonymousClass1.L$6 = str3;
                anonymousClass1.L$7 = getValuationRequestStatusResponse2;
                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService);
                anonymousClass1.label = 3;
                cachedReport = iTLValuationReportService.getCachedReport(str4, valuationReportType, anonymousClass1);
                if (cachedReport != coroutine_suspended) {
                    getValuationRequestStatusResponse3 = getValuationRequestStatusResponse2;
                    str = str3;
                    str2 = str4;
                    arrayList = list;
                    tLValuationRequestStatus3 = tLValuationRequestStatus2;
                    vehicleValuationRequest5 = vehicleValuationRequest2;
                    vehicleValuationRequest6 = vehicleValuationRequest3;
                    iTLValuationService3 = iTLValuationService2;
                    bArr2 = (byte[]) cachedReport;
                    if (bArr2 != null) {
                        Boxing.boxBoolean(arrayList.add(new ValuationOutputReport(strDecodeToString2, ValuationReportType.MarketValuationSummary.getType())));
                    }
                    getValuationRequestStatusResponse = getValuationRequestStatusResponse3;
                    vehicleValuationRequest4 = vehicleValuationRequest6;
                    iTLValuationService2 = iTLValuationService3;
                    tLValuationRequestStatus = tLValuationRequestStatus3;
                    vehicleValuationRequest2 = vehicleValuationRequest5;
                    String str6 = str;
                    list2 = arrayList;
                    if (!getValuationRequestStatusResponse.isValued()) {
                    }
                    arrayList = list2;
                    str5 = str2;
                    return new UpdateStatusIfValuedResult(str5, vehicleValuationRequest2, tLValuationRequestStatus, arrayList);
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                getValuationRequestStatusResponse3 = (GetValuationRequestStatusResponse) anonymousClass1.L$7;
                str = (String) anonymousClass1.L$6;
                str2 = (String) anonymousClass1.L$5;
                arrayList = (List) anonymousClass1.L$4;
                tLValuationRequestStatus3 = (TLValuationRequestStatus) anonymousClass1.L$3;
                vehicleValuationRequest5 = (VehicleValuationRequest) anonymousClass1.L$2;
                vehicleValuationRequest6 = (VehicleValuationRequest) anonymousClass1.L$1;
                iTLValuationService3 = (ITLValuationService) anonymousClass1.L$0;
                ResultKt.throwOnFailure(cachedReport);
                z = true;
                bArr2 = (byte[]) cachedReport;
                if (bArr2 != null && (strDecodeToString2 = StringsKt.decodeToString(bArr2)) != null) {
                    Boxing.boxBoolean(arrayList.add(new ValuationOutputReport(strDecodeToString2, ValuationReportType.MarketValuationSummary.getType())));
                }
                getValuationRequestStatusResponse = getValuationRequestStatusResponse3;
                vehicleValuationRequest4 = vehicleValuationRequest6;
                iTLValuationService2 = iTLValuationService3;
                tLValuationRequestStatus = tLValuationRequestStatus3;
                vehicleValuationRequest2 = vehicleValuationRequest5;
                String str7 = str;
                list2 = arrayList;
                if (!getValuationRequestStatusResponse.isValued() && !vehicleValuationRequest4.isValued()) {
                    TLValuationRequestStatus tLValuationRequestStatus5 = TLValuationRequestStatus.Valued;
                    VehicleValuationRequest vehicleValuationRequestCopy$default = VehicleValuationRequest.copy$default(vehicleValuationRequest4, null, null, null, false, false, false, false, false, false, null, null, String.valueOf(getValuationRequestStatusResponse.getDlVrId()), getValuationRequestStatusResponse.getVehValDate(), true, 0, false, true, true, false, false, false, false, false, false, false, null, false, false, str7, 268224511, null);
                    ValuationRequest valuationRequest = new ValuationRequest(vehicleValuationRequestCopy$default, new VehicleValuationResponse(getValuationRequestStatusResponse.getCashValue(), Boxing.boxBoolean(z), getValuationRequestStatusResponse.getSalvageValue(), Boxing.boxBoolean(z), (LocalDateTime) null, Uuid.INSTANCE.random().toString(), (String) null, 16, (DefaultConstructorMarker) null), TotalLossStatus.RECEIVED, (Double) null, (Double) null, (Double) null, (Double) null, 120, (DefaultConstructorMarker) null);
                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(iTLValuationService2);
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(vehicleValuationRequest4);
                    anonymousClass1.L$2 = vehicleValuationRequestCopy$default;
                    anonymousClass1.L$3 = tLValuationRequestStatus5;
                    anonymousClass1.L$4 = list2;
                    anonymousClass1.L$5 = str2;
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(str7);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(getValuationRequestStatusResponse);
                    anonymousClass1.L$8 = null;
                    anonymousClass1.label = 4;
                    if (iTLValuationService2.setValuationData(valuationRequest, anonymousClass1) != coroutine_suspended) {
                        str5 = str2;
                        vehicleValuationRequest7 = vehicleValuationRequestCopy$default;
                        tLValuationRequestStatus4 = tLValuationRequestStatus5;
                    }
                    return coroutine_suspended;
                }
                arrayList = list2;
                str5 = str2;
                return new UpdateStatusIfValuedResult(str5, vehicleValuationRequest2, tLValuationRequestStatus, arrayList);
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str8 = (String) anonymousClass1.L$5;
            list2 = (List) anonymousClass1.L$4;
            tLValuationRequestStatus4 = (TLValuationRequestStatus) anonymousClass1.L$3;
            vehicleValuationRequest7 = (VehicleValuationRequest) anonymousClass1.L$2;
            ResultKt.throwOnFailure(cachedReport);
            str5 = str8;
        }
        arrayList = list2;
        tLValuationRequestStatus = tLValuationRequestStatus4;
        vehicleValuationRequest2 = vehicleValuationRequest7;
        return new UpdateStatusIfValuedResult(str5, vehicleValuationRequest2, tLValuationRequestStatus, arrayList);
        getValuationRequestStatusResponse = (GetValuationRequestStatusResponse) cachedReport;
        if (vehicleValuationRequest3.isValued()) {
            tLValuationRequestStatus2 = TLValuationRequestStatus.Valued;
            ValuationRequestStatusUpdater valuationRequestStatusUpdater = this;
            if (valuationRequestStatusUpdater instanceof KoinScopeComponent) {
                rootScope = ((KoinScopeComponent) valuationRequestStatusUpdater).getScope();
            } else {
                rootScope = valuationRequestStatusUpdater.getKoin().getScopeRegistry().getRootScope();
            }
            iTLValuationReportService = (ITLValuationReportService) rootScope.get(Reflection.getOrCreateKotlinClass(ITLValuationReportService.class), null, null);
            ValuationReportType valuationReportType2 = ValuationReportType.MarketValuationReport;
            anonymousClass1.L$0 = iTLValuationService2;
            anonymousClass1.L$1 = vehicleValuationRequest3;
            anonymousClass1.L$2 = vehicleValuationRequest2;
            anonymousClass1.L$3 = tLValuationRequestStatus2;
            anonymousClass1.L$4 = arrayList;
            anonymousClass1.L$5 = str2;
            anonymousClass1.L$6 = str;
            anonymousClass1.L$7 = getValuationRequestStatusResponse;
            anonymousClass1.L$8 = iTLValuationReportService;
            anonymousClass1.label = 2;
            Object cachedReport2 = iTLValuationReportService.getCachedReport(str2, valuationReportType2, anonymousClass1);
            if (cachedReport2 != coroutine_suspended) {
                String str9 = str2;
                str3 = str;
                getValuationRequestStatusResponse2 = getValuationRequestStatusResponse;
                cachedReport = cachedReport2;
                list = arrayList;
                str4 = str9;
                bArr = (byte[]) cachedReport;
                if (bArr != null) {
                    Boxing.boxBoolean(list.add(new ValuationOutputReport(strDecodeToString, ValuationReportType.MarketValuationReport.getType())));
                }
                ValuationReportType valuationReportType3 = ValuationReportType.MarketValuationSummary;
                anonymousClass1.L$0 = iTLValuationService2;
                anonymousClass1.L$1 = vehicleValuationRequest3;
                anonymousClass1.L$2 = vehicleValuationRequest2;
                anonymousClass1.L$3 = tLValuationRequestStatus2;
                anonymousClass1.L$4 = list;
                anonymousClass1.L$5 = str4;
                anonymousClass1.L$6 = str3;
                anonymousClass1.L$7 = getValuationRequestStatusResponse2;
                anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(iTLValuationReportService);
                anonymousClass1.label = 3;
                cachedReport = iTLValuationReportService.getCachedReport(str4, valuationReportType3, anonymousClass1);
                if (cachedReport != coroutine_suspended) {
                    getValuationRequestStatusResponse3 = getValuationRequestStatusResponse2;
                    str = str3;
                    str2 = str4;
                    arrayList = list;
                    tLValuationRequestStatus3 = tLValuationRequestStatus2;
                    vehicleValuationRequest5 = vehicleValuationRequest2;
                    vehicleValuationRequest6 = vehicleValuationRequest3;
                    iTLValuationService3 = iTLValuationService2;
                    bArr2 = (byte[]) cachedReport;
                    if (bArr2 != null) {
                        Boxing.boxBoolean(arrayList.add(new ValuationOutputReport(strDecodeToString2, ValuationReportType.MarketValuationSummary.getType())));
                    }
                    getValuationRequestStatusResponse = getValuationRequestStatusResponse3;
                    vehicleValuationRequest4 = vehicleValuationRequest6;
                    iTLValuationService2 = iTLValuationService3;
                    tLValuationRequestStatus = tLValuationRequestStatus3;
                    vehicleValuationRequest2 = vehicleValuationRequest5;
                    String str10 = str;
                    list2 = arrayList;
                    if (!getValuationRequestStatusResponse.isValued()) {
                    }
                    arrayList = list2;
                    str5 = str2;
                    return new UpdateStatusIfValuedResult(str5, vehicleValuationRequest2, tLValuationRequestStatus, arrayList);
                }
            }
        } else {
            z = true;
            List<ValuationOutputReport> valuationOutputReports = getValuationRequestStatusResponse.getValuationOutputReports();
            if (valuationOutputReports != null) {
                Boxing.boxBoolean(arrayList.addAll(valuationOutputReports));
            }
            vehicleValuationRequest4 = vehicleValuationRequest3;
            String str11 = str;
            list2 = arrayList;
            if (!getValuationRequestStatusResponse.isValued()) {
            }
            arrayList = list2;
            str5 = str2;
            return new UpdateStatusIfValuedResult(str5, vehicleValuationRequest2, tLValuationRequestStatus, arrayList);
        }
        return coroutine_suspended;
    }
}
