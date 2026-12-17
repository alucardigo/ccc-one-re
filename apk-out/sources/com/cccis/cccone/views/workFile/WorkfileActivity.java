package com.cccis.cccone.views.workFile;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.constants.PerfTraceNames;
import com.cccis.cccone.modules.workfile.WorkfilePerfTracer;
import com.cccis.cccone.tools.BundleTooLargeHelper;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.framework.core.android.base.LifecycleLogging;
import com.cccis.framework.core.android.base.LifecycleLoggingKt;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.analytics.IPerfTrace;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.messaging.Constants;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u001b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0014J\b\u0010'\u001a\u00020\u001eH\u0014J+\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010.\u001a\u00020/H\u0016¢\u0006\u0002\u00100J\"\u00101\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*2\u0006\u00102\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u000104H\u0015J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020 H\u0014J\u0010\u0010:\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0014J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0016J\u0010\u0010F\u001a\u00020<2\u0006\u0010D\u001a\u00020EH\u0016J \u0010G\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020LH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b#\u0010$R\u001e\u0010?\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006M"}, d2 = {"Lcom/cccis/cccone/views/workFile/WorkfileActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "<init>", "()V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "workfilePerfTracer", "Lcom/cccis/cccone/modules/workfile/WorkfilePerfTracer;", "getWorkfilePerfTracer", "()Lcom/cccis/cccone/modules/workfile/WorkfilePerfTracer;", "setWorkfilePerfTracer", "(Lcom/cccis/cccone/modules/workfile/WorkfilePerfTracer;)V", "permissionManager", "Lcom/cccis/framework/core/android/security/IPermissionManager;", "getPermissionManager", "()Lcom/cccis/framework/core/android/security/IPermissionManager;", "setPermissionManager", "(Lcom/cccis/framework/core/android/security/IPermissionManager;)V", "workfileLayoutViewController", "Lcom/cccis/cccone/views/workFile/WorkfileLayoutViewController;", "perfTrace", "Lcom/cccis/framework/core/common/analytics/IPerfTrace;", "backPressedCallback", "com/cccis/cccone/views/workFile/WorkfileActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/WorkfileActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "workfileLayoutRoot", "Lcom/cccis/cccone/views/workFile/WorkfileLayoutView;", "getWorkfileLayoutRoot", "()Lcom/cccis/cccone/views/workFile/WorkfileLayoutView;", "workfileLayoutRoot$delegate", "Lkotlin/Lazy;", "onPostResume", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "topViewController", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "getTopViewController", "()Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "onPrepareOptionsMenu", "menu", "Landroid/view/Menu;", "onCreateOptionsMenu", "onCreateContextMenu", "Landroid/view/ContextMenu;", "v", "Landroid/view/View;", "menuInfo", "Landroid/view/ContextMenu$ContextMenuInfo;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileActivity extends WorkfileActivityBase {
    public static final int $stable = 8;

    @Inject
    public IAnalyticsService analyticsService;
    private IPerfTrace perfTrace;

    @Inject
    public IPermissionManager permissionManager;
    private WorkfileLayoutViewController workfileLayoutViewController;

    @Inject
    public WorkfilePerfTracer workfilePerfTracer;
    private final WorkfileActivity$backPressedCallback$1 backPressedCallback = new WorkfileActivity$backPressedCallback$1(this);

    /* JADX INFO: renamed from: workfileLayoutRoot$delegate, reason: from kotlin metadata */
    private final Lazy workfileLayoutRoot = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.WorkfileActivity$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WorkfileActivity.workfileLayoutRoot_delegate$lambda$0(this.f$0);
        }
    });

    @Override // com.cccis.framework.ui.android.BaseActivity
    public IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity
    public void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    public final WorkfilePerfTracer getWorkfilePerfTracer() {
        WorkfilePerfTracer workfilePerfTracer = this.workfilePerfTracer;
        if (workfilePerfTracer != null) {
            return workfilePerfTracer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfilePerfTracer");
        return null;
    }

    public final void setWorkfilePerfTracer(WorkfilePerfTracer workfilePerfTracer) {
        Intrinsics.checkNotNullParameter(workfilePerfTracer, "<set-?>");
        this.workfilePerfTracer = workfilePerfTracer;
    }

    public final IPermissionManager getPermissionManager() {
        IPermissionManager iPermissionManager = this.permissionManager;
        if (iPermissionManager != null) {
            return iPermissionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionManager");
        return null;
    }

    public final void setPermissionManager(IPermissionManager iPermissionManager) {
        Intrinsics.checkNotNullParameter(iPermissionManager, "<set-?>");
        this.permissionManager = iPermissionManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        if (this.analyticsService == null) {
            buildObjectGraph(savedInstanceState);
        }
        if (this.analyticsService != null) {
            IPerfTrace iPerfTraceNewPerfTrace$default = IAnalyticsService.newPerfTrace$default(getAnalyticsService(), PerfTraceNames.WORKFILE_ACTIVITY_RENDER, "Workfile", null, 4, null);
            iPerfTraceNewPerfTrace$default.start();
            this.perfTrace = iPerfTraceNewPerfTrace$default;
        }
        setContentView(R.layout.activity_workfile);
        CoordinatorLayout rootLayout = getWorkfileLayoutRoot().getRootLayout();
        WorkfileLayoutViewController workfileLayoutViewController = null;
        if (rootLayout.isLaidOut() && !rootLayout.isLayoutRequested()) {
            IPerfTrace iPerfTrace = this.perfTrace;
            if (iPerfTrace != null) {
                iPerfTrace.stop();
                if (iPerfTrace.isValid()) {
                    Tracer.traceDebug("perf-trace: workfile_activity_render in " + iPerfTrace.getDurationMillis() + "ms", new Object[0]);
                }
            }
            long workfileId = getWorkfileId();
            if (this.workfilePerfTracer != null && getWorkfilePerfTracer().isRunning(workfileId)) {
                getWorkfilePerfTracer().stop(workfileId);
                IPerfTrace iPerfTrace2 = this.perfTrace;
                Tracer.traceDebug("perf-trace: workfile_full_load in " + (iPerfTrace2 != null ? Long.valueOf(iPerfTrace2.getDurationMillis()) : null) + "ms", new Object[0]);
            }
        } else {
            rootLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.cccis.cccone.views.workFile.WorkfileActivity$onCreate$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    IPerfTrace iPerfTrace3 = this.this$0.perfTrace;
                    if (iPerfTrace3 != null) {
                        iPerfTrace3.stop();
                        if (iPerfTrace3.isValid()) {
                            Tracer.traceDebug("perf-trace: workfile_activity_render in " + iPerfTrace3.getDurationMillis() + "ms", new Object[0]);
                        }
                    }
                    long workfileId2 = this.this$0.getWorkfileId();
                    if (this.this$0.workfilePerfTracer == null || !this.this$0.getWorkfilePerfTracer().isRunning(workfileId2)) {
                        return;
                    }
                    this.this$0.getWorkfilePerfTracer().stop(workfileId2);
                    IPerfTrace iPerfTrace4 = this.this$0.perfTrace;
                    Tracer.traceDebug("perf-trace: workfile_full_load in " + (iPerfTrace4 != null ? Long.valueOf(iPerfTrace4.getDurationMillis()) : null) + "ms", new Object[0]);
                }
            });
        }
        WorkfileLayoutViewController workfileLayoutViewController2 = new WorkfileLayoutViewController(this, getWorkfileLayoutRoot(), getWorkfileId());
        this.workfileLayoutViewController = workfileLayoutViewController2;
        workfileLayoutViewController2.execute(savedInstanceState);
        WorkfileLayoutViewController workfileLayoutViewController3 = this.workfileLayoutViewController;
        if (workfileLayoutViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
        } else {
            workfileLayoutViewController = workfileLayoutViewController3;
        }
        addDisposable(workfileLayoutViewController);
        CCCOneApplication.INSTANCE.getCCCOneApplication(this).registerPhotoCaptureActivityType(getClass());
    }

    private final WorkfileLayoutView getWorkfileLayoutRoot() {
        Object value = this.workfileLayoutRoot.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WorkfileLayoutView) value;
    }

    static final WorkfileLayoutView workfileLayoutRoot_delegate$lambda$0(WorkfileActivity workfileActivity) {
        return (WorkfileLayoutView) workfileActivity.findViewById(R.id.workfileLayoutRoot);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        if (getRequestedOrientation() != 1) {
            setRequestedOrientation(1);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 10) {
            if (!(permissions.length == 0)) {
                getPermissionManager().updatePermissions(permissions, grantResults);
            }
        }
        WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        workfileLayoutViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        try {
            LifecycleLoggingKt.onActivityResult(getSimpleClassName(), requestCode, resultCode, data);
            WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
            if (workfileLayoutViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
                workfileLayoutViewController = null;
            }
            workfileLayoutViewController.onActivityResult(requestCode, resultCode, data);
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to deliver " + LifecycleLogging.onActivityResultString(requestCode, resultCode, data), new Object[0]);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        workfileLayoutViewController.onConfigurationChanged(newConfig);
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        workfileLayoutViewController.onSaveInstanceState(outState);
        super.onSaveInstanceState(outState);
        if (BundleTooLargeHelper.INSTANCE.isTooLarge(outState)) {
            outState.clear();
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        workfileLayoutViewController.onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            this.backPressedCallback.handleOnBackPressed();
            return true;
        }
        WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        return workfileLayoutViewController.onOptionsMenuItemSelected(item);
    }

    private final ActivityViewController<?, ?> getTopViewController() {
        WorkfileLayoutViewController workfileLayoutViewController = this.workfileLayoutViewController;
        if (workfileLayoutViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileLayoutViewController");
            workfileLayoutViewController = null;
        }
        return (ActivityViewController) workfileLayoutViewController.getNavigator().getTopViewController();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        super.onPrepareOptionsMenu(menu);
        ActivityViewController<?, ?> topViewController = getTopViewController();
        if (topViewController != null) {
            topViewController.onPrepareOptionsMenu(menu);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        ActivityViewController<?, ?> topViewController = getTopViewController();
        return topViewController != null ? topViewController.onCreateOptionsMenu(menu) : super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(menuInfo, "menuInfo");
        super.onCreateContextMenu(menu, v, menuInfo);
        ActivityViewController<?, ?> topViewController = getTopViewController();
        if (topViewController != null) {
            topViewController.onCreateContextMenu(menu, v, menuInfo);
        }
    }
}
