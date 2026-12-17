package com.cccis.cccone.views.legal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedCallback;
import com.cccis.cccone.R;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegalActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0014J\b\u0010\u0011\u001a\u00020\fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/legal/LegalActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "legalViewController", "Lcom/cccis/cccone/views/legal/LegalViewController;", "legalNavigationViewController", "Lcom/cccis/cccone/views/legal/LegalNavigationViewController;", "backPressedCallback", "com/cccis/cccone/views/legal/LegalActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/legal/LegalActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onPause", "onDestroy", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegalActivity extends BaseRFActivity {
    public static final int $stable = 8;
    private final LegalActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.legal.LegalActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            LegalNavigationViewController legalNavigationViewController = this.this$0.legalNavigationViewController;
            if (legalNavigationViewController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
                legalNavigationViewController = null;
            }
            if (legalNavigationViewController.onBackPressed()) {
                return;
            }
            setEnabled(false);
            this.this$0.getOnBackPressedDispatcher().onBackPressed();
            setEnabled(true);
        }
    };
    private LegalNavigationViewController legalNavigationViewController;
    private LegalViewController legalViewController;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        LegalActivity legalActivity = this;
        LegalActivity legalActivity2 = this;
        LegalViewController legalViewController = null;
        View viewInflate = LayoutInflater.from(legalActivity2).inflate(R.layout.activity_legal_layout, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        LegalNavigationViewController legalNavigationViewController = new LegalNavigationViewController(legalActivity, viewInflate);
        this.legalNavigationViewController = legalNavigationViewController;
        legalNavigationViewController.execute();
        LegalNavigationViewController legalNavigationViewController2 = this.legalNavigationViewController;
        if (legalNavigationViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
            legalNavigationViewController2 = null;
        }
        setContentView(legalNavigationViewController2.getView());
        LegalView legalView = new LegalView(legalActivity2, null, 0, 6, null);
        LegalNavigationViewController legalNavigationViewController3 = this.legalNavigationViewController;
        if (legalNavigationViewController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
            legalNavigationViewController3 = null;
        }
        this.legalViewController = new LegalViewController(legalActivity, legalView, legalNavigationViewController3);
        LegalNavigationViewController legalNavigationViewController4 = this.legalNavigationViewController;
        if (legalNavigationViewController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
            legalNavigationViewController4 = null;
        }
        LegalViewController legalViewController2 = this.legalViewController;
        if (legalViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalViewController");
        } else {
            legalViewController = legalViewController2;
        }
        legalNavigationViewController4.pushViewController(legalViewController, savedInstanceState, true);
        EdgeToEdgeUtil.INSTANCE.configureSystemBarsColor(this, R.color.primaryBlue, true);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        LegalNavigationViewController legalNavigationViewController = this.legalNavigationViewController;
        if (legalNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
            legalNavigationViewController = null;
        }
        legalNavigationViewController.onResume();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        LegalNavigationViewController legalNavigationViewController = this.legalNavigationViewController;
        if (legalNavigationViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
            legalNavigationViewController = null;
        }
        legalNavigationViewController.onPause();
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        LegalViewController legalViewController = this.legalViewController;
        LegalNavigationViewController legalNavigationViewController = null;
        if (legalViewController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalViewController");
            legalViewController = null;
        }
        legalViewController.dispose();
        LegalNavigationViewController legalNavigationViewController2 = this.legalNavigationViewController;
        if (legalNavigationViewController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("legalNavigationViewController");
        } else {
            legalNavigationViewController = legalNavigationViewController2;
        }
        legalNavigationViewController.dispose();
        super.onDestroy();
    }
}
