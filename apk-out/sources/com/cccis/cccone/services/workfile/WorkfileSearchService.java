package com.cccis.cccone.services.workfile;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.UserSessionScope;
import com.cccis.cccone.events.UserAuthenticatedEvent;
import com.cccis.cccone.events.UserLoggedOutEvent;
import com.cccis.cccone.events.UserReauthenticatedEvent;
import com.cccis.cccone.p002domainobjects.ProtectedWorkfileSearchResults;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResults;
import com.cccis.cccone.services.workfile.events.WorkfileSearchResultUpdatedEvent;
import com.cccis.cccone.services.workfile.events.WorkfileSearchTimerEvent;
import com.cccis.cccone.views.workFile.areas.photos.events.PhotoDeletedEvent;
import com.cccis.cccone.views.workFile.areas.photos.events.WorkFileAttachmentUpdatedEvent;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionUtil;
import com.cccis.framework.core.common.collections.Predicate;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: WorkfileSearchService.kt */
/* JADX INFO: loaded from: classes6.dex */
@UserSessionScope
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u00012B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u001bH\u0007J\"\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u000eH\u0016J\u001a\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J \u0010%\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020)H\u0007J\u0012\u0010*\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010+H\u0007J\u0012\u0010,\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010-H\u0007J\b\u0010.\u001a\u00020\u0017H\u0002J\b\u0010/\u001a\u00020\u0017H\u0002J\b\u00100\u001a\u00020\u0017H\u0002J\b\u00101\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/cccis/cccone/services/workfile/WorkfileSearchService;", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "searchRestApi", "Lcom/cccis/cccone/services/workfile/WorkFileSearchRestApi;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "eventBus", "Lcom/squareup/otto/Bus;", "<init>", "(Lcom/cccis/cccone/services/workfile/WorkFileSearchRestApi;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/android/net/NetworkConnectivityService;Lcom/squareup/otto/Bus;)V", "cachedSearchResults", "", "", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResults;", "timer", "Ljava/util/Timer;", "searchAsync", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResults;", "repairFacilityId", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onWorkfileAttachmentDeleted", "", "event", "Lcom/cccis/cccone/views/workFile/areas/photos/events/PhotoDeletedEvent;", "onWorkfileAttachmentUpdated", "Lcom/cccis/cccone/views/workFile/areas/photos/events/WorkFileAttachmentUpdatedEvent;", "updatePrimaryPhoto", "repairFacilityID", "workfileId", "", "primaryPhotoGuid", "", "getCachedSearchResults", "getCachedSearchResultWithId", "Lcom/cccis/cccone/domainobjects/WorkfileSearchResult;", "updateCachedSearchResultWithIdAndVehicle", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "onUserLoggedOut", "Lcom/cccis/cccone/events/UserLoggedOutEvent;", "onUserAuthenticated", "Lcom/cccis/cccone/events/UserAuthenticatedEvent;", "onUserReauthenticated", "Lcom/cccis/cccone/events/UserReauthenticatedEvent;", "startTimerIfNecessary", "startTimer", "stopTimer", "onRefreshTimerTick", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSearchService implements IWorkfileSearchService {
    private static final long REFRESH_DURATION = 720000;
    private static final long REFRESH_DURATION_DEBUG = 60000;
    private final AppViewModel appViewModel;
    private final Map<Integer, ProtectedWorkfileSearchResults> cachedSearchResults;
    private final Bus eventBus;
    private final NetworkConnectivityService networkConnectivityService;
    private final WorkFileSearchRestApi searchRestApi;
    private Timer timer;
    public static final int $stable = 8;

    @Inject
    public WorkfileSearchService(WorkFileSearchRestApi searchRestApi, AppViewModel appViewModel, NetworkConnectivityService networkConnectivityService, Bus eventBus) {
        Intrinsics.checkNotNullParameter(searchRestApi, "searchRestApi");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(networkConnectivityService, "networkConnectivityService");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        this.searchRestApi = searchRestApi;
        this.appViewModel = appViewModel;
        this.networkConnectivityService = networkConnectivityService;
        this.eventBus = eventBus;
        this.cachedSearchResults = new HashMap();
        eventBus.register(this);
        startTimer();
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileSearchService$searchAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSearchService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/cccis/cccone/domainobjects/ProtectedWorkfileSearchResults;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileSearchService$searchAsync$2", f = "WorkfileSearchService.kt", i = {2, 2, 2, 2}, l = {57, 59, 68}, m = "invokeSuspend", n = {"apiResult", "rawResults", "protectedResults", "hidePII"}, nl = {59, 56, 75}, s = {"L$0", "L$1", "L$2", "Z$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProtectedWorkfileSearchResults>, Object> {
        final /* synthetic */ int $repairFacilityId;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repairFacilityId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileSearchService.this.new AnonymousClass2(this.$repairFacilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ProtectedWorkfileSearchResults> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x007b  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00c2 A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        
            if (r11 == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
        
            if (r11 == r0) goto L27;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L31
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L29
                if (r1 != r2) goto L21
                java.lang.Object r0 = r10.L$2
                com.cccis.cccone.domainobjects.ProtectedWorkfileSearchResults r0 = (com.cccis.cccone.p002domainobjects.ProtectedWorkfileSearchResults) r0
                java.lang.Object r0 = r10.L$1
                com.cccis.cccone.domainobjects.WorkfileSearchResults r0 = (com.cccis.cccone.p002domainobjects.WorkfileSearchResults) r0
                java.lang.Object r10 = r10.L$0
                com.cccis.framework.core.common.objectmodel.ApiResult r10 = (com.cccis.framework.core.common.objectmodel.ApiResult) r10
                kotlin.ResultKt.throwOnFailure(r11)
                return r0
            L21:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L29:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L69
            L2d:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L54
            L31:
                kotlin.ResultKt.throwOnFailure(r11)
                com.cccis.cccone.services.workfile.WorkfileSearchService r11 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                com.cccis.cccone.app.AppViewModel r11 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getAppViewModel$p(r11)
                boolean r11 = r11.getAssignedWorkfileSearchResultsOnly()
                com.cccis.cccone.services.workfile.WorkfileSearchService r1 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                if (r11 == 0) goto L57
                com.cccis.cccone.services.workfile.WorkFileSearchRestApi r11 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getSearchRestApi$p(r1)
                int r1 = r10.$repairFacilityId
                r3 = r10
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                r10.label = r4
                java.lang.Object r11 = r11.searchAssignedAsync(r1, r3)
                if (r11 != r0) goto L54
                goto Lc0
            L54:
                com.cccis.framework.core.common.objectmodel.ApiResult r11 = (com.cccis.framework.core.common.objectmodel.ApiResult) r11
                goto L6b
            L57:
                com.cccis.cccone.services.workfile.WorkFileSearchRestApi r11 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getSearchRestApi$p(r1)
                int r1 = r10.$repairFacilityId
                r4 = r10
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r10.label = r3
                java.lang.Object r11 = r11.searchAsync(r1, r4)
                if (r11 != r0) goto L69
                goto Lc0
            L69:
                com.cccis.framework.core.common.objectmodel.ApiResult r11 = (com.cccis.framework.core.common.objectmodel.ApiResult) r11
            L6b:
                TResponse r1 = r11.response
                com.cccis.cccone.domainobjects.WorkfileSearchResults r1 = (com.cccis.cccone.p002domainobjects.WorkfileSearchResults) r1
                com.cccis.cccone.services.workfile.WorkfileSearchService r3 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                com.cccis.cccone.app.AppViewModel r3 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getAppViewModel$p(r3)
                boolean r3 = r3.isUserTechnician()
                if (r1 == 0) goto Lc2
                com.cccis.cccone.domainobjects.ProtectedWorkfileSearchResults$Companion r4 = com.cccis.cccone.p002domainobjects.ProtectedWorkfileSearchResults.INSTANCE
                com.cccis.cccone.domainobjects.ProtectedWorkfileSearchResults r1 = r4.create(r1, r3)
                com.cccis.cccone.services.workfile.WorkfileSearchService r4 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                java.util.Map r4 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getCachedSearchResults$p(r4)
                int r5 = r10.$repairFacilityId
                java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                r4.put(r5, r1)
                r4 = r1
                com.cccis.cccone.domainobjects.WorkfileSearchResults r4 = (com.cccis.cccone.p002domainobjects.WorkfileSearchResults) r4
                kotlinx.coroutines.MainCoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getMain()
                kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5
                com.cccis.cccone.services.workfile.WorkfileSearchService$searchAsync$2$1 r6 = new com.cccis.cccone.services.workfile.WorkfileSearchService$searchAsync$2$1
                com.cccis.cccone.services.workfile.WorkfileSearchService r7 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                int r8 = r10.$repairFacilityId
                r9 = 0
                r6.<init>(r7, r8, r9)
                kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
                r7 = r10
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r10.L$0 = r11
                r10.L$1 = r4
                java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
                r10.L$2 = r11
                r10.Z$0 = r3
                r10.label = r2
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r7)
                if (r10 != r0) goto Lc1
            Lc0:
                return r0
            Lc1:
                return r4
            Lc2:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.WorkfileSearchService.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileSearchService$searchAsync$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WorkfileSearchService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileSearchService$searchAsync$2$1", f = "WorkfileSearchService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $repairFacilityId;
            int label;
            final /* synthetic */ WorkfileSearchService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(WorkfileSearchService workfileSearchService, int i, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = workfileSearchService;
                this.$repairFacilityId = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$repairFacilityId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.eventBus.post(new WorkfileSearchResultUpdatedEvent(this.$repairFacilityId));
                return Unit.INSTANCE;
            }
        }
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileSearchService
    public Object searchAsync(int i, Continuation<? super WorkfileSearchResults> continuation) throws CCCBusinessLogicException {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, null), continuation);
    }

    @Subscribe
    public final void onWorkfileAttachmentDeleted(PhotoDeletedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.deletedAttachment.isPrimaryPhoto()) {
            updatePrimaryPhoto(event.workFile.getRepairFacilityID(), event.workFile.getId(), null);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileSearchService$onWorkfileAttachmentUpdated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkfileSearchService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileSearchService$onWorkfileAttachmentUpdated$1", f = "WorkfileSearchService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C10381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachmentUpdatedEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10381(WorkFileAttachmentUpdatedEvent workFileAttachmentUpdatedEvent, Continuation<? super C10381> continuation) {
            super(2, continuation);
            this.$event = workFileAttachmentUpdatedEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileSearchService.this.new C10381(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10381) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WorkfileSearchService.this.updatePrimaryPhoto(this.$event.workFile.getRepairFacilityID(), this.$event.workFile.getId(), this.$event.workFileAttachment.guid);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Subscribe
    public final void onWorkfileAttachmentUpdated(WorkFileAttachmentUpdatedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.workFileAttachment.isPrimaryPhoto()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new C10381(event, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePrimaryPhoto(int repairFacilityID, final long workfileId, String primaryPhotoGuid) {
        WorkfileSearchResult workfileSearchResult;
        WorkfileSearchResults cachedSearchResults = getCachedSearchResults(repairFacilityID);
        if (cachedSearchResults == null || (workfileSearchResult = (WorkfileSearchResult) CollectionUtil.single(cachedSearchResults.getSearchResults(), new Predicate() { // from class: com.cccis.cccone.services.workfile.WorkfileSearchService$$ExternalSyntheticLambda0
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return WorkfileSearchService.updatePrimaryPhoto$lambda$0(workfileId, (WorkfileSearchResult) obj);
            }
        })) == null) {
            return;
        }
        workfileSearchResult.setPrimaryPhotoGuid(primaryPhotoGuid);
    }

    static final boolean updatePrimaryPhoto$lambda$0(long j, WorkfileSearchResult item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getId() == j;
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileSearchService
    public WorkfileSearchResults getCachedSearchResults(int repairFacilityId) {
        return this.cachedSearchResults.get(Integer.valueOf(repairFacilityId));
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileSearchService
    public WorkfileSearchResult getCachedSearchResultWithId(int repairFacilityId, final long workfileId) {
        WorkfileSearchResults cachedSearchResults = getCachedSearchResults(repairFacilityId);
        if (cachedSearchResults == null) {
            return null;
        }
        return (WorkfileSearchResult) CollectionUtil.single(cachedSearchResults.getSearchResults(), new Predicate() { // from class: com.cccis.cccone.services.workfile.WorkfileSearchService$$ExternalSyntheticLambda1
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return WorkfileSearchService.getCachedSearchResultWithId$lambda$0(workfileId, (WorkfileSearchResult) obj);
            }
        });
    }

    static final boolean getCachedSearchResultWithId$lambda$0(long j, WorkfileSearchResult item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getId() == j;
    }

    @Override // com.cccis.cccone.services.workfile.IWorkfileSearchService
    public void updateCachedSearchResultWithIdAndVehicle(int repairFacilityId, final long workfileId, Vehicle vehicle) {
        WorkfileSearchResult workfileSearchResult;
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        WorkfileSearchResults cachedSearchResults = getCachedSearchResults(repairFacilityId);
        if (cachedSearchResults == null || (workfileSearchResult = (WorkfileSearchResult) CollectionUtil.single(cachedSearchResults.getSearchResults(), new Predicate() { // from class: com.cccis.cccone.services.workfile.WorkfileSearchService$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.collections.Predicate
            public final boolean filter(Object obj) {
                return WorkfileSearchService.updateCachedSearchResultWithIdAndVehicle$lambda$0(workfileId, (WorkfileSearchResult) obj);
            }
        })) == null) {
            return;
        }
        workfileSearchResult.setVehicleInfo(vehicle);
    }

    static final boolean updateCachedSearchResultWithIdAndVehicle$lambda$0(long j, WorkfileSearchResult item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getId() == j;
    }

    @Subscribe
    public final void onUserLoggedOut(UserLoggedOutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Tracer.traceInfo("User has logged out, stopping workfile search timer", new Object[0]);
        stopTimer();
    }

    @Subscribe
    public final void onUserAuthenticated(UserAuthenticatedEvent event) {
        startTimerIfNecessary();
    }

    @Subscribe
    public final void onUserReauthenticated(UserReauthenticatedEvent event) {
        startTimerIfNecessary();
    }

    private final void startTimerIfNecessary() {
        if (this.timer == null) {
            startTimer();
        }
    }

    private final void startTimer() {
        stopTimer();
        this.timer = new Timer();
        TimerTask timerTask = new TimerTask() { // from class: com.cccis.cccone.services.workfile.WorkfileSearchService$startTimer$timerTask$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.this$0.onRefreshTimerTick();
            }
        };
        Timer timer = this.timer;
        Intrinsics.checkNotNull(timer);
        timer.schedule(timerTask, REFRESH_DURATION, REFRESH_DURATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            Intrinsics.checkNotNull(timer);
            timer.cancel();
            this.timer = null;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileSearchService$onRefreshTimerTick$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSearchService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileSearchService$onRefreshTimerTick$1", f = "WorkfileSearchService.kt", i = {0, 1}, l = {190, 191}, m = "invokeSuspend", n = {"repairFacility", "repairFacility"}, nl = {191, 194}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileSearchService.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.cccis.cccone.services.workfile.WorkfileSearchService.AnonymousClass1.C01161(r8.this$0, null), r8) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2a
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                java.lang.Object r0 = r8.L$0
                com.cccis.cccone.domainobjects.RepairFacility r0 = (com.cccis.cccone.p002domainobjects.RepairFacility) r0
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L28
                goto La2
            L18:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L20:
                java.lang.Object r1 = r8.L$0
                com.cccis.cccone.domainobjects.RepairFacility r1 = (com.cccis.cccone.p002domainobjects.RepairFacility) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L28
                goto L6c
            L28:
                r9 = move-exception
                goto L8e
            L2a:
                kotlin.ResultKt.throwOnFailure(r9)
                com.cccis.cccone.services.workfile.WorkfileSearchService r9 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                com.cccis.framework.core.android.net.NetworkConnectivityService r9 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getNetworkConnectivityService$p(r9)
                boolean r9 = r9.isDeviceOnline()
                if (r9 != 0) goto L4a
                com.cccis.framework.core.android.net.DeviceOfflineException r8 = new com.cccis.framework.core.android.net.DeviceOfflineException
                r8.<init>()
                java.lang.Throwable r8 = (java.lang.Throwable) r8
                java.lang.String r9 = "Failed to refresh search results because device is offline"
                java.lang.Object[] r0 = new java.lang.Object[r2]
                com.cccis.framework.core.common.api.Tracer.traceError(r8, r9, r0)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L4a:
                com.cccis.cccone.services.workfile.WorkfileSearchService r9 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                com.cccis.cccone.app.AppViewModel r9 = com.cccis.cccone.services.workfile.WorkfileSearchService.access$getAppViewModel$p(r9)
                com.cccis.cccone.domainobjects.RepairFacility r1 = r9.getSelectedRepairFacility()
                if (r1 == 0) goto La2
                com.cccis.cccone.services.workfile.WorkfileSearchService r9 = com.cccis.cccone.services.workfile.WorkfileSearchService.this     // Catch: java.lang.Exception -> L28
                int r5 = r1.id     // Catch: java.lang.Exception -> L28
                r6 = r8
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Exception -> L28
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> L28
                r8.L$0 = r7     // Catch: java.lang.Exception -> L28
                r8.label = r4     // Catch: java.lang.Exception -> L28
                java.lang.Object r9 = r9.searchAsync(r5, r6)     // Catch: java.lang.Exception -> L28
                if (r9 != r0) goto L6c
                goto L8d
            L6c:
                kotlinx.coroutines.MainCoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getMain()     // Catch: java.lang.Exception -> L28
                kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9     // Catch: java.lang.Exception -> L28
                com.cccis.cccone.services.workfile.WorkfileSearchService$onRefreshTimerTick$1$1 r4 = new com.cccis.cccone.services.workfile.WorkfileSearchService$onRefreshTimerTick$1$1     // Catch: java.lang.Exception -> L28
                com.cccis.cccone.services.workfile.WorkfileSearchService r5 = com.cccis.cccone.services.workfile.WorkfileSearchService.this     // Catch: java.lang.Exception -> L28
                r6 = 0
                r4.<init>(r5, r6)     // Catch: java.lang.Exception -> L28
                kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4     // Catch: java.lang.Exception -> L28
                r5 = r8
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> L28
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> L28
                r8.L$0 = r1     // Catch: java.lang.Exception -> L28
                r8.label = r3     // Catch: java.lang.Exception -> L28
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r9, r4, r5)     // Catch: java.lang.Exception -> L28
                if (r8 != r0) goto La2
            L8d:
                return r0
            L8e:
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                java.lang.String r0 = "Failed to refresh search results from timer callback."
                java.lang.Object[] r1 = new java.lang.Object[r2]
                com.cccis.framework.core.common.api.Tracer.traceError(r9, r0, r1)
                boolean r9 = com.cccis.framework.core.common.tools.ExceptionUtilKt.isUnauthorizedError(r9)
                if (r9 == 0) goto La2
                com.cccis.cccone.services.workfile.WorkfileSearchService r8 = com.cccis.cccone.services.workfile.WorkfileSearchService.this
                com.cccis.cccone.services.workfile.WorkfileSearchService.access$stopTimer(r8)
            La2:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.services.workfile.WorkfileSearchService.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.cccis.cccone.services.workfile.WorkfileSearchService$onRefreshTimerTick$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WorkfileSearchService.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.cccis.cccone.services.workfile.WorkfileSearchService$onRefreshTimerTick$1$1", f = "WorkfileSearchService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C01161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ WorkfileSearchService this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01161(WorkfileSearchService workfileSearchService, Continuation<? super C01161> continuation) {
                super(2, continuation);
                this.this$0 = workfileSearchService;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01161(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.eventBus.post(WorkfileSearchTimerEvent.INSTANCE);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRefreshTimerTick() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }
}
