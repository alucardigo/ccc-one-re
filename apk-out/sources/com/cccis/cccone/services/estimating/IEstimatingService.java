package com.cccis.cccone.services.estimating;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.estimating.EstimatingWorkFileAttachment;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.TryApplyBuildSheetResult;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.VehicleOptions;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.CentralReviewRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.workfileEvent.WorkfileEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: IEstimatingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\rJ\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015H¦@¢\u0006\u0002\u0010\u000eJ,\u0010\u0016\u001a\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H¦@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001eH¦@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020!H¦@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u0004\u0018\u00010$H¦@¢\u0006\u0002\u0010\u000eJ\u001e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020,2\u0006\u0010'\u001a\u00020-H¦@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u00020\n2\u0006\u0010'\u001a\u000200H¦@¢\u0006\u0002\u00101J\u000e\u00102\u001a\u000203H¦@¢\u0006\u0002\u0010\u000eJ\u0016\u00104\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010\u0018H¦@¢\u0006\u0002\u0010\u000eJ\u0016\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u0018H¦@¢\u0006\u0002\u0010\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u00068À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/services/estimating/IEstimatingService;", "", "isSessionOpen", "", "()Z", "sessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "getSessionManager", "()Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "openSession", "", "allowNonNativeWorkfile", "handleWorkfileLockError", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSession", "", "overrideLock", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeSession", "getVehicleOptions", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "setVehicleOptions", "options", "", "", "packages", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInspectedVehicle", "vehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "(Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setVehicleInfo", "Lcom/cccis/cccone/domainobjects/Vehicle;", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "beginJumpStart", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "getDisambiguationQuestions", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "request", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "vin", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateResponse;", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyCentralReview", "Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryApplyBuildSheet", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "getWorkfileAttachments", "Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "getWorkfileEvents", "Lcom/cccis/cccone/domainobjects/workfileEvent/WorkfileEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IEstimatingService {
    Object applyCentralReview(CentralReviewRequest centralReviewRequest, Continuation<? super Unit> continuation);

    Object beginJumpStart(Continuation<? super JumpStartBeginResponse> continuation);

    Object buildEstimate(BuildEstimateRequest buildEstimateRequest, Continuation<? super BuildEstimateResponse> continuation);

    Object closeSession(Continuation<? super Unit> continuation);

    Object getDisambiguationQuestions(DisambiguationRequest disambiguationRequest, String str, Continuation<? super DisambiguationResponse> continuation);

    EstimatingSessionManager getSessionManager();

    Object getVehicleOptions(Continuation<? super VehicleOptions> continuation);

    Object getWorkfileAttachments(Continuation<? super List<EstimatingWorkFileAttachment>> continuation);

    Object getWorkfileEvents(Continuation<? super List<WorkfileEvent>> continuation);

    boolean isSessionOpen();

    Object openSession(Continuation<? super Unit> continuation);

    Object openSession(boolean z, boolean z2, Continuation<? super Unit> continuation);

    Object saveSession(boolean z, Continuation<? super Long> continuation);

    Object setInspectedVehicle(StandardVehicle standardVehicle, Continuation<? super Unit> continuation);

    Object setVehicleInfo(Vehicle vehicle, Continuation<? super Unit> continuation);

    Object setVehicleOptions(List<String> list, List<String> list2, Continuation<? super Unit> continuation);

    Object tryApplyBuildSheet(Continuation<? super TryApplyBuildSheetResult> continuation);
}
