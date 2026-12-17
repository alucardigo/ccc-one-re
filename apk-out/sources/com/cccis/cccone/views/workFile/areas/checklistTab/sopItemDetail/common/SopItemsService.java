package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common;

import android.text.TextUtils;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.AttachmentType;
import com.cccis.cccone.p002domainobjects.AttachmentUploadRequest;
import com.cccis.cccone.p002domainobjects.SopItemType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.WorkFileSopItem;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemStatusType;
import com.cccis.cccone.p002domainobjects.WorkFileSopItemUpdateRequest;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.workfile.WorkFileRestApi;
import com.cccis.cccone.services.workfile.WorkfileTextFiltering;
import com.cccis.cccone.views.workFile.areas.checklistTab.sopItems.ChecklistSopItemsListModel;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.core.common.objectmodel.ApiResult;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: SopItemsService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\"\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001a\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010(\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010*\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\"\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001a\u0010.\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0018\u0010/\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\u001c2\u0006\u00101\u001a\u00020#H\u0002J\u0010\u00102\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0016\u00103\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u000207H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u00068"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemsService;", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemsService;", "Lkotlinx/coroutines/CoroutineScope;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "workFileRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileRestApi;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "parentJob", "Lkotlinx/coroutines/Job;", "<init>", "(Lcom/cccis/cccone/services/attachment/AttachmentService;Lcom/cccis/cccone/services/workfile/WorkFileRestApi;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlinx/coroutines/Job;)V", "job", "Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "customerVisitID", "", "getCustomerVisitID", "()J", "updateSopItem", "", "model", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/ISopItemData;", "handler", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateHandler;", "request", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemUpdateRequest;", "handleSuccessfulUpdateResult", "result", "Lcom/cccis/cccone/views/workFile/areas/checklistTab/sopItemDetail/common/SopItemUpdateResult;", "handleFailedUpdateResult", "throwable", "", "passSopItem", "failSopItem", "affirmSopItem", "denySopItem", "updateBooleanItem", "newStatus", "Lcom/cccis/cccone/domainobjects/WorkFileSopItemStatusType;", "updateWithReverseStatus", "onItemUpdated", "oldModel", "updatedResult", "createSopItemUpdateRequest", "executeSopItemUpdateAsync", "(Lcom/cccis/cccone/domainobjects/WorkFileSopItemUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAttachmentBackground", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SopItemsService implements ISopItemsService, CoroutineScope {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AttachmentService attachmentService;
    private final CompletableJob job;
    private final WorkFileRestApi workFileRestApi;
    private final WorkFile workfile;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$executeSopItemUpdateAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: SopItemsService.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService", f = "SopItemsService.kt", i = {0, 0, 0, 0}, l = {156}, m = "executeSopItemUpdateAsync", n = {"request", "attachmentHeader", "guid", "fullsizeImageBuffer"}, nl = {159}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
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
            return SopItemsService.this.executeSopItemUpdateAsync(null, this);
        }
    }

    @Inject
    public SopItemsService(AttachmentService attachmentService, WorkFileRestApi workFileRestApi, IAnalyticsService analyticsService, WorkFile workfile, Job parentJob) {
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        Intrinsics.checkNotNullParameter(workFileRestApi, "workFileRestApi");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(parentJob, "parentJob");
        this.attachmentService = attachmentService;
        this.workFileRestApi = workFileRestApi;
        this.analyticsService = analyticsService;
        this.workfile = workfile;
        this.job = JobKt.Job(parentJob);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.job.plus(Dispatchers.getDefault());
    }

    private final long getCustomerVisitID() {
        Long customerVisitID = this.workfile.customerVisitID;
        Intrinsics.checkNotNullExpressionValue(customerVisitID, "customerVisitID");
        return customerVisitID.longValue();
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void updateSopItem(ISopItemData model, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        updateSopItem(model, createSopItemUpdateRequest(model), handler);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$updateSopItem$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SopItemsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$updateSopItem$1", f = "SopItemsService.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, nl = {51}, s = {}, v = 2)
    static final class C11491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SopItemUpdateHandler $handler;
        final /* synthetic */ ISopItemData $model;
        final /* synthetic */ WorkFileSopItemUpdateRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11491(WorkFileSopItemUpdateRequest workFileSopItemUpdateRequest, ISopItemData iSopItemData, SopItemUpdateHandler sopItemUpdateHandler, Continuation<? super C11491> continuation) {
            super(2, continuation);
            this.$request = workFileSopItemUpdateRequest;
            this.$model = iSopItemData;
            this.$handler = sopItemUpdateHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SopItemsService.this.new C11491(this.$request, this.$model, this.$handler, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = SopItemsService.this.executeSopItemUpdateAsync(this.$request, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SopItemUpdateResult sopItemUpdateResult = (SopItemUpdateResult) obj;
                SopItemsService.this.onItemUpdated(this.$model, sopItemUpdateResult);
                SopItemUpdateHandler sopItemUpdateHandler = this.$handler;
                if (sopItemUpdateHandler != null) {
                    SopItemsService.this.handleSuccessfulUpdateResult(sopItemUpdateResult, sopItemUpdateHandler);
                }
            } catch (Throwable th) {
                SopItemUpdateHandler sopItemUpdateHandler2 = this.$handler;
                if (sopItemUpdateHandler2 != null) {
                    SopItemsService.this.handleFailedUpdateResult(th, sopItemUpdateHandler2);
                } else {
                    Tracer.traceError(th, "checklist sop item update failed", new Object[0]);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void updateSopItem(ISopItemData model, WorkFileSopItemUpdateRequest request, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(request, "request");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11491(request, model, handler, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$handleSuccessfulUpdateResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SopItemsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$handleSuccessfulUpdateResult$1", f = "SopItemsService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SopItemUpdateHandler $handler;
        final /* synthetic */ SopItemUpdateResult $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11481(SopItemUpdateHandler sopItemUpdateHandler, SopItemUpdateResult sopItemUpdateResult, Continuation<? super C11481> continuation) {
            super(2, continuation);
            this.$handler = sopItemUpdateHandler;
            this.$result = sopItemUpdateResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11481(this.$handler, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11481) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$handler.onSopItemUpdated(this.$result);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleSuccessfulUpdateResult(SopItemUpdateResult result, SopItemUpdateHandler handler) {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C11481(handler, result, null), 2, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$handleFailedUpdateResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SopItemsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$handleFailedUpdateResult$1", f = "SopItemsService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SopItemUpdateHandler $handler;
        final /* synthetic */ Throwable $throwable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11471(SopItemUpdateHandler sopItemUpdateHandler, Throwable th, Continuation<? super C11471> continuation) {
            super(2, continuation);
            this.$handler = sopItemUpdateHandler;
            this.$throwable = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11471(this.$handler, this.$throwable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$handler.onSopItemUpdateError(this.$throwable);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFailedUpdateResult(Throwable throwable, SopItemUpdateHandler handler) {
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain(), null, new C11471(handler, throwable, null), 2, null);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void passSopItem(ISopItemData model, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        updateBooleanItem(WorkFileSopItemStatusType.Positive, model, handler);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void failSopItem(ISopItemData model, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        updateBooleanItem(WorkFileSopItemStatusType.Negative, model, handler);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void affirmSopItem(ISopItemData model, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        updateBooleanItem(WorkFileSopItemStatusType.Positive, model, handler);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void denySopItem(ISopItemData model, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        updateBooleanItem(WorkFileSopItemStatusType.Unknown, model, handler);
    }

    private final void updateBooleanItem(WorkFileSopItemStatusType newStatus, ISopItemData model, SopItemUpdateHandler handler) {
        WorkFileSopItemUpdateRequest workFileSopItemUpdateRequestCreateSopItemUpdateRequest = createSopItemUpdateRequest(model);
        workFileSopItemUpdateRequestCreateSopItemUpdateRequest.status = newStatus;
        Unit unit = Unit.INSTANCE;
        updateSopItem(model, workFileSopItemUpdateRequestCreateSopItemUpdateRequest, handler);
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public void updateWithReverseStatus(ISopItemData model, SopItemUpdateHandler handler) {
        Intrinsics.checkNotNullParameter(model, "model");
        SopItemType sopItemType = model.getSopItemType();
        WorkFileSopItemStatusType status = model.getStatus();
        if (sopItemType == SopItemType.PassFail && status == WorkFileSopItemStatusType.Positive) {
            failSopItem(model, handler);
            return;
        }
        if (sopItemType == SopItemType.PassFail && status == WorkFileSopItemStatusType.Negative) {
            passSopItem(model, handler);
            return;
        }
        if (sopItemType == SopItemType.YesNo && status == WorkFileSopItemStatusType.Positive) {
            failSopItem(model, handler);
            return;
        }
        if (sopItemType == SopItemType.YesNo && status == WorkFileSopItemStatusType.Negative) {
            passSopItem(model, handler);
            return;
        }
        if (sopItemType == SopItemType.Checkbox && status == WorkFileSopItemStatusType.Positive) {
            denySopItem(model, handler);
        } else if (sopItemType == SopItemType.Checkbox && status == WorkFileSopItemStatusType.Negative) {
            affirmSopItem(model, handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemUpdated(ISopItemData oldModel, SopItemUpdateResult updatedResult) {
        if (!oldModel.isComplete() && updatedResult.getSopItem().isComplete()) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_CHECKLIST, EventNames.EVENT_NAME_WORKFILE_CHECKLIST_ITEM_COMPLETED, "");
        } else if (oldModel.isComplete()) {
            this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_WORKFILE_CHECKLIST, EventNames.EVENT_NAME_WORKFILE_CHECKLIST_ITEM_CHANGED, "");
        }
    }

    @Override // com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.ISopItemsService
    public WorkFileSopItemUpdateRequest createSopItemUpdateRequest(ISopItemData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String note = model.getNote();
        Long lValueOf = Long.valueOf(model.getWorkfileID());
        long repairOrderSopItemID = model.getRepairOrderSopItemID();
        WorkFileSopItemStatusType status = model.getStatus();
        if (note != null && note.length() > 0) {
            String str = note;
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            note = str.subSequence(i, length + 1).toString();
        }
        WorkFileSopItemUpdateRequest workFileSopItemUpdateRequest = new WorkFileSopItemUpdateRequest(lValueOf, repairOrderSopItemID, status, note);
        String attachmentGuid = model.getAttachmentGuid();
        if (attachmentGuid != null && attachmentGuid.length() > 0) {
            workFileSopItemUpdateRequest.customerVisitID = Long.valueOf(getCustomerVisitID());
            workFileSopItemUpdateRequest.isPhoto = true;
            workFileSopItemUpdateRequest.attachmentExtension = "jpeg";
            Date date = new Date();
            String attachmentGuid2 = model.getAttachmentGuid();
            Intrinsics.checkNotNull(attachmentGuid2);
            workFileSopItemUpdateRequest.attachmentHeader = new WorkFileAttachment(date, attachmentGuid2, model.getWorkfileID(), WorkfileTextFiltering.INSTANCE.filterSopItemName(model.getDefaultName()), null, null, null, false, false, WorkFile.INTERNAL_ATTACHMENT_TYPE_CODE_SOP, false);
            if (TextUtils.isEmpty(workFileSopItemUpdateRequest.notes)) {
                workFileSopItemUpdateRequest.notes = ChecklistSopItemsListModel.PHOTO_DEFAULT_NOTE;
            }
        }
        return workFileSopItemUpdateRequest;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object executeSopItemUpdateAsync(WorkFileSopItemUpdateRequest workFileSopItemUpdateRequest, Continuation<? super SopItemUpdateResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        byte[] cachedJpegImageBuffer;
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
        Object objUpdateSopItemAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objUpdateSopItemAsync);
            WorkFileAttachment workFileAttachment = workFileSopItemUpdateRequest.attachmentHeader;
            cachedJpegImageBuffer = null;
            String str = workFileAttachment != null ? workFileAttachment.guid : null;
            if (workFileAttachment != null && str != null && (cachedJpegImageBuffer = this.attachmentService.getCachedJpegImageBuffer(str, false)) != null) {
                workFileSopItemUpdateRequest.attachmentSizeKB = Boxing.boxInt(cachedJpegImageBuffer.length / 1024);
            }
            WorkFileRestApi workFileRestApi = this.workFileRestApi;
            anonymousClass1.L$0 = workFileSopItemUpdateRequest;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(workFileAttachment);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$3 = cachedJpegImageBuffer;
            anonymousClass1.label = 1;
            objUpdateSopItemAsync = workFileRestApi.updateSopItemAsync(workFileSopItemUpdateRequest, anonymousClass1);
            if (objUpdateSopItemAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byte[] bArr = (byte[]) anonymousClass1.L$3;
            WorkFileSopItemUpdateRequest workFileSopItemUpdateRequest2 = (WorkFileSopItemUpdateRequest) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objUpdateSopItemAsync);
            cachedJpegImageBuffer = bArr;
            workFileSopItemUpdateRequest = workFileSopItemUpdateRequest2;
        }
        ApiResult apiResult = (ApiResult) objUpdateSopItemAsync;
        if (workFileSopItemUpdateRequest.attachmentHeader != null && cachedJpegImageBuffer != null) {
            WorkFileAttachment workFileAttachment2 = workFileSopItemUpdateRequest.attachmentHeader;
            Intrinsics.checkNotNull(workFileAttachment2);
            uploadAttachmentBackground(workFileAttachment2);
        }
        if (apiResult.hasError()) {
            throw new CCCBusinessLogicException(apiResult.errorMessage, apiResult.getErrorCode());
        }
        TResponse tresponse = apiResult.response;
        if (tresponse != 0) {
            return new SopItemUpdateResult((WorkFileSopItem) tresponse, workFileSopItemUpdateRequest.attachmentHeader);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    private final void uploadAttachmentBackground(WorkFileAttachment attachment) {
        String guid = attachment.guid;
        Intrinsics.checkNotNullExpressionValue(guid, "guid");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11501(new AttachmentUploadRequest(guid, "jpeg", AttachmentType.Photo, attachment.parts), attachment, guid, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$uploadAttachmentBackground$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SopItemsService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.common.SopItemsService$uploadAttachmentBackground$1", f = "SopItemsService.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, nl = {176}, s = {}, v = 2)
    static final class C11501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachment $attachment;
        final /* synthetic */ String $guid;
        final /* synthetic */ AttachmentUploadRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11501(AttachmentUploadRequest attachmentUploadRequest, WorkFileAttachment workFileAttachment, String str, Continuation<? super C11501> continuation) {
            super(2, continuation);
            this.$request = attachmentUploadRequest;
            this.$attachment = workFileAttachment;
            this.$guid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SopItemsService.this.new C11501(this.$request, this.$attachment, this.$guid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = SopItemsService.this.attachmentService.uploadAttachmentAsync(this.$request, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    this.$attachment.ensureSharingDefaults();
                } else {
                    Tracer.traceError(new Exception("executeUpdateSopItem false result"), "failed to upload sop item attachment for guid " + this.$guid, new Object[0]);
                }
            } catch (Throwable th) {
                Tracer.traceError(th, "failed to upload sop item attachment for guid " + this.$guid, new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }
}
