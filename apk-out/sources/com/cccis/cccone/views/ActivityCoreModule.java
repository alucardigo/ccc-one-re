package com.cccis.cccone.views;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import com.cccis.cccone.app.core.GlideImageLoader;
import com.cccis.cccone.app.ui.ApplicationDialogImpl;
import com.cccis.cccone.app.ui.DialogErrorLogger;
import com.cccis.cccone.app.ui.IDialogErrorLogger;
import com.cccis.cccone.services.worker.IWorkerService;
import com.cccis.cccone.services.worker.WorkerRestAPI;
import com.cccis.cccone.services.worker.WorkerService;
import com.cccis.cccone.tools.Launcher;
import com.cccis.cccone.tools.LauncherImpl;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.WorkfileLauncher;
import com.cccis.cccone.views.workFile.photoCapture.CameraPermissionDelegate;
import com.cccis.core.android.security.RFPermissionManagerDelegate;
import com.cccis.framework.camera.core.ICameraPermissionDelegate;
import com.cccis.framework.core.android.base.ActivityScope;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.security.IPermissionService;
import com.cccis.framework.core.android.security.PermissionManager;
import com.cccis.framework.core.android.security.PermissionManagerDelegate;
import com.cccis.framework.core.common.domainObjects.StatesList;
import com.cccis.framework.core.common.tools.LookupUtility;
import com.cccis.framework.ui.android.ActivityUINavigator;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.UINavigator;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ActivityCoreModule.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000  2\u00020\u0001:\u0001 J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H'J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0016H'J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0019H'J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u001cH'J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u001fH'¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/ActivityCoreModule;", "", "bindActivity", "Landroid/app/Activity;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "bindAppCompatActivity", "Landroidx/appcompat/app/AppCompatActivity;", "bindActivityContext", "Landroid/content/Context;", "bindCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "bindDialogErrorLogger", "Lcom/cccis/cccone/app/ui/IDialogErrorLogger;", "logger", "Lcom/cccis/cccone/app/ui/DialogErrorLogger;", "bindLauncher", "Lcom/cccis/cccone/tools/Launcher;", "impl", "Lcom/cccis/cccone/tools/LauncherImpl;", "bindContentNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "Lcom/cccis/framework/ui/android/ActivityUINavigator;", "bindApplicationDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "Lcom/cccis/cccone/app/ui/ApplicationDialogImpl;", "bindImageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "Lcom/cccis/cccone/app/core/GlideImageLoader;", "bindWorkFileLauncher", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "Lcom/cccis/cccone/views/workFile/WorkfileLauncher;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Module
public interface ActivityCoreModule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @ActivityScope
    @Binds
    @ForActivity
    Activity bindActivity(BaseActivity activity);

    @ActivityScope
    @Binds
    @ForActivity
    Context bindActivityContext(BaseActivity activity);

    @ActivityScope
    @Binds
    @ForActivity
    AppCompatActivity bindAppCompatActivity(BaseActivity activity);

    @ActivityScope
    @Binds
    ApplicationDialog bindApplicationDialog(ApplicationDialogImpl impl);

    @ActivityScope
    @Binds
    UINavigator bindContentNavigator(ActivityUINavigator impl);

    @ActivityScope
    @Binds
    CoroutineScope bindCoroutineScope(BaseActivity activity);

    @ActivityScope
    @Binds
    IDialogErrorLogger bindDialogErrorLogger(DialogErrorLogger logger);

    @ActivityScope
    @Binds
    ImageLoader bindImageLoader(GlideImageLoader impl);

    @ActivityScope
    @Binds
    Launcher bindLauncher(LauncherImpl impl);

    @ActivityScope
    @Binds
    IWorkfileLauncher bindWorkFileLauncher(WorkfileLauncher impl);

    /* JADX INFO: compiled from: ActivityCoreModule.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0007J \u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¨\u0006\u001a"}, d2 = {"Lcom/cccis/cccone/views/ActivityCoreModule$Companion;", "", "<init>", "()V", "provideWorkerService", "Lcom/cccis/cccone/services/worker/IWorkerService;", "restApi", "Lcom/cccis/cccone/services/worker/WorkerRestAPI;", "provideCameraPermissionDelegate", "Lcom/cccis/framework/camera/core/ICameraPermissionDelegate;", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "provideActivityLifecycle", "Landroidx/lifecycle/Lifecycle;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "provideUSStates", "Lcom/cccis/framework/core/common/domainObjects/StatesList;", "providePermissionManagerDelegate", "Lcom/cccis/framework/core/android/security/PermissionManagerDelegate;", "providePermissionManager", "delegate", NotificationCompat.CATEGORY_SERVICE, "Lcom/cccis/framework/core/android/security/IPermissionService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @Provides
        @ActivityScope
        public final IWorkerService provideWorkerService(WorkerRestAPI restApi) {
            Intrinsics.checkNotNullParameter(restApi, "restApi");
            return new WorkerService(restApi);
        }

        @Provides
        @ActivityScope
        public final ICameraPermissionDelegate provideCameraPermissionDelegate(IPermissionManager permissionManager, ApplicationDialog appDialog) {
            Intrinsics.checkNotNullParameter(permissionManager, "permissionManager");
            Intrinsics.checkNotNullParameter(appDialog, "appDialog");
            return new CameraPermissionDelegate(permissionManager, appDialog);
        }

        @Provides
        @ActivityScope
        public final Lifecycle provideActivityLifecycle(BaseActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return activity.getLifecycleRegistry();
        }

        @Provides
        @ActivityScope
        public final StatesList provideUSStates(BaseActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new StatesList(CollectionsKt.toList(LookupUtility.getUSStateList(activity)));
        }

        @Provides
        @ActivityScope
        public final PermissionManagerDelegate providePermissionManagerDelegate(ApplicationDialog appDialog) {
            Intrinsics.checkNotNullParameter(appDialog, "appDialog");
            return new RFPermissionManagerDelegate(appDialog);
        }

        @Provides
        @ActivityScope
        public final IPermissionManager providePermissionManager(BaseActivity activity, PermissionManagerDelegate delegate, IPermissionService service) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            Intrinsics.checkNotNullParameter(service, "service");
            return new PermissionManager(activity, delegate, service);
        }
    }
}
