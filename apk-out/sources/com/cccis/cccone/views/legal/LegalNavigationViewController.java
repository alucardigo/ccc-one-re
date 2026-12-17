package com.cccis.cccone.views.legal;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.cccis.cccone.app.ui.viewControllers.NavigationViewController;
import com.cccis.cccone.databinding.ActivityLegalLayoutBinding;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegalNavigationViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/legal/LegalNavigationViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/NavigationViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;)V", "binding", "Lcom/cccis/cccone/databinding/ActivityLegalLayoutBinding;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "getToolbar", "()Landroidx/appcompat/widget/Toolbar;", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LegalNavigationViewController extends NavigationViewController<BaseActivity, View> {
    public static final int $stable = 8;
    private final ActivityLegalLayoutBinding binding;

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegalNavigationViewController(BaseActivity activity, View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        ActivityLegalLayoutBinding activityLegalLayoutBindingBind = ActivityLegalLayoutBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(activityLegalLayoutBindingBind, "bind(...)");
        this.binding = activityLegalLayoutBindingBind;
    }

    public final Toolbar getToolbar() {
        Toolbar toolbar = this.binding.toolbar.toolbar;
        Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
        return toolbar;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController
    public FrameLayout getContentFrame() {
        FrameLayout contentFrame = this.binding.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        return contentFrame;
    }
}
