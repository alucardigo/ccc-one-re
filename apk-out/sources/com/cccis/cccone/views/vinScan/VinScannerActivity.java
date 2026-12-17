package com.cccis.cccone.views.vinScan;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.vinScan.vinCapture.VinCaptureViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.framework.core.android.base.LifecycleLogging;
import com.cccis.framework.core.android.device.DeviceOrientationService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.google.firebase.messaging.Constants;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: VinScannerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003*\u0001\u0013\b\u0007\u0018\u0000 E2\u00020\u0001:\u0001EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u001a\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010 \u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0016H\u0014J\b\u0010)\u001a\u00020\u0016H\u0014J\b\u0010*\u001a\u00020\u0016H\u0014J\u0010\u0010+\u001a\u00020\"2\u0006\u0010&\u001a\u00020'H\u0016J \u0010,\u001a\u00020\u00162\u0006\u0010&\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u00162\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u00162\u0006\u00106\u001a\u00020\u0018H\u0014J\u0010\u00107\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\"\u00108\u001a\u00020\u00162\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\b\u0010<\u001a\u0004\u0018\u00010=H\u0015J+\u0010>\u001a\u00020\u00162\u0006\u00109\u001a\u00020:2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@2\u0006\u0010B\u001a\u00020CH\u0016¢\u0006\u0002\u0010DR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006F"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScannerActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "workFileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkFileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkFileRepository", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "deviceOrientationService", "Lcom/cccis/framework/core/android/device/DeviceOrientationService;", "getDeviceOrientationService", "()Lcom/cccis/framework/core/android/device/DeviceOrientationService;", "setDeviceOrientationService", "(Lcom/cccis/framework/core/android/device/DeviceOrientationService;)V", "vinScanNavigationViewController", "Lcom/cccis/cccone/views/vinScan/VinScanNavigationViewController;", "backPressedCallback", "com/cccis/cccone/views/vinScan/VinScannerActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/vinScan/VinScannerActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onPostCreate", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "onPrepareOptionsMenu", "menu", "Landroid/view/Menu;", "onResume", "onPause", "onDestroy", "onCreateOptionsMenu", "onCreateContextMenu", "Landroid/view/ContextMenu;", "v", "Landroid/view/View;", "menuInfo", "Landroid/view/ContextMenu$ContextMenuInfo;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScannerActivity extends BaseRFActivity {
    public static final String modeKey = "VinScan_MODE";
    public static final String sourceKey = "VinScan_SOURCE";
    public static final String wfIdToUpdateKey = "WorkFile_ID_To_Update";
    private final VinScannerActivity$backPressedCallback$1 backPressedCallback = new VinScannerActivity$backPressedCallback$1(this);

    @Inject
    public DeviceOrientationService deviceOrientationService;
    private VinScanNavigationViewController vinScanNavigationViewController;

    @Inject
    public IWorkfileRepository workFileRepository;
    public static final int $stable = 8;

    public final IWorkfileRepository getWorkFileRepository() {
        IWorkfileRepository iWorkfileRepository = this.workFileRepository;
        if (iWorkfileRepository != null) {
            return iWorkfileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workFileRepository");
        return null;
    }

    public final void setWorkFileRepository(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workFileRepository = iWorkfileRepository;
    }

    public final DeviceOrientationService getDeviceOrientationService() {
        DeviceOrientationService deviceOrientationService = this.deviceOrientationService;
        if (deviceOrientationService != null) {
            return deviceOrientationService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceOrientationService");
        return null;
    }

    public final void setDeviceOrientationService(DeviceOrientationService deviceOrientationService) {
        Intrinsics.checkNotNullParameter(deviceOrientationService, "<set-?>");
        this.deviceOrientationService = deviceOrientationService;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        VinScannerMode vinScannerMode;
        AddVinToWorkfileSource addVinToWorkfileSource;
        AddVinToWorkfileSource addVinToWorkfileSource2;
        VinScanNavigationViewController vinScanNavigationViewController;
        VinScanNavigationViewController vinScanNavigationViewController2;
        VinScanNavigationViewController vinScanNavigationViewController3;
        VinScanNavigationViewController vinScanNavigationViewController4;
        VinScanNavigationViewController vinScanNavigationViewController5;
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        if (Build.VERSION.SDK_INT < 35) {
            getWindow().setSoftInputMode(16);
        }
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Object obj = extras.get(modeKey);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) obj).intValue() == 0) {
            vinScannerMode = VinScannerMode.AddVehicle;
        } else {
            vinScannerMode = VinScannerMode.CheckIn;
        }
        VinScannerMode vinScannerMode2 = vinScannerMode;
        Object obj2 = extras.get(wfIdToUpdateKey);
        VinScanNavigationViewController vinScanNavigationViewController6 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Long l = obj2 instanceof Long ? (Long) obj2 : null;
        Object obj3 = extras.get(sourceKey);
        Integer num = obj3 instanceof Integer ? (Integer) obj3 : null;
        int iOrdinal = AddVinToWorkfileSource.WorkfileMenu.ordinal();
        if (num != null && num.intValue() == iOrdinal) {
            addVinToWorkfileSource2 = AddVinToWorkfileSource.WorkfileMenu;
        } else {
            int iOrdinal2 = AddVinToWorkfileSource.VehicleTab.ordinal();
            if (num == null || num.intValue() != iOrdinal2) {
                int iOrdinal3 = AddVinToWorkfileSource.OptionTab.ordinal();
                if (num != null && num.intValue() == iOrdinal3) {
                    addVinToWorkfileSource2 = AddVinToWorkfileSource.OptionTab;
                } else {
                    addVinToWorkfileSource = null;
                }
                VinScannerActivity vinScannerActivity = this;
                VinScanNavigationViewController vinScanNavigationViewController7 = new VinScanNavigationViewController(vinScannerActivity, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
                this.vinScanNavigationViewController = vinScanNavigationViewController7;
                vinScanNavigationViewController7.execute(savedInstanceState);
                vinScanNavigationViewController = this.vinScanNavigationViewController;
                if (vinScanNavigationViewController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
                    vinScanNavigationViewController = null;
                }
                addDisposable(vinScanNavigationViewController);
                vinScanNavigationViewController2 = this.vinScanNavigationViewController;
                if (vinScanNavigationViewController2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
                    vinScanNavigationViewController2 = null;
                }
                setContentView(vinScanNavigationViewController2.getView());
                VinCaptureViewController.Companion companion = VinCaptureViewController.INSTANCE;
                vinScanNavigationViewController3 = this.vinScanNavigationViewController;
                if (vinScanNavigationViewController3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
                    vinScanNavigationViewController3 = null;
                }
                VinCaptureViewController vinCaptureViewControllerCreateInstance = companion.createInstance(vinScannerActivity, vinScanNavigationViewController3, vinScannerMode2, l, addVinToWorkfileSource, getWorkFileRepository(), getDeviceOrientationService());
                vinScanNavigationViewController4 = this.vinScanNavigationViewController;
                if (vinScanNavigationViewController4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
                    vinScanNavigationViewController4 = null;
                }
                VinCaptureViewController vinCaptureViewController = vinCaptureViewControllerCreateInstance;
                vinScanNavigationViewController4.addViewController(vinCaptureViewController);
                vinScanNavigationViewController5 = this.vinScanNavigationViewController;
                if (vinScanNavigationViewController5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
                } else {
                    vinScanNavigationViewController6 = vinScanNavigationViewController5;
                }
                vinScanNavigationViewController6.pushViewController(vinCaptureViewController, savedInstanceState, true);
            }
            addVinToWorkfileSource2 = AddVinToWorkfileSource.VehicleTab;
        }
        addVinToWorkfileSource = addVinToWorkfileSource2;
        VinScannerActivity vinScannerActivity2 = this;
        VinScanNavigationViewController vinScanNavigationViewController8 = new VinScanNavigationViewController(vinScannerActivity2, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
        this.vinScanNavigationViewController = vinScanNavigationViewController8;
        vinScanNavigationViewController8.execute(savedInstanceState);
        vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        addDisposable(vinScanNavigationViewController);
        vinScanNavigationViewController2 = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController2 = null;
        }
        setContentView(vinScanNavigationViewController2.getView());
        VinCaptureViewController.Companion companion2 = VinCaptureViewController.INSTANCE;
        vinScanNavigationViewController3 = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController3 = null;
        }
        VinCaptureViewController vinCaptureViewControllerCreateInstance2 = companion2.createInstance(vinScannerActivity2, vinScanNavigationViewController3, vinScannerMode2, l, addVinToWorkfileSource, getWorkFileRepository(), getDeviceOrientationService());
        vinScanNavigationViewController4 = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController4 = null;
        }
        VinCaptureViewController vinCaptureViewController2 = vinCaptureViewControllerCreateInstance2;
        vinScanNavigationViewController4.addViewController(vinCaptureViewController2);
        vinScanNavigationViewController5 = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
        } else {
            vinScanNavigationViewController6 = vinScanNavigationViewController5;
        }
        vinScanNavigationViewController6.pushViewController(vinCaptureViewController2, savedInstanceState, true);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof VinScanActivityComponent) {
            VinScanActivityComponent.INSTANCE.inject(instance, (VinScanActivityComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            return ((AuthenticatedActivityComponent) parentComponent).getVinScanComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onPostCreate(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            this.backPressedCallback.handleOnBackPressed();
            return true;
        }
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        return vinScanNavigationViewController.onOptionsMenuItemSelected(item);
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        super.onPrepareOptionsMenu(menu);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        ActivityViewController<?, ?> topActivityViewController = vinScanNavigationViewController.getTopActivityViewController();
        if (topActivityViewController != null) {
            topActivityViewController.onPrepareOptionsMenu(menu);
        }
        return true;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.primaryBlue, true);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onResume();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onPause();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.dispose();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        ActivityViewController<?, ?> topActivityViewController = vinScanNavigationViewController.getTopActivityViewController();
        return topActivityViewController != null ? topActivityViewController.onCreateOptionsMenu(menu) : super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(menuInfo, "menuInfo");
        super.onCreateContextMenu(menu, v, menuInfo);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        ActivityViewController<?, ?> topActivityViewController = vinScanNavigationViewController.getTopActivityViewController();
        if (topActivityViewController != null) {
            topActivityViewController.onCreateContextMenu(menu, v, menuInfo);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onConfigurationChanged(newConfig);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        try {
            VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
            if (vinScanNavigationViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
                vinScanNavigationViewController = null;
            }
            vinScanNavigationViewController.onActivityResult(requestCode, resultCode, data);
        } catch (Exception e) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("Failed to deliver " + LifecycleLogging.onActivityResultString(requestCode, resultCode, data), Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            Tracer.traceError(e, str, new Object[0]);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        VinScanNavigationViewController vinScanNavigationViewController = this.vinScanNavigationViewController;
        if (vinScanNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vinScanNavigationViewController");
            vinScanNavigationViewController = null;
        }
        vinScanNavigationViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}
