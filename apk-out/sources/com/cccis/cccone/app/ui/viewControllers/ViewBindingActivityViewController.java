package com.cccis.cccone.app.ui.viewControllers;

import android.app.Activity;
import android.view.View;
import androidx.viewbinding.ViewBinding;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.ui.ViewExtensions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BindingViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00060\u0005B+\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\u0010\u0010\b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0006H&¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0014R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0012\u0010\u000f\u001a\u0004\u0018\u00018\u0001X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0011\u0010\u0011\u001a\u00028\u00018F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/app/ui/viewControllers/ViewBindingActivityViewController;", "TActivity", "Landroid/app/Activity;", "TBinding", "Landroidx/viewbinding/ViewBinding;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/view/View;", "activity", "parent", "layoutResourceID", "", "<init>", "(Landroid/app/Activity;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;I)V", "getLayoutResourceID", "()I", "_binding", "Landroidx/viewbinding/ViewBinding;", "binding", "getBinding", "()Landroidx/viewbinding/ViewBinding;", "bindView", "root", "(Landroid/view/View;)Landroidx/viewbinding/ViewBinding;", "onDispose", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ViewBindingActivityViewController<TActivity extends Activity, TBinding extends ViewBinding> extends ActivityViewController<TActivity, View> {
    public static final int $stable = 8;
    private TBinding _binding;
    private final int layoutResourceID;

    public abstract TBinding bindView(View root);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v5, types: [TView extends android.view.View, android.view.View] */
    public ViewBindingActivityViewController(TActivity activity, ActivityViewController<?, ?> activityViewController, int i) {
        super(activity, i, activityViewController);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.layoutResourceID = i;
        View view = this.view;
        ViewBindingActivityViewController<TActivity, TBinding> viewBindingActivityViewController = this;
        view.removeOnAttachStateChangeListener(viewBindingActivityViewController);
        ViewExtensions viewExtensions = ViewExtensions.INSTANCE;
        Intrinsics.checkNotNull(view);
        View viewFirstChild = viewExtensions.firstChild(view);
        ViewUtil.removeFromParent(viewFirstChild);
        this._binding = (TBinding) bindView(viewFirstChild);
        this.view = getBinding().getRoot();
        this.view.addOnAttachStateChangeListener(viewBindingActivityViewController);
    }

    public int getLayoutResourceID() {
        return this.layoutResourceID;
    }

    public final TBinding getBinding() {
        TBinding tbinding = this._binding;
        Intrinsics.checkNotNull(tbinding);
        return tbinding;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        super.onDispose();
        this._binding = null;
    }
}
