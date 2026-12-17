package com.cccis.cccone.app.ui.viewControllers;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.base.IBindableViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BindingViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u0004*\b\b\u0002\u0010\u0005*\u00020\u00062\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\b0\u0007B#\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0017\u001a\u00020\u0018H\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u0004\u0018\u00018\u0002X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0011\u0010\u0014\u001a\u00028\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/cccis/cccone/app/ui/viewControllers/BindingViewController;", "TActivity", "Landroid/app/Activity;", "TViewModel", "Lcom/cccis/framework/ui/android/base/IBindableViewModel;", "TBinding", "Landroidx/databinding/ViewDataBinding;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/view/View;", "activity", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "layoutResourceID", "", "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/ui/android/INavigationController;I)V", "getLayoutResourceID", "()I", "_binding", "Landroidx/databinding/ViewDataBinding;", "binding", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "onDispose", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BindingViewController<TActivity extends Activity, TViewModel extends IBindableViewModel, TBinding extends ViewDataBinding> extends ActivityViewController<TActivity, View> {
    public static final int $stable = 8;
    private TBinding _binding;
    private final int layoutResourceID;

    public final int getLayoutResourceID() {
        return this.layoutResourceID;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BindingViewController(TActivity activity, INavigationController iNavigationController, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TActivity tactivity = activity;
        super(activity, new FrameLayout(tactivity), iNavigationController);
        this.layoutResourceID = i;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(tactivity);
        TView tview = this.view;
        Intrinsics.checkNotNull(tview, "null cannot be cast to non-null type android.view.ViewGroup");
        this._binding = (TBinding) DataBindingUtil.inflate(layoutInflaterFrom, i, (ViewGroup) tview, true);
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
