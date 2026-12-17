package com.cccis.cccone.views.vinScan;

import com.cccis.cccone.views.common.IViewComponent;
import com.cccis.cccone.views.common.ViewScope;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockVinCaptureRootController;
import com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController;
import com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VideoCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import dagger.Subcomponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScanComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Subcomponent(modules = {VinScanModule.class})
@ViewScope
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0002\u0011\u0012J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\nH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000bH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\rH&J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u00060\u000eR\u00020\rH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u000fH&J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0010H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanActivityComponent;", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "Lcom/cccis/cccone/views/common/IViewComponent;", "inject", "", "instance", "Lcom/cccis/cccone/views/vinScan/VinScannerActivity;", "Lcom/cccis/cccone/views/vinScan/VinScanNavigationViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewController;", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewController;", "Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewController;", "Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController$TabItemViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VideoCaptureViewController;", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/TimeClockVinCaptureRootController;", "Factory", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface VinScanActivityComponent extends IDaggerComponent, IViewComponent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: VinScanComponent.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanActivityComponent$Factory;", "", "create", "Lcom/cccis/cccone/views/vinScan/VinScanActivityComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    @Subcomponent.Factory
    public interface Factory {
        VinScanActivityComponent create();
    }

    void inject(TimeClockVinCaptureRootController instance);

    void inject(VinScanNavigationViewController instance);

    void inject(VinScannerActivity instance);

    void inject(CreateWorkfileViewController instance);

    void inject(SelectVehicleModelViewController instance);

    void inject(SelectWorkfileViewController instance);

    void inject(ManualVinViewController instance);

    void inject(VideoCaptureViewController instance);

    void inject(VinCaptureViewController.TabItemViewController instance);

    void inject(VinCaptureViewController instance);

    void inject(VinScannerViewController instance);

    /* JADX INFO: compiled from: VinScanComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanActivityComponent$Companion;", "", "<init>", "()V", "inject", "", "instance", "component", "Lcom/cccis/cccone/views/vinScan/VinScanActivityComponent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final void inject(Object instance, VinScanActivityComponent component) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(component, "component");
            if (instance instanceof VinScannerActivity) {
                component.inject((VinScannerActivity) instance);
                return;
            }
            if (instance instanceof VinScanNavigationViewController) {
                component.inject((VinScanNavigationViewController) instance);
                return;
            }
            if (instance instanceof VinScannerViewController) {
                component.inject((VinScannerViewController) instance);
                return;
            }
            if (instance instanceof ManualVinViewController) {
                component.inject((ManualVinViewController) instance);
                return;
            }
            if (instance instanceof SelectWorkfileViewController) {
                component.inject((SelectWorkfileViewController) instance);
                return;
            }
            if (instance instanceof SelectVehicleModelViewController) {
                component.inject((SelectVehicleModelViewController) instance);
                return;
            }
            if (instance instanceof CreateWorkfileViewController) {
                component.inject((CreateWorkfileViewController) instance);
                return;
            }
            if (instance instanceof VinCaptureViewController) {
                component.inject((VinCaptureViewController) instance);
                return;
            }
            if (instance instanceof VinCaptureViewController.TabItemViewController) {
                component.inject((VinCaptureViewController.TabItemViewController) instance);
                return;
            }
            if (instance instanceof VideoCaptureViewController) {
                component.inject((VideoCaptureViewController) instance);
            } else if (instance instanceof TimeClockVinCaptureRootController) {
                component.inject((TimeClockVinCaptureRootController) instance);
            } else {
                IViewComponent.INSTANCE.inject(instance, component);
            }
        }
    }
}
