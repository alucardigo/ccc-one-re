package com.cccis.framework.ui.android;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.cccis.framework.core.android.base.LifecycleLoggingKt;
import com.cccis.framework.core.android.objectModel.IDisposable;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IActivityComponentProvider;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.ui.services.ApplicationInactivityService;
import com.cccis.framework.ui.viewController.IViewControllerComponentProvider;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseActionBarActivity extends AppCompatActivity implements IInjector, IViewControllerComponentProvider {

    @Inject
    protected ApplicationInactivityService applicationInactivityService;
    private IDaggerComponent daggerComponent;
    private final List<IDisposable> disposables = new ArrayList();
    protected final String simpleClassName = getClass().getSimpleName();

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent iDaggerComponent) {
        return null;
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object obj, IDaggerComponent iDaggerComponent) {
    }

    protected boolean isFullyTranslucentStatusEnabled() {
        return true;
    }

    protected boolean isImmersiveModeEnabled() {
        return false;
    }

    protected boolean isStickyImmersiveModeEnabled() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        buildObjectGraph();
        super.onCreate(bundle);
        String str = this.simpleClassName;
        if (bundle != null) {
            Tracer.traceDebug("%s - onCreate() Restoring previous state", str);
        } else {
            Tracer.traceDebug("%s - onCreate() No saved state available", str);
        }
        if (isFullyTranslucentStatusEnabled()) {
            getWindow().getDecorView().setSystemUiVisibility(1280);
        }
        CCCApplication.getLeakDetector(this).expectWeaklyReachable(this, this.simpleClassName + "$ watched by default");
    }

    protected void addDisposable(IDisposable iDisposable) {
        this.disposables.add(iDisposable);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Tracer.traceDebug("%s - onResume", this.simpleClassName);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Tracer.traceDebug("%s - onPause", this.simpleClassName);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        Tracer.traceDebug("%s - onStop", this.simpleClassName);
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        buildObjectGraph();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Tracer.traceInfo("$simpleClassName::onDestroy", new Object[0]);
        for (IDisposable iDisposable : this.disposables) {
            if (iDisposable != null) {
                iDisposable.dispose();
            }
        }
        this.daggerComponent = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        LifecycleLoggingKt.onActivityResult(this.simpleClassName, i, i2, intent);
        this.applicationInactivityService.onUserInteraction();
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        LifecycleLoggingKt.onRequestPermissionsResult(this.simpleClassName, i, strArr, iArr);
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (super.onOptionsItemSelected(menuItem) || menuItem.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        configureImmersiveMode(z);
    }

    @Override // android.app.Activity
    public void onUserInteraction() {
        super.onUserInteraction();
        this.applicationInactivityService.onUserInteraction();
    }

    private void configureImmersiveMode(boolean z) {
        if (z && isImmersiveModeEnabled()) {
            getWindow().getDecorView().setSystemUiVisibility(isStickyImmersiveModeEnabled() ? 5894 : 1798);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void buildObjectGraph() {
        IDaggerComponent iDaggerComponentCreateComponent;
        if (this.daggerComponent != null) {
            return;
        }
        CCCApplication cCCApplication = CCCApplication.get(this);
        this.daggerComponent = cCCApplication.createComponent(null);
        if (cCCApplication instanceof IActivityComponentProvider) {
            IDaggerComponent activityComponent = ((IActivityComponentProvider) cCCApplication).getActivityComponent(this);
            this.daggerComponent = activityComponent;
            if (activityComponent != null && (iDaggerComponentCreateComponent = createComponent(activityComponent)) != null) {
                this.daggerComponent = iDaggerComponentCreateComponent;
            }
        }
        try {
            inject(this, this.daggerComponent);
        } catch (Exception e) {
            Tracer.traceError(e, "failed to create objectGraph", new Object[0]);
        }
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent getDaggerComponent() {
        return this.daggerComponent;
    }

    @Override // com.cccis.framework.ui.viewController.IViewControllerComponentProvider
    public IDaggerComponent getViewControllerComponent(IActivityViewController<Activity, View> iActivityViewController) {
        return this.daggerComponent;
    }
}
