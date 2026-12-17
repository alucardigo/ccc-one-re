package com.cccis.cccone.views.authentication.pinCode;

import android.view.View;
import android.widget.FrameLayout;
import com.cccis.cccone.app.ui.viewControllers.NavigationViewController;
import com.cccis.cccone.databinding.ActivityPinLoginBinding;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinCodeNavigationViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/cccis/cccone/views/authentication/pinCode/PinCodeNavigationViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/NavigationViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "Landroid/view/View;", "activity", Promotion.ACTION_VIEW, "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;)V", "binding", "Lcom/cccis/cccone/databinding/ActivityPinLoginBinding;", "contentFrame", "Landroid/widget/FrameLayout;", "getContentFrame", "()Landroid/widget/FrameLayout;", "run", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PinCodeNavigationViewController extends NavigationViewController<BaseActivity, View> {
    public static final int $stable = 8;
    private final ActivityPinLoginBinding binding;

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinCodeNavigationViewController(BaseActivity activity, View view) {
        super(activity, view);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        ActivityPinLoginBinding activityPinLoginBindingBind = ActivityPinLoginBinding.bind(view);
        Intrinsics.checkNotNullExpressionValue(activityPinLoginBindingBind, "bind(...)");
        this.binding = activityPinLoginBindingBind;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.NavigationViewController
    public FrameLayout getContentFrame() {
        FrameLayout contentFrame = this.binding.contentFrame;
        Intrinsics.checkNotNullExpressionValue(contentFrame, "contentFrame");
        return contentFrame;
    }
}
