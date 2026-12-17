package com.cccis.cccone.views.logs;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.ui.views.logs.LogsActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014J\u001a\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\rH\u0016J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/views/logs/RFLogsActivity;", "Lcom/cccis/framework/ui/views/logs/LogsActivity;", "<init>", "()V", "createViewModel", "Lcom/cccis/cccone/views/logs/RFTraceLogViewModel;", "traceWatcher", "Lcom/cccis/framework/core/common/logs/ITraceWatcher;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "daggerComponent", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "getDaggerComponent", "()Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "setDaggerComponent", "(Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;)V", "inject", "instance", "", "component", "createComponent", "parentComponent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFLogsActivity extends LogsActivity {
    public static final int $stable = 8;
    private IDaggerComponent daggerComponent;

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        return null;
    }

    @Override // com.cccis.framework.ui.views.logs.LogsActivity
    public RFTraceLogViewModel createViewModel(ITraceWatcher traceWatcher) {
        Intrinsics.checkNotNullParameter(traceWatcher, "traceWatcher");
        return new RFTraceLogViewModel(traceWatcher);
    }

    @Override // com.cccis.framework.ui.views.logs.LogsActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        buildObjectGraph();
        super.onCreate(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent getDaggerComponent() {
        return this.daggerComponent;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity
    public void setDaggerComponent(IDaggerComponent iDaggerComponent) {
        this.daggerComponent = iDaggerComponent;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        ComponentCallbacks2 application = getApplication();
        IInjector iInjector = application instanceof IInjector ? (IInjector) application : null;
        if (iInjector != null) {
            iInjector.inject(instance, component);
        }
    }
}
