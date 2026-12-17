package com.cccis.cccone.services.estimating;

import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.TryApplyBuildSheetResult;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.CentralReviewRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.squareup.otto.Bus;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MockEstimatingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ\u001e\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010$J,\u0010%\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010'H\u0096@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0002\u0010\u001cJ\u0016\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u00020\u00172\u0006\u0010,\u001a\u000200H\u0096@¢\u0006\u0002\u00101J\u000e\u00102\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u00103\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u00104\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0002\u0010\u001cJ\u0010\u00105\u001a\u0004\u0018\u00010\u001eH\u0096@¢\u0006\u0002\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u00066"}, d2 = {"Lcom/cccis/cccone/services/estimating/MockEstimatingService;", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "<init>", "()V", "isSessionOpen", "", "()Z", "sessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "getSessionManager", "()Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "getDisambiguationQuestions", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "request", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "vin", "", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateResponse;", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyCentralReview", "", "Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryApplyBuildSheet", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSession", "", "overrideLock", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openSession", "allowNonNativeWorkfile", "handleWorkfileLockError", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setVehicleOptions", "options", "", "packages", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVehicleOptions", "setVehicleInfo", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInspectedVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "(Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeSession", "beginJumpStart", "getWorkfileAttachments", "getWorkfileEvents", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MockEstimatingService implements IEstimatingService {
    public static final int $stable = 8;
    private final boolean isSessionOpen;
    private final EstimatingSessionManager sessionManager = new EstimatingSessionManager(new Bus());

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object beginJumpStart(Continuation continuation) {
        return null;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getVehicleOptions(Continuation continuation) {
        return null;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getWorkfileAttachments(Continuation continuation) {
        return null;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getWorkfileEvents(Continuation continuation) {
        return null;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object saveSession(boolean z, Continuation continuation) {
        return null;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    /* JADX INFO: renamed from: isSessionOpen, reason: from getter */
    public boolean getIsSessionOpen() {
        return this.isSessionOpen;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public EstimatingSessionManager getSessionManager() {
        return this.sessionManager;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getDisambiguationQuestions(DisambiguationRequest disambiguationRequest, String str, Continuation<? super DisambiguationResponse> continuation) {
        return new DisambiguationResponse(null, null, 3, null);
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object buildEstimate(BuildEstimateRequest buildEstimateRequest, Continuation<? super BuildEstimateResponse> continuation) {
        return new BuildEstimateResponse(true);
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object applyCentralReview(CentralReviewRequest centralReviewRequest, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object tryApplyBuildSheet(Continuation<? super TryApplyBuildSheetResult> continuation) {
        return new TryApplyBuildSheetResult(false, null, null, null, false, 14, null);
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object openSession(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object openSession(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object setVehicleOptions(List<String> list, List<String> list2, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object setVehicleInfo(Vehicle vehicle, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object setInspectedVehicle(StandardVehicle standardVehicle, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object closeSession(Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
