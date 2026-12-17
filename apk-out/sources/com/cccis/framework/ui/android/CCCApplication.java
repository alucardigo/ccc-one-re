package com.cccis.framework.ui.android;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.cccis.framework.core.LeakDetector;
import com.cccis.framework.core.android.base.AppLifecycleObserver;
import com.cccis.framework.core.android.exceptions.DefaultUncaughtExceptionHandler;
import com.cccis.framework.core.android.exceptions.UncaughtExceptionInterruptedDelegate;
import com.cccis.framework.core.android.tools.ContractUtils;
import com.cccis.framework.core.android.tracing.LogCatTracer;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.instrumentation.ILeakDetector;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CCCApplication extends Application implements IInjector, UncaughtExceptionInterruptedDelegate {
    protected IDaggerComponent daggerComponent;
    protected final ILeakDetector leakDetector = new LeakDetector();
    final AppLifecycleObserver appLifecycleObserver = new AppLifecycleObserver();

    public IDaggerComponent createComponent(IDaggerComponent iDaggerComponent) {
        return null;
    }

    public void handleInterruptedException() {
    }

    public void inject(Object obj, IDaggerComponent iDaggerComponent) {
    }

    protected void onPostConfigure() {
    }

    protected void onPreConfigure() {
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            try {
                Thread.setDefaultUncaughtExceptionHandler(new DefaultUncaughtExceptionHandler(this, this));
                preConfigureApp();
                configureApp();
                postConfigureApp();
                Tracer.traceInfo("Application created.", new Object[0]);
            } catch (Exception e) {
                Tracer.traceError(e, "Failed during onCreate of Application", new Object[0]);
                Tracer.traceInfo("Application created.", new Object[0]);
            }
        } catch (Throwable th) {
            Tracer.traceInfo("Application created.", new Object[0]);
            throw th;
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Tracer.traceInfo("onConfigurationChanged", new Object[0]);
    }

    public static CCCApplication get(Context context) {
        return (CCCApplication) context.getApplicationContext();
    }

    public static ILeakDetector getLeakDetector(Context context) {
        return ((CCCApplication) context.getApplicationContext()).leakDetector;
    }

    protected void onConfigure() {
        buildObjectGraph();
        onConfigureTracing();
        onConfigureAppLifecycle();
    }

    protected void onConfigureTracing() {
        Tracer.setTracer(new LogCatTracer());
    }

    protected void onConfigureAppLifecycle() {
        ProcessLifecycleOwner.get().getLifecycleRegistry().addObserver(this.appLifecycleObserver);
    }

    public boolean isInForeground() {
        return this.appLifecycleObserver.isInForeground();
    }

    protected void configureApp() {
        onConfigure();
    }

    protected void preConfigureApp() {
        onPreConfigure();
    }

    protected void postConfigureApp() {
        onPostConfigure();
    }

    protected void buildObjectGraph() {
        IDaggerComponent iDaggerComponentCreateComponent = createComponent(null);
        this.daggerComponent = iDaggerComponentCreateComponent;
        inject(this, iDaggerComponentCreateComponent);
        Tracer.traceInfo("CCCApplication objectGraph created.", new Object[0]);
    }

    public IDaggerComponent requireDaggerComponent() {
        return (IDaggerComponent) ContractUtils.requireNotNull(getDaggerComponent());
    }

    @Override // com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent getDaggerComponent() {
        return this.daggerComponent;
    }
}
