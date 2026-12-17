package com.cccis.cccone.views.main;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.startup.AppStartupActivity;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.databinding.ActivityMainLayoutBinding;
import com.cccis.cccone.tools.BundleTooLargeHelper;
import com.cccis.cccone.views.workFile.WorkfileDismissed;
import com.cccis.framework.core.android.base.LifecycleLogging;
import com.cccis.framework.core.android.base.LifecycleLoggingKt;
import com.cccis.framework.core.common.api.Tracer;
import com.google.firebase.messaging.Constants;
import com.squareup.otto.Bus;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¡\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002*\u0001\u0017\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\u0012\u0010\u001d\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*H\u0016J \u0010,\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001cH\u0014J\u0010\u00107\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\"\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\b\u0010<\u001a\u0004\u0018\u00010=H\u0015J+\u0010>\u001a\u00020\u001a2\u0006\u00109\u001a\u00020:2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010B\u001a\u00020CH\u0016¢\u0006\u0002\u0010DR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u001e\u0010!\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006E"}, d2 = {"Lcom/cccis/cccone/views/main/MainActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "eventBus", "Lcom/squareup/otto/Bus;", "getEventBus", "()Lcom/squareup/otto/Bus;", "setEventBus", "(Lcom/squareup/otto/Bus;)V", "binding", "Lcom/cccis/cccone/databinding/ActivityMainLayoutBinding;", "value", "Lcom/cccis/cccone/views/main/MainLayoutViewController;", "mainLayoutViewController", "getMainLayoutViewController", "()Lcom/cccis/cccone/views/main/MainLayoutViewController;", "backPressedCallback", "com/cccis/cccone/views/main/MainActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/main/MainActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPostCreate", "redirectToStartupWhenUnauthenticated", "", "isStartupRequired", "topViewController", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "getTopViewController", "()Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onPrepareOptionsMenu", "menu", "Landroid/view/Menu;", "onCreateOptionsMenu", "onCreateContextMenu", "Landroid/view/ContextMenu;", "v", "Landroid/view/View;", "menuInfo", "Landroid/view/ContextMenu$ContextMenuInfo;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivity extends BaseRFActivity implements CoroutineScope {
    public static final int $stable = 8;
    private ActivityMainLayoutBinding binding;

    @Inject
    public Bus eventBus;
    private MainLayoutViewController mainLayoutViewController;
    private final CoroutineContext coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    private final MainActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.main.MainActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            if (this.this$0.getMainLayoutViewController().onBackPressed()) {
                return;
            }
            setEnabled(false);
            this.this$0.getOnBackPressedDispatcher().onBackPressed();
            setEnabled(true);
        }
    };

    @Override // com.cccis.framework.ui.android.BaseActivity, kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final Bus getEventBus() {
        Bus bus = this.eventBus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventBus");
        return null;
    }

    public final void setEventBus(Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.eventBus = bus;
    }

    public final MainLayoutViewController getMainLayoutViewController() {
        MainLayoutViewController mainLayoutViewController = this.mainLayoutViewController;
        if (mainLayoutViewController != null) {
            return mainLayoutViewController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainLayoutViewController");
        return null;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (redirectToStartupWhenUnauthenticated()) {
            return;
        }
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        ActivityMainLayoutBinding activityMainLayoutBindingInflate = ActivityMainLayoutBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMainLayoutBindingInflate, "inflate(...)");
        this.binding = activityMainLayoutBindingInflate;
        ActivityMainLayoutBinding activityMainLayoutBinding = null;
        if (activityMainLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMainLayoutBindingInflate = null;
        }
        setContentView(activityMainLayoutBindingInflate.getRoot());
        ActivityMainLayoutBinding activityMainLayoutBinding2 = this.binding;
        if (activityMainLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMainLayoutBinding = activityMainLayoutBinding2;
        }
        LinearLayout rootLayout = activityMainLayoutBinding.rootLayout;
        Intrinsics.checkNotNullExpressionValue(rootLayout, "rootLayout");
        this.mainLayoutViewController = new MainLayoutViewController(this, rootLayout);
        getMainLayoutViewController().execute(savedInstanceState);
        addDisposable(getMainLayoutViewController());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        if (this.mainLayoutViewController != null) {
            getMainLayoutViewController().onPostCreate(savedInstanceState);
        }
    }

    private final boolean redirectToStartupWhenUnauthenticated() {
        if (!isStartupRequired()) {
            return false;
        }
        Tracer.traceInfo("MainActivity not authenticated; routing to AppStartupActivity", new Object[0]);
        Intent intent = new Intent(this, (Class<?>) AppStartupActivity.class);
        intent.addFlags(268468224);
        startActivity(intent);
        finish();
        return true;
    }

    private final boolean isStartupRequired() {
        try {
            return !CCCOneApplication.INSTANCE.getCCCOneApplication(this).getAppStartupUtil().isSessionUnlocked();
        } catch (Exception e) {
            Tracer.traceError(e, "auth state cannot be determined; routing to AppStartupActivity", new Object[0]);
            return true;
        }
    }

    private final ActivityViewController<?, ?> getTopViewController() {
        return (ActivityViewController) getMainLayoutViewController().getNavigator().getTopViewController();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return getMainLayoutViewController().onOptionsMenuItemSelected(item);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        super.onPrepareOptionsMenu(menu);
        ActivityViewController<?, ?> topViewController = getTopViewController();
        if (topViewController == null) {
            return true;
        }
        topViewController.onPrepareOptionsMenu(menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        ActivityViewController<?, ?> topViewController = getTopViewController();
        if (topViewController != null) {
            return topViewController.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.main, menu);
        return super.onCreateOptionsMenu(menu);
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        getMainLayoutViewController().onConfigurationChanged(newConfig);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        getMainLayoutViewController().onSaveInstanceState(outState);
        super.onSaveInstanceState(outState);
        if (BundleTooLargeHelper.INSTANCE.isTooLarge(outState)) {
            outState.clear();
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        getMainLayoutViewController().onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        LifecycleLoggingKt.onActivityResult(getSimpleClassName(), requestCode, resultCode, data);
        try {
            getMainLayoutViewController().onActivityResult(requestCode, resultCode, data);
            if (requestCode == 6842) {
                getEventBus().post(WorkfileDismissed.INSTANCE);
            }
        } catch (Exception e) {
            Tracer.traceError(e, "Failed to deliver " + LifecycleLogging.onActivityResultString(requestCode, resultCode, data), new Object[0]);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        getMainLayoutViewController().onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
