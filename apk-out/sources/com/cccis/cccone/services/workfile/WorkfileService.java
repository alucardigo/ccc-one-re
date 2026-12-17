package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.FileStatus;
import com.cccis.cccone.p002domainobjects.OpportunityCreateRequest;
import com.cccis.cccone.p002domainobjects.Parts;
import com.cccis.cccone.p002domainobjects.RepairFacility;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkOrderDetails;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.WorkfileLoadException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: WorkfileService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u001fJ\u0016\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u001fJ\u0016\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u001fJ\u0016\u0010#\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010%J\u0016\u0010(\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010%J\u001e\u0010*\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkfileService;", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "workFileRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "mruWorkfilesService", "Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkFileRestApi;Lcom/cccis/cccone/services/workfile/IMruWorkfilesService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "downloadWorkfileAsync", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "mruCacheItemBuilder", "Lcom/cccis/framework/core/common/objectmodel/Function1;", "Lcom/cccis/cccone/services/workfile/WorkfileMetaData;", "(JLcom/cccis/framework/core/common/objectmodel/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOpportunityAsync", "request", "Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;", "vinCaptureMode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "(Lcom/cccis/cccone/domainobjects/OpportunityCreateRequest;Lcom/cccis/framework/barcodeScanner/VinCaptureMode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveWorkfileToMruAsync", "", "workfile", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateWorkFileAsync", "completeAndSaveIfPossible", "handleClosedWorkfile", "getEstimateAsync", "Lcom/cccis/cccone/services/workfile/EstimateResult;", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartsAsync", "Lcom/cccis/cccone/services/workfile/PartsResult;", "getWorkOrdersAsync", "Lcom/cccis/cccone/services/workfile/WorkOrdersResult;", "getWorkOrderDetailsAsync", "Lcom/cccis/cccone/services/workfile/WorkOrderDetailsResult;", "laborAssignmentId", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileService implements IWorkfileService {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private final IClientFeatureService clientFeatureService;
    private final IMruWorkfilesService mruWorkfilesService;
    private final WorkFileRestApi workFileRestApi;

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$createOpportunityAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0, 0, 1, 1, 1, 1}, l = {72, 82}, m = "createOpportunityAsync", n = {"request", "vinCaptureMode", "request", "vinCaptureMode", "apiResult", "workfile"}, nl = {73, 84}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.createOpportunityAsync(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$downloadWorkfileAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {34, 50, 56}, m = "downloadWorkfileAsync", n = {"mruCacheItemBuilder", "perfTrace", "workfileId", "mruCacheItemBuilder", "perfTrace", "result", "workfile", "workfileId", "mruCacheItemBuilder", "perfTrace", "result", "workfile", "workfileId"}, nl = {35, 51, 57}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"}, v = 2)
    static final class C10391 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C10391(Continuation<? super C10391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.downloadWorkfileAsync(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$getEstimateAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0}, l = {135}, m = "getEstimateAsync", n = {"workfileId"}, nl = {136}, s = {"J$0"}, v = 2)
    static final class C10401 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C10401(Continuation<? super C10401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.getEstimateAsync(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$getPartsAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0}, l = {Token.ARROW}, m = "getPartsAsync", n = {"workfileId"}, nl = {Token.YIELD_STAR}, s = {"J$0"}, v = 2)
    static final class C10411 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C10411(Continuation<? super C10411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.getPartsAsync(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$getWorkOrderDetailsAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0, 0}, l = {216}, m = "getWorkOrderDetailsAsync", n = {"workfileId", "laborAssignmentId"}, nl = {217}, s = {"J$0", "J$1"}, v = 2)
    static final class C10421 extends ContinuationImpl {
        long J$0;
        long J$1;
        int label;
        /* synthetic */ Object result;

        C10421(Continuation<? super C10421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.getWorkOrderDetailsAsync(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$getWorkOrdersAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0}, l = {192}, m = "getWorkOrdersAsync", n = {"workfileId"}, nl = {193}, s = {"J$0"}, v = 2)
    static final class C10431 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C10431(Continuation<? super C10431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.getWorkOrdersAsync(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$handleClosedWorkfile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0}, l = {125}, m = "handleClosedWorkfile", n = {"workfile"}, nl = {126}, s = {"L$0"}, v = 2)
    static final class C10441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C10441(Continuation<? super C10441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.handleClosedWorkfile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileService$updateWorkFileAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileService", f = "WorkfileService.kt", i = {0, 0, 1, 1, 1}, l = {101, 104}, m = "updateWorkFileAsync", n = {"workfile", "selectedRepairFacility", "workfile", "selectedRepairFacility", "updatedWorkfile"}, nl = {103, 106}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"}, v = 2)
    static final class C10451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10451(Continuation<? super C10451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkfileService.this.updateWorkFileAsync(null, this);
        }
    }

    @Inject
    public WorkfileService(WorkFileRestApi workFileRestApi, IMruWorkfilesService mruWorkfilesService, AppViewModel appViewModel, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(workFileRestApi, "workFileRestApi");
        Intrinsics.checkNotNullParameter(mruWorkfilesService, "mruWorkfilesService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        this.workFileRestApi = workFileRestApi;
        this.mruWorkfilesService = mruWorkfilesService;
        this.appViewModel = appViewModel;
        this.analyticsService = analyticsService;
        this.clientFeatureService = clientFeatureService;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0145, code lost:
    
        if (handleClosedWorkfile(r13, r6) == r7) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object downloadWorkfileAsync(long r21, com.cccis.framework.core.common.objectmodel.Function1<com.cccis.cccone.p002domainobjects.WorkFile, com.cccis.cccone.services.workfile.WorkfileMetaData> r23, kotlin.coroutines.Continuation<? super com.cccis.cccone.p002domainobjects.WorkFile> r24) throws com.cccis.framework.core.common.exceptions.CCCBusinessLogicException {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.WorkfileService.downloadWorkfileAsync(long, com.cccis.framework.core.common.objectmodel.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object createOpportunityAsync(OpportunityCreateRequest opportunityCreateRequest, VinCaptureMode vinCaptureMode, Continuation<? super WorkFile> continuation) throws WorkfileLoadException, CCCBusinessLogicException {
        AnonymousClass1 anonymousClass1;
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
        Object objCreateOpportunityAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateOpportunityAsync);
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(opportunityCreateRequest);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(vinCaptureMode);
            anonymousClass1.label = 1;
            objCreateOpportunityAsync = workFileRestApi.createOpportunityAsync(opportunityCreateRequest, anonymousClass1);
            if (objCreateOpportunityAsync != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WorkFile workFile = (WorkFile) anonymousClass1.L$3;
            ResultKt.throwOnFailure(objCreateOpportunityAsync);
            return workFile;
        }
        vinCaptureMode = (VinCaptureMode) anonymousClass1.L$1;
        opportunityCreateRequest = (OpportunityCreateRequest) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objCreateOpportunityAsync);
        ApiResult apiResult = (ApiResult) objCreateOpportunityAsync;
        if (apiResult.hasError()) {
            throw new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode());
        }
        if (apiResult.response == 0) {
            throw new WorkfileLoadException(WorkfileLoadException.Type.Generic, null, "Could not retrieve workfile from service method createOpportunity", 2, null);
        }
        TResponse tresponse = apiResult.response;
        Intrinsics.checkNotNull(tresponse);
        WorkFile workFile2 = (WorkFile) tresponse;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(opportunityCreateRequest);
        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(vinCaptureMode);
        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(apiResult);
        anonymousClass1.L$3 = workFile2;
        anonymousClass1.label = 2;
        return completeAndSaveIfPossible(workFile2, anonymousClass1) == coroutine_suspended ? coroutine_suspended : workFile2;
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object saveWorkfileToMruAsync(WorkFile workFile, Continuation<? super Unit> continuation) {
        Object objSaveAsync = this.mruWorkfilesService.saveAsync(new WorkfileMetaData(workFile, this.appViewModel.isUserTechnician()), continuation);
        return objSaveAsync == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSaveAsync : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object updateWorkFileAsync(WorkFile workFile, Continuation<? super WorkFile> continuation) throws WorkfileLoadException {
        C10451 c10451;
        RepairFacility selectedRepairFacility;
        Object objUpdateWorkFileAsync;
        if (continuation instanceof C10451) {
            c10451 = (C10451) continuation;
            if ((c10451.label & Integer.MIN_VALUE) != 0) {
                c10451.label -= Integer.MIN_VALUE;
            } else {
                c10451 = new C10451(continuation);
            }
        } else {
            c10451 = new C10451(continuation);
        }
        Object obj = c10451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10451.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            selectedRepairFacility = this.appViewModel.getSelectedRepairFacility();
            if (selectedRepairFacility == null) {
                throw new IllegalStateException("selected repair facility was not set".toString());
            }
            if (selectedRepairFacility.id != workFile.repairFacilityID) {
                throw new WorkfileLoadException(WorkfileLoadException.Type.IncorrectLocation, null, null, 6, null);
            }
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            c10451.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
            c10451.L$1 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
            c10451.label = 1;
            objUpdateWorkFileAsync = workFileRestApi.updateWorkFileAsync(workFile, c10451);
            if (objUpdateWorkFileAsync != coroutine_suspended) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WorkFile workFile2 = (WorkFile) c10451.L$2;
            ResultKt.throwOnFailure(obj);
            return workFile2;
        }
        RepairFacility repairFacility = (RepairFacility) c10451.L$1;
        WorkFile workFile3 = (WorkFile) c10451.L$0;
        ResultKt.throwOnFailure(obj);
        selectedRepairFacility = repairFacility;
        workFile = workFile3;
        objUpdateWorkFileAsync = obj;
        WorkFile workFile4 = (WorkFile) ((ApiResult) objUpdateWorkFileAsync).response;
        if (workFile4 != null) {
            c10451.L$0 = SpillingKt.nullOutSpilledVariable(workFile);
            c10451.L$1 = SpillingKt.nullOutSpilledVariable(selectedRepairFacility);
            c10451.L$2 = workFile4;
            c10451.label = 2;
            return completeAndSaveIfPossible(workFile4, c10451) == coroutine_suspended ? coroutine_suspended : workFile4;
        }
        throw new WorkfileLoadException(WorkfileLoadException.Type.Generic, null, "api call succeeded but WorkFile is null", 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object completeAndSaveIfPossible(WorkFile workFile, Continuation<? super Unit> continuation) throws CCCException {
        if (workFile.status != FileStatus.FILE_STATUS_OPEN) {
            Object objHandleClosedWorkfile = handleClosedWorkfile(workFile, continuation);
            return objHandleClosedWorkfile == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleClosedWorkfile : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object handleClosedWorkfile(WorkFile workFile, Continuation<? super Unit> continuation) throws CCCException {
        C10441 c10441;
        if (continuation instanceof C10441) {
            c10441 = (C10441) continuation;
            if ((c10441.label & Integer.MIN_VALUE) != 0) {
                c10441.label -= Integer.MIN_VALUE;
            } else {
                c10441 = new C10441(continuation);
            }
        } else {
            c10441 = new C10441(continuation);
        }
        Object objRemoveAsync = c10441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10441.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objRemoveAsync);
                IMruWorkfilesService iMruWorkfilesService = this.mruWorkfilesService;
                Long id = workFile.id;
                Intrinsics.checkNotNullExpressionValue(id, "id");
                long jLongValue = id.longValue();
                c10441.L$0 = workFile;
                c10441.label = 1;
                objRemoveAsync = iMruWorkfilesService.removeAsync(jLongValue, c10441);
                if (objRemoveAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workFile = (WorkFile) c10441.L$0;
                ResultKt.throwOnFailure(objRemoveAsync);
            }
            if (((Boolean) objRemoveAsync).booleanValue()) {
                Tracer.traceInfo("Successfully removed workfile: " + workFile.id + " from MRU", new Object[0]);
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            throw new CCCException("unable to remove workfile from MRU-cache " + workFile.id, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getEstimateAsync(long j, Continuation<? super EstimateResult> continuation) {
        C10401 c10401;
        EstimateError estimateError;
        if (continuation instanceof C10401) {
            c10401 = (C10401) continuation;
            if ((c10401.label & Integer.MIN_VALUE) != 0) {
                c10401.label -= Integer.MIN_VALUE;
            } else {
                c10401 = new C10401(continuation);
            }
        } else {
            c10401 = new C10401(continuation);
        }
        Object estimateAsync = c10401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10401.label;
        if (i == 0) {
            ResultKt.throwOnFailure(estimateAsync);
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            c10401.J$0 = j;
            c10401.label = 1;
            estimateAsync = workFileRestApi.getEstimateAsync(j, c10401);
            if (estimateAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c10401.J$0;
            ResultKt.throwOnFailure(estimateAsync);
        }
        ApiResult apiResult = (ApiResult) estimateAsync;
        Estimate estimate = (Estimate) apiResult.response;
        if (apiResult.hasError() || estimate == null) {
            estimateError = new EstimateError(EstimateErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "estimate-API fails to provide a domain object of type Estimate. Object type is " + estimate);
        } else {
            List<EstimateLineItem> estimateLineItems = estimate.getEstimateLineItems();
            if (estimateLineItems != null) {
                if (!estimateLineItems.isEmpty()) {
                    estimateError = null;
                } else if (estimate.isTotalLoss()) {
                    estimateError = new EstimateError(EstimateErrorType.TotalLoss, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "empty estimate-API list (total-loss)");
                } else {
                    estimateError = new EstimateError(EstimateErrorType.NoEstimate, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "empty estimate-API list (deleted-estimate)");
                }
            } else {
                estimateError = new EstimateError(EstimateErrorType.NoEstimate, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "no estimate-API list");
            }
            if (estimateError != null) {
                return new EstimateResult(null, estimateError, 1, null);
            }
            Intrinsics.checkNotNull(estimate);
            return new EstimateResult(estimate, null, 2, null);
        }
        estimate = null;
        if (estimateError != null) {
            return new EstimateResult(null, estimateError, 1, null);
        }
        Intrinsics.checkNotNull(estimate);
        return new EstimateResult(estimate, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getPartsAsync(long j, Continuation<? super PartsResult> continuation) {
        C10411 c10411;
        PartsError partsError;
        Parts parts;
        if (continuation instanceof C10411) {
            c10411 = (C10411) continuation;
            if ((c10411.label & Integer.MIN_VALUE) != 0) {
                c10411.label -= Integer.MIN_VALUE;
            } else {
                c10411 = new C10411(continuation);
            }
        } else {
            c10411 = new C10411(continuation);
        }
        Object partsAsync = c10411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10411.label;
        if (i == 0) {
            ResultKt.throwOnFailure(partsAsync);
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            c10411.J$0 = j;
            c10411.label = 1;
            partsAsync = workFileRestApi.getPartsAsync(j, c10411);
            if (partsAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c10411.J$0;
            ResultKt.throwOnFailure(partsAsync);
        }
        ApiResult apiResult = (ApiResult) partsAsync;
        Parts parts2 = (Parts) apiResult.response;
        if (apiResult.hasError() || parts2 == null) {
            partsError = new PartsError(PartsErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "parts-API fails to provide a domain object of type Parts. Object type is " + parts2);
        } else {
            if (parts2.getParts() != null) {
                parts = parts2;
                partsError = null;
            } else {
                partsError = new PartsError(PartsErrorType.NoParts, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "no parts-API list");
            }
            if (partsError != null) {
                return new PartsResult(null, partsError, 1, null);
            }
            Intrinsics.checkNotNull(parts);
            return new PartsResult(parts, null, 2, null);
        }
        parts = null;
        if (partsError != null) {
            return new PartsResult(null, partsError, 1, null);
        }
        Intrinsics.checkNotNull(parts);
        return new PartsResult(parts, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getWorkOrdersAsync(long j, Continuation<? super WorkOrdersResult> continuation) {
        C10431 c10431;
        WorkOrdersError workOrdersError;
        List list;
        if (continuation instanceof C10431) {
            c10431 = (C10431) continuation;
            if ((c10431.label & Integer.MIN_VALUE) != 0) {
                c10431.label -= Integer.MIN_VALUE;
            } else {
                c10431 = new C10431(continuation);
            }
        } else {
            c10431 = new C10431(continuation);
        }
        Object workOrdersAsync = c10431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10431.label;
        if (i == 0) {
            ResultKt.throwOnFailure(workOrdersAsync);
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            c10431.J$0 = j;
            c10431.label = 1;
            workOrdersAsync = workFileRestApi.getWorkOrdersAsync(j, c10431);
            if (workOrdersAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c10431.J$0;
            ResultKt.throwOnFailure(workOrdersAsync);
        }
        ApiResult apiResult = (ApiResult) workOrdersAsync;
        TResponse tresponse = apiResult.response;
        List list2 = TypeIntrinsics.isMutableList(tresponse) ? (List) tresponse : null;
        if (apiResult.hasError() || !(list2 instanceof List)) {
            workOrdersError = new WorkOrdersError(WorkOrdersErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "work-orders-API fails to provide a domain object of type List<WorkOrder>. Object type is " + apiResult + ".response");
        } else {
            if (list2.isEmpty()) {
                workOrdersError = new WorkOrdersError(WorkOrdersErrorType.NoWorkOrders, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "empty work-orders list");
            } else {
                list = list2;
                workOrdersError = null;
            }
            if (workOrdersError != null) {
                return new WorkOrdersResult(null, workOrdersError, 1, null);
            }
            Intrinsics.checkNotNull(list);
            return new WorkOrdersResult(list, null, 2, null);
        }
        list = null;
        if (workOrdersError != null) {
            return new WorkOrdersResult(null, workOrdersError, 1, null);
        }
        Intrinsics.checkNotNull(list);
        return new WorkOrdersResult(list, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.services.workfile.IWorkfileService
    public Object getWorkOrderDetailsAsync(long j, long j2, Continuation<? super WorkOrderDetailsResult> continuation) {
        C10421 c10421;
        WorkOrderDetailsError workOrderDetailsError;
        WorkOrderDetails workOrderDetails;
        if (continuation instanceof C10421) {
            c10421 = (C10421) continuation;
            if ((c10421.label & Integer.MIN_VALUE) != 0) {
                c10421.label -= Integer.MIN_VALUE;
            } else {
                c10421 = new C10421(continuation);
            }
        } else {
            c10421 = new C10421(continuation);
        }
        C10421 c10422 = c10421;
        Object workOrdersDetailAsync = c10422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10422.label;
        if (i == 0) {
            ResultKt.throwOnFailure(workOrdersDetailAsync);
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            c10422.J$0 = j;
            c10422.J$1 = j2;
            c10422.label = 1;
            workOrdersDetailAsync = workFileRestApi.getWorkOrdersDetailAsync(j, j2, c10422);
            if (workOrdersDetailAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = c10422.J$1;
            long j4 = c10422.J$0;
            ResultKt.throwOnFailure(workOrdersDetailAsync);
        }
        ApiResult apiResult = (ApiResult) workOrdersDetailAsync;
        WorkOrderDetails workOrderDetails2 = (WorkOrderDetails) apiResult.response;
        if (apiResult.hasError() || workOrderDetails2 == null) {
            workOrderDetailsError = new WorkOrderDetailsError(WorkOrderDetailsErrorType.Generic, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "workorder-detail-API fails to provide a domain object of type WorkOrderDetails. Object type is " + workOrderDetails2);
        } else {
            if (workOrderDetails2.getItems().isEmpty()) {
                workOrderDetailsError = new WorkOrderDetailsError(WorkOrderDetailsErrorType.NoWorkOrderDetail, new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode()), "empty workorder-detail lineitems");
            } else {
                workOrderDetails = workOrderDetails2;
                workOrderDetailsError = null;
            }
            if (workOrderDetailsError != null) {
                return new WorkOrderDetailsResult(null, workOrderDetailsError, 1, null);
            }
            Intrinsics.checkNotNull(workOrderDetails);
            return new WorkOrderDetailsResult(workOrderDetails, null, 2, null);
        }
        workOrderDetails = null;
        if (workOrderDetailsError != null) {
            return new WorkOrderDetailsResult(null, workOrderDetailsError, 1, null);
        }
        Intrinsics.checkNotNull(workOrderDetails);
        return new WorkOrderDetailsResult(workOrderDetails, null, 2, null);
    }
}
