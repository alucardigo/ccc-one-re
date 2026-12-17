package com.cccis.cccone.services.estimating;

import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.PaddleTextPredictor;
import com.cccis.cccone.app.error.ErrorAnalyticsLabelKt;
import com.cccis.cccone.app.net.CCCHttpException;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.PointOfImpact;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.estimating.EstimatingWorkFileAttachment;
import com.cccis.cccone.p002domainobjects.estimating.SaveWorkfileResponse;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.TryApplyBuildSheetResult;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.UpdateSelectedVehicle;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.UpdateVehicleInformation;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.VehicleDamageInfo;
import com.cccis.cccone.p002domainobjects.estimating.vehicle.VehicleOptions;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.BuildEstimateResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.CentralReviewRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationRequest;
import com.cccis.cccone.p002domainobjects.jumpstart.DisambiguationResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.JumpStartBeginResponse;
import com.cccis.cccone.p002domainobjects.jumpstart.UniversalKeyOperation;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.vehicleOption.SaveVehicleOptionsRequest;
import com.cccis.cccone.p002domainobjects.workfileEvent.WorkfileEvent;
import com.cccis.cccone.services.jumpstart.JumpStartApi;
import com.cccis.cccone.views.workFile.common.IWorkfileLockPrompt;
import com.cccis.cccone.views.workFile.common.IWorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.common.WorkfileLockResult;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.system.Guid;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: EstimatingService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\u000e\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\u001e\u0010%\u001a\u00020&2\u0006\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020!H\u0096@¢\u0006\u0002\u0010*JD\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!H\u0082@¢\u0006\u0002\u00102J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0082@¢\u0006\u0002\u00107J\u0018\u00108\u001a\u0004\u0018\u00010-2\u0006\u00101\u001a\u00020!H\u0096@¢\u0006\u0002\u00109J$\u0010:\u001a\u0004\u0018\u00010-2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!H\u0082@¢\u0006\u0002\u0010*J\u000e\u0010;\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\u0010\u0010<\u001a\u0004\u0018\u00010=H\u0096@¢\u0006\u0002\u0010'J,\u0010>\u001a\u00020&2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u001d0@2\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010@H\u0096@¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020EH\u0096@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020&2\u0006\u0010D\u001a\u00020HH\u0096@¢\u0006\u0002\u0010IJ\u000e\u0010J\u001a\u00020KH\u0096@¢\u0006\u0002\u0010'J\u001e\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010QJ\u0016\u0010R\u001a\u00020S2\u0006\u0010N\u001a\u00020TH\u0096@¢\u0006\u0002\u0010UJ\u0016\u0010V\u001a\u00020&2\u0006\u0010N\u001a\u00020WH\u0096@¢\u0006\u0002\u0010XJ\u000e\u0010Y\u001a\u00020ZH\u0096@¢\u0006\u0002\u0010'J\u0014\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0@H\u0096@¢\u0006\u0002\u0010'J\u0014\u0010]\u001a\b\u0012\u0004\u0012\u00020^0@H\u0096@¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"¨\u0006_"}, d2 = {"Lcom/cccis/cccone/services/estimating/EstimatingService;", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "sessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;", "<init>", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;)V", "getSessionManager", "()Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "confinedDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "estimatingApi", "Lcom/cccis/cccone/services/estimating/EstimatingApi;", "jumpStartApi", "Lcom/cccis/cccone/services/jumpstart/JumpStartApi;", "buildSheetApi", "Lcom/cccis/cccone/services/estimating/BuildSheetApi;", "isClosingSession", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sessionId", "", "getSessionId", "()Ljava/lang/String;", "isSessionOpen", "", "()Z", "workfileIdString", "workfileIdMessage", "openSession", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allowNonNativeWorkfile", "handleWorkfileLockError", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openSessionInternal", "userId", "", "repairerId", "", "repairFacilityId", "overrideLock", "(JIIZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promptForWorkfileLock", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockResult;", "lockError", "Lcom/cccis/cccone/services/estimating/EaaSWorkfileLockedError;", "(Lcom/cccis/cccone/services/estimating/EaaSWorkfileLockedError;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSession", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveSessionInternal", "closeSession", "getVehicleOptions", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "setVehicleOptions", "options", "", "packages", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setInspectedVehicle", "vehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "(Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setVehicleInfo", "Lcom/cccis/cccone/domainobjects/Vehicle;", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "beginJumpStart", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "getDisambiguationQuestions", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "request", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;", "vin", "(Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationRequest;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildEstimate", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateResponse;", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyCentralReview", "Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;", "(Lcom/cccis/cccone/domainobjects/jumpstart/CentralReviewRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryApplyBuildSheet", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "getWorkfileAttachments", "Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "getWorkfileEvents", "Lcom/cccis/cccone/domainobjects/workfileEvent/WorkfileEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EstimatingService implements IEstimatingService {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final BuildSheetApi buildSheetApi;
    private final CoroutineDispatcher confinedDispatcher;
    private final EstimatingApi estimatingApi;
    private AtomicBoolean isClosingSession;
    private final JumpStartApi jumpStartApi;
    private final EstimatingSessionManager sessionManager;
    private final WorkFile workfile;
    private final IWorkfileLockPromptProvider workfileLockPromptProvider;

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$openSessionInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService", f = "EstimatingService.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {111, 132, 134}, m = "openSessionInternal", n = {"createSessionRequest", "userId", "repairerId", "repairFacilityId", "overrideLock", "allowNonNativeWorkfile", "handleWorkfileLockError", "createSessionRequest", "ex", "eaasError", "workfileLockError", "userId", "repairerId", "repairFacilityId", "overrideLock", "allowNonNativeWorkfile", "handleWorkfileLockError", "createSessionRequest", "ex", "eaasError", "workfileLockError", "userId", "repairerId", "repairFacilityId", "overrideLock", "allowNonNativeWorkfile", "handleWorkfileLockError"}, nl = {110, 133, 143}, s = {"L$0", "J$0", "I$0", "I$1", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1", "Z$0", "Z$1", "Z$2", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1", "Z$0", "Z$1", "Z$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        boolean Z$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EstimatingService.this.openSessionInternal(0L, 0, 0, false, false, false, this);
        }
    }

    public EstimatingService(WorkFile workfile, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, IAnalyticsService analyticsService, EstimatingSessionManager sessionManager, IWorkfileLockPromptProvider workfileLockPromptProvider) {
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        this.workfile = workfile;
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.sessionManager = sessionManager;
        this.workfileLockPromptProvider = workfileLockPromptProvider;
        this.confinedDispatcher = Dispatchers.getDefault().limitedParallelism(1, "EaaSDispatcher");
        this.estimatingApi = estimatingApiProvider.provideEstimatingApi();
        this.jumpStartApi = estimatingApiProvider.provideJumpStartApi();
        this.buildSheetApi = estimatingApiProvider.provideBuildSheetApi();
        this.isClosingSession = new AtomicBoolean(false);
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public EstimatingSessionManager getSessionManager() {
        return this.sessionManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSessionId() {
        EstimatingSessionManager sessionManager = getSessionManager();
        Long id = this.workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        return sessionManager.getSessionID(id.longValue());
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    /* JADX INFO: renamed from: isSessionOpen */
    public boolean getIsSessionOpen() {
        EstimatingSessionManager sessionManager = getSessionManager();
        Long id = this.workfile.id;
        Intrinsics.checkNotNullExpressionValue(id, "id");
        return sessionManager.isSessionOpened(id.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String workfileIdString() {
        return "WF=" + this.workfile.id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String workfileIdMessage() {
        return ServerSentEventKt.SPACE + workfileIdString();
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object openSession(Continuation<? super Unit> continuation) {
        Object objOpenSessionInternal$default = openSessionInternal$default(this, this.appViewModel.getUserId(), this.appViewModel.getRepairer().id, this.appViewModel.requireSelectedRepairFacility().id, false, false, false, continuation, 56, null);
        return objOpenSessionInternal$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOpenSessionInternal$default : Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object openSession(boolean z, boolean z2, Continuation<? super Unit> continuation) {
        Object objOpenSessionInternal$default = openSessionInternal$default(this, this.appViewModel.getUserId(), this.appViewModel.getRepairer().id, this.appViewModel.requireSelectedRepairFacility().id, false, z, z2, continuation, 8, null);
        return objOpenSessionInternal$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOpenSessionInternal$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:78:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x022d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0231  */
    /* JADX WARN: Code duplicated, block: B:95:0x0237  */
    /* JADX WARN: Code duplicated, block: B:97:0x023d A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x022a, code lost:
    
        if (openSessionInternal(r9, r6, r5, true, r7, false, r8) == r11) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object openSessionInternal(long r29, int r31, int r32, boolean r33, boolean r34, boolean r35, kotlin.coroutines.Continuation<? super kotlin.Unit> r36) throws com.cccis.cccone.services.estimating.EaaSError, com.cccis.framework.core.common.exceptions.CCCBusinessLogicException {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.estimating.EstimatingService.openSessionInternal(long, int, int, boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object openSessionInternal$default(EstimatingService estimatingService, long j, int i, int i2, boolean z, boolean z2, boolean z3, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        if ((i3 & 32) != 0) {
            z3 = true;
        }
        return estimatingService.openSessionInternal(j, i, i2, z, z2, z3, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$promptForWorkfileLock$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$promptForWorkfileLock$2", f = "EstimatingService.kt", i = {0}, l = {Token.LETEXPR}, m = "invokeSuspend", n = {"prompt"}, nl = {-1}, s = {"L$0"}, v = 2)
    static final class C09782 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WorkfileLockResult>, Object> {
        final /* synthetic */ EaaSWorkfileLockedError $lockError;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09782(EaaSWorkfileLockedError eaaSWorkfileLockedError, Continuation<? super C09782> continuation) {
            super(2, continuation);
            this.$lockError = eaaSWorkfileLockedError;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09782(this.$lockError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WorkfileLockResult> continuation) {
            return ((C09782) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSWorkfileLockedError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            try {
                IWorkfileLockPrompt iWorkfileLockPrompt = EstimatingService.this.workfileLockPromptProvider.get();
                this.L$0 = SpillingKt.nullOutSpilledVariable(iWorkfileLockPrompt);
                this.label = 1;
                Object objShow = iWorkfileLockPrompt.show(this.$lockError.getLockInfo(), this);
                return objShow == coroutine_suspended ? coroutine_suspended : objShow;
            } catch (Exception e) {
                Tracer.traceWarning("Unable to present the workfile lock prompt " + EstimatingService.this.workfileIdMessage() + ": " + e.getMessage(), new Object[0]);
                throw this.$lockError;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object promptForWorkfileLock(EaaSWorkfileLockedError eaaSWorkfileLockedError, Continuation<? super WorkfileLockResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C09782(eaaSWorkfileLockedError, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$saveSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$saveSession$2", f = "EstimatingService.kt", i = {}, l = {Token.METHOD}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class C09792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ boolean $overrideLock;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09792(boolean z, Continuation<? super C09792> continuation) {
            super(2, continuation);
            this.$overrideLock = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09792(this.$overrideLock, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((C09792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            EstimatingService estimatingService = EstimatingService.this;
            boolean z = this.$overrideLock;
            this.label = 1;
            Object objSaveSessionInternal = estimatingService.saveSessionInternal(z, !z, this);
            return objSaveSessionInternal == coroutine_suspended ? coroutine_suspended : objSaveSessionInternal;
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object saveSession(boolean z, Continuation<? super Long> continuation) {
        return BuildersKt.withContext(this.confinedDispatcher, new C09792(z, null), continuation);
    }

    static /* synthetic */ Object saveSessionInternal$default(EstimatingService estimatingService, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return estimatingService.saveSessionInternal(z, z2, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$saveSessionInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$saveSessionInternal$2", f = "EstimatingService.kt", i = {1, 1, 1, 2, 2, 2}, l = {184, 198, 201}, m = "invokeSuspend", n = {"ex", "eaasError", "workfileLockError", "ex", "eaasError", "workfileLockError"}, nl = {ModuleDescriptor.MODULE_VERSION, 199, ComposerKt.referenceKey}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class C09802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ boolean $handleWorkfileLockError;
        final /* synthetic */ boolean $overrideLock;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09802(boolean z, boolean z2, Continuation<? super C09802> continuation) {
            super(2, continuation);
            this.$overrideLock = z;
            this.$handleWorkfileLockError = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09802(this.$overrideLock, this.$handleWorkfileLockError, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((C09802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSError {
            Object objPromptForWorkfileLock;
            Exception exc;
            EaaSWorkfileLockedError eaaSWorkfileLockedError;
            EaaSError eaaSError;
            Object objSaveSession$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() != null) {
                        EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                        String sessionId = EstimatingService.this.getSessionId();
                        Intrinsics.checkNotNull(sessionId);
                        String strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        this.label = 1;
                        objSaveSession$default = EstimatingApi.saveSession$default(estimatingApi, 0, sessionId, strNewGuid, this.$overrideLock, this, 1, null);
                        if (objSaveSession$default == coroutine_suspended) {
                        }
                    } else {
                        throw new EaaSSessionClosedError("Attempting to save estimating service session without a sessionId " + EstimatingService.this.workfileIdString() + ".  IsSessionOpen = " + EstimatingService.this.getIsSessionOpen(), new CCCBusinessLogicException("sessionId is null", null, 0, 6, null));
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        eaaSWorkfileLockedError = (EaaSWorkfileLockedError) this.L$2;
                        eaaSError = (EaaSError) this.L$1;
                        Exception exc2 = (Exception) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        exc = exc2;
                        objPromptForWorkfileLock = obj;
                        WorkfileLockResult workfileLockResult = (WorkfileLockResult) objPromptForWorkfileLock;
                        if (workfileLockResult instanceof WorkfileLockResult.Override) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(exc);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(eaaSError);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(eaaSWorkfileLockedError);
                            this.label = 3;
                            Object objSaveSessionInternal = EstimatingService.this.saveSessionInternal(true, false, this);
                            return objSaveSessionInternal == coroutine_suspended ? coroutine_suspended : objSaveSessionInternal;
                        }
                        if (!(workfileLockResult instanceof WorkfileLockResult.Discard)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        throw new CancellationException();
                    }
                    ResultKt.throwOnFailure(obj);
                    objSaveSession$default = obj;
                }
                return Boxing.boxLong(((SaveWorkfileResponse) objSaveSession$default).getWorkfileId());
            } catch (CancellationException unused) {
                Tracer.traceInfo("Saving estimate session was cancelled", new Object[0]);
                return null;
            } catch (Exception e) {
                EaaSError eaaSErrorCreateError = EaaSErrorFactory.INSTANCE.createError("Unable to save estimating service session changes to workfile " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), this.$overrideLock);
                EaaSWorkfileLockedError eaaSWorkfileLockedError2 = eaaSErrorCreateError instanceof EaaSWorkfileLockedError ? (EaaSWorkfileLockedError) eaaSErrorCreateError : null;
                if (this.$handleWorkfileLockError && eaaSWorkfileLockedError2 != null) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(eaaSErrorCreateError);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(eaaSWorkfileLockedError2);
                    this.label = 2;
                    objPromptForWorkfileLock = EstimatingService.this.promptForWorkfileLock(eaaSWorkfileLockedError2, this);
                    if (objPromptForWorkfileLock != coroutine_suspended) {
                        exc = e;
                        eaaSWorkfileLockedError = eaaSWorkfileLockedError2;
                        eaaSError = eaaSErrorCreateError;
                    }
                } else {
                    if (eaaSWorkfileLockedError2 != null && this.$overrideLock) {
                        EstimatingService.this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LOCKED_DIALOG, "Override Failed");
                        throw eaaSErrorCreateError;
                    }
                    throw eaaSErrorCreateError;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveSessionInternal(boolean z, boolean z2, Continuation<? super Long> continuation) {
        return BuildersKt.withContext(this.confinedDispatcher, new C09802(z, z2, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$closeSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$closeSession$2", f = "EstimatingService.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, nl = {242}, s = {}, v = 2)
    static final class C09732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09732(Continuation<? super C09732> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09732(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09732) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSCloseSessionError {
            String strMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (!EstimatingService.this.isClosingSession.get()) {
                            if (EstimatingService.this.getSessionId() != null) {
                                EstimatingService.this.isClosingSession.set(true);
                                Tracer.traceInfo("Attempting to close estimating session...", new Object[0]);
                                EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                                String sessionId = EstimatingService.this.getSessionId();
                                Intrinsics.checkNotNull(sessionId);
                                this.label = 1;
                                obj = EstimatingApi.closeSession$default(estimatingApi, 0, sessionId, this, 1, null);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                throw new EaaSCloseSessionError("Attempting to close estimating service session without a sessionId " + EstimatingService.this.workfileIdString(), new CCCBusinessLogicException("sessionId is null, IsSessionOpen = " + EstimatingService.this.getIsSessionOpen(), null, 0, 6, null));
                            }
                        } else {
                            Tracer.traceWarning("Attempt to close estimating session not allowed.  There already is a close session attempt in progress.", new Object[0]);
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Response response = (Response) obj;
                    EstimatingSessionManager sessionManager = EstimatingService.this.getSessionManager();
                    Long id = EstimatingService.this.workfile.id;
                    Intrinsics.checkNotNullExpressionValue(id, "id");
                    sessionManager.onSessionClosed(id.longValue());
                    if (response.isSuccessful()) {
                        Tracer.traceInfo("Successfully closed session", new Object[0]);
                        EstimatingService.this.isClosingSession.set(false);
                        return Unit.INSTANCE;
                    }
                    int iCode = response.code();
                    ResponseBody responseBodyErrorBody = response.errorBody();
                    if (responseBodyErrorBody == null || (strMessage = responseBodyErrorBody.string()) == null) {
                        strMessage = response.message();
                    }
                    String str = strMessage;
                    Intrinsics.checkNotNull(str);
                    throw new CCCHttpException(iCode, str, null, 4, null);
                } catch (Exception e) {
                    if (!ExceptionUtilExtensions.INSTANCE.isCancellationError(e)) {
                        throw new EaaSCloseSessionError("Unable to close estimating service session " + EstimatingService.this.workfileIdString(), e);
                    }
                    Tracer.traceInfo("EstimatingService::closeSession was cancelled", new Object[0]);
                }
            } catch (Throwable th) {
                EstimatingService.this.isClosingSession.set(false);
                throw th;
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object closeSession(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.confinedDispatcher, new C09732(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$getVehicleOptions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/VehicleOptions;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$getVehicleOptions$2", f = "EstimatingService.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, nl = {272}, s = {}, v = 2)
    static final class C09752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VehicleOptions>, Object> {
        int label;

        C09752(Continuation<? super C09752> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09752(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VehicleOptions> continuation) {
            return ((C09752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSError, CCCBusinessLogicException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() != null) {
                        EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                        String sessionId = EstimatingService.this.getSessionId();
                        Intrinsics.checkNotNull(sessionId);
                        String strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        this.label = 1;
                        obj = EstimatingApi.getVehicleOptions$default(estimatingApi, 0, sessionId, strNewGuid, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new CCCBusinessLogicException("Attempting to get vehicle options without a sessionId " + EstimatingService.this.workfileIdString(), null, 0, 6, null);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    throw new CCCHttpException(response.code(), response.message() + EstimatingService.this.workfileIdMessage(), null, 4, null);
                }
                Tracer.traceInfo("Get vehicle options success", new Object[0]);
                return response.body();
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Failed to get vehicle options", e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getVehicleOptions(Continuation<? super VehicleOptions> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09752(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$setVehicleOptions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$setVehicleOptions$2", f = "EstimatingService.kt", i = {0}, l = {294}, m = "invokeSuspend", n = {"request"}, nl = {300}, s = {"L$0"}, v = 2)
    static final class C09832 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $options;
        final /* synthetic */ List<String> $packages;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09832(List<String> list, List<String> list2, Continuation<? super C09832> continuation) {
            super(2, continuation);
            this.$options = list;
            this.$packages = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09832(this.$options, this.$packages, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09832) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VehicleOptionError, CCCBusinessLogicException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() == null) {
                        throw new CCCBusinessLogicException("Attempting to save vehicle options without a sessionId " + EstimatingService.this.workfileIdString(), null, 0, 6, null);
                    }
                    SaveVehicleOptionsRequest saveVehicleOptionsRequest = new SaveVehicleOptionsRequest(this.$options, this.$packages);
                    EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    String strNewGuid = Guid.newGuid();
                    Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(saveVehicleOptionsRequest);
                    this.label = 1;
                    obj = EstimatingApi.saveOptions$default(estimatingApi, 0, sessionId, strNewGuid, saveVehicleOptionsRequest, this, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    throw new CCCHttpException(response.code(), response.message() + EstimatingService.this.workfileIdMessage(), null, 4, null);
                }
                Tracer.traceInfo("Saved options success", new Object[0]);
                return Unit.INSTANCE;
            } catch (Exception e) {
                throw new VehicleOptionError(IEstimatingServiceKt.UNABLE_TO_SAVE_OPTIONS_MESSAGE + EstimatingService.this.workfileIdMessage(), e);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object setVehicleOptions(List<String> list, List<String> list2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09832(list, list2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$setInspectedVehicle$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$setInspectedVehicle$2", f = "EstimatingService.kt", i = {0}, l = {337}, m = "invokeSuspend", n = {"request"}, nl = {343}, s = {"L$0"}, v = 2)
    static final class C09812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StandardVehicle $vehicle;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09812(StandardVehicle standardVehicle, Continuation<? super C09812> continuation) {
            super(2, continuation);
            this.$vehicle = standardVehicle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09812(this.$vehicle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSError, CCCBusinessLogicException {
            Object inspectedVehicle$default;
            String strMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() == null) {
                        throw new CCCBusinessLogicException("Attempting to set inspected vehicle without a sessionId " + EstimatingService.this.workfileIdString(), null, 0, 6, null);
                    }
                    String standardVehicleId = this.$vehicle.getStandardVehicleId();
                    Intrinsics.checkNotNull(standardVehicleId);
                    String typeCode = this.$vehicle.getTypeCode();
                    Intrinsics.checkNotNull(typeCode);
                    Integer year = this.$vehicle.getYear();
                    Intrinsics.checkNotNull(year);
                    String makeCode = this.$vehicle.getMakeCode();
                    Intrinsics.checkNotNull(makeCode);
                    String makeName = this.$vehicle.getMakeName();
                    Intrinsics.checkNotNull(makeName);
                    String modelName = this.$vehicle.getModelName();
                    Intrinsics.checkNotNull(modelName);
                    String modelNumber = this.$vehicle.getModelNumber();
                    String modelCode = this.$vehicle.getModelCode();
                    Intrinsics.checkNotNull(modelCode);
                    String bodyStyleCode = this.$vehicle.getBodyStyleCode();
                    Intrinsics.checkNotNull(bodyStyleCode);
                    String bodyStyleName = this.$vehicle.getBodyStyleName();
                    Intrinsics.checkNotNull(bodyStyleName);
                    String engineCode = this.$vehicle.getEngineCode();
                    Intrinsics.checkNotNull(engineCode);
                    String engineName = this.$vehicle.getEngineName();
                    Intrinsics.checkNotNull(engineName);
                    String optionGroupCode = this.$vehicle.getOptionGroupCode();
                    Intrinsics.checkNotNull(optionGroupCode);
                    UpdateSelectedVehicle updateSelectedVehicle = new UpdateSelectedVehicle(null, standardVehicleId, typeCode, year, makeCode, makeName, modelName, modelNumber, modelCode, bodyStyleCode, bodyStyleName, engineCode, engineName, optionGroupCode, this.$vehicle.getRegionCode(), this.$vehicle.getMotorChapterId(), this.$vehicle.getMotorSubId(), 1, null);
                    EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    String strNewGuid = Guid.newGuid();
                    Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(updateSelectedVehicle);
                    this.label = 1;
                    inspectedVehicle$default = EstimatingApi.setInspectedVehicle$default(estimatingApi, 0, sessionId, strNewGuid, updateSelectedVehicle, this, 1, null);
                    if (inspectedVehicle$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    inspectedVehicle$default = obj;
                }
                Response response = (Response) inspectedVehicle$default;
                if (response.isSuccessful()) {
                    Tracer.traceInfo("Set inspected vehicle success", new Object[0]);
                    return Unit.INSTANCE;
                }
                int iCode = response.code();
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody == null || (strMessage = responseBodyErrorBody.string()) == null) {
                    strMessage = response.message();
                }
                Intrinsics.checkNotNull(strMessage);
                throw new CCCHttpException(iCode, strMessage, null, 4, null);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Unable to set inspected vehicle to workfile " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object setInspectedVehicle(StandardVehicle standardVehicle, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09812(standardVehicle, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$setVehicleInfo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$setVehicleInfo$2", f = "EstimatingService.kt", i = {0, 0}, l = {392}, m = "invokeSuspend", n = {"damageInfo", "request"}, nl = {398}, s = {"L$0", "L$1"}, v = 2)
    static final class C09822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Vehicle $vehicle;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09822(Vehicle vehicle, Continuation<? super C09822> continuation) {
            super(2, continuation);
            this.$vehicle = vehicle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09822(this.$vehicle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSError, CCCBusinessLogicException {
            Object vehicleInfo$default;
            String strMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() == null) {
                        throw new CCCBusinessLogicException("Attempting to set vehicle info without a sessionId " + EstimatingService.this.workfileIdString(), null, 0, 6, null);
                    }
                    String str = Intrinsics.areEqual(this.$vehicle.isDrivable, Boxing.boxBoolean(true)) ? "Yes" : "No";
                    String strValueOf = this.$vehicle.condition != null ? String.valueOf(this.$vehicle.condition) : Strings.UNKNOWN_STRING;
                    PointOfImpact pointOfImpact = this.$vehicle.primaryPOI;
                    String strName = pointOfImpact != null ? pointOfImpact.name() : null;
                    PointOfImpact pointOfImpact2 = this.$vehicle.secondaryPOI;
                    VehicleDamageInfo vehicleDamageInfo = new VehicleDamageInfo(str, strName, pointOfImpact2 != null ? pointOfImpact2.name() : null, strValueOf, this.$vehicle.impactNote, this.$vehicle.unrelatedPriorDamageNote);
                    UpdateVehicleInformation updateVehicleInformation = new UpdateVehicleInformation(this.$vehicle.exteriorColor, this.$vehicle.trimCode, this.$vehicle.fuelLevel, this.$vehicle.interiorColor, this.$vehicle.paintCode, this.$vehicle.licensePlateNumber, DateTimeUtil.convertToString(this.$vehicle.licensePlateExpirationDate, "yyyy-MM-dd'T'HH:mm:ss'Z'"), this.$vehicle.mileageIn, null, DateTimeUtil.convertToString(this.$vehicle.productionDate, "yyyy-MM-dd'T'HH:mm:ss'Z'"), this.$vehicle.licensePlateStateCode, vehicleDamageInfo, this.$vehicle.vin, null, false, false, 57600, null);
                    EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    String strNewGuid = Guid.newGuid();
                    Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(vehicleDamageInfo);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(updateVehicleInformation);
                    this.label = 1;
                    vehicleInfo$default = EstimatingApi.setVehicleInfo$default(estimatingApi, 0, sessionId, strNewGuid, updateVehicleInformation, this, 1, null);
                    if (vehicleInfo$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    vehicleInfo$default = obj;
                }
                Response response = (Response) vehicleInfo$default;
                if (response.isSuccessful()) {
                    Tracer.traceInfo("Set vehicle information success", new Object[0]);
                    return Unit.INSTANCE;
                }
                int iCode = response.code();
                ResponseBody responseBodyErrorBody = response.errorBody();
                if (responseBodyErrorBody == null || (strMessage = responseBodyErrorBody.string()) == null) {
                    strMessage = response.message();
                }
                String str2 = strMessage;
                Intrinsics.checkNotNull(str2);
                throw new CCCHttpException(iCode, str2, null, 4, null);
            } catch (CancellationException unused) {
                Tracer.traceInfo("User cancelled the set vehicle info network call", new Object[0]);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Unable to set vehicle information to workfile " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object setVehicleInfo(Vehicle vehicle, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C09822(vehicle, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$beginJumpStart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/jumpstart/JumpStartBeginResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$beginJumpStart$2", f = "EstimatingService.kt", i = {}, l = {426}, m = "invokeSuspend", n = {}, nl = {427}, s = {}, v = 2)
    static final class C09712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JumpStartBeginResponse>, Object> {
        int label;

        C09712(Continuation<? super C09712> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09712(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JumpStartBeginResponse> continuation) {
            return ((C09712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                if (EstimatingService.this.getSessionId() != null) {
                    JumpStartApi jumpStartApi = EstimatingService.this.jumpStartApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    this.label = 1;
                    Object objBeginJumpstart$default = JumpStartApi.beginJumpstart$default(jumpStartApi, 0, sessionId, this, 1, null);
                    return objBeginJumpstart$default == coroutine_suspended ? coroutine_suspended : objBeginJumpstart$default;
                }
                throw new EaaSError("Attempting to begin jump start without a sessionId " + EstimatingService.this.workfileIdString(), null, null, 6, null);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Failed to begin jumpstart " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object beginJumpStart(Continuation<? super JumpStartBeginResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09712(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$getDisambiguationQuestions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/jumpstart/DisambiguationResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$getDisambiguationQuestions$2", f = "EstimatingService.kt", i = {}, l = {PaddleTextPredictor.VOCAB_SIZE}, m = "invokeSuspend", n = {}, nl = {439}, s = {}, v = 2)
    static final class C09742 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DisambiguationResponse>, Object> {
        final /* synthetic */ DisambiguationRequest $request;
        final /* synthetic */ String $vin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09742(DisambiguationRequest disambiguationRequest, String str, Continuation<? super C09742> continuation) {
            super(2, continuation);
            this.$request = disambiguationRequest;
            this.$vin = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09742(this.$request, this.$vin, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DisambiguationResponse> continuation) {
            return ((C09742) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws EaaSError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                if (EstimatingService.this.getSessionId() != null) {
                    JumpStartApi jumpStartApi = EstimatingService.this.jumpStartApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    this.label = 1;
                    Object disambiguationQuestions$default = JumpStartApi.getDisambiguationQuestions$default(jumpStartApi, 0, sessionId, this.$request, this, 1, null);
                    return disambiguationQuestions$default == coroutine_suspended ? coroutine_suspended : disambiguationQuestions$default;
                }
                throw new EaaSError("Attempting to get jumpstart questions without a sessionId " + EstimatingService.this.workfileIdString(), null, null, 6, null);
            } catch (Exception e) {
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionExtensionsKt.compactMap(this.$request.getOperations(), new Function1() { // from class: com.cccis.cccone.services.estimating.EstimatingService$getDisambiguationQuestions$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((UniversalKeyOperation) obj2).debugDescription();
                    }
                }), ",", null, null, 0, null, null, 62, null);
                String str = EstimatingService.this.workfileIdString() + " VIN=" + this.$vin + ", " + strJoinToString$default;
                EstimatingService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_JUMPSTART_ERROR_QUESTIONS, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(e));
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Unable to get jump start disambiguation questions. " + str, e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getDisambiguationQuestions(DisambiguationRequest disambiguationRequest, String str, Continuation<? super DisambiguationResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09742(disambiguationRequest, str, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$buildEstimate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/jumpstart/BuildEstimateResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$buildEstimate$2", f = "EstimatingService.kt", i = {}, l = {460}, m = "invokeSuspend", n = {}, nl = {461}, s = {}, v = 2)
    static final class C09722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BuildEstimateResponse>, Object> {
        final /* synthetic */ BuildEstimateRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09722(BuildEstimateRequest buildEstimateRequest, Continuation<? super C09722> continuation) {
            super(2, continuation);
            this.$request = buildEstimateRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09722(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BuildEstimateResponse> continuation) {
            return ((C09722) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                if (EstimatingService.this.getSessionId() != null) {
                    JumpStartApi jumpStartApi = EstimatingService.this.jumpStartApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    this.label = 1;
                    Object objBuildEstimate$default = JumpStartApi.buildEstimate$default(jumpStartApi, 0, sessionId, this.$request, this, 1, null);
                    return objBuildEstimate$default == coroutine_suspended ? coroutine_suspended : objBuildEstimate$default;
                }
                throw new CCCException("Attempting to build jumpstart estimate without a sessionId " + EstimatingService.this.workfileIdString(), null, 2, null);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Failed to build jumpstart estimate " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object buildEstimate(BuildEstimateRequest buildEstimateRequest, Continuation<? super BuildEstimateResponse> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09722(buildEstimateRequest, null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$applyCentralReview$2, reason: invalid class name */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$applyCentralReview$2", f = "EstimatingService.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, nl = {477}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CentralReviewRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CentralReviewRequest centralReviewRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = centralReviewRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() != null) {
                        JumpStartApi jumpStartApi = EstimatingService.this.jumpStartApi;
                        String sessionId = EstimatingService.this.getSessionId();
                        Intrinsics.checkNotNull(sessionId);
                        String strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        this.label = 1;
                        obj = JumpStartApi.applyCentralReview$default(jumpStartApi, 0, sessionId, strNewGuid, this.$request, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new CCCException("Attempting to apply central review without a sessionId " + EstimatingService.this.workfileIdString(), null, 2, null);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    throw new HttpException(response);
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Unable to apply central review to workfile: " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object applyCentralReview(CentralReviewRequest centralReviewRequest, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(centralReviewRequest, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$tryApplyBuildSheet$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/estimating/vehicle/TryApplyBuildSheetResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$tryApplyBuildSheet$2", f = "EstimatingService.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, nl = {499}, s = {}, v = 2)
    static final class C09842 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TryApplyBuildSheetResult>, Object> {
        int label;

        C09842(Continuation<? super C09842> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09842(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TryApplyBuildSheetResult> continuation) {
            return ((C09842) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                if (EstimatingService.this.getSessionId() != null) {
                    BuildSheetApi buildSheetApi = EstimatingService.this.buildSheetApi;
                    String sessionId = EstimatingService.this.getSessionId();
                    Intrinsics.checkNotNull(sessionId);
                    String strNewGuid = Guid.newGuid();
                    Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                    this.label = 1;
                    Object objTryApplyBuildSheet$default = BuildSheetApi.tryApplyBuildSheet$default(buildSheetApi, 0, sessionId, strNewGuid, this, 1, null);
                    return objTryApplyBuildSheet$default == coroutine_suspended ? coroutine_suspended : objTryApplyBuildSheet$default;
                }
                throw new CCCException("Attempting to apply build sheet without a sessionId " + EstimatingService.this.workfileIdString(), null, 2, null);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Failed to apply build sheets to workfile: " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object tryApplyBuildSheet(Continuation<? super TryApplyBuildSheetResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09842(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$getWorkfileAttachments$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/estimating/EstimatingWorkFileAttachment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$getWorkfileAttachments$2", f = "EstimatingService.kt", i = {}, l = {518}, m = "invokeSuspend", n = {}, nl = {517}, s = {}, v = 2)
    static final class C09762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends EstimatingWorkFileAttachment>>, Object> {
        int label;

        C09762(Continuation<? super C09762> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09762(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends EstimatingWorkFileAttachment>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<EstimatingWorkFileAttachment>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<EstimatingWorkFileAttachment>> continuation) {
            return ((C09762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            String strMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() != null) {
                        EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                        String sessionId = EstimatingService.this.getSessionId();
                        Intrinsics.checkNotNull(sessionId);
                        String strNewGuid = Guid.newGuid();
                        Intrinsics.checkNotNullExpressionValue(strNewGuid, "newGuid(...)");
                        this.label = 1;
                        obj = EstimatingApi.getWorkfileAttachments$default(estimatingApi, 0, sessionId, strNewGuid, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new CCCException("Attempting to get attachments without a sessionId " + EstimatingService.this.workfileIdString(), null, 2, null);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    int iCode = response.code();
                    ResponseBody responseBodyErrorBody = response.errorBody();
                    if (responseBodyErrorBody == null || (strMessage = responseBodyErrorBody.string()) == null) {
                        strMessage = response.message();
                    }
                    String str = strMessage;
                    Intrinsics.checkNotNull(str);
                    throw new CCCHttpException(iCode, str, null, 4, null);
                }
                List list = (List) response.body();
                if (list != null) {
                    return list;
                }
                throw new CCCException("Response body is empty", null, 2, null);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Failed to get attachments to workfile: " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getWorkfileAttachments(Continuation<? super List<EstimatingWorkFileAttachment>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09762(null), continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.estimating.EstimatingService$getWorkfileEvents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EstimatingService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/cccis/cccone/domainobjects/workfileEvent/WorkfileEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.estimating.EstimatingService$getWorkfileEvents$2", f = "EstimatingService.kt", i = {}, l = {543}, m = "invokeSuspend", n = {}, nl = {545}, s = {}, v = 2)
    static final class C09772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WorkfileEvent>>, Object> {
        int label;

        C09772(Continuation<? super C09772> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EstimatingService.this.new C09772(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends WorkfileEvent>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<WorkfileEvent>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<WorkfileEvent>> continuation) {
            return ((C09772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws CCCException {
            String strMessage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (EstimatingService.this.getSessionId() != null) {
                        EstimatingApi estimatingApi = EstimatingService.this.estimatingApi;
                        String sessionId = EstimatingService.this.getSessionId();
                        Intrinsics.checkNotNull(sessionId);
                        this.label = 1;
                        obj = EstimatingApi.getWorkfileEvents$default(estimatingApi, 0, sessionId, this, 1, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        throw new CCCException("Attempting to get workfile events without a sessionId " + EstimatingService.this.workfileIdString(), null, 2, null);
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    int iCode = response.code();
                    ResponseBody responseBodyErrorBody = response.errorBody();
                    if (responseBodyErrorBody == null || (strMessage = responseBodyErrorBody.string()) == null) {
                        strMessage = response.message();
                    }
                    String str = strMessage;
                    Intrinsics.checkNotNull(str);
                    throw new CCCHttpException(iCode, str, null, 4, null);
                }
                List list = (List) response.body();
                if (list != null) {
                    return list;
                }
                throw new CCCException("Response body is empty", null, 2, null);
            } catch (Exception e) {
                throw EaaSErrorFactory.Companion.createError$default(EaaSErrorFactory.INSTANCE, "Failed to get events to workfile: " + EstimatingService.this.workfileIdString(), e, EstimatingServiceKt.getHttpErrorBody(e), false, 8, null);
            }
        }
    }

    @Override // com.cccis.cccone.services.estimating.IEstimatingService
    public Object getWorkfileEvents(Continuation<? super List<WorkfileEvent>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09772(null), continuation);
    }
}
