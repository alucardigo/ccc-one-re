package com.cccis.cccone.views.fastId.scanner;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBar;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.databinding.ActivityFastidScannerLayoutBinding;
import com.cccis.framework.ui.android.tools.IconUtil;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdScannerActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000*\u0001\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0014J+\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¢\u0006\u0002\u0010\u0019J\"\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u000eH\u0014J\u0010\u0010 \u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020#H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006$"}, d2 = {"Lcom/cccis/cccone/views/fastId/scanner/FastIdScannerActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "viewController", "Lcom/cccis/cccone/views/fastId/scanner/FastIdScannerViewController;", "binding", "Lcom/cccis/cccone/databinding/ActivityFastidScannerLayoutBinding;", "backPressedCallback", "com/cccis/cccone/views/fastId/scanner/FastIdScannerActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/fastId/scanner/FastIdScannerActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "onConfigureActionBar", "actionBar", "Landroidx/appcompat/app/ActionBar;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdScannerActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private final FastIdScannerActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.fastId.scanner.FastIdScannerActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            FastIdScannerViewController fastIdScannerViewController = this.this$0.viewController;
            if (fastIdScannerViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewController");
                fastIdScannerViewController = null;
            }
            if (fastIdScannerViewController.onBackPressed()) {
                return;
            }
            setEnabled(false);
            this.this$0.getOnBackPressedDispatcher().onBackPressed();
            setEnabled(true);
        }
    };
    private ActivityFastidScannerLayoutBinding binding;
    private FastIdScannerViewController viewController;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        ActivityFastidScannerLayoutBinding activityFastidScannerLayoutBindingInflate = ActivityFastidScannerLayoutBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityFastidScannerLayoutBindingInflate, "inflate(...)");
        this.binding = activityFastidScannerLayoutBindingInflate;
        ActivityFastidScannerLayoutBinding activityFastidScannerLayoutBinding = null;
        if (activityFastidScannerLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFastidScannerLayoutBindingInflate = null;
        }
        setContentView(activityFastidScannerLayoutBindingInflate.getRoot());
        FastIdScannerViewController fastIdScannerViewControllerCreateInstance = FastIdScannerViewController.INSTANCE.createInstance(this);
        ActivityFastidScannerLayoutBinding activityFastidScannerLayoutBinding2 = this.binding;
        if (activityFastidScannerLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFastidScannerLayoutBinding = activityFastidScannerLayoutBinding2;
        }
        activityFastidScannerLayoutBinding.contentFrame.addView(fastIdScannerViewControllerCreateInstance.getView());
        fastIdScannerViewControllerCreateInstance.execute(savedInstanceState);
        addDisposable(fastIdScannerViewControllerCreateInstance);
        this.viewController = fastIdScannerViewControllerCreateInstance;
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.secondaryBlue, true);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        FastIdScannerViewController fastIdScannerViewController = this.viewController;
        if (fastIdScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdScannerViewController = null;
        }
        fastIdScannerViewController.onPause();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FastIdScannerViewController fastIdScannerViewController = this.viewController;
        if (fastIdScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdScannerViewController = null;
        }
        fastIdScannerViewController.onResume();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        FastIdScannerViewController fastIdScannerViewController = this.viewController;
        if (fastIdScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdScannerViewController = null;
        }
        fastIdScannerViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FastIdScannerViewController fastIdScannerViewController = this.viewController;
        if (fastIdScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdScannerViewController = null;
        }
        fastIdScannerViewController.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        FastIdScannerViewController fastIdScannerViewController = this.viewController;
        if (fastIdScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdScannerViewController = null;
        }
        fastIdScannerViewController.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        FastIdScannerViewController fastIdScannerViewController = this.viewController;
        if (fastIdScannerViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdScannerViewController = null;
        }
        fastIdScannerViewController.onRestoreInstanceState(savedInstanceState);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity
    protected void onConfigureActionBar(ActionBar actionBar) {
        Intrinsics.checkNotNullParameter(actionBar, "actionBar");
        FastIdScannerActivity fastIdScannerActivity = this;
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        actionBar.setHomeAsUpIndicator(IconUtil.getCloseIcon(fastIdScannerActivity, resources, 16));
    }
}
