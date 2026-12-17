package com.cccis.cccone.views.workFile.areas.totalLoss;

import androidx.appcompat.app.AppCompatActivity;
import com.cccis.cccone.app.ui.views.alerts.session.EaaSSessionAlertViewController;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.IEstimatingService;
import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.workFile.WorkfileController;
import com.cccis.cccone.views.workFile.common.WorkfileCommonModule;
import com.cccis.cccone.views.workFile.viewModels.WorkfileViewModel;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.BindsInstance;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TotalLossComponent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Subcomponent(modules = {TotalLossModule.class, WorkfileCommonModule.class})
@ViewScope
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0002\u001c\u001dJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001bH&J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "getWorkfileBusinessLogic", "()Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "workfileViewModel", "Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "getWorkfileViewModel", "()Lcom/cccis/cccone/views/workFile/viewModels/WorkfileViewModel;", "workfileController", "Lcom/cccis/cccone/views/workFile/WorkfileController;", "getWorkfileController", "()Lcom/cccis/cccone/views/workFile/WorkfileController;", "estimatingService", "Lcom/cccis/cccone/services/estimating/IEstimatingService;", "getEstimatingService", "()Lcom/cccis/cccone/services/estimating/IEstimatingService;", "eaaSSessionAlertViewController", "Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "getEaaSSessionAlertViewController", "()Lcom/cccis/cccone/app/ui/views/alerts/session/EaaSSessionAlertViewController;", "inject", "", "instance", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossActivity;", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossViewModel;", "Factory", "Graph", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface TotalLossComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Graph, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: TotalLossComponent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossComponent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        TotalLossComponent create(@BindsInstance AppCompatActivity activity, @BindsInstance WorkFile workfile);
    }

    EaaSSessionAlertViewController getEaaSSessionAlertViewController();

    IEstimatingService getEstimatingService();

    IWorkfileBusinessLogic getWorkfileBusinessLogic();

    WorkfileController getWorkfileController();

    WorkfileViewModel getWorkfileViewModel();

    void inject(IWorkfileBusinessLogic instance);

    void inject(TotalLossActivity instance);

    void inject(TotalLossViewModel instance);

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.totalLoss.TotalLossComponent$Graph, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TotalLossComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossComponent$Graph;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/workFile/areas/totalLoss/TotalLossComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, TotalLossComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof TotalLossActivity) {
                component.inject((TotalLossActivity) instance);
                return;
            }
            if (instance instanceof TotalLossViewModel) {
                component.inject((TotalLossViewModel) instance);
            } else if (instance instanceof IWorkfileBusinessLogic) {
                component.inject((IWorkfileBusinessLogic) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
