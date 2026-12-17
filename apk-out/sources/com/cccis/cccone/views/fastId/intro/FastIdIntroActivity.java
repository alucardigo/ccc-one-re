package com.cccis.cccone.views.fastId.intro;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.cccis.cccone.app.BaseRFActivity;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastIdIntroActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\nH\u0014J\b\u0010\u000e\u001a\u00020\nH\u0014J+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016¢\u0006\u0002\u0010\u0017J\"\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\fH\u0014J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u001f"}, d2 = {"Lcom/cccis/cccone/views/fastId/intro/FastIdIntroActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "viewController", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroViewController;", "backPressedCallback", "com/cccis/cccone/views/fastId/intro/FastIdIntroActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/fastId/intro/FastIdIntroActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onSaveInstanceState", "outState", "onRestoreInstanceState", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastIdIntroActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private final FastIdIntroActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.fastId.intro.FastIdIntroActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            FastIdIntroViewController fastIdIntroViewController = this.this$0.viewController;
            if (fastIdIntroViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewController");
                fastIdIntroViewController = null;
            }
            if (fastIdIntroViewController.onBackPressed()) {
                return;
            }
            setEnabled(false);
            this.this$0.getOnBackPressedDispatcher().onBackPressed();
            setEnabled(true);
        }
    };
    private FastIdIntroViewController viewController;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        FastIdIntroViewController fastIdIntroViewControllerCreateInstance = FastIdIntroViewController.INSTANCE.createInstance(this);
        setContentView(fastIdIntroViewControllerCreateInstance.getView());
        fastIdIntroViewControllerCreateInstance.execute(savedInstanceState);
        addDisposable(fastIdIntroViewControllerCreateInstance);
        this.viewController = fastIdIntroViewControllerCreateInstance;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        FastIdIntroViewController fastIdIntroViewController = this.viewController;
        if (fastIdIntroViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdIntroViewController = null;
        }
        fastIdIntroViewController.onPause();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FastIdIntroViewController fastIdIntroViewController = this.viewController;
        if (fastIdIntroViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdIntroViewController = null;
        }
        fastIdIntroViewController.onResume();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        FastIdIntroViewController fastIdIntroViewController = this.viewController;
        if (fastIdIntroViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdIntroViewController = null;
        }
        fastIdIntroViewController.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FastIdIntroViewController fastIdIntroViewController = this.viewController;
        if (fastIdIntroViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdIntroViewController = null;
        }
        fastIdIntroViewController.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        FastIdIntroViewController fastIdIntroViewController = this.viewController;
        if (fastIdIntroViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdIntroViewController = null;
        }
        fastIdIntroViewController.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        FastIdIntroViewController fastIdIntroViewController = this.viewController;
        if (fastIdIntroViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewController");
            fastIdIntroViewController = null;
        }
        fastIdIntroViewController.onRestoreInstanceState(savedInstanceState);
    }
}
