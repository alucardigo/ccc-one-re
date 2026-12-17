package com.cccis.cccone.views.vinScan;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.cccis.cccone.app.ui.viewControllers.NavigationViewController;
import com.cccis.cccone.databinding.ActivityVinScannerBinding;
import com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.ViewController;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VinScanNavigationViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/cccis/cccone/views/vinScan/VinScanNavigationViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/NavigationViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", "binding", "Lcom/cccis/cccone/databinding/ActivityVinScannerBinding;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/databinding/ActivityVinScannerBinding;)V", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "run", "", "onBackPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VinScanNavigationViewController extends NavigationViewController<BaseActivity, View> {
    public static final int $stable = 8;
    private final ActivityVinScannerBinding binding;

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VinScanNavigationViewController(BaseActivity baseActivity, ActivityVinScannerBinding activityVinScannerBinding, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            activityVinScannerBinding = ActivityVinScannerBinding.inflate(baseActivity.getLayoutInflater());
            Intrinsics.checkNotNullExpressionValue(activityVinScannerBinding, "inflate(...)");
        }
        this(baseActivity, activityVinScannerBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VinScanNavigationViewController(BaseActivity activity, ActivityVinScannerBinding binding) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(binding, "binding");
        RelativeLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        super(activity, root);
        this.binding = binding;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController
    public FrameLayout getContentFrame() {
        FrameLayout contentFrame = this.binding.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        return contentFrame;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onBackPressed() {
        ViewController<?> topViewController = getTopViewController();
        CreateWorkfileViewController createWorkfileViewController = topViewController instanceof CreateWorkfileViewController ? (CreateWorkfileViewController) topViewController : null;
        if (createWorkfileViewController == null || !createWorkfileViewController.getCreateWorkfileInProgress().get()) {
            return super.onBackPressed();
        }
        return true;
    }
}
