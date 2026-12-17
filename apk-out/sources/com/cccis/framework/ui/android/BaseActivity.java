package com.cccis.framework.ui.android;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.android.async.CoroutineActivity;
import com.cccis.framework.core.android.base.LifecycleLoggingKt;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.dependencyInjection.IActivityComponentProvider;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.R;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\b\u00101\u001a\u00020.H\u0014J\b\u00102\u001a\u00020.H\u0014J\b\u00103\u001a\u00020.H\u0014J\b\u00104\u001a\u00020.H\u0014J\u0012\u00105\u001a\u00020.2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u001c\u00105\u001a\u00020.2\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0012\u00105\u001a\u00020.2\b\b\u0001\u0010:\u001a\u00020;H\u0016J\u0010\u0010<\u001a\u00020(2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020.2\u0006\u0010@\u001a\u000200H\u0014J\"\u0010A\u001a\u00020.2\u0006\u0010B\u001a\u00020;2\u0006\u0010C\u001a\u00020;2\b\u0010D\u001a\u0004\u0018\u00010EH\u0014J+\u0010F\u001a\u00020.2\u0006\u0010B\u001a\u00020;2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020*0H2\u0006\u0010I\u001a\u00020JH\u0016¢\u0006\u0002\u0010KJ\u0006\u0010L\u001a\u00020(J\b\u0010M\u001a\u00020.H\u0014J\u0012\u0010M\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0014J\u001a\u0010T\u001a\u00020.2\u0006\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010OH\u0016J\u0014\u0010X\u001a\u0004\u0018\u00010O2\b\u0010Y\u001a\u0004\u0018\u00010OH\u0016J\u0010\u0010]\u001a\u00020.2\u0006\u0010^\u001a\u00020\\H\u0004J\b\u0010e\u001a\u00020.H\u0014J\u0010\u0010f\u001a\u00020.2\u0006\u0010_\u001a\u00020`H\u0014J\u0010\u0010g\u001a\u00020.2\u0006\u0010h\u001a\u00020iH\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0005\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u00020*X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010_\u001a\u0004\u0018\u00010`X\u0094\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010d¨\u0006j"}, d2 = {"Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/framework/ui/android/BaseActivityOld;", "Lcom/cccis/framework/core/android/async/CoroutineActivity;", "Lcom/cccis/framework/core/common/dependencyInjection/IInjector;", "<init>", "()V", "job", "Lkotlinx/coroutines/CompletableJob;", "getJob", "()Lkotlinx/coroutines/CompletableJob;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext$annotations", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "setAppDialog", "(Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "keyboardManager", "Lcom/cccis/framework/core/android/tools/KeyboardManager;", "getKeyboardManager", "()Lcom/cccis/framework/core/android/tools/KeyboardManager;", "setKeyboardManager", "(Lcom/cccis/framework/core/android/tools/KeyboardManager;)V", "sharedStateManager", "Lcom/cccis/framework/core/common/app/SharedStateManager;", "getSharedStateManager", "()Lcom/cccis/framework/core/common/app/SharedStateManager;", "setSharedStateManager", "(Lcom/cccis/framework/core/common/app/SharedStateManager;)V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "didInvokeOnSaveInstanceState", "", "simpleClassName", "", "getSimpleClassName", "()Ljava/lang/String;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "onPause", "onStop", "setContentView", Promotion.ACTION_VIEW, "Landroid/view/View;", "params", "Landroid/view/ViewGroup$LayoutParams;", "layoutResourceId", "", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onSaveInstanceState", "outState", "onActivityResult", "requestCode", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "canCommitFragmentTransaction", "buildObjectGraph", "daggerComponent", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "getDaggerComponent", "()Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "setDaggerComponent", "(Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;)V", "inject", "instance", "", "component", "createComponent", "parentComponent", "disposables", "", "Lcom/cccis/framework/core/android/objectModel/IDisposable;", "addDisposable", "disposable", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "setToolbar", "(Landroidx/appcompat/widget/Toolbar;)V", "configureSupportToolbar", "onConfigureToolbar", "onConfigureActionBar", "actionBar", "Landroidx/appcompat/app/ActionBar;", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseActivity extends BaseActivityOld implements CoroutineActivity, IInjector {

    @Inject
    public IAnalyticsService analyticsService;

    @Inject
    public ApplicationDialog appDialog;
    private IDaggerComponent daggerComponent;
    private boolean didInvokeOnSaveInstanceState;
    private final List<IDisposable> disposables;

    @Inject
    public KeyboardManager keyboardManager;

    @Inject
    public SharedStateManager sharedStateManager;
    private final String simpleClassName;
    private Toolbar toolbar;
    private final CompletableJob job = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
    private final CoroutineContext coroutineContext = getJob().plus(Dispatchers.getMain());

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        return null;
    }

    protected void onConfigureActionBar(ActionBar actionBar) {
        Intrinsics.checkNotNullParameter(actionBar, "actionBar");
    }

    protected void onConfigureToolbar(Toolbar toolbar) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
    }

    public BaseActivity() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.simpleClassName = simpleName;
        this.disposables = new ArrayList();
    }

    @Override // com.cccis.framework.core.android.async.CoroutineActivity
    public CompletableJob getJob() {
        return this.job;
    }

    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final ApplicationDialog getAppDialog() {
        ApplicationDialog applicationDialog = this.appDialog;
        if (applicationDialog != null) {
            return applicationDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appDialog");
        return null;
    }

    public final void setAppDialog(ApplicationDialog applicationDialog) {
        Intrinsics.checkNotNullParameter(applicationDialog, "<set-?>");
        this.appDialog = applicationDialog;
    }

    public final KeyboardManager getKeyboardManager() {
        KeyboardManager keyboardManager = this.keyboardManager;
        if (keyboardManager != null) {
            return keyboardManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("keyboardManager");
        return null;
    }

    public final void setKeyboardManager(KeyboardManager keyboardManager) {
        Intrinsics.checkNotNullParameter(keyboardManager, "<set-?>");
        this.keyboardManager = keyboardManager;
    }

    public final SharedStateManager getSharedStateManager() {
        SharedStateManager sharedStateManager = this.sharedStateManager;
        if (sharedStateManager != null) {
            return sharedStateManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedStateManager");
        return null;
    }

    public final void setSharedStateManager(SharedStateManager sharedStateManager) {
        Intrinsics.checkNotNullParameter(sharedStateManager, "<set-?>");
        this.sharedStateManager = sharedStateManager;
    }

    public IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    protected final String getSimpleClassName() {
        return this.simpleClassName;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        buildObjectGraph(savedInstanceState);
        super.onCreate(savedInstanceState);
        this.defaultInputMode = getWindow().getAttributes().softInputMode;
        this.didInvokeOnSaveInstanceState = false;
        String str = this.simpleClassName;
        if (savedInstanceState != null) {
            Tracer.traceInfo(str + " - onCreate() Restoring previous state", new Object[0]);
            if (this.analyticsService != null) {
                getAnalyticsService().mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_APPLICATION, "activity_restore_state", this.simpleClassName);
            }
            setupExitTransitions(savedInstanceState);
        } else {
            Tracer.traceInfo(str + " - onCreate() No saved state available", new Object[0]);
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            setupExitTransitions(extras);
            saveExitTransitions(extras);
        }
        getWindow().getDecorView().setSystemUiVisibility(1280);
        CCCApplication.getLeakDetector(this).expectWeaklyReachable(this, getClass().getName() + " watched by default");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Tracer.traceInfo(this.simpleClassName + "::onDestroy", new Object[0]);
        try {
            Iterator<T> it = this.disposables.iterator();
            while (it.hasNext()) {
                ((IDisposable) it.next()).dispose();
            }
            this.disposables.clear();
            if (this.appDialog != null) {
                ApplicationDialog appDialog = getAppDialog();
                IDisposable iDisposable = appDialog instanceof IDisposable ? (IDisposable) appDialog : null;
                if (iDisposable != null) {
                    iDisposable.dispose();
                }
            }
            setDaggerComponent(null);
        } catch (Exception e) {
            Tracer.traceError(e, "Error occurred while destroying " + this.simpleClassName, new Object[0]);
        }
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        Tracer.traceInfo(this.simpleClassName + "::onResume", new Object[0]);
        this.didInvokeOnSaveInstanceState = false;
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Tracer.traceInfo(this.simpleClassName + "::onPause", new Object[0]);
        super.onPause();
        if (isFinishing()) {
            setTransitionAnimations();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        Tracer.traceInfo(this.simpleClassName + "::onStop", new Object[0]);
        super.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        configureSupportToolbar();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        super.setContentView(view, params);
        configureSupportToolbar();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResourceId) {
        super.setContentView(layoutResourceId);
        configureSupportToolbar();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (super.onOptionsItemSelected(item) || item.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        this.didInvokeOnSaveInstanceState = true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        LifecycleLoggingKt.onActivityResult(this.simpleClassName, requestCode, resultCode, data);
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        LifecycleLoggingKt.onRequestPermissionsResult(this.simpleClassName, requestCode, permissions, grantResults);
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    public final boolean canCommitFragmentTransaction() {
        return !this.didInvokeOnSaveInstanceState;
    }

    protected void buildObjectGraph() {
        buildObjectGraph(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void buildObjectGraph(Bundle savedInstanceState) {
        IDaggerComponent iDaggerComponentCreateComponent;
        if (getDaggerComponent() != null) {
            return;
        }
        CCCApplication cCCApplication = CCCApplication.get(this);
        Intrinsics.checkNotNullExpressionValue(cCCApplication, "get(...)");
        setDaggerComponent(cCCApplication.daggerComponent);
        if (cCCApplication instanceof IActivityComponentProvider) {
            setDaggerComponent(((IActivityComponentProvider) cCCApplication).getActivityComponent(this));
            inject(this, getDaggerComponent());
            IDaggerComponent daggerComponent = getDaggerComponent();
            if (daggerComponent != null && (iDaggerComponentCreateComponent = createComponent(daggerComponent)) != null) {
                setDaggerComponent(iDaggerComponentCreateComponent);
            }
        }
        try {
            ContractUtils.requireNotNull(getDaggerComponent(), "DaggerComponent cannot be null when buildingObjectGraph for " + this.simpleClassName);
            inject(this, getDaggerComponent());
        } catch (Exception e) {
            Tracer.traceError(e, "failed to create objectGraph", new Object[0]);
        }
    }

    public IDaggerComponent getDaggerComponent() {
        return this.daggerComponent;
    }

    public void setDaggerComponent(IDaggerComponent iDaggerComponent) {
        this.daggerComponent = iDaggerComponent;
    }

    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        ComponentCallbacks2 application = getApplication();
        IInjector iInjector = application instanceof IInjector ? (IInjector) application : null;
        if (iInjector != null) {
            iInjector.inject(instance, component);
        }
    }

    protected final void addDisposable(IDisposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.disposables.add(disposable);
    }

    protected Toolbar getToolbar() {
        return this.toolbar;
    }

    protected void setToolbar(Toolbar toolbar) {
        this.toolbar = toolbar;
    }

    protected void configureSupportToolbar() {
        setToolbar((Toolbar) findViewById(R.id.toolbar));
        if (getToolbar() == null) {
            return;
        }
        setSupportActionBar(getToolbar());
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setHomeButtonEnabled(true);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
            onConfigureActionBar(supportActionBar);
            Toolbar toolbar = getToolbar();
            Intrinsics.checkNotNull(toolbar);
            onConfigureToolbar(toolbar);
            return;
        }
        Tracer.traceError(new CCCException("toolbar not configured", null, 2, null), "no toolbar available to configure", new Object[0]);
    }
}
