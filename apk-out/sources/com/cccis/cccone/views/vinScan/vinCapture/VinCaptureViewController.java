package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.framework.barcodeScanner.VinCaptureMode;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.device.IDeviceOrientationService;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.ViewController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinCaptureViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 K2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002KLBK\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010*\u001a\u00020)H\u0014J\b\u0010+\u001a\u00020,H\u0014J\b\u0010-\u001a\u00020,H\u0014J\b\u0010.\u001a\u00020,H\u0014J\b\u0010/\u001a\u00020,H\u0016J\b\u00100\u001a\u00020,H\u0016J\b\u00101\u001a\u00020,H\u0014J+\u00102\u001a\u00020,2\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\u0006\u00108\u001a\u000209H\u0016¢\u0006\u0002\u0010:J\u0010\u0010;\u001a\u00020)2\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020)2\u0006\u0010?\u001a\u00020@H\u0016J\b\u0010A\u001a\u00020,H\u0014J\u0010\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u000204H\u0016J\u0010\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u000204H\u0016J\u0010\u0010H\u001a\u00020,2\u0006\u0010I\u001a\u00020JH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00060&R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00060&R\u00020\u0000X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010B\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0004\n\u0002\u0010C¨\u0006M"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/SlidingTabViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureView;", "activity", Promotion.ACTION_VIEW, "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "workFileIdToUpdate", "", "addVinSource", "Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "workFileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "deviceOrientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Ljava/lang/Long;Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/framework/core/android/device/IDeviceOrientationService;)V", "Ljava/lang/Long;", "vinScannerViewModel", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "getVinScannerViewModel", "()Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "setVinScannerViewModel", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;)V", "manualVinViewModel", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;", "getManualVinViewModel", "()Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;", "setManualVinViewModel", "(Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;)V", "manualVinViewController", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewController;", "vinScannerViewController", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewController;", "qrTabViewController", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController$TabItemViewController;", "barcodeTabViewController", "isTorchEnabled", "", "onPreExecute", "run", "", "onActivated", "onDeactivated", "onPause", "onResume", "onDispose", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onPrepareOptionsMenu", "menu", "Landroid/view/Menu;", "onOptionsMenuItemSelected", "item", "Landroid/view/MenuItem;", "updateActionBarTitle", "currentScrollState", "Ljava/lang/Integer;", "onPageScrollStateChanged", RemoteConfigConstants.ResponseFieldKey.STATE, "onPageSelected", "position", "showVinScanner", "mode", "Lcom/cccis/framework/barcodeScanner/VinCaptureMode;", "Factory", "TabItemViewController", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinCaptureViewController extends SlidingTabViewController<BaseActivity, VinCaptureView> {
    private final AddVinToWorkfileSource addVinSource;
    private TabItemViewController barcodeTabViewController;
    private Integer currentScrollState;
    private final IDeviceOrientationService deviceOrientationService;
    private boolean isTorchEnabled;
    private ManualVinViewController manualVinViewController;

    @Inject
    public ManualVinViewModel manualVinViewModel;
    private TabItemViewController qrTabViewController;
    private final VinScannerMode vinScanMode;
    private VinScannerViewController vinScannerViewController;

    @Inject
    public VinScannerViewModel vinScannerViewModel;
    private final Long workFileIdToUpdate;
    private final IWorkfileRepository workFileRepository;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VinCaptureViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VinCaptureMode.values().length];
            try {
                iArr[VinCaptureMode.QRCode.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VinCaptureMode.BarCode.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController
    protected void updateActionBarTitle() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VinCaptureViewController(BaseActivity activity, VinCaptureView view, INavigationController navigator, VinScannerMode vinScanMode, Long l, AddVinToWorkfileSource addVinToWorkfileSource, IWorkfileRepository workFileRepository, IDeviceOrientationService deviceOrientationService) {
        super(activity, view, navigator);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        Intrinsics.checkNotNullParameter(workFileRepository, "workFileRepository");
        Intrinsics.checkNotNullParameter(deviceOrientationService, "deviceOrientationService");
        this.vinScanMode = vinScanMode;
        this.workFileIdToUpdate = l;
        this.addVinSource = addVinToWorkfileSource;
        this.workFileRepository = workFileRepository;
        this.deviceOrientationService = deviceOrientationService;
        setMenuResourceId(Integer.valueOf(R.menu.menu_vin_scan_capture));
    }

    public final VinScannerViewModel getVinScannerViewModel() {
        VinScannerViewModel vinScannerViewModel = this.vinScannerViewModel;
        if (vinScannerViewModel != null) {
            return vinScannerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewModel");
        return null;
    }

    public final void setVinScannerViewModel(VinScannerViewModel vinScannerViewModel) {
        Intrinsics.checkNotNullParameter(vinScannerViewModel, "<set-?>");
        this.vinScannerViewModel = vinScannerViewModel;
    }

    public final ManualVinViewModel getManualVinViewModel() {
        ManualVinViewModel manualVinViewModel = this.manualVinViewModel;
        if (manualVinViewModel != null) {
            return manualVinViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("manualVinViewModel");
        return null;
    }

    public final void setManualVinViewModel(ManualVinViewModel manualVinViewModel) {
        Intrinsics.checkNotNullParameter(manualVinViewModel, "<set-?>");
        this.manualVinViewModel = manualVinViewModel;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        super.onPreExecute();
        INavigationController navigator = getNavigator();
        if (navigator == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        VinScannerMode vinScannerMode = this.vinScanMode;
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.manualVinViewController = new ManualVinViewController(vinScannerMode, (BaseActivity) activity, new ManualVinView(context, null, 0, 6, null), getManualVinViewModel(), navigator, this.workFileIdToUpdate, this.addVinSource, this.workFileRepository);
        VinScannerMode vinScannerMode2 = this.vinScanMode;
        VinCaptureMode vinCaptureMode = VinCaptureMode.BarCode;
        TActivity activity2 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity2, "activity");
        Context activity3 = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity3, "activity");
        this.vinScannerViewController = new VinScannerViewController(vinScannerMode2, vinCaptureMode, (BaseActivity) activity2, new VinScannerView(activity3, null, 0, 6, null), getVinScannerViewModel(), navigator, this.workFileIdToUpdate, this.addVinSource, this.workFileRepository);
        VinCaptureViewController vinCaptureViewController = this;
        TabItemViewController tabItemViewController = new TabItemViewController(this, (BaseActivity) this.activity, new FrameLayout(this.context), vinCaptureViewController);
        tabItemViewController.setTitle("BARCODE");
        this.barcodeTabViewController = tabItemViewController;
        TabItemViewController tabItemViewController2 = new TabItemViewController(this, (BaseActivity) this.activity, new FrameLayout(this.context), vinCaptureViewController);
        tabItemViewController2.setTitle("QR CODE");
        this.qrTabViewController = tabItemViewController2;
        TabItemViewController tabItemViewController3 = this.barcodeTabViewController;
        ManualVinViewController manualVinViewController = null;
        if (tabItemViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("barcodeTabViewController");
            tabItemViewController3 = null;
        }
        addViewController(tabItemViewController3);
        TabItemViewController tabItemViewController4 = this.qrTabViewController;
        if (tabItemViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTabViewController");
            tabItemViewController4 = null;
        }
        addViewController(tabItemViewController4);
        ManualVinViewController manualVinViewController2 = this.manualVinViewController;
        if (manualVinViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualVinViewController");
        } else {
            manualVinViewController = manualVinViewController2;
        }
        addViewController(manualVinViewController);
        return true;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.execute();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        setTitle(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN);
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.activate();
        this.deviceOrientationService.beginListening();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        VinScannerViewController vinScannerViewController2 = null;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.logLastVinValidationError();
        VinScannerViewController vinScannerViewController3 = this.vinScannerViewController;
        if (vinScannerViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
        } else {
            vinScannerViewController2 = vinScannerViewController3;
        }
        vinScannerViewController2.deactivate();
        this.deviceOrientationService.endListening();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onPause() {
        super.onPause();
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.onPause();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        super.onResume();
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.onResume();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.dispose();
        super.onDispose();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        VinScannerViewController vinScannerViewController = this.vinScannerViewController;
        if (vinScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            vinScannerViewController = null;
        }
        vinScannerViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem icon;
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (!super.onPrepareOptionsMenu(menu)) {
            return false;
        }
        MenuItem menuItemFindItem = menu.findItem(R.id.action_torch);
        if (menuItemFindItem != null) {
            if (this.isTorchEnabled) {
                icon = menuItemFindItem.setIcon(R.drawable.flash_on_icon);
            } else {
                icon = menuItemFindItem.setIcon(R.drawable.flash_icon);
            }
            if (icon != null) {
                return true;
            }
        }
        Tracer.traceError(new CCCException("torch menu item is null", null, 2, null), "", new Object[0]);
        Unit unit = Unit.INSTANCE;
        return true;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onOptionsMenuItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (super.onOptionsMenuItemSelected(item) || item.getItemId() != R.id.action_torch) {
            return false;
        }
        this.isTorchEnabled = !this.isTorchEnabled;
        ((BaseActivity) this.activity).invalidateOptionsMenu();
        ActivityViewController<?, ? extends View> activityViewController = this.selectedTabViewController;
        ManualVinViewController manualVinViewController = this.manualVinViewController;
        VinScannerViewController vinScannerViewController = null;
        if (manualVinViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("manualVinViewController");
            manualVinViewController = null;
        }
        if (activityViewController != manualVinViewController) {
            VinScannerViewController vinScannerViewController2 = this.vinScannerViewController;
            if (vinScannerViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
            } else {
                vinScannerViewController = vinScannerViewController2;
            }
            vinScannerViewController.setTorch(this.isTorchEnabled);
        }
        return true;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
        VinCaptureMode vinCaptureMode;
        super.onPageScrollStateChanged(state);
        if (this.isDisposed) {
            return;
        }
        this.currentScrollState = Integer.valueOf(state);
        List<ViewController> list = this.viewControllers;
        Integer selectedTabIndex = this.selectedTabIndex;
        Intrinsics.checkNotNullExpressionValue(selectedTabIndex, "selectedTabIndex");
        ViewController viewController = list.get(selectedTabIndex.intValue());
        TabItemViewController tabItemViewController = this.qrTabViewController;
        VinScannerViewController vinScannerViewController = null;
        if (tabItemViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTabViewController");
            tabItemViewController = null;
        }
        if (viewController == tabItemViewController) {
            vinCaptureMode = VinCaptureMode.QRCode;
        } else {
            List<ViewController> list2 = this.viewControllers;
            Integer selectedTabIndex2 = this.selectedTabIndex;
            Intrinsics.checkNotNullExpressionValue(selectedTabIndex2, "selectedTabIndex");
            ViewController viewController2 = list2.get(selectedTabIndex2.intValue());
            TabItemViewController tabItemViewController2 = this.barcodeTabViewController;
            if (tabItemViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barcodeTabViewController");
                tabItemViewController2 = null;
            }
            vinCaptureMode = viewController2 == tabItemViewController2 ? VinCaptureMode.BarCode : VinCaptureMode.Manual;
        }
        if (vinCaptureMode == VinCaptureMode.Manual || state != 0) {
            return;
        }
        VinScannerViewController vinScannerViewController2 = this.vinScannerViewController;
        if (vinScannerViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
        } else {
            vinScannerViewController = vinScannerViewController2;
        }
        if (vinCaptureMode != vinScannerViewController.get_captureMode()) {
            showVinScanner(vinCaptureMode);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.SlidingTabViewController, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        final VinCaptureMode vinCaptureMode;
        this.keyboardManager.hideKeyboard();
        super.onPageSelected(position);
        ViewController viewController = this.viewControllers.get(position);
        TabItemViewController tabItemViewController = this.qrTabViewController;
        TabItemViewController tabItemViewController2 = null;
        if (tabItemViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTabViewController");
            tabItemViewController = null;
        }
        if (viewController == tabItemViewController) {
            vinCaptureMode = VinCaptureMode.QRCode;
        } else {
            ViewController viewController2 = this.viewControllers.get(position);
            TabItemViewController tabItemViewController3 = this.barcodeTabViewController;
            if (tabItemViewController3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barcodeTabViewController");
            } else {
                tabItemViewController2 = tabItemViewController3;
            }
            vinCaptureMode = viewController2 == tabItemViewController2 ? VinCaptureMode.BarCode : VinCaptureMode.Manual;
        }
        Integer num = this.currentScrollState;
        if (num == null || (num != null && num.intValue() == 0)) {
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.vinScan.vinCapture.VinCaptureViewController$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.showVinScanner(vinCaptureMode);
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void showVinScanner(VinCaptureMode mode) {
        int i = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        VinScannerViewController vinScannerViewController = null;
        if (i == 1) {
            TabItemViewController tabItemViewController = this.qrTabViewController;
            if (tabItemViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrTabViewController");
                tabItemViewController = null;
            }
            VinScannerViewController vinScannerViewController2 = this.vinScannerViewController;
            if (vinScannerViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                vinScannerViewController2 = null;
            }
            View view = vinScannerViewController2.getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            tabItemViewController.showContentView(view);
        } else if (i == 2) {
            TabItemViewController tabItemViewController2 = this.barcodeTabViewController;
            if (tabItemViewController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("barcodeTabViewController");
                tabItemViewController2 = null;
            }
            VinScannerViewController vinScannerViewController3 = this.vinScannerViewController;
            if (vinScannerViewController3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                vinScannerViewController3 = null;
            }
            View view2 = vinScannerViewController3.getView();
            Intrinsics.checkNotNullExpressionValue(view2, "getView(...)");
            tabItemViewController2.showContentView(view2);
        } else {
            if (this.isTorchEnabled) {
                this.isTorchEnabled = false;
                VinScannerViewController vinScannerViewController4 = this.vinScannerViewController;
                if (vinScannerViewController4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                    vinScannerViewController4 = null;
                }
                vinScannerViewController4.setTorch(this.isTorchEnabled);
            }
            VinScannerViewController vinScannerViewController5 = this.vinScannerViewController;
            if (vinScannerViewController5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                vinScannerViewController5 = null;
            }
            if (vinScannerViewController5.get_captureMode() != VinCaptureMode.Manual) {
                ManualVinViewController manualVinViewController = this.manualVinViewController;
                if (manualVinViewController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("manualVinViewController");
                    manualVinViewController = null;
                }
                ManualVinViewModel manualVinViewModel = (ManualVinViewModel) manualVinViewController.getViewModel();
                VinScannerViewController vinScannerViewController6 = this.vinScannerViewController;
                if (vinScannerViewController6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                    vinScannerViewController6 = null;
                }
                double captureTimeSeconds = vinScannerViewController6.getVinScanHandler().getCaptureTimeSeconds();
                VinScannerViewController vinScannerViewController7 = this.vinScannerViewController;
                if (vinScannerViewController7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                    vinScannerViewController7 = null;
                }
                boolean z = ((VinScannerViewModel) vinScannerViewController7.getViewModel()).getLastVINValidationError() != null;
                VinScannerViewController vinScannerViewController8 = this.vinScannerViewController;
                if (vinScannerViewController8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
                    vinScannerViewController8 = null;
                }
                manualVinViewModel.setAnalyticsInfo(new ManualVinAnalyticsInfo(captureTimeSeconds, z, ((VinScannerViewModel) vinScannerViewController8.getViewModel()).getLastVINDecodeServerError() != null));
            }
        }
        VinScannerViewController vinScannerViewController9 = this.vinScannerViewController;
        if (vinScannerViewController9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScannerViewController");
        } else {
            vinScannerViewController = vinScannerViewController9;
        }
        vinScannerViewController.setCaptureMode(mode);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.VinCaptureViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VinCaptureViewController.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "mode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "workFileIdToUpdate", "", "addVinSource", "Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "workFileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "deviceOrientationService", "Lcom/cccis/framework/core/android/device/IDeviceOrientationService;", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Ljava/lang/Long;Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;Lcom/cccis/framework/core/android/device/IDeviceOrientationService;)Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VinCaptureViewController createInstance(BaseActivity activity, INavigationController navigator, VinScannerMode mode, Long workFileIdToUpdate, AddVinToWorkfileSource addVinSource, IWorkfileRepository workFileRepository, IDeviceOrientationService deviceOrientationService) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(workFileRepository, "workFileRepository");
            Intrinsics.checkNotNullParameter(deviceOrientationService, "deviceOrientationService");
            return new VinCaptureViewController(activity, new VinCaptureView(activity, null, 0, 6, null), navigator, mode, workFileIdToUpdate, addVinSource, workFileRepository, deviceOrientationService);
        }
    }

    /* JADX INFO: compiled from: VinCaptureViewController.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B+\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0003¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController$TabItemViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "parent", "<init>", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinCaptureViewController;Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;)V", "run", "", "showContentView", "contentView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public final class TabItemViewController extends ActivityViewController<BaseActivity, View> {
        final /* synthetic */ VinCaptureViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TabItemViewController(VinCaptureViewController vinCaptureViewController, BaseActivity baseActivity, View view, ActivityViewController<?, ?> activityViewController) {
            super(baseActivity, view, activityViewController);
            Intrinsics.checkNotNullParameter(view, "view");
            this.this$0 = vinCaptureViewController;
        }

        @Override // com.cccis.framework.ui.android.ViewController
        protected void run() {
            setBackIndicatorDrawable(ContextCompat.getDrawable(this.context, com.cccis.framework.ui.R.drawable.icon_close_white));
        }

        public final void showContentView(View contentView) {
            Intrinsics.checkNotNullParameter(contentView, "contentView");
            TView tview = this.view;
            Intrinsics.checkNotNull(tview, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) tview;
            viewGroup.removeAllViews();
            ViewUtil.removeFromParent(contentView);
            viewGroup.addView(contentView);
        }
    }
}
