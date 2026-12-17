package com.cccis.cccone.views.workFile.areas.workOrders;

import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.Estimate;
import com.cccis.cccone.p002domainobjects.EstimateKt;
import com.cccis.cccone.p002domainobjects.EstimateLineItem;
import com.cccis.cccone.p002domainobjects.GenericLineSourceType;
import com.cccis.cccone.p002domainobjects.PermissionCodes;
import com.cccis.cccone.p002domainobjects.User;
import com.cccis.cccone.p002domainobjects.WorkOrder;
import com.cccis.cccone.p002domainobjects.WorkOrderDetails;
import com.cccis.cccone.p002domainobjects.WorkOrderDetailsLineItem;
import com.cccis.cccone.p002domainobjects.WorkOrdersKt;
import com.cccis.cccone.p002domainobjects.WorkerType;
import com.cccis.cccone.services.workfile.EstimateErrorType;
import com.cccis.cccone.services.workfile.EstimateResult;
import com.cccis.cccone.services.workfile.IEstimateController;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.services.workfile.WorkOrderDetailsResult;
import com.cccis.cccone.services.workfile.WorkOrdersError;
import com.cccis.cccone.services.workfile.WorkOrdersResult;
import com.cccis.cccone.services.workfile.WorkfileError;
import com.cccis.cccone.views.navigationHub.RepairFacilityViewModel;
import com.cccis.cccone.views.workFile.areas.workOrders.details.EstimateLineItemDto;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDto;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsFinalItemDtoKt;
import com.cccis.cccone.views.workFile.areas.workOrders.details.WorkOrderDetailsLineItemDto;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.collections.CollectionExtensionsKt;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkOrdersViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010,\u001a\u0004\u0018\u00010-H\u0096@¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u0004\u0018\u00010-H\u0082@¢\u0006\u0002\u0010.J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u00104J\u0016\u00105\u001a\u0002062\u0006\u00102\u001a\u000203H\u0082@¢\u0006\u0002\u00104J\u001c\u00107\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002080\u0011H\u0002J:\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u00112\u0006\u0010;\u001a\u00020 2\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020 \u0018\u00010=H\u0002J\b\u0010>\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006@"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewModel;", "Lcom/cccis/cccone/views/workFile/areas/workOrders/IWorkOrdersViewModel;", "estimateController", "Lcom/cccis/cccone/services/workfile/IEstimateController;", "settings", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersSettings;", "workfileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "workfile", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/cccone/services/workfile/IEstimateController;Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersSettings;Lcom/cccis/cccone/services/workfile/IWorkfileService;Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "workOrders", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderViewModel;", "getWorkOrders", "()Ljava/util/List;", "setWorkOrders", "(Ljava/util/List;)V", "userType", "Lcom/cccis/cccone/constants/EventNames$UserType;", "getUserType", "()Lcom/cccis/cccone/constants/EventNames$UserType;", "emptyWorkOrdersErrorText", "", "getEmptyWorkOrdersErrorText", "()Ljava/lang/String;", "viewLaborAsUnits", "", "getViewLaborAsUnits", "()Z", "currentUserWorkerId", "", "isUserTechnician", "currentUser", "Lcom/cccis/cccone/domainobjects/User;", "workOrdersLoadRequestCompleted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getWorkOrdersLoadRequestCompleted", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "loadWorkOrdersAsync", "Lcom/cccis/cccone/services/workfile/WorkOrdersError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadWorkOrdersInternalAsync", "getWorkOrderDetails", "Lcom/cccis/cccone/views/workFile/areas/workOrders/ParcelDataOrError;", "laborAssignmentId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadWorkOrderDetailsData", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrderDetailsAndEstimateResult;", "updateModel", "Lcom/cccis/cccone/domainobjects/WorkOrder;", "buildAndFilterModels", "orders", "shouldShowAssignedHours", "selector", "Lkotlin/Function1;", "canViewAllWorkOrders", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkOrdersViewModel implements IWorkOrdersViewModel {
    private final User currentUser;
    private final int currentUserWorkerId;
    private final String emptyWorkOrdersErrorText;
    private final IEstimateController estimateController;
    private final boolean isUserTechnician;
    private final WorkOrdersSettings settings;
    private final EventNames.UserType userType;
    private final boolean viewLaborAsUnits;
    private List<WorkOrderViewModel> workOrders;
    private final AtomicBoolean workOrdersLoadRequestCompleted;
    private final WorkfileViewModel workfile;
    private final IWorkfileService workfileService;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$getWorkOrderDetails$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkOrdersViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel", f = "WorkOrdersViewModel.kt", i = {0}, l = {66}, m = "getWorkOrderDetails", n = {"laborAssignmentId"}, nl = {67}, s = {"J$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkOrdersViewModel.this.getWorkOrderDetails(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$loadWorkOrderDetailsData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkOrdersViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel", f = "WorkOrdersViewModel.kt", i = {0, 1, 1}, l = {81, 87}, m = "loadWorkOrderDetailsData", n = {"laborAssignmentId", "workOrdersResult", "laborAssignmentId"}, nl = {83, 89}, s = {"J$0", "L$0", "J$0"}, v = 2)
    static final class C11931 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C11931(Continuation<? super C11931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkOrdersViewModel.this.loadWorkOrderDetailsData(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$loadWorkOrdersAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkOrdersViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel", f = "WorkOrdersViewModel.kt", i = {}, l = {50}, m = "loadWorkOrdersAsync", n = {}, nl = {336}, s = {}, v = 2)
    static final class C11941 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11941(Continuation<? super C11941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkOrdersViewModel.this.loadWorkOrdersAsync(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$loadWorkOrdersInternalAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkOrdersViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel", f = "WorkOrdersViewModel.kt", i = {}, l = {54}, m = "loadWorkOrdersInternalAsync", n = {}, nl = {56}, s = {}, v = 2)
    static final class C11951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11951(Continuation<? super C11951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WorkOrdersViewModel.this.loadWorkOrdersInternalAsync(this);
        }
    }

    public WorkOrdersViewModel(IEstimateController estimateController, WorkOrdersSettings settings, IWorkfileService workfileService, WorkfileViewModel workfile, AppViewModel appViewModel, ResourceResolver resources) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(estimateController, "estimateController");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(workfileService, "workfileService");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.estimateController = estimateController;
        this.settings = settings;
        this.workfileService = workfileService;
        this.workfile = workfile;
        this.workOrders = CollectionsKt.emptyList();
        this.userType = workfile.getCurrentUserType();
        this.emptyWorkOrdersErrorText = resources.getString(R.string.emptyWorkOrders);
        RepairFacilityViewModel selectedRepairFacilityViewModel = appViewModel.getSelectedRepairFacilityViewModel();
        this.viewLaborAsUnits = (selectedRepairFacilityViewModel == null || (bool = selectedRepairFacilityViewModel.showLaborAsUnits) == null) ? false : bool.booleanValue();
        this.currentUserWorkerId = appViewModel.getWorkerId();
        this.isUserTechnician = appViewModel.isUserTechnician();
        User user = appViewModel.getUser();
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        this.currentUser = user;
        this.workOrdersLoadRequestCompleted = new AtomicBoolean(false);
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public List<WorkOrderViewModel> getWorkOrders() {
        return this.workOrders;
    }

    public void setWorkOrders(List<WorkOrderViewModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.workOrders = list;
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public EventNames.UserType getUserType() {
        return this.userType;
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public String getEmptyWorkOrdersErrorText() {
        return this.emptyWorkOrdersErrorText;
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public boolean getViewLaborAsUnits() {
        return this.viewLaborAsUnits;
    }

    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public AtomicBoolean getWorkOrdersLoadRequestCompleted() {
        return this.workOrdersLoadRequestCompleted;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public Object loadWorkOrdersAsync(Continuation<? super WorkOrdersError> continuation) {
        C11941 c11941;
        if (continuation instanceof C11941) {
            c11941 = (C11941) continuation;
            if ((c11941.label & Integer.MIN_VALUE) != 0) {
                c11941.label -= Integer.MIN_VALUE;
            } else {
                c11941 = new C11941(continuation);
            }
        } else {
            c11941 = new C11941(continuation);
        }
        Object objLoadWorkOrdersInternalAsync = c11941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11941.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadWorkOrdersInternalAsync);
            c11941.label = 1;
            objLoadWorkOrdersInternalAsync = loadWorkOrdersInternalAsync(c11941);
            if (objLoadWorkOrdersInternalAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLoadWorkOrdersInternalAsync);
        }
        getWorkOrdersLoadRequestCompleted().getAndSet(true);
        return objLoadWorkOrdersInternalAsync;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadWorkOrdersInternalAsync(Continuation<? super WorkOrdersError> continuation) {
        C11951 c11951;
        if (continuation instanceof C11951) {
            c11951 = (C11951) continuation;
            if ((c11951.label & Integer.MIN_VALUE) != 0) {
                c11951.label -= Integer.MIN_VALUE;
            } else {
                c11951 = new C11951(continuation);
            }
        } else {
            c11951 = new C11951(continuation);
        }
        Object workOrdersAsync = c11951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11951.label;
        if (i == 0) {
            ResultKt.throwOnFailure(workOrdersAsync);
            IWorkfileService iWorkfileService = this.workfileService;
            long id = this.workfile.getId();
            c11951.label = 1;
            workOrdersAsync = iWorkfileService.getWorkOrdersAsync(id, c11951);
            if (workOrdersAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(workOrdersAsync);
        }
        WorkOrdersResult workOrdersResult = (WorkOrdersResult) workOrdersAsync;
        if (workOrdersResult.getError() != null) {
            return workOrdersResult.getError();
        }
        List<WorkOrder> result = workOrdersResult.getResult();
        Intrinsics.checkNotNull(result);
        setWorkOrders(updateModel(result));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.cccone.views.workFile.areas.workOrders.IWorkOrdersViewModel
    public Object getWorkOrderDetails(long j, Continuation<? super ParcelDataOrError> continuation) {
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
        Object objLoadWorkOrderDetailsData = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objLoadWorkOrderDetailsData);
            anonymousClass1.J$0 = j;
            anonymousClass1.label = 1;
            objLoadWorkOrderDetailsData = loadWorkOrderDetailsData(j, anonymousClass1);
            if (objLoadWorkOrderDetailsData == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(objLoadWorkOrderDetailsData);
        }
        WorkOrderDetailsAndEstimateResult workOrderDetailsAndEstimateResult = (WorkOrderDetailsAndEstimateResult) objLoadWorkOrderDetailsData;
        if (workOrderDetailsAndEstimateResult.hasError()) {
            WorkfileError workOrderDetailsError = workOrderDetailsAndEstimateResult.getWorkOrderDetailsError();
            if (workOrderDetailsError == null) {
                workOrderDetailsError = workOrderDetailsAndEstimateResult.getEstimateError();
            }
            return new ParcelDataOrError(null, workOrderDetailsError, 1, null);
        }
        Companion companion = INSTANCE;
        WorkOrderDetails workOrderDetails = workOrderDetailsAndEstimateResult.getWorkOrderDetails();
        Intrinsics.checkNotNull(workOrderDetails);
        List<WorkOrderDetailsLineItem> items = workOrderDetails.getItems();
        Estimate estimate = workOrderDetailsAndEstimateResult.getEstimate();
        return new ParcelDataOrError(companion.matchWorkOrderDetailsWithEstimateLines(items, estimate != null ? estimate.getEstimateLineItems() : null, !this.settings.getShouldHideAssignedHoursForTechnicians()), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object loadWorkOrderDetailsData(long j, Continuation<? super WorkOrderDetailsAndEstimateResult> continuation) {
        C11931 c11931;
        long j2;
        WorkOrderDetailsResult workOrderDetailsResult;
        EstimateResult estimateResult;
        if (continuation instanceof C11931) {
            c11931 = (C11931) continuation;
            if ((c11931.label & Integer.MIN_VALUE) != 0) {
                c11931.label -= Integer.MIN_VALUE;
            } else {
                c11931 = new C11931(continuation);
            }
        } else {
            c11931 = new C11931(continuation);
        }
        C11931 c11932 = c11931;
        Object workOrderDetailsAsync = c11932.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11932.label;
        if (i != 0) {
            if (i == 1) {
                j2 = c11932.J$0;
                ResultKt.throwOnFailure(workOrderDetailsAsync);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j3 = c11932.J$0;
                workOrderDetailsResult = (WorkOrderDetailsResult) c11932.L$0;
                ResultKt.throwOnFailure(workOrderDetailsAsync);
            }
            estimateResult = (EstimateResult) workOrderDetailsAsync;
            if (estimateResult.getError() == null && estimateResult.getError().getType() != EstimateErrorType.NoEstimate) {
                return new WorkOrderDetailsAndEstimateResult(estimateResult.getError());
            }
            WorkOrderDetails result = workOrderDetailsResult.getResult();
            Intrinsics.checkNotNull(result);
            return new WorkOrderDetailsAndEstimateResult(result, estimateResult.getResult());
        }
        ResultKt.throwOnFailure(workOrderDetailsAsync);
        IWorkfileService iWorkfileService = this.workfileService;
        long id = this.workfile.getId();
        c11932.J$0 = j;
        c11932.label = 1;
        workOrderDetailsAsync = iWorkfileService.getWorkOrderDetailsAsync(id, j, c11932);
        if (workOrderDetailsAsync != coroutine_suspended) {
            j2 = j;
        }
        return coroutine_suspended;
        WorkOrderDetailsResult workOrderDetailsResult2 = (WorkOrderDetailsResult) workOrderDetailsAsync;
        if (workOrderDetailsResult2.getError() != null) {
            return new WorkOrderDetailsAndEstimateResult(workOrderDetailsResult2.getError());
        }
        IEstimateController iEstimateController = this.estimateController;
        c11932.L$0 = workOrderDetailsResult2;
        c11932.J$0 = j2;
        c11932.label = 2;
        Object estimate = iEstimateController.getEstimate(c11932);
        if (estimate != coroutine_suspended) {
            workOrderDetailsAsync = estimate;
            workOrderDetailsResult = workOrderDetailsResult2;
            estimateResult = (EstimateResult) workOrderDetailsAsync;
            if (estimateResult.getError() == null) {
            }
            WorkOrderDetails result2 = workOrderDetailsResult.getResult();
            Intrinsics.checkNotNull(result2);
            return new WorkOrderDetailsAndEstimateResult(result2, estimateResult.getResult());
        }
        return coroutine_suspended;
    }

    private final List<WorkOrderViewModel> updateModel(List<WorkOrder> workOrders) {
        boolean z = true;
        if (canViewAllWorkOrders()) {
            return buildAndFilterModels(workOrders, true, null);
        }
        if (getUserType() == EventNames.UserType.Technician && this.settings.getShouldHideAssignedHoursForTechnicians()) {
            z = false;
        }
        return buildAndFilterModels(workOrders, z, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WorkOrdersViewModel.updateModel$lambda$0(this.f$0, (WorkOrder) obj));
            }
        });
    }

    static final boolean updateModel$lambda$0(WorkOrdersViewModel workOrdersViewModel, WorkOrder workOrder) {
        Intrinsics.checkNotNullParameter(workOrder, "workOrder");
        WorkerType workerTypeAsWorkerType = WorkOrdersKt.asWorkerType(workOrder.getWorkerType());
        if (workerTypeAsWorkerType == null) {
            return false;
        }
        if (workerTypeAsWorkerType == WorkerType.Worker && workOrder.getAbstractWorkerId() == workOrdersViewModel.currentUserWorkerId) {
            return true;
        }
        if (workerTypeAsWorkerType == WorkerType.Team) {
            Boolean isTeamMember = workOrder.getIsTeamMember();
            if (isTeamMember == null) {
                Tracer.traceError(new CCCBusinessLogicException("Unable to determine if the user is part of a team for work order: " + workOrder.getLaborAssignmentId(), null, 0, 6, null), "WorkOrdersViewModel::buildAndFilterModels error", new Object[0]);
                return false;
            }
            if (isTeamMember.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    private final List<WorkOrderViewModel> buildAndFilterModels(List<WorkOrder> orders, boolean shouldShowAssignedHours, Function1<? super WorkOrder, Boolean> selector) {
        ArrayList arrayList = new ArrayList(orders.size());
        for (WorkOrder workOrder : orders) {
            if (selector != null && !selector.invoke(workOrder).booleanValue()) {
                workOrder = null;
            }
            if (workOrder != null) {
                arrayList.add(WorkOrderViewModel.INSTANCE.create(workOrder, shouldShowAssignedHours));
            }
        }
        ArrayList arrayList2 = arrayList;
        CollectionsKt.sortWith(arrayList2, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WorkOrdersViewModel.buildAndFilterModels$lambda$0$1((WorkOrderViewModel) obj, (WorkOrderViewModel) obj2);
            }
        });
        if (!arrayList.isEmpty()) {
            ((WorkOrderViewModel) CollectionsKt.last((List) arrayList2)).setLastInList(true);
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildAndFilterModels$lambda$0$1(WorkOrderViewModel workOrderViewModel, WorkOrderViewModel workOrderViewModel2) {
        String lowerCase = workOrderViewModel.getWorkerName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = workOrderViewModel2.getWorkerName().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase.compareTo(lowerCase2);
    }

    private final boolean canViewAllWorkOrders() {
        if (this.isUserTechnician) {
            return false;
        }
        return this.currentUser.hasPermission(PermissionCodes.ManageLaborAssignments) || this.currentUser.hasPermission(PermissionCodes.ViewWageInfo) || this.currentUser.hasPermission(PermissionCodes.ManageLaborDashboard);
    }

    /* JADX INFO: compiled from: WorkOrdersViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewModel$Companion;", "", "<init>", "()V", "matchWorkOrderDetailsWithEstimateLines", "", "Lcom/cccis/cccone/views/workFile/areas/workOrders/details/WorkOrderDetailsFinalItemDto;", "workOrderLines", "Lcom/cccis/cccone/domainobjects/WorkOrderDetailsLineItem;", "estimateLines", "Lcom/cccis/cccone/domainobjects/EstimateLineItem;", "showAssignedHours", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<WorkOrderDetailsFinalItemDto> matchWorkOrderDetailsWithEstimateLines(List<WorkOrderDetailsLineItem> workOrderLines, final List<EstimateLineItem> estimateLines, final boolean showAssignedHours) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(workOrderLines, "workOrderLines");
            if (estimateLines == null || estimateLines.isEmpty()) {
                List<WorkOrderDetailsLineItem> list = workOrderLines;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new WorkOrderDetailsFinalItemDto(WorkOrderDetailsFinalItemDtoKt.toWorkOrderDetailsLineItemDto((WorkOrderDetailsLineItem) it.next()), null, showAssignedHours, false));
                }
                return arrayList2;
            }
            final Grouping grouping = new Grouping(null, null);
            List<WorkOrderDetailsFinalItemDto> listCompactMap = CollectionExtensionsKt.compactMap(workOrderLines, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkOrdersViewModel.Companion.matchWorkOrderDetailsWithEstimateLines$lambda$1(grouping, showAssignedHours, estimateLines, (WorkOrderDetailsLineItem) obj);
                }
            });
            CollectionsKt.sortWith(listCompactMap, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$Companion$$ExternalSyntheticLambda1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return WorkOrdersViewModel.Companion.matchWorkOrderDetailsWithEstimateLines$lambda$2$0((WorkOrderDetailsFinalItemDto) obj, (WorkOrderDetailsFinalItemDto) obj2);
                }
            });
            List list2 = listCompactMap;
            if (!list2.isEmpty()) {
                arrayList = CollectionExtensionsKt.compactMap(estimateLines, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$Companion$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkOrdersViewModel.Companion.matchWorkOrderDetailsWithEstimateLines$lambda$3(showAssignedHours, (EstimateLineItem) obj);
                    }
                });
                CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$Companion$$ExternalSyntheticLambda3
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return WorkOrdersViewModel.Companion.matchWorkOrderDetailsWithEstimateLines$lambda$4$0((Grouping) obj, (Grouping) obj2);
                    }
                });
            } else {
                arrayList = new ArrayList();
            }
            if (arrayList.isEmpty()) {
                return !list2.isEmpty() ? CollectionsKt.plus((Collection) list2, (Iterable) grouping.getItems()) : grouping.getItems();
            }
            ArrayList arrayList3 = new ArrayList();
            int lastIndex = CollectionsKt.getLastIndex(arrayList);
            for (WorkOrderDetailsFinalItemDto workOrderDetailsFinalItemDto : listCompactMap) {
                int i = lastIndex;
                while (true) {
                    if (-1 < i) {
                        Grouping grouping2 = (Grouping) arrayList.get(i);
                        Integer headerLineNumber = grouping2.getHeaderLineNumber();
                        if (headerLineNumber != null) {
                            EstimateLineItemDto estimateItem = workOrderDetailsFinalItemDto.getEstimateItem();
                            Intrinsics.checkNotNull(estimateItem);
                            Long lineNumber = estimateItem.getLineNumber();
                            Intrinsics.checkNotNull(lineNumber);
                            if (lineNumber.longValue() > headerLineNumber.intValue()) {
                                grouping2.getItems().add(workOrderDetailsFinalItemDto);
                                break;
                            }
                        }
                        i--;
                    } else {
                        arrayList3.add(workOrderDetailsFinalItemDto);
                        break;
                    }
                }
            }
            return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList3, (Iterable) CollectionsKt.flatten(CollectionExtensionsKt.compactMap(arrayList, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewModel$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkOrdersViewModel.Companion.matchWorkOrderDetailsWithEstimateLines$lambda$6((Grouping) obj);
                }
            }))), (Iterable) grouping.getItems());
        }

        static final WorkOrderDetailsFinalItemDto matchWorkOrderDetailsWithEstimateLines$lambda$1(Grouping grouping, boolean z, List list, WorkOrderDetailsLineItem item) {
            Object next;
            Intrinsics.checkNotNullParameter(item, "item");
            Integer estimateLineKey = item.getEstimateLineKey();
            if (estimateLineKey != null) {
                int iIntValue = estimateLineKey.intValue();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Integer estimateLineKey2 = ((EstimateLineItem) next).getEstimateLineKey();
                    if (estimateLineKey2 != null && estimateLineKey2.intValue() == iIntValue) {
                        break;
                    }
                }
                EstimateLineItem estimateLineItem = (EstimateLineItem) next;
                if (estimateLineItem != null) {
                    WorkOrderDetailsLineItemDto workOrderDetailsLineItemDto = WorkOrderDetailsFinalItemDtoKt.toWorkOrderDetailsLineItemDto(item);
                    EstimateLineItemDto estimateLineItemDto = WorkOrderDetailsFinalItemDtoKt.toEstimateLineItemDto(estimateLineItem);
                    GenericLineSourceType genericLineSourceType = GenericLineSourceType.Header;
                    Integer lineType = estimateLineItem.getLineType();
                    return new WorkOrderDetailsFinalItemDto(workOrderDetailsLineItemDto, estimateLineItemDto, z, genericLineSourceType == (lineType != null ? EstimateKt.asLineType(lineType) : null));
                }
            }
            grouping.getItems().add(new WorkOrderDetailsFinalItemDto(WorkOrderDetailsFinalItemDtoKt.toWorkOrderDetailsLineItemDto(item), null, z, false));
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int matchWorkOrderDetailsWithEstimateLines$lambda$2$0(WorkOrderDetailsFinalItemDto workOrderDetailsFinalItemDto, WorkOrderDetailsFinalItemDto workOrderDetailsFinalItemDto2) {
            EstimateLineItemDto estimateItem = workOrderDetailsFinalItemDto.getEstimateItem();
            Intrinsics.checkNotNull(estimateItem);
            Long lineNumber = estimateItem.getLineNumber();
            Intrinsics.checkNotNull(lineNumber);
            long jLongValue = lineNumber.longValue();
            EstimateLineItemDto estimateItem2 = workOrderDetailsFinalItemDto2.getEstimateItem();
            Intrinsics.checkNotNull(estimateItem2);
            Long lineNumber2 = estimateItem2.getLineNumber();
            Intrinsics.checkNotNull(lineNumber2);
            return Intrinsics.compare(jLongValue, lineNumber2.longValue());
        }

        static final Grouping matchWorkOrderDetailsWithEstimateLines$lambda$3(boolean z, EstimateLineItem estimateLineItem) {
            Intrinsics.checkNotNullParameter(estimateLineItem, "estimateLineItem");
            Integer lineType = estimateLineItem.getLineType();
            if ((lineType != null ? EstimateKt.asLineType(lineType) : null) != GenericLineSourceType.Header) {
                return null;
            }
            WorkOrderDetailsFinalItemDto workOrderDetailsFinalItemDtoCreateHeaderItem = WorkOrderDetailsFinalItemDto.INSTANCE.createHeaderItem(WorkOrderDetailsFinalItemDtoKt.toEstimateLineItemDto(estimateLineItem), z);
            Long lineNumber = estimateLineItem.getLineNumber();
            Intrinsics.checkNotNull(lineNumber);
            return new Grouping(workOrderDetailsFinalItemDtoCreateHeaderItem, Integer.valueOf((int) lineNumber.longValue()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int matchWorkOrderDetailsWithEstimateLines$lambda$4$0(Grouping grouping, Grouping grouping2) {
            Integer headerLineNumber = grouping.getHeaderLineNumber();
            Intrinsics.checkNotNull(headerLineNumber);
            int iIntValue = headerLineNumber.intValue();
            Integer headerLineNumber2 = grouping2.getHeaderLineNumber();
            Intrinsics.checkNotNull(headerLineNumber2);
            return Intrinsics.compare(iIntValue, headerLineNumber2.intValue());
        }

        static final List matchWorkOrderDetailsWithEstimateLines$lambda$6(Grouping mappedGroup) {
            Intrinsics.checkNotNullParameter(mappedGroup, "mappedGroup");
            if (mappedGroup.getHeaderLineNumber() != null) {
                if (mappedGroup.getItems().size() > 1) {
                    return mappedGroup.getItems();
                }
                return null;
            }
            return mappedGroup.getItems();
        }
    }
}
