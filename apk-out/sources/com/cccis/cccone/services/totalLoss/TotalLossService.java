package com.cccis.cccone.services.totalLoss;

import com.cccis.cccone.app.error.ErrorAnalyticsLabelKt;
import com.cccis.cccone.app.extensions.WorkFileAttachment_ExtKt;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.RFAppPredictionVehicleInfo;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.RFAppTotalLossPredictionRequest;
import com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask;
import com.cccis.core.android.tasks.BackgroundTask;
import com.cccis.core.android.tasks.IBackgroundTaskService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import retrofit2.Response;

/* JADX INFO: compiled from: TotalLossService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J<\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/services/totalLoss/TotalLossService;", "Lcom/cccis/cccone/services/totalLoss/ITotalLossService;", "backgroundTaskServiceConnection", "Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "totalLossRestApi", "Lcom/cccis/cccone/services/totalLoss/TotalLossRestApi;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "<init>", "(Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;Lcom/cccis/cccone/services/totalLoss/TotalLossRestApi;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "backgroundTaskService", "Lcom/cccis/core/android/tasks/IBackgroundTaskService;", "getBackgroundTaskService", "()Lcom/cccis/core/android/tasks/IBackgroundTaskService;", "disconnectedBackgroundTaskService", "getDisconnectedBackgroundTaskService", "getAllQueuedGuids", "", "", "predictTotalLoss", "", "roId", "", "companyCode", "claimNumber", "attachmentList", "", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "vehicleInfo", "Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/cccis/cccone/domainobjects/workfile/predictTotalLoss/RFAppPredictionVehicleInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TotalLossService implements ITotalLossService {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private IBackgroundTaskService backgroundTaskService;
    private final BackgroundTaskServiceConnection backgroundTaskServiceConnection;
    private final TotalLossRestApi totalLossRestApi;

    public TotalLossService(BackgroundTaskServiceConnection backgroundTaskServiceConnection, TotalLossRestApi totalLossRestApi, IAnalyticsService analyticsService) {
        Intrinsics.checkNotNullParameter(backgroundTaskServiceConnection, "backgroundTaskServiceConnection");
        Intrinsics.checkNotNullParameter(totalLossRestApi, "totalLossRestApi");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.backgroundTaskServiceConnection = backgroundTaskServiceConnection;
        this.totalLossRestApi = totalLossRestApi;
        this.analyticsService = analyticsService;
    }

    private final IBackgroundTaskService getBackgroundTaskService() {
        if (this.backgroundTaskService == null) {
            this.backgroundTaskService = this.backgroundTaskServiceConnection.getService();
        }
        return this.backgroundTaskService;
    }

    private final IBackgroundTaskService getDisconnectedBackgroundTaskService() {
        IBackgroundTaskService disconnectedService = this.backgroundTaskServiceConnection.getDisconnectedService();
        Intrinsics.checkNotNullExpressionValue(disconnectedService, "getDisconnectedService(...)");
        return disconnectedService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> getAllQueuedGuids() {
        Object objExposeTaskLock;
        ArrayList arrayList = new ArrayList();
        IBackgroundTaskService backgroundTaskService = getBackgroundTaskService();
        if (backgroundTaskService != null && (objExposeTaskLock = backgroundTaskService.exposeTaskLock()) != null) {
            synchronized (objExposeTaskLock) {
                for (BackgroundTask backgroundTask : backgroundTaskService.exposeTaskList()) {
                    if (backgroundTask instanceof AttachmentUploadBackgroundTask) {
                        arrayList.add(((AttachmentUploadBackgroundTask) backgroundTask).attachmentId);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        for (BackgroundTask backgroundTask2 : getDisconnectedBackgroundTaskService().exposeTaskList()) {
            if (backgroundTask2 instanceof AttachmentUploadBackgroundTask) {
                AttachmentUploadBackgroundTask attachmentUploadBackgroundTask = (AttachmentUploadBackgroundTask) backgroundTask2;
                if (!arrayList.contains(attachmentUploadBackgroundTask.attachmentId)) {
                    arrayList.add(attachmentUploadBackgroundTask.attachmentId);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.totalLoss.TotalLossService$predictTotalLoss$2, reason: invalid class name */
    /* JADX INFO: compiled from: TotalLossService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.totalLoss.TotalLossService$predictTotalLoss$2", f = "TotalLossService.kt", i = {0, 0, 0, 0}, l = {96}, m = "invokeSuspend", n = {"pendingUploadGuids", "filteredAttachmentList", "request", "count"}, nl = {98}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<WorkFileAttachment> $attachmentList;
        final /* synthetic */ String $claimNumber;
        final /* synthetic */ String $companyCode;
        final /* synthetic */ int $roId;
        final /* synthetic */ RFAppPredictionVehicleInfo $vehicleInfo;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<WorkFileAttachment> list, String str, int i, String str2, RFAppPredictionVehicleInfo rFAppPredictionVehicleInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$attachmentList = list;
            this.$companyCode = str;
            this.$roId = i;
            this.$claimNumber = str2;
            this.$vehicleInfo = rFAppPredictionVehicleInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TotalLossService.this.new AnonymousClass2(this.$attachmentList, this.$companyCode, this.$roId, this.$claimNumber, this.$vehicleInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<String> allQueuedGuids = TotalLossService.this.getAllQueuedGuids();
                    List mutableList = CollectionsKt.toMutableList((Collection) this.$attachmentList);
                    for (String str : allQueuedGuids) {
                        Iterator it = mutableList.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((WorkFileAttachment) next).guid, str));
                        WorkFileAttachment workFileAttachment = (WorkFileAttachment) next;
                        if (workFileAttachment != null) {
                            mutableList.remove(workFileAttachment);
                        }
                    }
                    List list = mutableList;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it2 = list.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if (!WorkFileAttachment_ExtKt.isVehiclePhoto((WorkFileAttachment) it2.next()) && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    if (i < 5) {
                        return Unit.INSTANCE;
                    }
                    String str2 = this.$companyCode;
                    int i3 = this.$roId;
                    String str3 = this.$claimNumber;
                    List list2 = mutableList;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList.add(((WorkFileAttachment) it3.next()).guid);
                    }
                    RFAppTotalLossPredictionRequest rFAppTotalLossPredictionRequest = new RFAppTotalLossPredictionRequest(str2, i3, str3, arrayList, this.$vehicleInfo);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(allQueuedGuids);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(mutableList);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(rFAppTotalLossPredictionRequest);
                    this.I$0 = i;
                    this.label = 1;
                    obj = TotalLossService.this.totalLossRestApi.predictTotalLoss(rFAppTotalLossPredictionRequest, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    Tracer.traceError(new CCCBusinessLogicException(response.message(), null, 0, 6, null), "Predict total loss failed", new Object[0]);
                }
            } catch (Throwable th) {
                Tracer.traceError(th, "Predict total loss error", new Object[0]);
                TotalLossService.this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_ESTIMATE, EventNames.EVENT_NAME_PTL_ERROR, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(th));
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.services.totalLoss.ITotalLossService
    public Object predictTotalLoss(int i, String str, String str2, List<WorkFileAttachment> list, RFAppPredictionVehicleInfo rFAppPredictionVehicleInfo, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, str, i, str2, rFAppPredictionVehicleInfo, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
