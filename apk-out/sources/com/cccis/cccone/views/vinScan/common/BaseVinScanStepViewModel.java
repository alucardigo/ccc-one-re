package com.cccis.cccone.views.vinScan.common;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.vehicle.IVehicleService;
import com.cccis.cccone.services.vehicle.VehicleService;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.IWorkfileLockPromptProvider;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BaseVinScanStepViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0086@¢\u0006\u0002\u0010.R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR0\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/cccone/app/net/EstimatingApiProvider;Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "vehicleService", "Lcom/cccis/cccone/services/vehicle/IVehicleService;", "getVehicleService", "()Lcom/cccis/cccone/services/vehicle/IVehicleService;", "buildSheetInfo", "Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "getBuildSheetInfo", "()Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "setBuildSheetInfo", "(Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;)V", "buildSheetTitle", "", "getBuildSheetTitle", "()Ljava/lang/String;", "value", "", "Lcom/cccis/cccone/domainobjects/VinDecodeVehicle;", "vinDecodeVehicles", "getVinDecodeVehicles", "()Ljava/util/List;", "setVinDecodeVehicles", "(Ljava/util/List;)V", "tryApplyBuildSheet", "", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseVinScanStepViewModel {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;
    private BuildSheetInfo buildSheetInfo;
    private final BuildSheetUtil buildSheetUtil;
    private final EstimatingApiProvider estimatingApiProvider;
    private final EstimatingSessionManager estimatingSessionManager;
    private final IVehicleService vehicleService;
    private List<VinDecodeVehicle> vinDecodeVehicles;
    private final IWorkfileLockPromptProvider workfileLockPromptProvider;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel$tryApplyBuildSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseVinScanStepViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel", f = "BaseVinScanStepViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {70, 74, 75, 78}, m = "tryApplyBuildSheet", n = {"workfile", "vehicle", "standardVehicle", "estimatingService", "workfile", "vehicle", "standardVehicle", "estimatingService", "stdVehicle", "$i$a$-let-BaseVinScanStepViewModel$tryApplyBuildSheet$2", "workfile", "vehicle", "standardVehicle", "estimatingService", "stdVehicle", "$i$a$-let-BaseVinScanStepViewModel$tryApplyBuildSheet$2", "workfile", "vehicle", "standardVehicle", "estimatingService"}, nl = {73, 75, 76, 80}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseVinScanStepViewModel.this.tryApplyBuildSheet(null, null, null, this);
        }
    }

    public BaseVinScanStepViewModel(IAnalyticsService analyticsService, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, IWorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
        Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
        this.analyticsService = analyticsService;
        this.appViewModel = appViewModel;
        this.estimatingApiProvider = estimatingApiProvider;
        this.estimatingSessionManager = estimatingSessionManager;
        this.workfileLockPromptProvider = workfileLockPromptProvider;
        this.buildSheetUtil = buildSheetUtil;
        this.vehicleService = new VehicleService(estimatingApiProvider);
        this.vinDecodeVehicles = new ArrayList();
    }

    public final IVehicleService getVehicleService() {
        return this.vehicleService;
    }

    public final BuildSheetInfo getBuildSheetInfo() {
        return this.buildSheetInfo;
    }

    public final void setBuildSheetInfo(BuildSheetInfo buildSheetInfo) {
        this.buildSheetInfo = buildSheetInfo;
    }

    public final String getBuildSheetTitle() {
        BuildSheetInfo buildSheetInfo = this.buildSheetInfo;
        if (buildSheetInfo == null) {
            return BaseVinScanStepViewModelKt.checkingBuildSheetMsg;
        }
        return buildSheetInfo != null ? Intrinsics.areEqual((Object) buildSheetInfo.getWasBuildSheetUsed(), (Object) false) : false ? BaseVinScanStepViewModelKt.checkingBuildSheetMsg : BaseVinScanStepViewModelKt.applyBuildSheetMsg;
    }

    public final List<VinDecodeVehicle> getVinDecodeVehicles() {
        return this.vinDecodeVehicles;
    }

    public final void setVinDecodeVehicles(List<VinDecodeVehicle> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.vinDecodeVehicles.clear();
        this.vinDecodeVehicles.addAll(value);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x015b, code lost:
    
        if (r1 == r9) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object tryApplyBuildSheet(com.cccis.cccone.p002domainobjects.WorkFile r18, com.cccis.cccone.p002domainobjects.Vehicle r19, com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle r20, kotlin.coroutines.Continuation<? super java.lang.Boolean> r21) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel.tryApplyBuildSheet(com.cccis.cccone.domainobjects.WorkFile, com.cccis.cccone.domainobjects.Vehicle, com.cccis.cccone.domainobjects.vehicle.StandardVehicle, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
