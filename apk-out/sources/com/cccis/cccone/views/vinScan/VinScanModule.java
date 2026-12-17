package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.vinDecode.VinDecodeRestApi;
import com.cccis.cccone.services.workfile.IWorkfileService;
import com.cccis.cccone.views.common.VideoCaptureModule;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewModel;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: VinScanModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanModule;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module(includes = {VideoCaptureModule.class})
public final class VinScanModule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: VinScanModule.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007JH\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J@\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0007J@\u0010\"\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010 \u001a\u00020!H\u0007¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanModule$Companion;", "", "<init>", "()V", "provideSelectWorkfileViewModelFactory", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel$Factory;", "vinScanProcessorFactory", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "provideVinScanProcessorFactory", "workFileService", "Lcom/cccis/cccone/services/workfile/IWorkfileService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimatingSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "provideVinDecodeRestApi", "Lcom/cccis/cccone/services/vinDecode/VinDecodeRestApi;", "retrofit", "Lretrofit2/Retrofit;", "provideVinScannerViewModel", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "vinDecodeRestApi", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "provideManualVinViewModel", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Provides
        @ViewScope
        public final SelectWorkfileViewModel.Factory provideSelectWorkfileViewModelFactory(VinScanProcessor.Factory vinScanProcessorFactory) {
            Intrinsics.checkNotNullParameter(vinScanProcessorFactory, "vinScanProcessorFactory");
            return new SelectWorkfileViewModel.Factory(vinScanProcessorFactory);
        }

        @Provides
        @ViewScope
        public final VinScanProcessor.Factory provideVinScanProcessorFactory(IWorkfileService workFileService, AttachmentService attachmentService, AppViewModel appViewModel, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider) {
            Intrinsics.checkNotNullParameter(workFileService, "workFileService");
            Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            return new VinScanProcessor.Factory(workFileService, attachmentService, appViewModel, analyticsService, clientFeatureService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider);
        }

        @Provides
        @ViewScope
        public final VinDecodeRestApi provideVinDecodeRestApi(Retrofit retrofit) {
            Intrinsics.checkNotNullParameter(retrofit, "retrofit");
            Object objCreate = retrofit.create(VinDecodeRestApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (VinDecodeRestApi) objCreate;
        }

        @Provides
        @ViewScope
        public final VinScannerViewModel provideVinScannerViewModel(VinDecodeRestApi vinDecodeRestApi, AppViewModel appViewModel, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
            Intrinsics.checkNotNullParameter(vinDecodeRestApi, "vinDecodeRestApi");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            return new VinScannerViewModel(vinDecodeRestApi, appViewModel, analyticsService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil);
        }

        @Provides
        @ViewScope
        public final ManualVinViewModel provideManualVinViewModel(VinDecodeRestApi vinDecodeRestApi, AppViewModel appViewModel, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimatingSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
            Intrinsics.checkNotNullParameter(vinDecodeRestApi, "vinDecodeRestApi");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimatingSessionManager, "estimatingSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            return new ManualVinViewModel(vinDecodeRestApi, appViewModel, analyticsService, estimatingApiProvider, estimatingSessionManager, workfileLockPromptProvider, buildSheetUtil);
        }
    }
}
