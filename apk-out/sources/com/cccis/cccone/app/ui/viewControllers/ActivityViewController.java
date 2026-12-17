package com.cccis.cccone.app.ui.viewControllers;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.ui.IViewControllerComponentProvider;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.base.ForActivity;
import com.cccis.framework.core.android.base.LifecycleLoggingKt;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.security.IPermissionManager;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.objectmodel.Action1;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BusyIndicator;
import com.cccis.framework.ui.android.CCCApplication;
import com.cccis.framework.ui.android.IActivityViewController;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.ViewController;
import com.squareup.otto.Bus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ActivityViewController<TActivity extends Activity, TView extends View> extends ViewController<TView> implements Application.ActivityLifecycleCallbacks, IInjector, IActivityViewController<TActivity, TView> {
    protected TActivity activity;

    @Inject
    protected IAnalyticsService analyticsService;

    @Inject
    protected ApplicationDialog appDialog;
    private Drawable backIndicatorDrawable;

    @Inject
    protected BusyIndicator busyIndicator;

    @Inject
    @ForActivity
    protected Context context;
    private Integer contextMenuResourceId;
    private IDaggerComponent daggerComponent;

    @Inject
    protected Bus eventBus;
    protected boolean hasMenuOptions;
    private Boolean isBackIndicatorEnabled;

    @Inject
    protected KeyboardManager keyboardManager;
    private boolean keyboardVisible;
    private Integer menuResourceId;

    @Inject
    protected IPermissionManager permissionManager;
    protected final List<ViewController> preInitializedViewControllers;
    protected AuthenticatedViewControllerComponent.Factory vcComponentFactory;

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent iDaggerComponent) {
        return null;
    }

    public void invalidateOptionsMenu() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    protected void onKeyboardHidden() {
    }

    protected void onKeyboardShown(Rect rect) {
    }

    public void onPause() {
    }

    public void onPostCreate(Bundle bundle) {
    }

    public boolean onPrepareOptionsMenu(Menu menu) {
        return true;
    }

    public void onResume() {
    }

    protected boolean shouldActivateChildViewControllers() {
        return true;
    }

    public ActivityViewController(TActivity tactivity, TView tview) {
        this(tactivity, tview, (INavigationController) null, (ActivityViewController) null);
    }

    public ActivityViewController(TActivity tactivity, TView tview, ActivityViewController activityViewController) {
        this(tactivity, tview, (INavigationController) null, activityViewController);
    }

    public ActivityViewController(TActivity tactivity, TView tview, INavigationController iNavigationController) {
        this(tactivity, tview, iNavigationController, (ActivityViewController) null);
    }

    public ActivityViewController(TActivity tactivity, TView tview, INavigationController iNavigationController, ActivityViewController activityViewController) {
        super(tview, iNavigationController);
        this.preInitializedViewControllers = new ArrayList();
        this.activity = tactivity;
        this.parentViewController = activityViewController;
        CCCOneApplication.getCCCOneApplication(tactivity).registerActivityLifecycleCallbacks(this);
        CCCApplication.getLeakDetector(tactivity).expectWeaklyReachable(this, this.simpleClassName + " watched by default").expectWeaklyReachable(tview, tview.getClass().getSimpleName() + " watched by default");
    }

    public ActivityViewController(TActivity tactivity, int i, INavigationController iNavigationController, ActivityViewController activityViewController) {
        this(tactivity, LayoutInflater.from(tactivity).inflate(i, new FrameLayout(tactivity)), iNavigationController, activityViewController);
    }

    public ActivityViewController(TActivity tactivity, int i, ActivityViewController activityViewController) {
        this(tactivity, LayoutInflater.from(tactivity).inflate(i, new FrameLayout(tactivity)), activityViewController);
    }

    public ActivityViewController(TActivity tactivity, int i, INavigationController iNavigationController) {
        this(tactivity, LayoutInflater.from(tactivity).inflate(i, new FrameLayout(tactivity)), iNavigationController, (ActivityViewController) null);
    }

    public ActivityViewController(TActivity tactivity, int i) {
        this(tactivity, LayoutInflater.from(tactivity).inflate(i, new FrameLayout(tactivity)));
    }

    @Override // com.cccis.framework.ui.android.IActivityViewController
    public TActivity getActivity() {
        return this.activity;
    }

    @Override // com.cccis.framework.ui.android.IActivityViewController
    public Context getContext() {
        return this.context;
    }

    public boolean onBackPressed() {
        INavigationController navigator = getNavigator();
        if (navigator == null || !navigator.canGoBack()) {
            return false;
        }
        navigator.popViewController();
        return true;
    }

    public Integer getMenuResourceId() {
        return this.menuResourceId;
    }

    public Integer getContextMenuResourceId() {
        return this.contextMenuResourceId;
    }

    public boolean onOptionsMenuItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (!this.hasMenuOptions) {
            return true;
        }
        Integer menuResourceId = getMenuResourceId();
        if (menuResourceId != null) {
            getActivity().getMenuInflater().inflate(menuResourceId.intValue(), menu);
            return true;
        }
        throw new RuntimeException(this.simpleClassName + " set menu options but no menu-resource id");
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        if (getContextMenuResourceId() == null) {
            return;
        }
        getActivity().getMenuInflater().inflate(getContextMenuResourceId().intValue(), contextMenu);
    }

    public Drawable getBackIndicatorDrawable() {
        return this.backIndicatorDrawable;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    public void setTitle(String str) {
        ActionBar supportActionBar;
        super.setTitle(str);
        TActivity tactivity = this.activity;
        if (tactivity != null) {
            tactivity.setTitle(str);
            TActivity tactivity2 = this.activity;
            if (!(tactivity2 instanceof AppCompatActivity) || (supportActionBar = ((AppCompatActivity) tactivity2).getSupportActionBar()) == null) {
                return;
            }
            supportActionBar.setTitle(str);
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onExecuteError(Exception exc) {
        String str = String.format("Failed executing %s", this.simpleClassName);
        ApplicationDialog applicationDialog = this.appDialog;
        if (applicationDialog != null) {
            applicationDialog.displayError(exc, str, null);
            return;
        }
        throw new RuntimeException(str, exc);
    }

    @Override // com.cccis.framework.ui.android.ViewController, android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        super.onGlobalLayout();
        if (!this.isPreExecuted || this.isDisposed || !this.isGlobalLayoutListenerEnabled || this.activity == null || this.keyboardManager == null) {
            return;
        }
        Point point = new Point();
        Rect rect = new Rect();
        this.activity.getWindowManager().getDefaultDisplay().getSize(point);
        this.activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i = point.y - rect.bottom;
        Rect rect2 = new Rect(0, point.y - i, point.x, point.y);
        if (this.keyboardManager.isAcceptingInput() && !this.keyboardVisible) {
            if (i <= 0 || i >= rect.height()) {
                return;
            }
            notifyKeyboardShown(rect2);
            return;
        }
        if (i == 0 && this.keyboardVisible) {
            notifyKeyboardHidden();
        }
    }

    private void notifyKeyboardHidden() {
        this.keyboardVisible = false;
        try {
            enableGlobalLayoutListener(false);
            onKeyboardHidden();
        } finally {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.ui.viewControllers.ActivityViewController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$notifyKeyboardHidden$0();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyKeyboardHidden$0() {
        enableGlobalLayoutListener(true);
    }

    private void notifyKeyboardShown(Rect rect) {
        this.keyboardVisible = true;
        try {
            enableGlobalLayoutListener(false);
            onKeyboardShown(rect);
        } finally {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.ui.viewControllers.ActivityViewController$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$notifyKeyboardShown$1();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyKeyboardShown$1() {
        enableGlobalLayoutListener(true);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        if (this.eventBus != null && this.isPreExecuted) {
            this.eventBus.unregister(this);
        }
        this.daggerComponent = null;
        Iterator<ViewController> it = this.viewControllers.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.viewControllers.clear();
        Iterator<ViewController> it2 = this.preInitializedViewControllers.iterator();
        while (it2.hasNext()) {
            it2.next().dispose();
        }
        this.preInitializedViewControllers.clear();
        if (this.view != null && (this.view instanceof IDisposable)) {
            ((IDisposable) this.view).dispose();
        }
        CCCOneApplication.getCCCOneApplication(this.activity).unregisterActivityLifecycleCallbacks(this);
        super.onDispose();
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        Tracer.traceInfo("%s onDeactivated", this.simpleClassName);
        Iterator<ViewController> it = this.viewControllers.iterator();
        while (it.hasNext()) {
            it.next().deactivate();
        }
        configureBackIndicator();
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        Tracer.traceInfo("%s onActivated", this.simpleClassName);
        if (!TextUtils.isEmpty(this.screenName)) {
            this.analyticsService.mo11322trackScreen(this.screenName, this.activity);
        }
        if (shouldActivateChildViewControllers()) {
            Iterator<ViewController> it = this.viewControllers.iterator();
            while (it.hasNext()) {
                it.next().activate();
            }
        }
        configureBackIndicator();
    }

    protected boolean getAncestorHomeAsUpDisplayOption() {
        if (this.parentViewController == null) {
            TActivity tactivity = this.activity;
            if (tactivity instanceof AppCompatActivity) {
                ActionBar supportActionBar = ((AppCompatActivity) tactivity).getSupportActionBar();
                return supportActionBar == null || (supportActionBar.getDisplayOptions() & 4) == 4;
            }
        }
        if (this.parentViewController instanceof ActivityViewController) {
            return ((ActivityViewController) this.parentViewController).getIsBackIndicatorEnabled().booleanValue();
        }
        return true;
    }

    protected void configureBackIndicator() {
        UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.app.ui.viewControllers.ActivityViewController$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$configureBackIndicator$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$configureBackIndicator$2() {
        Boolean bool = this.isBackIndicatorEnabled;
        if (bool != null) {
            setActionBarDisplayHomeAsUp(bool.booleanValue());
        } else {
            setActionBarDisplayHomeAsUp(true);
        }
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() throws Exception {
        buildObjectGraph();
        return super.onPreExecute();
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void onPostExecute() {
        this.eventBus.register(this);
        super.onPostExecute();
    }

    protected void setBackIndicatorDrawable(Drawable drawable) {
        this.backIndicatorDrawable = drawable;
    }

    @Override // com.cccis.framework.ui.android.IActivityViewController
    public void setBackIndicatorEnabled(boolean z) {
        this.isBackIndicatorEnabled = Boolean.valueOf(z);
    }

    public Boolean getIsBackIndicatorEnabled() {
        return this.isBackIndicatorEnabled;
    }

    protected void buildObjectGraph() throws Exception {
        if (this.daggerComponent != null) {
            return;
        }
        try {
            if (this.parentViewController instanceof IInjector) {
                this.daggerComponent = ((IInjector) this.parentViewController).getDaggerComponent();
            } else {
                TActivity tactivity = this.activity;
                if (tactivity instanceof IViewControllerComponentProvider) {
                    this.daggerComponent = ((IViewControllerComponentProvider) tactivity).getViewControllerComponent(this);
                } else if (tactivity.getApplication() instanceof IViewControllerComponentProvider) {
                    this.daggerComponent = ((IViewControllerComponentProvider) this.activity.getApplication()).getViewControllerComponent(this);
                }
            }
            IDaggerComponent iDaggerComponent = this.daggerComponent;
            if (iDaggerComponent != null) {
                IDaggerComponent iDaggerComponentCreateComponent = createComponent(iDaggerComponent);
                if (iDaggerComponentCreateComponent != null) {
                    this.daggerComponent = iDaggerComponentCreateComponent;
                }
            } else {
                this.daggerComponent = CCCApplication.get(this.activity).getDaggerComponent();
            }
            ContractUtils.requireNotNull(this.daggerComponent, String.format("DaggerComponent cannot be null when buildingObjectGraph for %s", this.simpleClassName));
            inject(this, this.daggerComponent);
        } catch (Exception e) {
            Tracer.traceError(e, "failed to create objectGraph", new Object[0]);
            throw e;
        }
    }

    protected void setHasMenuOptions(boolean z) {
        this.hasMenuOptions = z;
    }

    public void setMenuResourceId(Integer num) {
        this.menuResourceId = num;
        setHasMenuOptions(true);
    }

    protected void setContextMenuResourceId(Integer num) {
        this.contextMenuResourceId = num;
    }

    public void onSaveInstanceState(Bundle bundle) {
        Tracer.traceInfo("%s onSaveInstanceState", this.simpleClassName);
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        bundle.putSparseParcelableArray("viewState", sparseArray);
        if (this.view != null) {
            try {
                this.view.saveHierarchyState(sparseArray);
            } catch (Exception e) {
                Tracer.traceError(e, "failed to saveHiearchyState on %s.view", this.simpleClassName);
            }
        }
        for (ViewController viewController : this.viewControllers) {
            ActivityViewController activityViewController = viewController instanceof ActivityViewController ? (ActivityViewController) viewController : null;
            if (activityViewController != null) {
                activityViewController.onSaveInstanceState(bundle);
            }
        }
    }

    public void onRestoreInstanceState(Bundle bundle) throws Exception {
        this.savedInstanceState = bundle;
        Tracer.traceDebug("%s onRestoreInstanceState", this.simpleClassName);
        buildObjectGraph();
        if (this.view != null && bundle != null) {
            try {
                SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("viewState");
                if (sparseParcelableArray != null) {
                    this.view.restoreHierarchyState(sparseParcelableArray);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "failed to onRestoreInstanceState on %s.view", this.simpleClassName);
            }
        }
        for (ViewController viewController : this.viewControllers) {
            ActivityViewController activityViewController = viewController instanceof ActivityViewController ? (ActivityViewController) viewController : null;
            if (activityViewController != null) {
                activityViewController.onRestoreInstanceState(bundle);
            }
        }
    }

    public void onActivityResult(final int i, final int i2, final Intent intent) {
        LifecycleLoggingKt.onActivityResult(this.simpleClassName, i, i2, intent);
        safeIterateChildViewControllers(new Action1() { // from class: com.cccis.cccone.app.ui.viewControllers.ActivityViewController$$ExternalSyntheticLambda2
            @Override // com.cccis.framework.core.common.objectmodel.Action1
            public final void invoke(Object obj) {
                ActivityViewController.lambda$onActivityResult$3(i, i2, intent, (ViewController) obj);
            }
        });
    }

    static /* synthetic */ void lambda$onActivityResult$3(int i, int i2, Intent intent, ViewController viewController) {
        ActivityViewController activityViewController = viewController instanceof ActivityViewController ? (ActivityViewController) viewController : null;
        if (activityViewController != null) {
            activityViewController.onActivityResult(i, i2, intent);
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        LifecycleLoggingKt.onRequestPermissionsResult(this.simpleClassName, i, strArr, iArr);
        for (ViewController viewController : this.viewControllers) {
            ActivityViewController activityViewController = viewController instanceof ActivityViewController ? (ActivityViewController) viewController : null;
            if (activityViewController != null) {
                activityViewController.onRequestPermissionsResult(i, strArr, iArr);
            }
        }
    }

    private void setActionBarDisplayHomeAsUp(boolean z) {
        ActionBar supportActionBar;
        TActivity tactivity = this.activity;
        if (!(tactivity instanceof AppCompatActivity) || (supportActionBar = ((AppCompatActivity) tactivity).getSupportActionBar()) == null) {
            return;
        }
        supportActionBar.getDisplayOptions();
        supportActionBar.setDisplayHomeAsUpEnabled(z);
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object obj, IDaggerComponent iDaggerComponent) {
        if (iDaggerComponent == null) {
            iDaggerComponent = this.daggerComponent;
        }
        if (this.activity.getApplication() instanceof IInjector) {
            ((IInjector) this.activity.getApplication()).inject(obj, iDaggerComponent);
        }
        TActivity tactivity = this.activity;
        if (tactivity instanceof IInjector) {
            ((IInjector) tactivity).inject(obj, iDaggerComponent);
        }
        if (this.parentViewController instanceof IInjector) {
            ((IInjector) this.parentViewController).inject(obj, iDaggerComponent);
        }
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent getDaggerComponent() {
        return this.daggerComponent;
    }
}
