package com.cccis.cccone.app.ui.viewControllers;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ViewModel;
import com.cccis.framework.ui.android.INavigationController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BindingViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u0004*\b\b\u0002\u0010\u0005*\u00020\u00062\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\b0\u0007B=\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0010\u0010\f\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\u0006\u0010\r\u001a\u00028\u0001\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0015\u0010\u001f\u001a\u00020 2\u0006\u0010\r\u001a\u00028\u0001H&¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020 H\u0014R\u0016\u0010\r\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0012\u0010\u0017\u001a\u0004\u0018\u00018\u0002X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00018\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lcom/cccis/cccone/app/ui/viewControllers/BindingActivityViewController;", "TActivity", "Landroid/app/Activity;", "TViewModel", "Landroidx/lifecycle/ViewModel;", "TBinding", "Landroidx/databinding/ViewDataBinding;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/view/View;", "activity", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "viewModel", "layoutResourceID", "", "<init>", "(Landroid/app/Activity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Landroidx/lifecycle/ViewModel;I)V", "getViewModel", "()Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/ViewModel;", "getLayoutResourceID", "()I", "_binding", "Landroidx/databinding/ViewDataBinding;", "binding", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "getView", "onPreExecute", "", "bindViewModel", "", "(Landroidx/lifecycle/ViewModel;)V", "onDispose", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BindingActivityViewController<TActivity extends Activity, TViewModel extends ViewModel, TBinding extends ViewDataBinding> extends ActivityViewController<TActivity, View> {
    public static final int $stable = 8;
    private TBinding _binding;
    private final int layoutResourceID;
    private final TViewModel viewModel;

    public abstract void bindViewModel(TViewModel viewModel);

    public TViewModel getViewModel() {
        return this.viewModel;
    }

    public int getLayoutResourceID() {
        return this.layoutResourceID;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r3v4, types: [TView extends android.view.View, android.view.View] */
    public BindingActivityViewController(TActivity activity, INavigationController iNavigationController, ActivityViewController<?, ?> activityViewController, TViewModel viewModel, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        TActivity tactivity = activity;
        super(activity, new FrameLayout(tactivity), iNavigationController, activityViewController);
        this.viewModel = viewModel;
        this.layoutResourceID = i;
        this._binding = (TBinding) DataBindingUtil.inflate(LayoutInflater.from(tactivity), getLayoutResourceID(), null, false);
        ViewDataBinding binding = getBinding();
        Intrinsics.checkNotNull(binding);
        this.view = binding.getRoot();
    }

    public final TBinding getBinding() {
        return this._binding;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    public View getView() {
        TView view = this.view;
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return view;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected boolean onPreExecute() {
        bindViewModel(getViewModel());
        return super.onPreExecute();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        super.onDispose();
        this._binding = null;
    }
}
