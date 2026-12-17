package com.cccis.cccone.views.workFile;

import android.os.Bundle;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.vinScan.VinScanUtil;
import com.cccis.cccone.views.workFile.areas.overview.WorkfileOverviewViewController;
import com.cccis.cccone.views.workFile.areas.photos.WorkfilePhotosTabViewController;
import com.cccis.cccone.views.workFile.areas.vehicle.WorkfileVehicleViewController;
import com.cccis.cccone.views.workFile.areas.workOrders.WorkOrdersViewController;
import com.cccis.framework.ui.android.ViewController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: WorkfileSmartNavigator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0006\u0010\u001d\u001a\u00020\u001cJ\u0010\u0010\u001e\u001a\u00020\u001c*\u0006\u0012\u0002\b\u00030\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileSmartNavigator;", "", "isWorkflowEnabled", "", "isTechnician", "isRepairOrder", "hasManyPhotos", "canViewWorkOrders", "vehicleVC", "Lcom/cccis/cccone/views/workFile/areas/vehicle/WorkfileVehicleViewController;", "photosVC", "Lcom/cccis/cccone/views/workFile/areas/photos/WorkfilePhotosTabViewController;", "overviewVC", "Lcom/cccis/cccone/views/workFile/areas/overview/WorkfileOverviewViewController;", "workOrdersVC", "Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewController;", "savedInstanceState", "Landroid/os/Bundle;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "workfileViewController", "Lcom/cccis/cccone/views/workFile/WorkfileViewController;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "<init>", "(ZZZZZLcom/cccis/cccone/views/workFile/areas/vehicle/WorkfileVehicleViewController;Lcom/cccis/cccone/views/workFile/areas/photos/WorkfilePhotosTabViewController;Lcom/cccis/cccone/views/workFile/areas/overview/WorkfileOverviewViewController;Lcom/cccis/cccone/views/workFile/areas/workOrders/WorkOrdersViewController;Landroid/os/Bundle;Lkotlinx/coroutines/CoroutineScope;Lcom/cccis/cccone/views/workFile/WorkfileViewController;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "restoredToTab", "executeNavigateIfNeeded", "", "navigateIfNeeded", "enableView", "Lcom/cccis/framework/ui/android/ViewController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileSmartNavigator {
    public static final int $stable = 8;
    private final boolean canViewWorkOrders;
    private final IClientFeatureService clientFeatureService;
    private final CoroutineScope coroutineScope;
    private final boolean hasManyPhotos;
    private final boolean isRepairOrder;
    private final boolean isTechnician;
    private final boolean isWorkflowEnabled;
    private final WorkfileOverviewViewController overviewVC;
    private final WorkfilePhotosTabViewController photosVC;
    private final boolean restoredToTab;
    private final WorkfileVehicleViewController vehicleVC;
    private final WorkOrdersViewController workOrdersVC;
    private final WorkfileViewController workfileViewController;

    public WorkfileSmartNavigator(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, WorkfileVehicleViewController vehicleVC, WorkfilePhotosTabViewController photosVC, WorkfileOverviewViewController workfileOverviewViewController, WorkOrdersViewController workOrdersViewController, Bundle bundle, CoroutineScope coroutineScope, WorkfileViewController workfileViewController, IClientFeatureService clientFeatureService) {
        Intrinsics.checkNotNullParameter(vehicleVC, "vehicleVC");
        Intrinsics.checkNotNullParameter(photosVC, "photosVC");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(workfileViewController, "workfileViewController");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        this.isWorkflowEnabled = z;
        this.isTechnician = z2;
        this.isRepairOrder = z3;
        this.hasManyPhotos = z4;
        this.canViewWorkOrders = z5;
        this.vehicleVC = vehicleVC;
        this.photosVC = photosVC;
        this.overviewVC = workfileOverviewViewController;
        this.workOrdersVC = workOrdersViewController;
        this.coroutineScope = coroutineScope;
        this.workfileViewController = workfileViewController;
        this.clientFeatureService = clientFeatureService;
        this.restoredToTab = (bundle != null ? Integer.valueOf(bundle.getInt("selectedTabIndex")) : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeNavigateIfNeeded() {
        boolean z = this.isWorkflowEnabled;
        boolean z2 = this.isTechnician;
        if (!z) {
            if (z2) {
                if (this.hasManyPhotos) {
                    enableView(this.vehicleVC);
                    return;
                } else {
                    enableView(this.photosVC);
                    return;
                }
            }
            if (VinScanUtil.INSTANCE.isVinScanAllowed(this.workfileViewController.getWorkfile(), this.isTechnician, this.clientFeatureService)) {
                enableView(this.vehicleVC);
                return;
            }
            if (this.hasManyPhotos) {
                WorkfileOverviewViewController workfileOverviewViewController = this.overviewVC;
                if (workfileOverviewViewController != null) {
                    enableView(workfileOverviewViewController);
                    return;
                }
                return;
            }
            enableView(this.photosVC);
            return;
        }
        if (z2) {
            if (this.isRepairOrder && this.canViewWorkOrders) {
                WorkOrdersViewController workOrdersViewController = this.workOrdersVC;
                if (workOrdersViewController != null) {
                    enableView(workOrdersViewController);
                    return;
                }
                return;
            }
            if (this.hasManyPhotos) {
                enableView(this.vehicleVC);
                return;
            } else {
                enableView(this.photosVC);
                return;
            }
        }
        if (VinScanUtil.INSTANCE.isVinScanAllowed(this.workfileViewController.getWorkfile(), this.isTechnician, this.clientFeatureService)) {
            enableView(this.vehicleVC);
            return;
        }
        if (this.hasManyPhotos) {
            WorkfileOverviewViewController workfileOverviewViewController2 = this.overviewVC;
            if (workfileOverviewViewController2 != null) {
                enableView(workfileOverviewViewController2);
                return;
            }
            return;
        }
        enableView(this.photosVC);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.WorkfileSmartNavigator$navigateIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileSmartNavigator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.WorkfileSmartNavigator$navigateIfNeeded$1", f = "WorkfileSmartNavigator.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, nl = {98}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileSmartNavigator.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(20L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WorkfileSmartNavigator.this.executeNavigateIfNeeded();
            return Unit.INSTANCE;
        }
    }

    public final void navigateIfNeeded() {
        if (this.restoredToTab) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(null), 3, null);
    }

    private final void enableView(ViewController<?> viewController) {
        this.workfileViewController.setExecuteBounceAnimation(true);
        this.workfileViewController.enableViewController(viewController);
    }
}
