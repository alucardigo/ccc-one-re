package com.cccis.cccone.views.workFile.areas.common.tab;

import android.app.Activity;
import android.text.TextUtils;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.app.ui.viewControllers.BindingViewController;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.ViewController;
import com.cccis.framework.ui.android.base.IBindableViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileTabBindingViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u0004*\b\b\u0002\u0010\u0005*\u00020\u00062\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00050\u00072\u00020\b2\u00020\t2\u00020\nB)\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u001c\u001a\u00020\u001dH\u0015J\b\u0010\u001e\u001a\u00020\u001dH\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabBindingViewController;", "TActivity", "Landroid/app/Activity;", "TViewModel", "Lcom/cccis/framework/ui/android/base/IBindableViewModel;", "TBinding", "Landroidx/databinding/ViewDataBinding;", "Lcom/cccis/cccone/app/ui/viewControllers/BindingViewController;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/ITrackScreenAnalyticsDelegate;", "activity", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "workfileId", "", "layoutResourceID", "", "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/ui/android/INavigationController;JI)V", "getWorkfileId", "()J", "initialActivationExecuted", "", "getInitialActivationExecuted", "()Z", "setInitialActivationExecuted", "(Z)V", "onActivated", "", "trackAnalyticsScreenView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkfileTabBindingViewController<TActivity extends Activity, TViewModel extends IBindableViewModel, TBinding extends ViewDataBinding> extends BindingViewController<TActivity, IBindableViewModel, TBinding> implements IWorkfileAreaViewController, DefaultLifecycleObserver, ITrackScreenAnalyticsDelegate {
    public static final int $stable = 8;
    private boolean initialActivationExecuted;
    private final long workfileId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileTabBindingViewController(TActivity activity, INavigationController navigator, long j, int i) {
        super(activity, navigator, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.workfileId = j;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* bridge */ void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    public final long getWorkfileId() {
        return this.workfileId;
    }

    public final boolean getInitialActivationExecuted() {
        return this.initialActivationExecuted;
    }

    public final void setInitialActivationExecuted(boolean z) {
        this.initialActivationExecuted = z;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        Tracer.traceInfo(getSimpleClassName() + " onActivated", new Object[0]);
        if (this.initialActivationExecuted && !TextUtils.isEmpty(this.screenName)) {
            IAnalyticsService iAnalyticsService = this.analyticsService;
            String str = this.screenName;
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            iAnalyticsService.mo11322trackScreen(str, activity);
        } else {
            this.initialActivationExecuted = true;
        }
        if (shouldActivateChildViewControllers()) {
            Iterator<ViewController> it = this.viewControllers.iterator();
            while (it.hasNext()) {
                it.next().activate();
            }
        }
        configureBackIndicator();
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.ITrackScreenAnalyticsDelegate
    public void trackAnalyticsScreenView() {
        if (TextUtils.isEmpty(this.screenName)) {
            return;
        }
        IAnalyticsService iAnalyticsService = this.analyticsService;
        String str = this.screenName;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        iAnalyticsService.mo11322trackScreen(str, activity);
    }
}
